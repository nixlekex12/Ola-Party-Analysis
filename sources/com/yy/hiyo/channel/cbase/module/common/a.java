package com.yy.hiyo.channel.cbase.module.common;

import android.content.SharedPreferences;
import android.os.Build;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.appbase.unifyconfig.config.r9;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.hiyo.channel.base.bean.t0;
import com.yy.hiyo.channel.base.bean.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final List<t0> b = null;

    @NotNull
    private static Map<Long, Boolean> c;

    @NotNull
    private static String d;

    @NotNull
    private static String e;

    @NotNull
    private static String f;

    static {
        a = new a();
        b = new ArrayList();
        c = new LinkedHashMap();
        d = "";
        e = "";
        f = "";
    }

    private a() {
    }

    private final r9 e() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_LIVE_CONFIG);
        if ((r0 instanceof q9) == false) goto L5;
        q9 r1 = (q9) r0;
    L6:
        if (r1 == null) goto L10;
        r9 r2 = r1.b();
        if (r2 == null) goto L10;
        return r2;
    L10:
        return r9.x.a();
    L5:
        r1 = null;
        goto L6
    }

    private final boolean j() {
        return d1.g("hard_code_live_quality_switch", false);
    }

    private final int o(int r4) {
        if (r4 != 1) goto L5;
        r4 = u0.e();
    L9:
        SharedPreferences.Editor r0 = com.yy.hiyo.voice.base.channelvoice.c.a.b().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putInt("anchor_last_quality", r4);
        r0.apply();
    L10:
        return r4;
    L5:
        if (r4 != 2) goto L10;
        r4 = h();
        goto L9
    }

    public final boolean a() {
        if (j() == false) goto L5;
    L10:
        return true;
    L5:
        if (k() == true) goto L7;
    L9:
        return false;
    L7:
        if (e().c() == false) goto L9;
        goto L9
    }

    @NotNull
    public final String b() {
        return e;
    }

    @NotNull
    public final String c() {
        return f;
    }

    @NotNull
    public final String d() {
        return d;
    }

    public final int f() {
        r9 r0 = e();
        if (k() == false) goto L8;
        if (r0.d() != 2) goto L8;
        return h();
    L8:
        return u0.e();
    }

    public final int g() {
        return o(com.yy.hiyo.voice.base.channelvoice.c.a.b().getInt("anchor_last_quality", f()));
    }

    public final int h() {
        Iterator<T> r0 = b.iterator();
        int r1 = -1;
    L4:
        if (r0.hasNext() == false) goto L10;
        t0 r2 = (t0) r0.next();
        if (r2.a() <= r1) goto L4;
        if (r2.a() > 5) goto L4;
        r1 = r2.a();
        goto L4
    L10:
        return r1;
    }

    @NotNull
    public final Map<Long, Boolean> i() {
        return c;
    }

    public final boolean k() {
        Iterator<T> r0 = b.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        t0 r1 = (t0) r0.next();
        if (r1.a() >= 4) goto L9;
        if (r1.a() < 5) goto L4;
        return true;
    L9:
        return true;
    L11:
        return false;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        e = r2;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        f = r2;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        d = r2;
    }

    public final void p(@NotNull List<t0> r8) {
        Intrinsics.checkNotNullParameter(r8, "codeRateList");
        m.l("AnchorQualityManager", "updateSupportCodeRateList, size=" + r8.size(), new Object[0]);
        CommonExtensionsKt.l("AnchorQualityManager", "current code rates: ", r8);
        m.l("AnchorQualityManager", "devices model:%s", new Object[]{Build.MODEL});
        List<t0> r2 = b;
        r2.clear();
        r2.addAll(r8);
        Iterator<T> r9 = r2.iterator();
    L4:
        if (r9.hasNext() == false) goto L11;
        Object r3 = r9.next();
        if (((t0) r3).a() != 5) goto L8;
        boolean r5 = true;
    L9:
        if (r5 == false) goto L4;
    L12:
        t0 r4 = (t0) r3;
        boolean r10 = g.e();
        boolean r0 = d1.g("key_use_720p", false);
        m.l("AnchorQualityManager", "updateSupportCodeRateList find:" + r4 + ", showEnvSetting:" + r10 + ", use720P:" + r0, new Object[0]);
        if (r10 == false) goto L23;
        if (r4 != null) goto L24;
        if (r0 == false) goto L25;
        List<t0> r11 = b;
        t0 r1 = new t0();
        r1.b(5);
        r11.add(r1);
        return;
    L25:
        return;
    L24:
        return;
    L23:
        return;
    L8:
        r5 = false;
        goto L9
    L11:
        r3 = null;
        goto L12
    }
}
