package com.yy.hiyo.user.profile.utils;

import android.os.SystemClock;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @NotNull
    public static final c a = null;
    private static long b;
    private static boolean c;

    static {
        a = new c();
    }

    private c() {
    }

    public final void a() {
        b = SystemClock.elapsedRealtime();
    }

    public final void b() {
        if (c == true) goto L6;
        c = true;
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.g("sfield", SystemClock.elapsedRealtime() - b);
        i.M(r0);
        return;
    }
}
