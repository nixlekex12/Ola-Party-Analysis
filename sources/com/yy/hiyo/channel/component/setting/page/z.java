package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class z extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.i a;

    @NotNull
    private final com.yy.hiyo.channel.databinding.d2 b;

    public z(@NotNull Context r4, @NotNull com.yy.hiyo.channel.component.setting.callback.i r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.d2 r7 = com.yy.hiyo.channel.databinding.d2.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.b = r7;
        pc();
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.databinding.d2.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(z r0, View r1) {
        qc(r0, r1);
    }

    public static /* synthetic */ void hc(z r0, View r1) {
        xc(r0, r1);
    }

    private final void initView() {
        this.b.b.setOnClickListener(new x(this));
        this.b.d.setOnClickListener(new y(this));
    }

    public static /* synthetic */ void jc(z r0, View r1) {
        wc(r0, r1);
    }

    public static /* synthetic */ void lc(z r0, View r1) {
        uc(r0, r1);
    }

    private final void pc() {
        this.b.g.C3(R.drawable.nav_back_black, new v(this));
        this.b.g.D3(R.drawable.selector_edit_profile_ok, new w(this));
    }

    private static final void qc(z r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    private static final void uc(z r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.N1();
    }

    private static final void wc(z r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.So();
    }

    private static final void xc(z r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.yh();
    }

    public final void Ac(@Nullable String r3) {
        if (r3 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        this.b.c.setImageResource(R.drawable.ico_default_channel_cover);
        return;
    L11:
        com.yy.base.imageloader.g.K(this.b.c, r3, R.drawable.ico_default_channel_cover);
        return;
    L4:
        if (r3.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void mc(@NotNull ChannelInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        this.b.f.setText(r2.name);
    }
}
