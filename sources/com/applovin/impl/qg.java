package com.applovin.impl;

import com.huawei.hms.android.HwBuildEx;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
final class qg extends dl {
    private static final byte[] o = null;
    private boolean n;

    static {
        o = new byte[]{79, 112, 117, 115, 72, 101, 97, 100};
    }

    qg() {
    }

    private long a(byte[] r7) {
        byte r0 = r7[0];
        int r1 = r0 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r2 = r0 & 3;
        int r3 = 2;
        if (r2 == 0) goto L7;
        if (r2 == 1) goto L8;
        if (r2 == 2) goto L8;
        r3 = r7[1] & Utf8.REPLACEMENT_BYTE;
    L8:
        int r8 = r1 >> 3;
        int r4 = r8 & 3;
        if (r8 < 16) goto L12;
        int r9 = 2500 << r4;
    L18:
        return ((long) r3) * ((long) r9);
    L12:
        if (r8 < 12) goto L14;
        r9 = HwBuildEx.VersionCodes.CUR_DEVELOPMENT << (r8 & 1);
        goto L18
    L14:
        if (r4 != 3) goto L16;
        r9 = 60000;
        goto L18
    L16:
        r9 = HwBuildEx.VersionCodes.CUR_DEVELOPMENT << r4;
        goto L18
    L7:
        r3 = 1;
        goto L8
    }

    public static boolean b(yg r4) {
        int r0 = r4.a();
        byte[] r1 = o;
        if (r0 >= r1.length) goto L5;
        return false;
    L5:
        byte[] r2 = new byte[r1.length];
        r4.a(r2, 0, r1.length);
        return Arrays.equals(r2, r1);
    }

    @Override // com.applovin.impl.dl
    protected long a(yg r3) {
        return b(a(r3.c()));
    }

    @Override // com.applovin.impl.dl
    protected void a(boolean r1) {
        super.a(r1);
        if (r1 == false) goto L6;
        this.n = false;
        return;
    }

    @Override // com.applovin.impl.dl
    protected boolean a(yg r3, long r4, dl.b r6) {
        boolean r5 = true;
        if (this.n == true) goto L6;
        byte[] r7 = Arrays.copyOf(r3.c(), r3.e());
        int r8 = rg.b(r7);
        List r9 = rg.a(r7);
        r6.a = new d9.b().f("audio/opus").c(r8).n(48000).a(r9).a();
        this.n = true;
        return true;
    L6:
        a1.a(r6.a);
        if (r3.j() == 1332770163) goto L10;
        r5 = false;
    L10:
        r3.f(0);
        return r5;
    }
}
