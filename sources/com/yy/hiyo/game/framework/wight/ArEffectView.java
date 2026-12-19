package com.yy.hiyo.game.framework.wight;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.videorecord.n;
import com.yy.hiyo.videorecord.t;
import com.yy.hiyo.videorecord.u;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ArEffectView extends YYRelativeLayout {

    @NotNull
    private final t a;

    @NotNull
    private final DefaultWindow b;

    @NotNull
    private final com.yy.hiyo.game.framework.databinding.g c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    public ArEffectView(@NotNull final Context r4, @NotNull t r5, @NotNull DefaultWindow r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "record");
        Intrinsics.checkNotNullParameter(r6, "defaultWindow");
        super(r4);
        this.a = r5;
        this.b = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.game.framework.databinding.g r8 = com.yy.hiyo.game.framework.databinding.g.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…ArEffectBinding::inflate)");
        this.c = r8;
        this.d = k.b(new ArEffectView$mIStickerPanel$2(this, r4));
        this.f = k.b(new ArEffectView$mArBeautyFilterPanel$2(r4, this));
        this.g = k.b(new ArEffectView$mBeautyPanel$2(r4, this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.game.framework.databinding.g.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void S(ArEffectView r0, View r1) {
        b0(r0, r1);
    }

    public static /* synthetic */ void T(ArEffectView r0, View r1) {
        d0(r0, r1);
    }

    public static /* synthetic */ void U(ArEffectView r0, View r1) {
        Z(r0, r1);
    }

    public static /* synthetic */ void V(ArEffectView r0, View r1) {
        c0(r0, r1);
    }

    private static final void Z(ArEffectView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.switchCamera();
    }

    private static final void b0(ArEffectView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getMIStickerPanel().x(r0.b);
    }

    private static final void c0(ArEffectView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.getMBeautyPanel().isShowing() == true) goto L6;
        r1.b.getPanelLayer().xc(r1.getMBeautyPanel(), true);
        return;
    }

    private static final void d0(ArEffectView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getMArBeautyFilterPanel().Cc(r0.b);
    }

    private final ArBeautyFilterPanel getMArBeautyFilterPanel() {
        return (ArBeautyFilterPanel) this.f.getValue();
    }

    private final b getMBeautyPanel() {
        return (b) this.g.getValue();
    }

    private final n getMIStickerPanel() {
        return (n) this.d.getValue();
    }

    public final void W() {
        this.b.getPanelLayer().jc(getMBeautyPanel(), true);
    }

    public final void X() {
        getMArBeautyFilterPanel().t(this.b);
    }

    public final void Y() {
        getMIStickerPanel().t(this.b);
    }

    public final void f0() {
        getMArBeautyFilterPanel().Bc();
        getMIStickerPanel().o3();
    }

    public final void g0() {
        if (getMBeautyPanel().isShowing() == true) goto L6;
        this.b.getPanelLayer().xc(getMBeautyPanel(), true);
        return;
    }

    @NotNull
    public final DefaultWindow getDefaultWindow() {
        return this.b;
    }

    @NotNull
    public final t getRecord() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void h0() {
        getMArBeautyFilterPanel().Cc(this.b);
    }

    public final void i0() {
        getMIStickerPanel().x(this.b);
    }

    public final void initView() {
        this.c.f.setOnClickListener(new c(this));
        this.c.d.setOnClickListener(new d(this));
        int r5 = 0;
        if (this.a.H4() > 0.0f) goto L5;
    L7:
        int r1 = 0;
    L8:
        getMBeautyPanel().V((int) ((u) ServiceManagerProxy.c().U(u.class)).HN(), r1);
        if (this.a.Pz() > 0.0f) goto L11;
    L13:
        getMBeautyPanel().W((int) ((u) ServiceManagerProxy.c().U(u.class)).bd(), r5);
        YYTextView r0 = this.c.b;
        if (r0 == null) goto L16;
        r0.setOnClickListener(new e(this));
    L16:
        this.c.c.setOnClickListener(new f(this));
        return;
    L11:
        if (this.a.Pz() > 1.0f) goto L13;
        r5 = (int) (this.a.Pz() * 100);
        goto L13
    L5:
        if (this.a.H4() > 1.0f) goto L7;
        r1 = (int) (this.a.H4() * 100);
        goto L8
    }
}
