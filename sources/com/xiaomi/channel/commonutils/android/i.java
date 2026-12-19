package com.xiaomi.channel.commonutils.android;

/* JADX INFO: loaded from: classes4.dex */
public class i {
    public static String a(String r8, String r9) {
        return (String) j.a(null, "android.os.SystemProperties").getMethod("get", new Class[]{String.class, String.class}).invoke(null, new Object[]{r8, r9});
    L5:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("SystemProperties.get: " + e);
        return r9;
    }
}
