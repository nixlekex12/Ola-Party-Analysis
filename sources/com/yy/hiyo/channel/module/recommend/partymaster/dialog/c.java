package com.yy.hiyo.channel.module.recommend.partymaster.dialog;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.module.recommend.databinding.k0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private k0 a;

    public c(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        k0 r3 = k0.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(layoutInflater)");
        this.a = r3;
        createView();
    }

    private final void createView() {
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(w0.d(275.0f), -2);
        setContentView(this.a.b(), r0);
        this.a.b.setOnClickListener(new b(this));
    }

    public static /* synthetic */ void p(c r0, View r1) {
        r(r0, r1);
    }

    private static final void r(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
    }
}
