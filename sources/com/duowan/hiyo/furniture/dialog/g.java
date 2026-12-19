package com.duowan.hiyo.furniture.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class g extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final com.duowan.hiyo.furniture.databinding.b a;

    public g(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        LayoutInflater r1 = LayoutInflater.from(r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.duowan.hiyo.furniture.databinding.b r5 = com.duowan.hiyo.furniture.databinding.b.c(r1);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r5, "bindingInflate(context, …oductionBinding::inflate)");
        this.a = r5;
        setContentView(r5.b());
        r5.d.setOnClickListener(new e(this));
        r5.b.setOnClickListener(new f(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r4, e);
        LayoutInflater r6 = LayoutInflater.from(r4);
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");
        r5 = com.duowan.hiyo.furniture.databinding.b.c(r6);
        goto L7
    }

    public static /* synthetic */ void p(g r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void r(g r0, View r1) {
        s(r0, r1);
    }

    private static final void s(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
        com.duowan.hiyo.furniture.base.common.a.a.j();
    }

    private static final void v(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        Window r0 = getWindow();
        Intrinsics.e(r0);
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.gravity = 17;
        r1.width = w0.d(280);
        r1.height = -2;
        Window r2 = getWindow();
        if (r2 == null) goto L6;
        r2.setAttributes(r1);
    L6:
        com.duowan.hiyo.furniture.base.common.a.a.i();
    }
}
