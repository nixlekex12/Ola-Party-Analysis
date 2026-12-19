package com.yy.hiyo.linkmic.business.options;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LinkMicOptionsAudioView extends BasePermissionViewGroup implements a {

    @Nullable
    private PopupWindow a;

    @NotNull
    private final com.yy.hiyo.linkmic.databinding.i b;

    @JvmOverloads
    public LinkMicOptionsAudioView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public LinkMicOptionsAudioView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        LayoutInflater r6 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.linkmic.databinding.i r7 = com.yy.hiyo.linkmic.databinding.i.c(r6, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …onsAudioBinding::inflate)");
        this.b = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r8 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.linkmic.databinding.i.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ LinkMicOptionsAudioView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private static final void Ac(LinkMicOptionsAudioView r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r3 = com.yy.appbase.extension.a.a(r2);
        RecycleImageView r4 = r1.b.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.videoIcon");
        if (r3 == false) goto L5;
        com.yy.weight.extensions.k.E(r4);
        return;
    L5:
        com.yy.weight.extensions.k.Y(r4);
    }

    private static final void Bc(LinkMicOptionsAudioView r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.appbase.extension.a.a(r2) == false) goto L6;
        r1.xc();
        return;
    }

    private static final void Cc(LinkMicOptionsAudioView r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.appbase.extension.a.a(r2) == false) goto L6;
        r1.xc();
        return;
    }

    private static final void Ec(final LinkMicOptionsAudioView r0, final b r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$this_with");
        if (r0.hc() == true) goto L5;
    L9:
        r0.lc(new LinkMicOptionsAudioView$setPresenter$1$4$1(r1, r0));
        return;
    L5:
        if (r0.gc() == false) goto L9;
        r1.vb();
        r0.xc();
        com.yy.hiyo.linkmic.report.a.a.p(r1.i0());
    }

    private static final void Fc(b r2, LinkMicOptionsAudioView r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "$this_with");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r2.U6();
        r3.xc();
        com.yy.hiyo.linkmic.report.a.a.n(r2.i0());
    }

    public static /* synthetic */ void mc(LinkMicOptionsAudioView r0, Boolean r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void pc(LinkMicOptionsAudioView r0, b r1, View r2) {
        Ec(r0, r1, r2);
    }

    public static /* synthetic */ void qc(LinkMicOptionsAudioView r0, Boolean r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void uc(LinkMicOptionsAudioView r0, Boolean r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void wc(b r0, LinkMicOptionsAudioView r1, View r2) {
        Fc(r0, r1, r2);
    }

    @Nullable
    public PopupWindow getPopupWindow() {
        return this.a;
    }

    @Override // com.yy.hiyo.linkmic.business.options.BasePermissionViewGroup, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.linkmic.business.options.a
    public void setPopupWindow(@Nullable PopupWindow r1) {
        this.a = r1;
    }

    public void setPresenter(@NotNull final b r4) {
        Intrinsics.checkNotNullParameter(r4, "presenter");
        r4.fc().j(r4.mo770getLifeCycleOwner(), new c(this));
        r4.s5().j(r4.mo770getLifeCycleOwner(), new d(this));
        r4.F9().j(r4.mo770getLifeCycleOwner(), new e(this));
        this.b.c.setOnClickListener(new f(this, r4));
        this.b.b.setOnClickListener(new g(r4, this));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((b) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    public void xc() {
        PopupWindow r0 = getPopupWindow();
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }
}
