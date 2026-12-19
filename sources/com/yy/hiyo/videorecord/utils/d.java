package com.yy.hiyo.videorecord.utils;

import android.content.Context;
import android.text.TextUtils;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.hiyo.videorecord.VideoConstant;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class d {
    private static String a = "";

    static {
    }

    public static /* synthetic */ void a() {
        d();
    }

    public static void b() {
        u.q(new c());
    }

    public static String c(Context r3) {
        if (TextUtils.isEmpty(a) == false) goto L5;
        File r0 = new File(r3.getCacheDir(), VideoConstant.a);
        if (r0.exists() == false) goto L9;
    L11:
        String r4 = r0.getAbsolutePath();
        a = r4;
        return r4;
    L9:
        if (r0.mkdirs() == true) goto L11;
        m.d("VideoUtils", "create video cache path error", new Object[0]);
        goto L11
    L5:
        return a;
    }

    private static /* synthetic */ void d() {
        File[] r0 = new File(g.b.getCacheDir(), "/video/").listFiles();
        if (r0 == null) goto L10;
        int r1 = r0.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L14;
        File r3 = r0[r2];
        if (r3.getName().equals(com.yy.base.utils.m.b(System.currentTimeMillis(), "yyyy-MM-dd")) == true) goto L9;
        w1.C(r3);
    L9:
        r2 = r2 + 1;
        goto L5
    L14:
        return;
    }
}
