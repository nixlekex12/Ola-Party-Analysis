package com.yy.hiyo.gamelist.base;

import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import java.net.URLEncoder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @Nullable
    private static String b;

    @Nullable
    private static String c;

    @NotNull
    private static final c d = null;

    static {
        a = new a();
        d = new c();
    }

    private a() {
    }

    private final String d(String r4) {
        if (p1.E(r4) == false) goto L11;
        return "null";
    L11:
        return URLEncoder.encode(r4, "UTF-8");
    L8:
        e = move-exception;
        m.l("HomeReportUtils", "urlEncoderContent e=%s", new Object[]{e.toString()});
        return r4;
    }

    @Nullable
    public final String a() {
        return b;
    }

    @Nullable
    public final String b() {
        if (c != null) goto L6;
        c = d(b);
    L6:
        return c;
    }

    public final void c(@Nullable String r4) {
        m.l("HomeReportUtils", "mAlgorithmToken=%s", new Object[]{b});
        b = r4;
        c = null;
    }
}
