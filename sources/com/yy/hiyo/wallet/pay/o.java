package com.yy.hiyo.wallet.pay;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class o extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final a a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    public o(@NotNull Context r2, @NotNull String r3, @NotNull String r4, @NotNull a r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "text");
        Intrinsics.checkNotNullParameter(r4, "warning");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r2);
        this.a = r5;
        this.b = r3;
        this.c = r4;
        createView();
    }

    private final void createView() {
        com.yy.hiyo.wallet.databinding.b r0 = com.yy.hiyo.wallet.databinding.b.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(layoutInflater)");
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(w0.d(300.0f), -2);
        setContentView(r0.b(), r1);
        r0.b.setOnClickListener(new m(this));
        r0.d.setText(this.b);
        r0.g.setText(this.c);
        r0.c.setOnClickListener(new n(this));
    }

    public static /* synthetic */ void p(o r0, View r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void r(o r0, View r1) {
        v(r0, r1);
    }

    private static final void s(o r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.h0();
        r0.dismiss();
    }

    private static final void v(o r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
    }
}
