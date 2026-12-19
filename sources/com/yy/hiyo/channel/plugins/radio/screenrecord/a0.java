package com.yy.hiyo.channel.plugins.radio.screenrecord;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.weight.YYPlaceHolderView;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a0 extends YYConstraintLayout implements com.yy.hiyo.videorecord.l.a {

    @NotNull
    public static final a m = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.screenrecord.a d;

    @Nullable
    private DefaultWindow f;

    @Nullable
    private com.yy.framework.core.ui.l g;

    @Nullable
    private com.yy.hiyo.videorecord.l h;

    @Nullable
    private File i;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.databinding.n j;

    @Nullable
    private u k;
    private int l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements u.b {
        final /* synthetic */ a0 a;

        b(a0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.u.b
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "text");
            a0.w3(this.a).b.setText(r3);
            com.yy.hiyo.channel.cbase.channelhiido.f r4 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
            com.yy.hiyo.channel.plugins.radio.screenrecord.a r0 = this.a.getPresenter();
            if ((r0 instanceof CaptureScreenPresenter) == false) goto L5;
            CaptureScreenPresenter r1 = (CaptureScreenPresenter) r0;
        L6:
            if (r1 == null) goto L9;
            String r2 = r1.e();
            if (r2 == null) goto L9;
        L10:
            r4.m0(r2);
            return;
        L9:
            r2 = "";
            goto L10
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class c extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ a0 a;

        c(a0 r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable com.yy.framework.core.ui.l r1) {
            super.o9(r1);
            this.a.getPresenter().B6();
            com.yy.hiyo.videorecord.l r2 = a0.y3(this.a);
            if (r2 == null) goto L6;
            r2.release();
            return;
        }
    }

    static {
        m = new a(null);
    }

    public a0(@Nullable Context r3, @NotNull com.yy.hiyo.channel.plugins.radio.screenrecord.a r4) {
        Intrinsics.checkNotNullParameter(r4, "presenter");
        super(r3);
        this.d = r4;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.radio.databinding.n r7 = com.yy.hiyo.channel.plugins.radio.databinding.n.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…rdLayoutBinding::inflate)");
        this.j = r7;
        z3();
        C3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.radio.databinding.n.b(r8, this);
        goto L7
    }

    private final void C3() {
        this.j.f.setOnClickListener(new v(this));
        this.j.g.setOnClickListener(new w(this));
        this.j.d.setOnClickListener(new x(this));
        this.j.b.setOnTouchListener(new y(this));
        setOnClickListener(new z());
    }

    private static final void D3(a0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.nc(r1.j.b.getText().toString());
        r1.B3();
        com.yy.hiyo.channel.cbase.channelhiido.f r3 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        com.yy.hiyo.channel.plugins.radio.screenrecord.a r4 = r1.d;
        if ((r4 instanceof CaptureScreenPresenter) == false) goto L5;
        CaptureScreenPresenter r5 = (CaptureScreenPresenter) r4;
    L6:
        if (r5 == null) goto L9;
        String r6 = r5.e();
        if (r6 == null) goto L9;
    L10:
        r3.i0(r6);
        return;
    L9:
        r6 = "";
        goto L10
    L5:
        r5 = null;
        goto L6
    }

    private static final void H3(a0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.sc();
        com.yy.hiyo.channel.cbase.channelhiido.f r3 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        com.yy.hiyo.channel.plugins.radio.screenrecord.a r4 = r1.d;
        if ((r4 instanceof CaptureScreenPresenter) == false) goto L5;
        CaptureScreenPresenter r5 = (CaptureScreenPresenter) r4;
    L6:
        if (r5 == null) goto L9;
        String r6 = r5.e();
        if (r6 == null) goto L9;
    L10:
        r3.j0(r6);
        return;
    L9:
        r6 = "";
        goto L10
    L5:
        r5 = null;
        goto L6
    }

    private static final void J3(a0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.cbase.channelhiido.f r4 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        com.yy.hiyo.channel.plugins.radio.screenrecord.a r0 = r2.d;
        if ((r0 instanceof CaptureScreenPresenter) == false) goto L5;
        CaptureScreenPresenter r1 = (CaptureScreenPresenter) r0;
    L6:
        if (r1 == null) goto L9;
        String r5 = r1.e();
        if (r5 == null) goto L9;
    L10:
        r4.h0(r5);
        r2.B3();
        return;
    L9:
        r5 = "";
        goto L10
    L5:
        r1 = null;
        goto L6
    }

    private static final boolean K3(a0 r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2.getAction() != 0) goto L15;
        r0.N3(r0.j.b.getText().toString());
        com.yy.hiyo.channel.cbase.channelhiido.f r3 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        com.yy.hiyo.channel.plugins.radio.screenrecord.a r4 = r0.d;
        if ((r4 instanceof CaptureScreenPresenter) == false) goto L7;
        CaptureScreenPresenter r5 = (CaptureScreenPresenter) r4;
    L8:
        if (r5 == null) goto L11;
        String r6 = r5.e();
        if (r6 == null) goto L11;
    L12:
        r3.l0(r6);
        return true;
    L11:
        r6 = "";
        goto L12
    L7:
        r5 = null;
        goto L8
    L15:
        return true;
    }

    private static final void L3(View r0) {
    }

    private final void M3(File r2) {
        com.yy.hiyo.videorecord.l r0 = this.h;
        if (r0 == null) goto L5;
        r0.b(this);
    L5:
        com.yy.hiyo.videorecord.l r1 = this.h;
        if (r1 == null) goto L9;
        r1.a(r2);
        return;
    }

    private final void N3(String r4) {
        if (this.k != null) goto L7;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        u r0 = new u(r1);
        this.k = r0;
        r0.H(new b(this));
        u r2 = this.k;
        if (r2 == null) goto L7;
        r2.I(r4);
    L7:
        com.yy.hiyo.channel.cbase.channelhiido.f r5 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        com.yy.hiyo.channel.plugins.radio.screenrecord.a r3 = this.d;
        if ((r3 instanceof CaptureScreenPresenter) == false) goto L10;
        CaptureScreenPresenter r6 = (CaptureScreenPresenter) r3;
    L11:
        if (r6 == null) goto L14;
        String r7 = r6.e();
        if (r7 == null) goto L14;
    L15:
        r5.n0(r7);
        u r8 = this.k;
        if (r8 == null) goto L19;
        r8.K();
        return;
    L19:
        return;
    L14:
        r7 = "";
        goto L15
    L10:
        r6 = null;
        goto L11
    }

    public static /* synthetic */ void r3(a0 r0, View r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void s3(a0 r0, View r1) {
        D3(r0, r1);
    }

    public static /* synthetic */ void t3(a0 r0, View r1) {
        J3(r0, r1);
    }

    public static /* synthetic */ void u3(View r0) {
        L3(r0);
    }

    public static /* synthetic */ boolean v3(a0 r0, View r1, MotionEvent r2) {
        return K3(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.databinding.n w3(a0 r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.yy.hiyo.videorecord.l y3(a0 r0) {
        return r0.h;
    }

    private final void z3() {
        int r0 = CommonExtensionsKt.d(4).intValue();
        setBackgroundResource(R.drawable.bg_white_corner_5);
        setPadding(r0, r0, r0, r0);
        com.yy.hiyo.videorecord.l r1 = ((com.yy.hiyo.videorecord.u) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.u.class)).oK();
        this.h = r1;
        YYPlaceHolderView r2 = this.j.c;
        Intrinsics.e(r1);
        TextureView r3 = r1.getVideoView();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.TextureView");
        r2.c(r3);
    }

    public final void B3() {
        DefaultWindow r0 = this.f;
        if (r0 == null) goto L8;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.jc(this.g, false);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.videorecord.l.a
    public void e(int r3, int r4) {
        boolean r5 = false;
        com.yy.base.logger.m.d("ScreenRecordVideoPreviewPanel", "onPlayerError " + r3 + ' ' + r4 + " ErrorCount:" + this.l, new Object[0]);
        int r6 = this.l;
        if (r6 >= 3) goto L12;
        this.l = r6 + 1;
        File r7 = this.i;
        if (r7 != null) goto L7;
    L9:
        if (r5 == false) goto L13;
        File r8 = this.i;
        Intrinsics.e(r8);
        M3(r8);
        return;
    L13:
        return;
    L7:
        if (r7.exists() != true) goto L9;
        r5 = true;
        goto L9
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.radio.screenrecord.a getPresenter() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.hiyo.videorecord.l r0 = this.h;
        if (r0 == null) goto L6;
        r0.b(this);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.hiyo.videorecord.l r0 = this.h;
        if (r0 == null) goto L5;
        r0.b(null);
    L5:
        com.yy.hiyo.videorecord.l r1 = this.h;
        if (r1 == null) goto L8;
        r1.c(null);
    L8:
        u r2 = this.k;
        if (r2 == null) goto L12;
        r2.F();
        return;
    }

    public final void setVideoPath(@NotNull File r2) {
        Intrinsics.checkNotNullParameter(r2, "file");
        this.i = r2;
        M3(r2);
    }

    public final void x(@NotNull DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        com.yy.base.logger.m.l("ScreenRecordVideoPreviewPanel", "show ScreenRecordVideoPreviewPanel", new Object[0]);
        this.f = r4;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r0.addRule(13);
        if (this.g != null) goto L5;
        com.yy.framework.core.ui.l r1 = new com.yy.framework.core.ui.l(getContext());
        this.g = r1;
        Intrinsics.e(r1);
        com.yy.framework.core.ui.l r2 = this.g;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        com.yy.framework.core.ui.l r3 = this.g;
        Intrinsics.e(r3);
        com.yy.framework.core.ui.l r5 = this.g;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
        com.yy.framework.core.ui.l r6 = this.g;
        Intrinsics.e(r6);
        r6.setListener(new c(this));
    L5:
        com.yy.framework.core.ui.l r7 = this.g;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        r4.getPanelLayer().xc(this.g, true);
    }
}
