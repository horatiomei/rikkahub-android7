package me.rerere.workspace.ssh

import com.jcraft.jsch.JSch
import com.jcraft.jsch.Logger
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * JSch 协商与错误日志的环形缓冲。
 *
 * 服务器在握手阶段断开连接时, JSch 只会抛出晦涩的 "End of IO Stream Read",
 * 看不到卡在哪一步; 把 JSch 的日志(算法可用性、协商结果、断开原因)记下来,
 * 随握手异常一起交给界面展示, 一次复现就能定位是哪个算法的问题。
 *
 * Logger 是 JSch 全局的, 而工作区模块是进程里唯一使用 JSch 的地方, 在这里集中记录。
 */
internal object SshDiagnostics {
    private const val MAX_LINES = 200

    private val lines = ArrayDeque<String>(MAX_LINES)
    private val timeFormat = SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US)

    init {
        JSch.setLogger(object : Logger {
            override fun isEnabled(level: Int): Boolean = true

            override fun log(level: Int, message: String) {
                record("${levelTag(level)} $message")
            }
        })
    }

    /** 最近 [tail] 条日志, 供异常携带给界面展示 */
    fun snapshot(tail: Int = 40): List<String> = synchronized(lines) { lines.takeLast(tail) }

    private fun record(line: String) = synchronized(lines) {
        if (lines.size >= MAX_LINES) lines.removeFirst()
        lines.addLast("${timeFormat.format(Date())} $line")
    }

    private fun levelTag(level: Int) = when (level) {
        Logger.DEBUG -> 'D'
        Logger.INFO -> 'I'
        Logger.WARN -> 'W'
        Logger.ERROR -> 'E'
        else -> 'F'
    }
}
