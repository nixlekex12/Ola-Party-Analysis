package com.yy.appbase.ui.dialog;

import android.content.Context;
import android.os.Message;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends com.yy.framework.core.k {

    @Nullable
    private g a;

    public e(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        registerMessage(com.yy.framework.core.d.SHOW_CENTER_TOAST);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
        return;
    L10:
        if ((r5.obj instanceof CharSequence) == false) goto L22;
        g r3 = this.a;
        if (r3 != null) goto L14;
    L16:
        r0 = false;
    L17:
        if (r0 == false) goto L19;
        g r1 = this.a;
        Intrinsics.e(r1);
        r1.dismiss();
    L19:
        Context r4 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r4, "mContext");
        Object r6 = r5.obj;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.CharSequence");
        g r7 = new g(r4, (CharSequence) r6);
        this.a = r7;
        Intrinsics.e(r7);
        r7.show();
        return;
    L14:
        if (r3.isShowing() != true) goto L16;
    L22:
        return;
    L5:
        if (r5.what != com.yy.framework.core.d.SHOW_CENTER_TOAST) goto L7;
        r2 = true;
        goto L8
    }
}
