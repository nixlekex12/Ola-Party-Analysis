package com.duowan.hiyo.dress.innner.business.coupons.history;

import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends k {

    @Nullable
    private DressCouponHistoryWindow a;

    public a(@Nullable m r1) {
        super(r1);
    }

    private final void tO() {
        if (this.a == null) goto L5;
        return;
    L5:
        DressCouponHistoryWindow r0 = new DressCouponHistoryWindow(this.mContext, this);
        this.a = r0;
        this.mWindowMgr.r(r0, true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r2) {
        super.handleMessage(r2);
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.what != com.yy.appbase.a.V) goto L9;
        tO();
        return;
    }

    public final void n() {
        if (this.a == null) goto L6;
        this.mWindowMgr.o(true);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L6;
        this.a = null;
        return;
    }
}
