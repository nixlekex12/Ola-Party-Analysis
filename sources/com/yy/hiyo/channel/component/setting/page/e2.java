package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class e2 extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.q a;

    @NotNull
    private final com.yy.hiyo.channel.databinding.m3 b;

    public e2(@NotNull Context r4, @NotNull com.yy.hiyo.channel.component.setting.callback.q r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.m3 r8 = com.yy.hiyo.channel.databinding.m3.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…atBgPageBinding::inflate)");
        this.b = r8;
        qc();
        uc();
        lc();
        Ac();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.channel.databinding.m3.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void gc(e2 r0, View r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void hc(e2 r0, View r1) {
        pc(r0, r1);
    }

    public static /* synthetic */ void jc(e2 r0, View r1) {
        wc(r0, r1);
    }

    private final void lc() {
        this.b.c.setOnClickListener(new b2(this));
        this.b.b.setOnClickListener(new c2(this));
    }

    private static final void mc(e2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.rb();
    }

    private static final void pc(e2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.Cq();
    }

    private final void qc() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackgroundColor(com.yy.base.utils.x0.b(R.color.common_window_grey_bg));
    }

    private final void uc() {
        SimpleTitleBar r0 = this.b.g;
        r0.setLeftTitle(com.yy.base.utils.x0.k(R.string.title_group_chat_bg));
        r0.C3(R.drawable.icon_nav_back, new d2(this));
    }

    private static final void wc(e2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    public final void Ac() {
        YYTextView r0 = this.b.d;
        if (this.a.Xr() == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        return;
    L5:
        r1 = 8;
        goto L6
    }

    @NotNull
    public final com.yy.hiyo.channel.component.setting.callback.q getUiCallback() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hideLoading() {
        this.b.f.hideLoading();
    }

    public final void showLoading() {
        this.b.f.showLoading();
    }

    public final boolean xc() {
        return this.b.f.isShowLoading();
    }
}
