package com.yy.hiyo.share.base.template;

import com.yy.hiyo.share.base.n;
import com.yy.socialplatformbase.data.ShareData;

/* JADX INFO: loaded from: classes9.dex */
public class b extends a {
    public b() {
    }

    @Override // com.yy.hiyo.share.base.h
    public ShareData a(int r5, n r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if (r5 != 1) goto L8;
        ShareData.b r7 = ShareData.builder().j(1);
    L34:
        ShareData.b r8 = r7.k(0).i(r6.e()).h(r6.d());
    L35:
        ShareData.b r9 = r8.g(true);
    L37:
        return r9.b();
    L8:
        if (r5 != 2) goto L10;
        ShareData.b r10 = ShareData.builder().j(2);
    L32:
        r8 = r10.k(1).i(r6.e()).h(r6.d()).e(r6.c());
        goto L35
    L10:
        if (r5 != 3) goto L12;
        r10 = ShareData.builder();
        goto L32
    L12:
        if (r5 != 5) goto L14;
        ShareData.b r11 = ShareData.builder().j(2);
    L28:
        ShareData.b r12 = r11.k(2).i(r6.e());
    L29:
        r9 = r12.c(r6.f());
        goto L37
    L14:
        if (r5 != 6) goto L16;
        r11 = ShareData.builder().j(1);
        goto L28
    L16:
        if (r5 != 9) goto L18;
        r12 = ShareData.builder().j(2).k(2).i(r6.e()).e(r6.c());
        goto L29
    L18:
        if (r5 != 10) goto L20;
        r9 = ShareData.builder().k(0).h(r6.d());
        goto L37
    L20:
        if (r5 == 13) goto L38;
        switch(r5) {
            case 16: goto L38;
            case 17: goto L38;
            case 18: goto L38;
            case 19: goto L38;
            default: goto L22;
        };
    L22:
        r7 = ShareData.builder();
    L38:
        return b(r6);
    }
}
