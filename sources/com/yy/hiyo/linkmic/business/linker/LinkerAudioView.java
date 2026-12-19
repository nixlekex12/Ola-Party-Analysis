package com.yy.hiyo.linkmic.business.linker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.live.party.R;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.mvp.base.x;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class LinkerAudioView extends YYFrameLayout implements com.yy.hiyo.mvp.base.g, androidx.lifecycle.m {

    @NotNull
    private final com.yy.hiyo.linkmic.databinding.h a;
    private a b;

    @NotNull
    private YYPlaceHolderView c;

    @JvmOverloads
    public LinkerAudioView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public LinkerAudioView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.linkmic.databinding.h r8 = com.yy.hiyo.linkmic.databinding.h.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lin…nkerViewBinding::inflate)");
        this.a = r8;
        View r9 = findViewById(R.id.optionsHolder);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.optionsHolder)");
        this.c = (YYPlaceHolderView) r9;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.linkmic.databinding.h.c(r10, this, true);
        goto L7
    }

    public /* synthetic */ LinkerAudioView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private static final void Ac(a r0, LinkerAudioView r1, a r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "$this_with");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$viewModel");
        YYPlaceHolderView r4 = r1.a.i;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.optionsHolder");
        r0.n5(false, r4);
        com.yy.hiyo.linkmic.report.a.a.o(r2.i0());
    }

    private static final void Bc(LinkerAudioView r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r3 = com.yy.appbase.extension.a.a(r2);
        RecycleImageView r4 = r1.a.j;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.optionsIcon");
        if (r3 == false) goto L5;
        com.yy.weight.extensions.k.Y(r4);
        return;
    L5:
        com.yy.weight.extensions.k.E(r4);
    }

    private static final void Cc(LinkerAudioView r3, UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        YYSvgaImageView r0 = r3.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.avatarSvga");
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.linkmic.base.a.a;
        Intrinsics.checkNotNullExpressionValue(r1, "link_mic_speak");
        ViewExtensionsKt.k(r0, r1);
        YYTextView r2 = r3.a.h;
        if (r4 == null) goto L5;
        String r5 = r4.nick;
    L6:
        if (r5 != null) goto L8;
        r5 = "";
    L8:
        r2.setText(r5);
        if (r4 == null) goto L12;
        r3.uc(r4);
        return;
    L12:
        return;
    L5:
        r5 = null;
        goto L6
    }

    private static final void Ec(LinkerAudioView r1, x r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$innerOwner");
        if (com.yy.appbase.extension.a.a(r3) == false) goto L6;
        r1.wc(r2);
        return;
    }

    private static final void Fc(LinkerAudioView r1, x r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$innerOwner");
        if (com.yy.appbase.extension.a.a(r3) == false) goto L6;
        r1.wc(r2);
        return;
    }

    public static /* synthetic */ void gc(LinkerAudioView r0, x r1, Boolean r2) {
        Fc(r0, r1, r2);
    }

    public static /* synthetic */ void hc(LinkerAudioView r0, Boolean r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void jc(a r0, LinkerAudioView r1, a r2, View r3) {
        xc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void lc(a r0, LinkerAudioView r1, a r2, View r3) {
        Ac(r0, r1, r2, r3);
    }

    public static /* synthetic */ void mc(LinkerAudioView r0, UserInfoKS r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void pc(LinkerAudioView r0, x r1, Boolean r2) {
        Ec(r0, r1, r2);
    }

    private final void qc(String r3) {
        com.yy.base.imageloader.g.M(this.a.d, r3, R.drawable.icon_avatar_default_female);
    }

    private final void uc(UserInfoKS r3) {
        String r4 = r3.avatar + x1.r();
        CircleImageView r0 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.avatarIcon");
        com.yy.weight.extensions.k.s(r0, r4);
        qc(r4);
    }

    private final void wc(x r4) {
        com.yy.base.logger.m.l("FTLinkMic.Linker.LinkerAudioView", "onDestroy", new Object[0]);
        if (getParent() != null) goto L5;
    L13:
        r4.E0(Lifecycle.Event.ON_DESTROY);
        a r5 = this.b;
        if (r5 != null) goto L16;
        Intrinsics.x("viewModel");
        r5 = null;
    L16:
        r5.mo770getLifeCycleOwner().getLifecycle().c(this);
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    private static final void xc(a r5, LinkerAudioView r6, a r7, View r8) {
        Intrinsics.checkNotNullParameter(r5, "$this_with");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$viewModel");
        UserInfoKS r9 = r5.Y2().f();
        if (r9 != null) goto L5;
    L7:
        boolean r10 = false;
    L8:
        if (r10 == false) goto L10;
        YYPlaceHolderView r11 = r6.a.i;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.optionsHolder");
        r5.n5(false, r11);
        com.yy.hiyo.linkmic.report.a.a.o(r7.i0());
        return;
    L10:
        r5.S();
        return;
    L5:
        if (r9.uid != com.yy.appbase.account.b.n()) goto L7;
        r10 = true;
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("viewModel");
        r0 = null;
    L5:
        r0.mo770getLifeCycleOwner().getLifecycle().c(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onHide() {
        com.yy.base.logger.m.l("FTLinkMic.Linker.LinkerAudioView", "onHide", new Object[0]);
        this.a.c.I();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        com.yy.base.logger.m.l("FTLinkMic.Linker.LinkerAudioView", "onResume", new Object[0]);
        this.a.c.A();
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.a(this, r1);
    }

    public void setViewModel(@NotNull final a r4) {
        Intrinsics.checkNotNullParameter(r4, "viewModel");
        this.b = r4;
        final x r0 = new x("FTLinkMic.Linker.LinkerAudioView");
        r0.E0(Lifecycle.Event.ON_RESUME);
        r4.mo770getLifeCycleOwner().getLifecycle().a(r4);
        this.a.g.setOnClickListener(new b(r4, this, r4));
        this.a.j.setOnClickListener(new c(r4, this, r4));
        r4.d9().j(r0, new d(this));
        r4.Y2().j(r0, new e(this));
        r4.t2().j(r0, new f(this, r0));
        r4.W().j(r0, new g(this, r0));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        setViewModel((a) r1);
    }
}
