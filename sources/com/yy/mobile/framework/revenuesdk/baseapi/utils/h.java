package com.yy.mobile.framework.revenuesdk.baseapi.utils;

import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public final class h {
    public static String a() {
        return UUID.randomUUID().toString().replaceAll("-", "").toLowerCase(Locale.ROOT);
    }
}
