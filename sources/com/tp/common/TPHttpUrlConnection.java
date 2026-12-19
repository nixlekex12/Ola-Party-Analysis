package com.tp.common;

import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.Preconditions;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TPHttpUrlConnection extends HttpURLConnection {
    public static boolean a(String r2) {
        URLDecoder.decode(r2, "UTF-8");     // Catch: UnsupportedEncodingException -> L5
        return false;
    L5:
        InnerLog.v("Url is improperly encoded: " + r2);
        return true;
    }

    public static HttpURLConnection getHttpUrlConnection(String r3) {
        Preconditions.checkNotNull(r3);
        if (a(r3) == true) goto L8;
        r3 = urlEncode(r3);     // Catch: Exception -> L9
    L5:
        HttpURLConnection r4 = (HttpURLConnection) new URL(r3).openConnection();
        r4.setConnectTimeout(20000);
        r4.setReadTimeout(20000);
        return r4;
    L8:
        throw new IllegalArgumentException("URL is improperly encoded: " + r3);
    }

    public static String urlEncode(String r10) {
        Preconditions.checkNotNull(r10);
        if (a(r10) == true) goto L17;
        new URI(r10);     // Catch: URISyntaxException -> L6
        boolean r0 = false;
    L7:
        if (r0 == true) goto L20;
        URI r9 = new URI(r10);
    L15:
        return r9.toURL().toString();
    L20:
        URL r1 = new URL(r10);     // Catch: Exception -> L10
        r9 = new URI(r1.getProtocol(), r1.getUserInfo(), r1.getHost(), r1.getPort(), r1.getPath(), r1.getQuery(), r1.getRef());     // Catch: Exception -> L10
    L10:
        e = move-exception;
        InnerLog.v("Failed to encode url: " + r10);
        throw e;
    L6:
        r0 = true;
        goto L7
    L17:
        throw new UnsupportedEncodingException("URL is improperly encoded: " + r10);
    }
}
