package com.yy.hiyo.amongus.base;

import android.os.Message;
import com.yy.framework.core.v;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static volatile boolean a;

    public static boolean a() {
        return a;
    }

    public static void b(boolean r0) {
        a = r0;
    }

    public static void c(@Nullable Object r2) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.OPEN_AMONG_US_PAGE;
        r0.obj = r2;
        v.r().v(r0);
    }
}
