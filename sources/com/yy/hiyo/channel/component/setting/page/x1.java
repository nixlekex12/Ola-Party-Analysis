package com.yy.hiyo.channel.component.setting.page;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.weight.SwitchButton;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class x1 extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.o a;

    @NotNull
    private final com.yy.hiyo.channel.databinding.g3 b;

    public x1(@NotNull Context r4, @NotNull com.yy.hiyo.channel.component.setting.callback.o r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.g3 r7 = com.yy.hiyo.channel.databinding.g3.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ySettingBinding::inflate)");
        this.b = r7;
        Cc();
        r7.l.setOnClickListener(new r1(this));
        r7.i.setOnClickListener(new s1(this));
        r7.h.setOnClickListener(new t1(this));
        r7.j.setOnClickListener(new u1(this));
        r7.b.setOnCheckedChangeListener(new v1(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.databinding.g3.c(r8, this, true);
        goto L7
    }

    private static final void Ac(x1 r0, SwitchButton r1, boolean r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r3 == false) goto L6;
        r0.a.Bh(r2);
        return;
    }

    private final void Cc() {
        SimpleTitleBar r0 = this.b.m;
        r0.C3(R.drawable.icon_nav_back, new w1(this));
        r0.getRightView().setVisibility(8);
        r0.getLeftTextView().setText(com.yy.base.utils.x0.k(R.string.family_setting));
    }

    private static final void Ec(x1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    public static /* synthetic */ void gc(x1 r0, View r1) {
        xc(r0, r1);
    }

    public static /* synthetic */ void hc(x1 r0, View r1) {
        wc(r0, r1);
    }

    public static /* synthetic */ void jc(x1 r0, View r1) {
        qc(r0, r1);
    }

    public static /* synthetic */ void lc(x1 r0, View r1) {
        uc(r0, r1);
    }

    public static /* synthetic */ void mc(x1 r0, View r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void pc(x1 r0, SwitchButton r1, boolean r2, boolean r3) {
        Ac(r0, r1, r2, r3);
    }

    private static final void qc(x1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.XD();
    }

    private static final void uc(x1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.ih();
    }

    private static final void wc(x1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.gM();
    }

    private static final void xc(x1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.cj();
    }

    public final void Bc(boolean r2) {
        this.b.b.setClickable(r2);
    }

    public final void Fc() {
        this.b.i.setVisibility(0);
        this.b.l.setVisibility(0);
        this.b.h.setVisibility(0);
        this.b.j.setVisibility(0);
        this.b.k.setVisibility(0);
    }

    public final void Ic(boolean r2) {
        this.b.b.setChecked(r2);
    }

    public final void Jc() {
        this.b.l.setClickable(false);
        this.b.i.setClickable(false);
        this.b.h.setClickable(false);
        this.b.j.setClickable(false);
        this.b.k.setClickable(false);
        this.b.d.setVisibility(8);
        this.b.g.setVisibility(8);
        this.b.h.setVisibility(8);
        this.b.j.setVisibility(8);
        this.b.k.setVisibility(8);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setActiveDays(long r4) {
        this.b.n.setText(com.yy.base.utils.p1.o(com.yy.base.utils.x0.k(R.string.duration_day), new Object[]{Long.valueOf(r4)}));
    }

    public final void setActiveMic(long r4) {
        this.b.p.setText(com.yy.base.utils.p1.o(com.yy.base.utils.x0.k(R.string.duration_level), new Object[]{Long.valueOf(r4)}));
    }

    public final void setDurationLv(long r3) {
        this.b.o.setText(com.yy.base.utils.p1.o(com.yy.base.utils.x0.l(R.string.duration_level, new Object[]{Long.valueOf(r3)}), new Object[0]));
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.b.m.setLeftTitle(r2);
    }

    public final void setWeathLv(long r3) {
        this.b.r.setText(com.yy.base.utils.p1.o(com.yy.base.utils.x0.l(R.string.level, new Object[]{Long.valueOf(r3)}), new Object[0]));
    }
}
