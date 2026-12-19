package com.yy.hiyo.share.base.template;

import com.yy.hiyo.share.base.n;
import com.yy.socialplatformbase.data.ShareData;

/* JADX INFO: loaded from: classes9.dex */
public class c extends a {
    public c() {
    }

    @Override // com.yy.hiyo.share.base.h
    public ShareData a(int r5, n r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if (r5 == 0) goto L30;
        if (r5 != 1) goto L9;
        ShareData.b r7 = ShareData.builder().k(0).j(1).i(r6.e());
    L31:
        ShareData.b r8 = r7.h(r6.d());
    L32:
        ShareData.b r9 = r8.g(true);
    L34:
        return r9.b();
    L9:
        if (r5 != 2) goto L11;
        ShareData.b r10 = ShareData.builder().k(1).j(2).h(r6.d());
    L28:
        r8 = r10.e(r6.c());
        goto L32
    L11:
        if (r5 != 3) goto L13;
        r10 = ShareData.builder().k(1);
        goto L28
    L13:
        if (r5 != 5) goto L15;
        ShareData.b r11 = ShareData.builder().k(2).j(2);
    L25:
        r9 = r11.c(r6.f());
        goto L34
    L15:
        if (r5 != 6) goto L17;
        r11 = ShareData.builder().k(2).j(1).i(r6.e()).e(r6.c()).h(r6.d());
        goto L25
    L17:
        if (r5 != 9) goto L19;
        r9 = ShareData.builder().k(2).j(2).h(r6.d()).c(r6.f()).e(r6.c());
        goto L34
    L19:
        if (r5 == 13) goto L35;
        return null;
    L35:
        return b(r6);
    L30:
        r7 = ShareData.builder().k(0).j(1);
        goto L31
    }
}
