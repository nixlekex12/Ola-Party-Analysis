package com.yy.hiyo.mixmodule.toast;

import android.content.Context;
import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends k {

    @NotNull
    private final String a;

    @Nullable
    private com.yy.appbase.ui.toast.d b;

    public c(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = "GlobalLayoutToastController";
    }

    private final void tO() {
        if (this.b != null) goto L6;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        com.yy.appbase.ui.toast.d r0 = new com.yy.appbase.ui.toast.d(r1);
        this.b = r0;
        f r2 = this.mWindowMgr;
        Intrinsics.e(r0);
        r2.a(r0.j());
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        if (r4 == null) goto L5;
        Object r0 = r4.obj;
    L6:
        boolean r1 = false;
        if (r4 != null) goto L9;
    L11:
        if (r1 == true) goto L13;
        return;
    L13:
        if ((r0 instanceof com.yy.appbase.ui.toast.f) == false) goto L17;
        tO();
        com.yy.appbase.ui.toast.d r5 = this.b;
        Intrinsics.e(r5);
        r5.o((com.yy.appbase.ui.toast.f) r0);
        return;
    L17:
        return;
    L9:
        if (r4.what != com.yy.framework.core.d.GLOBAL_LAYOUT_TOAST) goto L11;
        r1 = true;
        goto L11
    L5:
        r0 = null;
        goto L6
    }
}
