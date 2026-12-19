package com.yy.hiyo.bbs.bussiness.discovery;

import android.os.Message;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 extends com.yy.hiyo.mvp.base.r {
    public h0(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        if (r4 == null) goto L5;
        Integer r0 = Integer.valueOf(r4.what);
    L6:
        int r1 = com.yy.framework.core.d.MSG_SHARE_NEARBY_PAGE;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.intValue() != r1) goto L13;
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.ShareNearbyControllerParam");
        com.yy.hiyo.mvp.base.h r2 = vO();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext");
        ShareNearbyWindow r3 = new ShareNearbyWindow(r2, this, (com.yy.hiyo.bbs.base.x) r5);
        this.mWindowMgr.r(r3, true);
        return;
    L13:
        return;
    L5:
        r0 = null;
        goto L6
    }
}
