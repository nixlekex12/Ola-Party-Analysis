package com.applovin.impl;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
final class r1 extends wl {
    private static final int[] e = null;
    private boolean b;
    private boolean c;
    private int d;

    static {
        e = new int[]{5512, 11025, 22050, 44100};
    }

    public r1(ro r1) {
        super(r1);
    }

    @Override // com.applovin.impl.wl
    protected boolean a(yg r4) {
        if (this.b == true) goto L23;
        int r5 = r4.w();
        int r0 = (r5 >> 4) & 15;
        this.d = r0;
        if (r0 != 2) goto L9;
        d9.b r6 = new d9.b().f("audio/mpeg").c(1).n(e[(r5 >> 2) & 3]);
    L7:
        this.a.a(r6.a());
        this.c = true;
    L22:
        this.b = true;
    L24:
        return true;
    L9:
        if (r0 != 7) goto L11;
    L18:
        if (r0 != 7) goto L20;
        String r7 = "audio/g711-alaw";
    L21:
        r6 = new d9.b().f(r7).c(1).n(JosStatusCodes.RTN_CODE_COMMON_ERROR);
        goto L7
    L20:
        r7 = "audio/g711-mlaw";
        goto L21
    L11:
        if (r0 == 8) goto L18;
        if (r0 == 10) goto L22;
        throw new wl.a("Audio format not supported: " + this.d);
    L23:
        r4.g(1);
        goto L24
    }

    @Override // com.applovin.impl.wl
    protected boolean b(yg r13, long r14) {
        if (this.d != 2) goto L6;
        int r7 = r13.a();
        this.a.a(r13, r7);
        this.a.a(r14, 1, r7, 0, null);
        return true;
    L6:
        int r0 = r13.w();
        if (r0 != 0) goto L13;
        if (this.c == true) goto L13;
        int r15 = r13.a();
        byte[] r16 = new byte[r15];
        r13.a(r16, 0, r15);
        a.b r17 = a.a(r16);
        d9 r18 = new d9.b().f("audio/mp4a-latm").a(r17.c).c(r17.b).n(r17.a).a(Collections.singletonList(r16)).a();
        this.a.a(r18);
        this.c = true;
        return false;
    L13:
        if (this.d != 10) goto L17;
        if (r0 == 1) goto L17;
        return false;
    L17:
        int r9 = r13.a();
        this.a.a(r13, r9);
        this.a.a(r14, 1, r9, 0, null);
        return true;
    }
}
