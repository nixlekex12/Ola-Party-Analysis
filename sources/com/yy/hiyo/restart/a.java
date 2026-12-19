package com.yy.hiyo.restart;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    private static Boolean a;

    static {
    }

    public static boolean a(Context r1) {
        if (a != null) goto L6;
        a = Boolean.valueOf(ProcessPhoenix.b(r1));
    L6:
        return a.booleanValue();
    }

    public static void b(FragmentActivity r1) {
        ProcessPhoenix.c(r1);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("RestartHelper", e);
    }
}
