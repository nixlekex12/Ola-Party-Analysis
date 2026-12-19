package com.yy.hiyo.channel.cbase.module.common;

import com.yy.appbase.unifyconfig.config.u6;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    public final int a(int r4) {
        if (r4 == 0) goto L4;
        return r4;
    L4:
        if (g.e() == false) goto L13;
        int r5 = d1.l("KTV_LIVE_CONFIG_SELECT", 0);
        if (r5 != 1) goto L8;
        return 1;
    L8:
        if (r5 != 2) goto L13;
        return 6;
    L13:
        u6.a r6 = u6.b;
        int r1 = r6.b();
        if (r1 == (-1)) goto L16;
        return r1;
    L16:
        int r7 = r6.a();
        if (r7 == (-1)) goto L19;
        return r7;
    L19:
        return 1;
    }

    @NotNull
    public final String b(int r2) {
        if (r2 != 2) goto L5;
        return "hd";
    L5:
        if (r2 == 3) goto L7;
        return "sd";
    L7:
        return "auto";
    }
}
