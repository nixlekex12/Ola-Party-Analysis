package com.yy.voice.yyvoicemanager.yyvoicesdk;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.n1;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.appbase.unifyconfig.config.r9;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public final boolean a() {
        int r0 = d1.l("LIVE_CAMERA_PREVIEW_SELECT", 0);
        if (g.f == true) goto L5;
        r0 = 0;
    L5:
        com.yy.base.featurelog.d.b("ConfigUtils", "previewType:" + r0, new Object[0]);
        if (r0 != 1) goto L9;
        return false;
    L9:
        if (r0 != 2) goto L12;
        return true;
    L12:
        if (n1.b.a() == false) goto L15;
        return false;
    L15:
        if (Intrinsics.c(com.yy.appbase.abtest.newab.d.f872J.getTest(), com.yy.appbase.abtest.newab.a.f) == false) goto L17;
        return true;
    L17:
        return false;
    }

    public final boolean b() {
        boolean r0 = com.yy.base.utils.g.e();
        int r1 = d1.l("cdn_multi_instance1", 0);
        boolean r3 = true;
        if (r0 == false) goto L6;
        if (r1 != 1) goto L6;
    L7:
        m.l("ConfigUtils", "isCdnMultiInstanceOpen:" + r3 + ", multiInstance:false, showEnv:" + r0 + ", set:" + r1, new Object[0]);
        return r3;
    L6:
        r3 = false;
        goto L7
    }

    public final boolean c() {
        boolean r1 = true;
        boolean r0 = d1.g("preload_switch", true);
        boolean r2 = com.yy.base.utils.g.e();
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_LIVE_CONFIG);
        if ((r3 instanceof q9) == false) goto L5;
        q9 r4 = (q9) r3;
    L7:
        if (r4 == null) goto L13;
        r9 r5 = r4.b();
        if (r5 == null) goto L13;
        if (r5.s() != true) goto L13;
    L14:
        if (r2 == false) goto L16;
        r1 = r0;
    L16:
        m.l("ConfigUtils", "isPreloadSwitchOpen settingPreload:" + r0 + ",envShow:" + r2 + ", needPreload:" + r1, new Object[0]);
        return r1;
    L13:
        r1 = false;
        goto L14
    L5:
        r4 = null;
        goto L7
    }
}
