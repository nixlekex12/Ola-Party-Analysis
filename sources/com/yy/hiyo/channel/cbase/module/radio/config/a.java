package com.yy.hiyo.channel.cbase.module.radio.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.appbase.unifyconfig.config.r9;
import com.yy.base.utils.d1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final r9 b() {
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

    private final boolean d() {
        return d1.g("hard_code_watch_live_quality_switch", false);
    }

    public final boolean a() {
        if (d() == false) goto L5;
    L8:
        return true;
    L5:
        if (b().f() == true) goto L8;
        return false;
    }

    public final int c() {
        return b().g();
    }
}
