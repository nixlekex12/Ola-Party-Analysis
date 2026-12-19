package com.yy.hiyo.channel.component.setting.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.channel.databinding.b2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends YYConstraintLayout {

    @NotNull
    private final b2 d;

    @Nullable
    private com.yy.hiyo.channel.component.setting.callback.g f;
    private boolean g;

    public c(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        b2 r6 = b2.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r6;
        this.g = true;
        r6.c.setOnClickListener(new a(this));
        r6.f.setOnClickListener(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = b2.b(r7, this);
        goto L7
    }

    public static /* synthetic */ void r3(c r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(c r0, View r1) {
        t3(r0, r1);
    }

    private static final void t3(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.setting.callback.g r2 = r0.f;
        if (r2 == null) goto L6;
        r2.Qm();
        return;
    }

    private static final void u3(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        boolean r2 = !r0.g;
        r0.g = r2;
        com.yy.hiyo.channel.component.setting.callback.g r3 = r0.f;
        if (r3 == null) goto L6;
        r3.YA(r2);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCallback(@NotNull com.yy.hiyo.channel.component.setting.callback.g r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.f = r2;
    }

    public final void v3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "channelNick");
        this.d.d.setText(r2);
    }

    public final void w3(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = 0;
    L5:
        setVisibility(r2);
        return;
    L4:
        r2 = 8;
        goto L5
    }

    public final void y3(boolean r2) {
        this.g = r2;
        YYImageView r0 = this.d.g;
        if (r2 == false) goto L5;
        int r3 = R.drawable.icon_on;
    L6:
        r0.setBackgroundResource(r3);
        return;
    L5:
        r3 = R.drawable.icon_off;
        goto L6
    }
}
