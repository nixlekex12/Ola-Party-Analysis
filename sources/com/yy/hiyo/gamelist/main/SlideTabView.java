package com.yy.hiyo.gamelist.main;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.u;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.weight.span.ChainSpan;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
final class SlideTabView extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.gamelist.base.service.e a;

    @NotNull
    private final com.yy.hiyo.gamelist.databinding.e b;
    private boolean c;
    private final int d;

    @NotNull
    private final j f;

    public SlideTabView(@NotNull Context r4, @NotNull com.yy.hiyo.gamelist.base.service.e r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "tabItem");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.gamelist.databinding.e r7 = com.yy.hiyo.gamelist.databinding.e.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Gam…tTabItemBinding::inflate)");
        this.b = r7;
        this.d = w0.d(18);
        setData(this.a);
        this.f = k.b(new SlideTabView$textWidth$2(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.gamelist.databinding.e.c(r8, this, true);
        goto L7
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.databinding.e gc(SlideTabView r0) {
        return r0.b;
    }

    private final int lc() {
        return ((Number) this.f.getValue()).intValue();
    }

    private final void setData(com.yy.hiyo.gamelist.base.service.e r6) {
        int r2 = 0;
        boolean r0 = com.yy.hiyo.gamelist.b.a().e().getBoolean("tab_" + r6.d() + "_red_dot_showed", false);
        m.l("HomeGameTab.GameListMainPage.SlideTabView", "setData: " + r6 + ", red_dot_showed: " + r0, new Object[0]);
        this.b.c.setText(this.a.e());
        View r1 = this.b.b;
        if (r6.b() == false) goto L6;
        if (r0 == true) goto L6;
    L7:
        r1.setVisibility(r2);
        return;
    L6:
        r2 = 8;
        goto L7
    }

    public final int hc() {
        int r0 = lc();
        YYTextView r1 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.title");
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        int r4 = 0;
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        int r3 = u.b((ViewGroup.MarginLayoutParams) r2);
    L6:
        int r5 = r0 + r3;
        YYTextView r6 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.title");
        ViewGroup.LayoutParams r7 = r6.getLayoutParams();
        if ((r7 instanceof ViewGroup.MarginLayoutParams) == false) goto L10;
        r4 = u.a((ViewGroup.MarginLayoutParams) r7);
    L10:
        return (r5 + r4) + this.d;
    L5:
        r3 = 0;
        goto L6
    }

    @NotNull
    public final com.yy.hiyo.gamelist.base.service.e jc() {
        return this.a;
    }

    public final void mc(boolean r10) {
        boolean r1 = false;
        m.l("HomeGameTab.GameListMainPage.SlideTabView", "onTabSelected: " + r10 + ", " + this.a, new Object[0]);
        this.c = r10;
        YYTextView r0 = this.b.c;
        if (r10 == false) goto L5;
        int r2 = -4330;
    L6:
        r0.setBackgroundColor(r2);
        if (this.a.c().length() <= 0) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L14;
        if (r10 == false) goto L13;
        ChainSpan r4 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        String r5 = this.a.c();
        int r6 = this.d;
        float r7 = 2;
        r4.p(r5, r6, r6, -1, com.yy.weight.span.c.f().d(-w0.d(r7)).h(-w0.d(r7))).append(this.a.e()).h(new SlideTabView$onTabSelected$1(this));
        goto L14
    L13:
        this.b.c.setText(this.a.e());
    L14:
        View r11 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.redDot");
        if (r11.getVisibility() != 0) goto L17;
        r1 = true;
    L17:
        if (r1 == false) goto L20;
        View r12 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.redDot");
        com.yy.weight.extensions.k.E(r12);
        com.yy.hiyo.gamelist.b.a().e().putBoolean("tab_" + this.a.d() + "_red_dot_showed", true);
        return;
    L20:
        return;
    L9:
        r3 = false;
        goto L10
    L5:
        r2 = -789257;
        goto L6
    }

    public final void pc(int r2) {
        this.b.c.getLayoutParams().width = hc() + r2;
    }
}
