package com.yy.appbase.http.utils;

import java.net.URI;

/* JADX INFO: loaded from: classes5.dex */
public class HostUtil {
    public HostUtil() {
    }

    public static String getHostInUrl(String r1) {
        return new URI(r1.trim()).getHost();
    L4:
        e = move-exception;
        e.printStackTrace();
        return null;
    }
}
