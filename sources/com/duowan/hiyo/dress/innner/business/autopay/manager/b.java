package com.duowan.hiyo.dress.innner.business.autopay.manager;

import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends k {

    @Nullable
    private DressAutoPayManagerWindow a;

    public b(@Nullable m r1) {
        super(r1);
    }

    private final void showWindow() {
        if (this.a == null) goto L5;
        return;
    L5:
        DressAutoPayManagerWindow r0 = new DressAutoPayManagerWindow(this.mContext, this);
        this.a = r0;
        this.mWindowMgr.r(r0, true);
        com.duowan.hiyo.dress.innner.business.hiido.b.a.g();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r2) {
        super.handleMessage(r2);
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.what != com.yy.appbase.a.W) goto L9;
        showWindow();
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
