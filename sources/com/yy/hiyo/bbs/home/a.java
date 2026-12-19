package com.yy.hiyo.bbs.home;

import android.content.Context;
import android.os.Message;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends com.yy.framework.core.k {

    @Nullable
    private BBSHomeWindow a;

    public a(@Nullable com.yy.framework.core.m r1) {
        super(r1);
    }

    private final void tO() {
        if (Intrinsics.c(this.a, this.mWindowMgr.f()) == false) goto L6;
        return;
    L6:
        if (this.a != null) goto L8;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.a = new BBSHomeWindow(r1, this);
    L8:
        this.mWindowMgr.r(this.a, true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r2) {
        super.handleMessage(r2);
        if (r2 == null) goto L5;
        Integer r3 = Integer.valueOf(r2.what);
    L6:
        int r0 = com.yy.framework.core.d.OPEN_BBS_HOME_WINDOW;
        if (r3 != null) goto L10;
        return;
    L10:
        if (r3.intValue() != r0) goto L13;
        tO();
        return;
    L13:
        return;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        this.a = null;
    }
}
