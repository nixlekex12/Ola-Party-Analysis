package com.hiyo.gamebase.utils;

import android.util.Log;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static Object a(Object r3, String r4) {
        Field r5 = r3.getClass().getDeclaredField(r4);     // Catch: Exception -> L5 Throwable -> L7
        r5.setAccessible(true);     // Catch: Exception -> L5 Throwable -> L7
        return r5.get(r3);
    L7:
        e = move-exception;
        Log.e("RefUtils", "Empty Catch on getFieldValue", e);
        return null;
    }
}
