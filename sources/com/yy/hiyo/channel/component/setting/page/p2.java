package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class p2 extends YYFrameLayout implements com.yy.hiyo.channel.component.setting.callback.r {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.t a;

    @NotNull
    private final com.yy.hiyo.channel.databinding.a2 b;
    private boolean c;

    public p2(@NotNull Context r4, @NotNull com.yy.hiyo.channel.component.setting.callback.t r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.a2 r7 = com.yy.hiyo.channel.databinding.a2.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.b = r7;
        Fc();
        wc();
        setOnClickListener(new i2());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.databinding.a2.c(r8, this, true);
        goto L7
    }

    private static final void Ac(p2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.Jc();
    }

    private static final void Bc(p2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.dA();
    }

    private static final void Cc(p2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.wE();
    }

    private static final void Ec(p2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.Fa();
    }

    private final void Fc() {
        SimpleTitleBar r0 = this.b.m;
        r0.setLeftTitle(com.yy.base.utils.x0.k(R.string.title_mini_member_setting_page));
        r0.C3(R.drawable.nav_back_black, new j2(this));
    }

    private static final void Ic(p2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    public static /* synthetic */ void gc(p2 r0, View r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void hc(p2 r0, View r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void jc(p2 r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void lc(p2 r0, View r1) {
        xc(r0, r1);
    }

    public static /* synthetic */ void mc(p2 r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void pc(View r0) {
        uc(r0);
    }

    public static /* synthetic */ void qc(p2 r0, View r1) {
        Ic(r0, r1);
    }

    private static final void uc(View r2) {
        com.yy.base.logger.m.l("TAG", "click!!!", new Object[0]);
    }

    private final void wc() {
        this.b.l.setOnClickListener(new k2(this));
        this.b.b.setOnClickListener(new l2(this));
        this.b.j.setOnClickListener(new m2(this));
        this.b.f.setOnClickListener(new n2(this));
        this.b.h.setOnClickListener(new o2(this));
    }

    private static final void xc(p2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Mc(!r0.c);
        r0.a.Wh(r0.c);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void C5(int r1) {
        com.yy.hiyo.channel.component.setting.callback.r.a.g(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean J() {
        return com.yy.hiyo.channel.component.setting.callback.r.a.d(this);
    }

    public final void Jc(boolean r2) {
        if (r2 == false) goto L4;
        YYTextView r3 = this.b.c;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.b.c;
        r0 = 8;
        goto L5
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void K3(int r1, int r2) {
        com.yy.hiyo.channel.component.setting.callback.r.a.i(this, r1, r2);
    }

    public final void Kc(long r3, int r5, int r6) {
        if (r5 != 10) goto L5;
        if (r5 <= r6) goto L22;
        setBanRlVisibility(0);
        if (r6 >= 5) goto L23;
    L17:
        setInviteJoinRlVisibility(0);
        return;
    L23:
        return;
    L22:
        return;
    L5:
        if (r5 != 15) goto L24;
        setBanRlVisibility(0);
        if (r6 <= 1) goto L12;
        setMasterRlVisibility(0);
        if (r6 != 10) goto L19;
        Mc(true);
        return;
    L19:
        return;
    L12:
        if (r6 < 5) goto L17;
        return;
    }

    public final void Mc(boolean r2) {
        this.c = r2;
        YYImageView r0 = this.b.l;
        if (r2 == false) goto L5;
        int r3 = R.drawable.icon_on;
    L6:
        r0.setImageDrawable(com.yy.base.utils.x0.e(r3));
        return;
    L5:
        r3 = R.drawable.icon_off;
        goto L6
    }

    public final void Nc(long r3, int r5, int r6, int r7, boolean r8) {
        boolean r0 = false;
        if (r5 != 10) goto L5;
        if (r5 <= r6) goto L29;
        setBanRlVisibility(0);
        if (r8 == false) goto L30;
        if (r7 >= 5) goto L31;
    L23:
        setInviteJoinRlVisibility(0);
        return;
    L31:
        return;
    L30:
        return;
    L29:
        return;
    L5:
        if (r5 != 15) goto L32;
        setBanRlVisibility(0);
        if (r8 == false) goto L15;
        if (r7 <= 1) goto L13;
        setMasterRlVisibility(0);
        if (r6 != 10) goto L25;
        Mc(true);
        return;
    L25:
        return;
    L13:
        if (r7 < 5) goto L23;
        return;
    L15:
        setMasterRlVisibility(0);
        if (r6 != 10) goto L18;
        r0 = true;
    L18:
        Mc(r0);
        return;
    }

    public final void Oc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.b.d.setText(r2);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void Z2(int r1, int r2, boolean r3, @Nullable com.yy.hiyo.channel.component.setting.data.i r4) {
        com.yy.hiyo.channel.component.setting.callback.r.a.h(this, r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void Za(int r1) {
        com.yy.hiyo.channel.component.setting.callback.r.a.f(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean d1(@Nullable Long r1) {
        return com.yy.hiyo.channel.component.setting.callback.r.a.e(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void ea(int r1, @NotNull View r2) {
        com.yy.hiyo.channel.component.setting.callback.r.a.j(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    @NotNull
    public String getCurrentSearchKey() {
        return com.yy.hiyo.channel.component.setting.callback.r.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public int getMyRole() {
        return com.yy.hiyo.channel.component.setting.callback.r.a.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setBanRlVisibility(int r2) {
        this.b.b.setVisibility(r2);
    }

    public final void setInviteJoinRlVisibility(int r2) {
        if (r2 != 0) goto L7;
        if (this.a.T9() == true) goto L7;
        return;
    L7:
        if (this.a.jw() == false) goto L9;
        this.b.h.setVisibility(8);
        return;
    L9:
        this.b.h.setVisibility(r2);
    }

    public final void setMasterRlVisibility(int r2) {
        this.b.k.setVisibility(r2);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean v3() {
        return com.yy.hiyo.channel.component.setting.callback.r.a.c(this);
    }
}
