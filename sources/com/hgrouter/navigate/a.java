package com.hgrouter.navigate;

import android.annotation.SuppressLint;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.hgrouter.navigate.core.d;
import com.hgrouter.navigate.core.h;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    @SuppressLint({"StaticFieldLeak"})
    private static d a;

    public static d a() {
        d r0 = a;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new RuntimeException("请先调用init初始化UriRouter");
    }

    public static void b(@NonNull d r3) {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L6;
        com.yy.base.a.f("Router", "初始化方法init应该在主线程调用");
    L6:
        if (a != null) goto L8;
        a = r3;
        return;
    L8:
        com.yy.base.a.f("Router", "请勿重复初始化UriRouter");
    }

    public static void c() {
        a().l();
    }

    public static void d(h r1) {
        a().p(r1);
    }
}
