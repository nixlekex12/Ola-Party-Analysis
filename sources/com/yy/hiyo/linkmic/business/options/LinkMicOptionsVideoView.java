package com.yy.hiyo.linkmic.business.options;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class LinkMicOptionsVideoView extends BasePermissionViewGroup implements a {

    @Nullable
    private PopupWindow a;

    @NotNull
    private final com.yy.hiyo.linkmic.databinding.j b;

    @JvmOverloads
    public LinkMicOptionsVideoView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public LinkMicOptionsVideoView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        LayoutInflater r6 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.linkmic.databinding.j r7 = com.yy.hiyo.linkmic.databinding.j.c(r6, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …onsVideoBinding::inflate)");
        this.b = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r8 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.linkmic.databinding.j.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ LinkMicOptionsVideoView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void Ac(LinkMicOptionsVideoView r0, Boolean r1) {
        Fc(r0, r1);
    }

    private static final void Cc(LinkMicOptionsVideoView r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.appbase.extension.a.a(r3) == false) goto L5;
        RecycleImageView r4 = r2.b.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.videoIcon");
        com.yy.weight.extensions.k.E(r4);
        RecycleImageView r5 = r2.b.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.audioIcon");
        com.yy.weight.extensions.k.E(r5);
        return;
    L5:
        RecycleImageView r6 = r2.b.d;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.videoIcon");
        com.yy.weight.extensions.k.Y(r6);
        RecycleImageView r7 = r2.b.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.audioIcon");
        com.yy.weight.extensions.k.Y(r7);
    }

    private static final void Ec(LinkMicOptionsVideoView r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.appbase.extension.a.a(r2) == false) goto L6;
        r1.Bc();
        return;
    }

    private static final void Fc(LinkMicOptionsVideoView r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.appbase.extension.a.a(r2) == true) goto L6;
        r1.Bc();
        return;
    }

    private static final void Ic(b r2, LinkMicOptionsVideoView r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "$this_with");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r2.z2();
        r3.Bc();
        com.yy.hiyo.linkmic.report.a.a.h(r2.i0());
    }

    private static final void Jc(final LinkMicOptionsVideoView r0, final b r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$this_with");
        if (r0.gc() == true) goto L6;
        r0.jc(new LinkMicOptionsVideoView$setPresenter$1$5$1(r1, r0));
        return;
    L6:
        r1.Z6();
        r0.Bc();
        com.yy.hiyo.linkmic.report.a.a.g(r1.i0());
    }

    private static final void Kc(b r2, LinkMicOptionsVideoView r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "$this_with");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r2.U6();
        r3.Bc();
        com.yy.hiyo.linkmic.report.a.a.e(r2.i0());
    }

    private static final void Mc(LinkMicOptionsVideoView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Bc();
    }

    public static /* synthetic */ void mc(b r0, LinkMicOptionsVideoView r1, View r2) {
        Kc(r0, r1, r2);
    }

    public static /* synthetic */ void pc(LinkMicOptionsVideoView r0, View r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ void qc(LinkMicOptionsVideoView r0, Boolean r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void uc(LinkMicOptionsVideoView r0, Boolean r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void wc(LinkMicOptionsVideoView r0, b r1, View r2) {
        Jc(r0, r1, r2);
    }

    public static /* synthetic */ void xc(b r0, LinkMicOptionsVideoView r1, View r2) {
        Ic(r0, r1, r2);
    }

    public void Bc() {
        PopupWindow r0 = getPopupWindow();
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    @Nullable
    public PopupWindow getPopupWindow() {
        return this.a;
    }

    @Override // com.yy.hiyo.linkmic.business.options.a
    public void setPopupWindow(@Nullable PopupWindow r1) {
        this.a = r1;
    }

    public void setPresenter(@NotNull final b r4) {
        Intrinsics.checkNotNullParameter(r4, "presenter");
        r4.fc().j(r4.mo770getLifeCycleOwner(), new h(this));
        r4.s5().j(r4.mo770getLifeCycleOwner(), new i(this));
        r4.F9().j(r4.mo770getLifeCycleOwner(), new j(this));
        this.b.d.setOnClickListener(new k(r4, this));
        this.b.b.setOnClickListener(new l(this, r4));
        this.b.c.setOnClickListener(new m(r4, this));
        setOnClickListener(new n(this));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((b) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
