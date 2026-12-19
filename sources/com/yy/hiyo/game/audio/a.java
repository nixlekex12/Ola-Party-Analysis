package com.yy.hiyo.game.audio;

import com.yy.appbase.util.h;
import com.yy.base.utils.p1;
import java.io.File;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    public static final String a = null;
    public static final String b = null;

    static {
        a = a();
        b = d();
    }

    private static String a() {
        return p1.p(h.a(), new Object[]{"soundConfig"});
    }

    public static String b(String r2) {
        return a + File.separator + c(r2);
    }

    public static String c(String r2) {
        if (p1.E(r2) == false) goto L11;
        return null;
    L11:
        return r2.substring(r2.lastIndexOf(47) + 1);
    L8:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    private static String d() {
        return p1.p(h.a(), new Object[]{"PKGameUrlAudio"});
    }
}
