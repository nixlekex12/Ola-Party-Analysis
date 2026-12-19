package com.yy.hiyo.channel.plugins.party3d.camp.ui;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class g implements com.yy.framework.core.ui.dialog.frame.f {
    private com.yy.hiyo.channel.plugins.party3d.databinding.b a;
    private Dialog b;

    public g() {
    }

    public static /* synthetic */ void a(g r0, View r1) {
        c(r0, r1);
    }

    private final void b() {
        com.yy.hiyo.channel.plugins.party3d.databinding.b r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        r0.b.setOnClickListener(new f(this));
    }

    private static final void c(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.b;
        if (r2 != null) goto L5;
        Intrinsics.x("dialog");
        r2 = null;
    L5:
        r2.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.R1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r8) {
        Intrinsics.checkNotNullParameter(r8, "dialog");
        this.b = r8;
        Context r1 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "dialog.context");
        Window r2 = r8.getWindow();
        com.yy.hiyo.channel.plugins.party3d.databinding.b r3 = null;
        if (r2 == null) goto L5;
        View r4 = r2.getDecorView();
    L7:
        if ((r4 instanceof ViewGroup) == false) goto L9;
        ViewGroup r5 = (ViewGroup) r4;
    L21:
        LayoutInflater r6 = LayoutInflater.from(r1);     // Catch: Exception -> L13
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L13
        com.yy.hiyo.channel.plugins.party3d.databinding.b r0 = com.yy.hiyo.channel.plugins.party3d.databinding.b.c(r6, r5, false);     // Catch: Exception -> L13
    L15:
        this.a = r0;
        if (r0 != null) goto L18;
        Intrinsics.x("binding");
    L19:
        r8.setContentView(r3.b());
        b();
        return;
    L18:
        r3 = r0;
    L13:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r7 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r0 = com.yy.hiyo.channel.plugins.party3d.databinding.b.c(r7, r5, false);
        goto L15
    L9:
        r5 = null;
        goto L21
    L5:
        r4 = null;
        goto L7
    }
}
