package com.yy.appbase.ui.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class g extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final CharSequence a;

    @NotNull
    private final com.yy.appbase.databinding.b b;

    public g(@NotNull Context r3, @NotNull CharSequence r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        super(r3);
        this.a = r4;
        LayoutInflater r5 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L5
        com.yy.appbase.databinding.b r6 = com.yy.appbase.databinding.b.c(r5);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …terToastBinding::inflate)");
        this.b = r6;
        r6.b.setText(this.a);
        setContentView(r6.b());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r7 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.appbase.databinding.b.c(r7);
        goto L7
    }

    public static /* synthetic */ void p(g r0) {
        r(r0);
    }

    private static final void r(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        Window r0 = getWindow();
        Intrinsics.e(r0);
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.gravity = 17;
        r1.width = -2;
        r1.height = w0.d(36);
        Window r2 = getWindow();
        if (r2 == null) goto L7;
        View r3 = r2.getDecorView();
        if (r3 == null) goto L7;
        r3.setPadding(0, 0, 0, 0);
    L7:
        Window r4 = getWindow();
        if (r4 == null) goto L10;
        r4.setDimAmount(0.0f);
    L10:
        Window r5 = getWindow();
        if (r5 == null) goto L14;
        r5.setAttributes(r1);
    L14:
        com.yy.base.taskexecutor.u.X(new f(this), 2000);
    }
}
