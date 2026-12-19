package com.yy.hiyo.wallet.ad;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.utils.p1;
import com.yy.socialplatformbase.data.AdShowConfigData;

/* JADX INFO: loaded from: classes9.dex */
public class h {
    public h() {
    }

    public void a(int r5, @NonNull com.yy.socialplatformbase.callback.a r6) {
        AdConfigureManager r0 = AdConfigureManager.INSTANCE;
        if (r0.getLocalAdPlacementMap().containsKey(Integer.valueOf(r5)) == false) goto L7;
        com.yy.hiyo.wallet.base.bean.a r1 = com.yy.hiyo.wallet.base.bean.a.a(r0.getLocalAdPlacementMap().get(Integer.valueOf(r5)));
        if (r1 == null) goto L7;
        boolean r2 = true;
        g.c(r5, r1, a.d().b(r5), r6, "V2");
    L8:
        if (r2 == true) goto L11;
        r6.onError(99999991, "not handled");
        return;
    L11:
        return;
    L7:
        r2 = false;
        goto L8
    }

    @Nullable
    public com.yy.hiyo.wallet.base.bean.a b(int r4) {
        AdConfigureManager r0 = AdConfigureManager.INSTANCE;
        if (r0.getLocalAdPlacementMap().containsKey(Integer.valueOf(r4)) == false) goto L9;
        com.yy.hiyo.wallet.base.bean.a r5 = r0.getLocalAdPlacementMap().get(Integer.valueOf(r4));
        if (r5 != null) goto L7;
        return null;
    L7:
        if (p1.E(r5.e()) == true) goto L12;
        return r5;
    L12:
        return null;
    L9:
        return null;
    }

    public void c(int r2) {
        com.yy.socialplatformbase.a r3 = com.yy.socialplatformbase.c.c().d(r2);
        if (r3 == null) goto L6;
        r3.l();
        return;
    }

    public void d(int r10, ViewGroup r11, com.yy.socialplatformbase.data.a r12, AdShowConfigData r13, com.yy.socialplatformbase.callback.c r14) {
        AdConfigureManager r0 = AdConfigureManager.INSTANCE;
        boolean r8 = true;
        if (r0.getLocalAdPlacementMap().containsKey(Integer.valueOf(r10)) == false) goto L16;
        com.yy.base.logger.m.l("FTAdv_AdModel", "loadPlatformAd localAdId=%d", new Object[]{Integer.valueOf(r10)});
        com.yy.hiyo.wallet.base.bean.a r1 = r0.getLocalAdPlacementMap().get(Integer.valueOf(r10));
        if (r1 == null) goto L16;
        if (r12 != null) goto L8;
    L15:
        g.e(r10, r1, r11, r12, r13, r14, a.d().b(r10), "V2");
    L17:
        if (r8 == true) goto L22;
        if (r14 == null) goto L23;
        r14.onError(99999991, "cannot handled");
        return;
    L23:
        return;
    L22:
        return;
    L8:
        if (p1.E(r12.g()) == true) goto L15;
        if (r12.g().equals(r1.e()) == true) goto L15;
        com.yy.base.logger.m.d("FTAdv_AdModel", "loadPlatformAd adEntity.getPlacementId()=%s, not equal", new Object[]{r12.g()});
        if (r14 == null) goto L21;
        r14.onError(100000004, "");
        return;
    L21:
        return;
    L16:
        r8 = false;
        goto L17
    }
}
