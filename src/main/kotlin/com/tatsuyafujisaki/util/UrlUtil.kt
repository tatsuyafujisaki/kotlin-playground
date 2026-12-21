package com.tatsuyafujisaki.util

import java.net.URLEncoder

object UrlUtil {
    /** Instead, use [Uri.encode](https://developer.android.com/reference/kotlin/android/net/Uri#encode) in Android for simplicity. */
    fun encode(url: String) = URLEncoder.encode(url, Charsets.UTF_8)

    fun getNthLevelDomain(domain: String, level: Int) = domain.split(".").takeLast(level).joinToString(".")
}
