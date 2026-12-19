package com.yy.hiyo.channel.plugins.radio;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.view.BeautyFuzzyView;
import com.yy.hiyo.channel.component.familygroup.views.ChannelFamilyFloatLayout;
import com.yy.hiyo.channel.module.mini.AspectRatioFrameLayout;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RadioPage extends com.yy.hiyo.channel.plugins.voiceroom.b implements com.yy.hiyo.channel.plugins.radio.video.live.i, com.yy.hiyo.channel.cbase.module.radio.live.a, com.yy.hiyo.channel.cbase.module.radio.a, com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    @NotNull
    private final kotlin.j A;

    @Nullable
    private final ViewGroup B;

    @NotNull
    private final kotlin.j C;

    @NotNull
    private final kotlin.j D;

    @NotNull
    private final kotlin.j E;

    @NotNull
    private final kotlin.j F;

    @NotNull
    private final kotlin.j G;

    @NotNull
    private final kotlin.j H;

    @NotNull
    private final kotlin.j I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    private SVGAImageView f955J;

    @Nullable
    private RecycleImageView K;

    @NotNull
    private final kotlin.j L;

    @NotNull
    private final ViewGroup M;

    @NotNull
    private final YYFrameLayout N;
    private int O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private boolean U;
    private int V;
    private boolean W;
    private boolean X;

    @NotNull
    private final Runnable Y;

    @Nullable
    private View Z;

    @Nullable
    private View a0;
    private final int l;
    private final int m;

    @Nullable
    private View n;

    @Nullable
    private YYFrameLayout o;

    @Nullable
    private SVGAImageView p;

    @Nullable
    private YYView q;

    @Nullable
    private YYView r;

    @Nullable
    private RecycleImageView s;
    private boolean t;

    @Nullable
    private View u;

    @NotNull
    private final kotlin.j v;

    @NotNull
    private final kotlin.j w;

    @NotNull
    private final kotlin.j x;

    @Nullable
    private final YYLinearLayout y;

    @NotNull
    private final kotlin.j z;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ RadioPage a;

        a(RadioPage r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "entity");
            if (RadioPage.W(this.a) == true) goto L5;
            return;
        L5:
            if (RadioPage.X(this.a) == null) goto L9;
            SVGAImageView r3 = RadioPage.X(this.a);
            Intrinsics.e(r3);
            r3.A();
            return;
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ RadioPage a;

        b(RadioPage r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            StringBuilder r0 = new StringBuilder();
            r0.append("showLiveCartonAnim svga load error, ");
            if (r3 == null) goto L5;
            String r4 = r3.getMessage();
        L6:
            r0.append(r4);
            com.yy.base.logger.m.d("RadioPage", r0.toString(), new Object[0]);
            return;
        L5:
            r4 = null;
            goto L6
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            if (RadioPage.U(this.a) == false) goto L9;
            SVGAImageView r3 = RadioPage.V(this.a);
            if (r3 == null) goto L7;
            r3.A();
        L7:
            RadioPage.Y(this.a, true);
            return;
        }
    }

    public RadioPage(@NotNull AbsChannelWindow r2, @NotNull com.yy.hiyo.channel.cbase.i r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        super(r2, r3);
        this.l = -1000;
        this.m = w0.d(50);
        this.v = kotlin.k.b(new RadioPage$mLagTipsView$2(this));
        this.w = kotlin.k.b(new RadioPage$mTvLagTipsTxt$2(this));
        this.x = kotlin.k.b(new RadioPage$mIvLagRightBtn$2(this));
        this.y = (YYLinearLayout) m(R.id.videoLiveContainer);
        this.z = kotlin.k.b(new RadioPage$videoPkContainer$2(this));
        this.A = kotlin.k.b(new RadioPage$publicScreenHolder$2(this));
        this.B = (ViewGroup) m(R.id.otherLiveView);
        this.C = kotlin.k.b(new RadioPage$familyHolder$2(this));
        this.D = kotlin.k.b(new RadioPage$audioLinkMicContainer$2(this));
        this.E = kotlin.k.b(new RadioPage$videoLinkMicContainer$2(this));
        this.F = kotlin.k.b(new RadioPage$giftWishHolder$2(this));
        this.G = kotlin.k.b(new RadioPage$btnBack$2(this));
        this.H = kotlin.k.b(new RadioPage$streamBlockView$2(this));
        this.I = kotlin.k.b(new RadioPage$coverMask$2(this));
        this.L = kotlin.k.b(new RadioPage$mLiveCartonSvgaView$2(this));
        View r4 = m(R.id.video_watch_container);
        Intrinsics.e(r4);
        this.M = (ViewGroup) r4;
        View r5 = m(R.id.mRadioLiveView);
        Intrinsics.e(r5);
        this.N = (YYFrameLayout) r5;
        this.O = -1;
        this.V = -1;
        this.Y = new n(this);
    }

    private static final void C0(RadioPage r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.t == true) goto L5;
        SVGAImageView r0 = r3.p;
        if (r0 != null) goto L18;
    L20:
        SVGAImageView r4 = r3.p;
        if (r4 == null) goto L26;
        r4.I();
        return;
    L26:
        return;
    L18:
        if (r0.getVisibility() == 8) goto L20;
        r0.setVisibility(8);
        goto L20
    L5:
        if (r3.p != null) goto L7;
        r3.p = (SVGAImageView) r3.m(R.id.svga_loading);
    L7:
        SVGAImageView r1 = r3.p;
        if (r1 != null) goto L10;
    L12:
        SVGAImageView r2 = r3.p;
        if (r2 == null) goto L24;
        com.yy.framework.core.ui.svga.i.l(r2, "loading.svga", new a(r3));
        return;
    L24:
        return;
    L10:
        if (r1.getVisibility() == 0) goto L12;
        r1.setVisibility(0);
        goto L12
    }

    private static final void D0() {
    }

    private final void H0() {
        if (this.O != (-1)) goto L6;
        return;
    L6:
        if (this.u != null) goto L8;
        this.u = m(R.id.activityHolder);
    L8:
        View r0 = this.u;
        if (r0 == null) goto L11;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L12:
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        switch(this.O) {
            case 0: goto L19;
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L16;
            case 4: goto L16;
            case 5: goto L20;
            case 6: goto L20;
            case 7: goto L15;
            case 8: goto L15;
            case 9: goto L15;
            case 10: goto L17;
            case 11: goto L17;
            default: goto L20;
        };
    L15:
        r2.j = -1;
        ((ViewGroup.MarginLayoutParams) r2).topMargin = 0;
        int r3 = R.id.videoLinkMicContainer;
    L18:
        r2.i = r3;
        goto L20
    L16:
        r2.j = -1;
        ((ViewGroup.MarginLayoutParams) r2).topMargin = 0;
        r3 = R.id.videoPkContainer;
        goto L18
    L17:
        r2.j = -1;
        ((ViewGroup.MarginLayoutParams) r2).topMargin = 0;
        r3 = R.id.clTopContainer;
        goto L18
    L19:
        r2.j = R.id.bottomHolder;
        r2.i = -1;
        ((ViewGroup.MarginLayoutParams) r2).topMargin = 0;
    L20:
        View r4 = this.u;
        if (r4 == null) goto L24;
        r4.setLayoutParams(r2);
    L24:
        J0();
        return;
    L11:
        r1 = null;
        goto L12
    }

    private final void J0() {
        YYPlaceHolderView r0 = f0();
        ChannelFamilyFloatLayout r1 = null;
        if (r0 == null) goto L5;
        View r2 = r0.getContentView();
    L7:
        if ((r2 instanceof ChannelFamilyFloatLayout) == false) goto L9;
        r1 = (ChannelFamilyFloatLayout) r2;
    L9:
        if (r1 == null) goto L12;
        r1.z0(true);
    L12:
        switch(this.O) {
            case 0: goto L46;
            case 1: goto L31;
            case 2: goto L21;
            case 3: goto L21;
            case 4: goto L21;
            case 5: goto L61;
            case 6: goto L61;
            case 7: goto L21;
            case 8: goto L21;
            case 9: goto L21;
            case 10: goto L14;
            case 11: goto L14;
            default: goto L61;
        };
    L14:
        YYPlaceHolderView r3 = f0();
        if (r3 == null) goto L54;
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if (r4 == null) goto L20;
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) r4;
        ((ViewGroup.MarginLayoutParams) r5).height = 0;
        r5.i = -1;
        r5.j = -1;
        r5.h = R.id.audioLinkMicSpace;
        ((ViewGroup.MarginLayoutParams) r5).topMargin = 0;
    L26:
        r5.k = 0;
    L27:
        r3.setLayoutParams(r5);
        return;
    L20:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L54:
        return;
    L21:
        r3 = f0();
        if (r3 == null) goto L55;
        ViewGroup.LayoutParams r6 = r3.getLayoutParams();
        if (r6 == null) goto L29;
        r5 = (ConstraintLayout.LayoutParams) r6;
        ((ViewGroup.MarginLayoutParams) r5).height = 0;
        r5.i = R.id.activityHolder;
        r5.h = -1;
        r5.j = -1;
        ((ViewGroup.MarginLayoutParams) r5).topMargin = w0.d(8.0f);
        goto L26
    L29:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L55:
        return;
    L46:
        YYPlaceHolderView r7 = f0();
        if (r7 == null) goto L59;
        ViewGroup.LayoutParams r8 = r7.getLayoutParams();
        if (r8 == null) goto L53;
        ConstraintLayout.LayoutParams r9 = (ConstraintLayout.LayoutParams) r8;
        ((ViewGroup.MarginLayoutParams) r9).height = 0;
        r9.i = -1;
        r9.j = -1;
        r9.h = R.id.publicScreenHolder;
        ((ViewGroup.MarginLayoutParams) r9).topMargin = 0;
        r9.k = 0;
    L51:
        r7.setLayoutParams(r9);
        return;
    L53:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L59:
        return;
    L61:
        return;
    L31:
        if (this.X == false) goto L39;
        r3 = f0();
        if (r3 == null) goto L57;
        ViewGroup.LayoutParams r10 = r3.getLayoutParams();
        if (r10 == null) goto L38;
        r5 = (ConstraintLayout.LayoutParams) r10;
        ((ViewGroup.MarginLayoutParams) r5).height = -2;
        r5.i = -1;
        r5.j = -1;
        r5.k = R.id.cloudGameLikeHolder;
        r5.h = -1;
        ((ViewGroup.MarginLayoutParams) r5).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) r5).bottomMargin = w0.d(95.0f);
        goto L27
    L38:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L57:
        return;
    L39:
        r7 = f0();
        if (r7 == null) goto L58;
        ViewGroup.LayoutParams r11 = r7.getLayoutParams();
        if (r11 == null) goto L45;
        r9 = (ConstraintLayout.LayoutParams) r11;
        ((ViewGroup.MarginLayoutParams) r9).height = 0;
        r9.i = -1;
        r9.j = -1;
        r9.k = 0;
        r9.h = R.id.publicScreenHolder;
        ((ViewGroup.MarginLayoutParams) r9).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) r9).bottomMargin = 0;
        goto L51
    L45:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L58:
        return;
    L5:
        r2 = null;
        goto L7
    }

    private final void L0(boolean r3) {
        int r0 = -1;
        boolean r1 = false;
        if (r3 == true) goto L5;
        YYFrameLayout r4 = this.o;
        if (r4 != null) goto L16;
    L18:
        if (r1 == false) goto L29;
        YYFrameLayout r5 = this.o;
        if (r5 == null) goto L22;
        r0 = r5.getVisibility();
    L22:
        this.V = r0;
        YYFrameLayout r6 = this.o;
        if (r6 == null) goto L31;
        r6.setVisibility(4);
        return;
    L31:
        return;
    L29:
        return;
    L16:
        if (r4.getVisibility() != 0) goto L18;
        r1 = true;
        goto L18
    L5:
        if (this.V != 0) goto L27;
        YYFrameLayout r7 = this.o;
        if (r7 == null) goto L9;
        r0 = r7.getVisibility();
    L9:
        this.V = r0;
        YYFrameLayout r8 = this.o;
        if (r8 == null) goto L30;
        r8.setVisibility(0);
        return;
    L30:
        return;
    }

    public static /* synthetic */ void M(com.yy.hiyo.voice.base.channelvoice.f r0, View r1) {
        W0(r0, r1);
    }

    private final void M0(int r7) {
        int r2 = 0;
        if (r7 < 2) goto L20;
        if (r7 > 4) goto L20;
        YYFrameLayout r8 = w0();
        if (r8 != null) goto L9;
        return;
    L9:
        if (r8.getVisibility() == 0) goto L11;
        r8.setVisibility(0);
    L11:
        View r9 = o0();
        if (r9 == null) goto L61;
        ViewGroup.LayoutParams r0 = r9.getLayoutParams();
        if (r0 == null) goto L18;
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        int r3 = R.id.videoPkContainer;
    L16:
        r1.i = r3;
        ((ViewGroup.MarginLayoutParams) r1).topMargin = 0;
        r9.setLayoutParams(r1);
        return;
    L18:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L61:
        return;
    L20:
        if (r7 >= 7) goto L22;
    L35:
        ViewGroup r4 = t0();
        if (r4 != null) goto L38;
    L40:
        YYFrameLayout r5 = w0();
        if (r5 != null) goto L43;
    L45:
        View r6 = o0();
        if (r6 == null) goto L65;
        ViewGroup.LayoutParams r10 = r6.getLayoutParams();
        if (r10 == null) goto L59;
        ConstraintLayout.LayoutParams r11 = (ConstraintLayout.LayoutParams) r10;
        r11.i = R.id.seatHolder;
        if (r7 != 1) goto L52;
    L56:
        r2 = a1.f().e() / 2;
    L57:
        ((ViewGroup.MarginLayoutParams) r11).topMargin = r2;
        r6.setLayoutParams(r11);
        return;
    L52:
        if (r7 == 10) goto L56;
        if (r7 == 11) goto L56;
    L59:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L65:
        return;
    L43:
        if (r5.getVisibility() == 8) goto L45;
        r5.setVisibility(8);
        goto L45
    L38:
        if (r4.getVisibility() == 8) goto L40;
        r4.setVisibility(8);
        goto L40
    L22:
        if (r7 > 9) goto L35;
        ViewGroup r12 = t0();
        if (r12 != null) goto L26;
        return;
    L26:
        if (r12.getVisibility() == 0) goto L28;
        r12.setVisibility(0);
    L28:
        r9 = o0();
        if (r9 == null) goto L64;
        ViewGroup.LayoutParams r13 = r9.getLayoutParams();
        if (r13 == null) goto L34;
        r1 = (ConstraintLayout.LayoutParams) r13;
        r3 = R.id.videoLinkMicContainer;
        goto L16
    L34:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    public static /* synthetic */ void N(com.yy.hiyo.voice.base.channelvoice.f r0, View r1) {
        Y0(r0, r1);
    }

    public static /* synthetic */ void O(com.yy.hiyo.voice.base.channelvoice.f r0, View r1) {
        Z0(r0, r1);
    }

    public static /* synthetic */ void P(com.yy.hiyo.voice.base.channelvoice.f r0, View r1) {
        X0(r0, r1);
    }

    public static /* synthetic */ void R() {
        D0();
    }

    public static /* synthetic */ void S(RadioPage r0) {
        n0(r0);
    }

    public static /* synthetic */ void S0(RadioPage r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.R0(r1, r2);
    }

    public static /* synthetic */ void T(RadioPage r0) {
        C0(r0);
    }

    public static final /* synthetic */ boolean U(RadioPage r0) {
        return r0.P;
    }

    public static final /* synthetic */ SVGAImageView V(RadioPage r0) {
        return r0.l0();
    }

    public static final /* synthetic */ boolean W(RadioPage r0) {
        return r0.t;
    }

    private static final void W0(com.yy.hiyo.voice.base.channelvoice.f r0, View r1) {
        if (r0 == null) goto L5;
        r0.a();
        return;
    }

    public static final /* synthetic */ SVGAImageView X(RadioPage r0) {
        return r0.p;
    }

    private static final void X0(com.yy.hiyo.voice.base.channelvoice.f r0, View r1) {
        if (r0 == null) goto L5;
        r0.b();
        return;
    }

    public static final /* synthetic */ void Y(RadioPage r0, boolean r1) {
        r0.Q = r1;
    }

    private static final void Y0(com.yy.hiyo.voice.base.channelvoice.f r0, View r1) {
        if (r0 == null) goto L5;
        r0.a();
        return;
    }

    private final void Z(boolean r8) {
        Boolean r2 = null;
        if (r8 != this.W) goto L19;
        if (r8 == false) goto L40;
        YYImageView r9 = d0();
        if (r9 == null) goto L13;
        if (r9.getVisibility() != 0) goto L10;
        boolean r10 = true;
    L11:
        r2 = Boolean.valueOf(r10);
        goto L13
    L10:
        r10 = false;
    L13:
        if (com.yy.appbase.extension.a.a(r2) == true) goto L41;
        YYImageView r11 = d0();
        if (r11 == null) goto L17;
        com.yy.weight.extensions.k.Y(r11);
    L17:
        com.yy.base.logger.m.l("RadioPage", "setVideoModeBackBtnVisible: changeVideoTopView return", new Object[0]);
        return;
    L41:
        return;
    L40:
        return;
    L19:
        View r0 = m(R.id.guideline);
        if (r0 == null) goto L26;
        ViewGroup.LayoutParams r5 = r0.getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r6 = (ConstraintLayout.LayoutParams) r5;
        if (r8 == false) goto L24;
        float r7 = 12.0f;
    L25:
        ((ViewGroup.MarginLayoutParams) r6).topMargin = w0.d(r7);
        r0.setLayoutParams(r6);
        goto L26
    L24:
        r7 = 16.0f;
    L26:
        YYImageView r1 = d0();
        if (r1 == null) goto L33;
        r1.setTag(-123, null);
        ViewGroup.LayoutParams r3 = r1.getLayoutParams();
        Intrinsics.f(r3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r4 = (ConstraintLayout.LayoutParams) r3;
        if (r8 == false) goto L31;
        r4.setMarginStart(w0.d(6.0f));
        ((ViewGroup.MarginLayoutParams) r4).topMargin = w0.d(15.0f);
        r1.setBackgroundResource(R.drawable.bg_4d000000_20dp);
    L32:
        r1.setLayoutParams(r4);
        r1.setVisibility(0);
        com.yy.base.logger.m.l("RadioPage", "setVideoModeBackBtnVisible: changeVideoTopView true", new Object[0]);
        goto L33
    L31:
        r4.setMarginStart(w0.d(8.0f));
        ((ViewGroup.MarginLayoutParams) r4).topMargin = w0.d(10.0f);
        r1.setBackgroundColor(x0.b(R.color.transparent));
    L33:
        View r12 = m(R.id.seatHolder);
        if (r12 == null) goto L38;
        if (r8 == false) goto L37;
        r12.setVisibility(8);
        goto L38
    L37:
        r12.setVisibility(0);
    L38:
        this.W = r8;
        StatusBarManager r13 = StatusBarManager.INSTANCE;
        Context r14 = r().getContext();
        Intrinsics.f(r14, "null cannot be cast to non-null type android.app.Activity");
        r13.offsetView((Activity) r14, d0(), r());
    }

    private static final void Z0(com.yy.hiyo.voice.base.channelvoice.f r0, View r1) {
        if (r0 == null) goto L5;
        r0.b();
        return;
    }

    private final ViewGroup b0() {
        return (ViewGroup) this.D.getValue();
    }

    public static /* synthetic */ void b1(RadioPage r1, boolean r2, Boolean r3, String r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = null;
    L8:
        r1.a1(r2, r3, r4);
    }

    private final YYImageView d0() {
        return (YYImageView) this.G.getValue();
    }

    private final void d1(boolean r7, boolean r8) {
        YYLinearLayout r0 = this.y;
        if (r0 == null) goto L58;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L57;
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        if (r7 == false) goto L9;
        String r3 = "360:240";
    L10:
        r2.B = r3;
        int r4 = 0;
        if (StatusBarManager.INSTANCE.isTranslucent(r()) == false) goto L49;
        if (r7 == false) goto L48;
        Object r5 = this.y.getTag(-123);
        if (r5 == null) goto L47;
        Boolean r6 = Boolean.FALSE;
        if (Intrinsics.c(r5, r6) == true) goto L47;
        if (r8 == false) goto L53;
        Object r9 = this.y.getTag(this.l);
        boolean r10 = true;
        if (r9 != null) goto L22;
    L23:
        View r11 = g0();
        if (r11 != null) goto L26;
    L31:
        boolean r12 = false;
    L32:
        if (r12 == false) goto L34;
        this.y.setTag(this.l, Boolean.TRUE);
        int r13 = ((ViewGroup.MarginLayoutParams) r2).topMargin + this.m;
    L52:
        ((ViewGroup.MarginLayoutParams) r2).topMargin = r13;
    L34:
        View r14 = g0();
        if (r14 != null) goto L37;
    L42:
        r10 = false;
    L43:
        if (r10 == false) goto L53;
        if (Intrinsics.c(r9, Boolean.TRUE) == false) goto L53;
        this.y.setTag(this.l, r6);
        r13 = ((ViewGroup.MarginLayoutParams) r2).topMargin - this.m;
        goto L52
    L37:
        if (r14.getVisibility() != 0) goto L39;
        boolean r15 = true;
    L40:
        if (r15 == true) goto L42;
    L39:
        r15 = false;
        goto L40
    L26:
        if (r11.getVisibility() != 0) goto L28;
        boolean r16 = true;
    L29:
        if (r16 != true) goto L31;
        r12 = true;
        goto L32
    L28:
        r16 = false;
        goto L29
    L22:
        if (Intrinsics.c(r9, r6) == false) goto L34;
    L53:
        if (r7 == false) goto L55;
        r4 = -1;
    L55:
        r2.k = r4;
        r0.setLayoutParams(r2);
        return;
    L47:
        r13 = x0();
        goto L52
    L48:
        ((ViewGroup.MarginLayoutParams) r2).topMargin = 0;
        goto L53
    L49:
        if (r7 == true) goto L47;
        r13 = 0;
        goto L52
    L9:
        r3 = "";
        goto L10
    L57:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    private final View e0() {
        return (View) this.I.getValue();
    }

    private final YYPlaceHolderView f0() {
        return (YYPlaceHolderView) this.C.getValue();
    }

    private final View g0() {
        return (View) this.F.getValue();
    }

    private final YYImageView j0() {
        return (YYImageView) this.x.getValue();
    }

    private final View k0() {
        return (View) this.v.getValue();
    }

    private final SVGAImageView l0() {
        return (SVGAImageView) this.L.getValue();
    }

    private final YYTextView m0() {
        return (YYTextView) this.w.getValue();
    }

    private static final void n0(RadioPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        YYFrameLayout r2 = r1.N;
        if (r2.getVisibility() == 0) goto L6;
        r2.setVisibility(0);
        return;
    }

    private final View o0() {
        return (View) this.A.getValue();
    }

    private final View r0() {
        return (View) this.H.getValue();
    }

    private final ViewGroup t0() {
        return (ViewGroup) this.E.getValue();
    }

    private final YYFrameLayout w0() {
        return (YYFrameLayout) this.z.getValue();
    }

    private final int x0() {
        View r0 = g0();
        boolean r1 = true;
        int r2 = 0;
        if (r0 != null) goto L5;
    L10:
        r1 = false;
    L11:
        YYLinearLayout r3 = this.y;
        if (r1 == false) goto L16;
        if (r3 == null) goto L15;
        r3.setTag(this.l, Boolean.TRUE);
    L15:
        r2 = this.m;
    L19:
        return x0.d(R.dimen.video_pk_container_top_margin) + r2;
    L16:
        if (r3 == null) goto L19;
        r3.setTag(this.l, Boolean.FALSE);
        goto L19
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r4 = true;
    L8:
        if (r4 != true) goto L10;
    L7:
        r4 = false;
        goto L8
    }

    public boolean A0() {
        RecycleImageView r0 = this.s;
        if (r0 == null) goto L5;
        Integer r1 = Integer.valueOf(r0.getVisibility());
    L7:
        return Intrinsics.c(r1, 0);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.j
    public void B0() {
    }

    public final void E0() {
        View r0 = this.Z;
        if (r0 != null) goto L5;
    L17:
        this.Z = null;
        View r3 = this.a0;
        if (r3 != null) goto L20;
    L32:
        this.a0 = null;
        this.K = null;
        return;
    L20:
        if (r3.getParent() == null) goto L32;
        if (r3.getParent() == null) goto L32;
        if ((r3.getParent() instanceof ViewGroup) == false) goto L32;
        ViewParent r4 = r3.getParent();     // Catch: Exception -> L27
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L27
        ((ViewGroup) r4).removeView(r3);     // Catch: Exception -> L27
    L27:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L32;
        throw e;
    L5:
        if (r0.getParent() == null) goto L17;
        if (r0.getParent() == null) goto L17;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L17;
        ViewParent r5 = r0.getParent();     // Catch: Exception -> L12
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L12
        ((ViewGroup) r5).removeView(r0);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L17;
        throw e;
    }

    public final void F0() {
        this.T = false;
        ViewGroup r0 = s0();
        if ((r0 instanceof AspectRatioFrameLayout) == false) goto L10;
        AspectRatioFrameLayout r1 = (AspectRatioFrameLayout) r0;
        if (this.U == false) goto L7;
        int r2 = 3;
    L8:
        r1.setResizeMode(r2);
        return;
    L7:
        r2 = 4;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.j
    public void G(boolean r1, boolean r2) {
    }

    public final void G0(boolean r2, boolean r3) {
        com.yy.base.logger.m.l("RadioPage", "resetLinkMicStatus mLastRadioModel: %s, isLandscape: %b, isPreSizeByVideoPk: %b, isPreSizeByAudienceLinkMic: %b", new Object[]{Integer.valueOf(this.O), Boolean.valueOf(this.T), Boolean.valueOf(this.R), Boolean.valueOf(this.S)});
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.b
    public void I() {
        super.I();
        View r0 = o();
        if (r0 == null) goto L5;
        r0.setTag(R.id.yy_not_auto_remove_all_views, Boolean.TRUE);
    L5:
        com.yy.base.logger.m.l("live_cost", "create page finish", new Object[0]);
        Boolean r2 = null;
        if (p1.G(n().e()) == false) goto L8;
        com.yy.hiyo.channel.base.service.j r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(n().e());
    L9:
        if (r1 == null) goto L11;
        com.yy.hiyo.channel.base.utils.c.c(r1.e()).a("RadioPage createPageFinish", new Object[0]);
    L11:
        if (r1 == null) goto L18;
        com.yy.hiyo.channel.base.service.plugin.a r3 = r1.R2();
        if (r3 == null) goto L18;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L18;
        r2 = Boolean.valueOf(r4.isVideoMode());
    L18:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L27;
        YYImageView r5 = d0();
        if (r5 == null) goto L27;
        if (r5.getTag() != null) goto L25;
        com.yy.base.logger.m.l("RadioPage", "setVideoModeBackBtnVisible:createPageFinish false", new Object[0]);
        r5.setVisibility(4);
        r5.setTag(Boolean.TRUE);
        goto L27
    L25:
        if (r5.getVisibility() == 0) goto L27;
        com.yy.base.logger.m.l("RadioPage", "setVideoModeBackBtnVisible:createPageFinish true", new Object[0]);
        r5.setVisibility(0);
    L27:
        StatusBarManager r6 = StatusBarManager.INSTANCE;
        Context r7 = r().getContext();
        Intrinsics.f(r7, "null cannot be cast to non-null type android.app.Activity");
        r6.offsetView((Activity) r7, m(R.id.btn_back), r());
        Context r8 = r().getContext();
        Intrinsics.f(r8, "null cannot be cast to non-null type android.app.Activity");
        r6.offsetView((Activity) r8, m(R.id.seatHolder), r());
        return;
    L8:
        r1 = null;
        goto L9
    }

    public final void I0(@Nullable View.OnClickListener r2) {
        YYImageView r0 = (YYImageView) m(R.id.btn_back);
        if (r0 == null) goto L6;
        r0.setOnClickListener(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.j
    public void J() {
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.b
    public void K() {
        super.K();
        com.yy.base.logger.m.l("live_cost", "create page start", new Object[0]);
    }

    public final void K0(boolean r1) {
        this.X = r1;
        J0();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.b
    public int L() {
        return R.layout.channel_page_radio;
    }

    public void N0(boolean r3) {
        YYLinearLayout r0 = this.y;
        if (r0 == null) goto L12;
        if (r3 == false) goto L9;
        if (r0.getVisibility() == 0) goto L13;
        r0.setVisibility(0);
        return;
    L13:
        return;
    L9:
        if (r0.getVisibility() == 8) goto L15;
        r0.setVisibility(8);
        return;
    L15:
        return;
    }

    public void O0(boolean r4) {
        if (r4 != this.t) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("RadioPage", "setLoadingVisibility :" + r4, new Object[0]);
        this.t = r4;
        com.yy.base.taskexecutor.u.Y(this.Y);
        if (r4 == false) goto L8;
        com.yy.base.taskexecutor.u.X(this.Y, BeautyFuzzyView.f.b());
        return;
    L8:
        this.Y.run();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.live.i
    public void O1(boolean r5, boolean r6, @Nullable final com.yy.hiyo.voice.base.channelvoice.f r7) {
        StatusBarManager.INSTANCE.offsetView(a0(), k0(), r());
        if (r5 == false) goto L26;
        if (r6 == false) goto L12;
        YYTextView r8 = m0();
        if (r8 == null) goto L9;
        r8.setText(x0.k(R.string.short_tips_radio_anchor_hd_lag));
    L9:
        YYImageView r9 = j0();
        if (r9 == null) goto L20;
        int r0 = R.drawable.icon_switch_code_rate;
    L19:
        r9.setImageResource(r0);
    L20:
        View r10 = k0();
        if (r10 == null) goto L23;
        r10.setOnClickListener(new l(r7));
    L23:
        YYImageView r11 = j0();
        if (r11 == null) goto L32;
        r11.setOnClickListener(new m(r7));
    L32:
        View r12 = k0();
        if (r12 == null) goto L42;
        if (r5 == false) goto L39;
        if (r12.getVisibility() == 0) goto L43;
        r12.setVisibility(0);
        return;
    L43:
        return;
    L39:
        if (r12.getVisibility() == 8) goto L45;
        r12.setVisibility(8);
        return;
    L45:
        return;
    L42:
        return;
    L12:
        YYTextView r13 = m0();
        if (r13 == null) goto L16;
        r13.setText(x0.k(R.string.short_tips_radio_anchor_sd_lag));
    L16:
        r9 = j0();
        if (r9 == null) goto L20;
        r0 = R.drawable.ic_lag_guide_close;
        goto L19
    L26:
        View r14 = k0();
        if (r14 == null) goto L29;
        r14.setOnClickListener(null);
    L29:
        YYImageView r15 = j0();
        if (r15 == null) goto L32;
        r15.setOnClickListener(null);
        goto L32
    }

    public final void P0(boolean r10) {
        Object[] r0 = new Object[2];
        r0[0] = Boolean.valueOf(r10);
        if (this.B != null) goto L5;
        boolean r1 = true;
    L6:
        r0[1] = Boolean.valueOf(r1);
        com.yy.base.logger.m.l("RadioPage", "setOtherLiveVisible visible: %b, otherLiveView: %b", r0);
        ViewGroup r2 = s0();
        if ((r2 instanceof AspectRatioFrameLayout) == false) goto L17;
        AspectRatioFrameLayout r3 = (AspectRatioFrameLayout) r2;
        if (r10 == false) goto L12;
        r3.setResizeMode(1);
        r3.setAspectRatio(0.75f);
        goto L17
    L12:
        if (this.U == false) goto L14;
        int r4 = 3;
    L15:
        r3.setResizeMode(r4);
        goto L17
    L14:
        r4 = 4;
    L17:
        if (r10 == false) goto L34;
        ViewGroup r11 = this.B;
        if (r11 != null) goto L21;
        return;
    L21:
        if (r11.getParent() != null) goto L23;
    L31:
        ViewGroup r5 = this.M;
        Intrinsics.e(r5);
        r5.addView(r11);
        if (r11.getVisibility() == 0) goto L56;
        r11.setVisibility(0);
        return;
    L56:
        return;
    L23:
        if ((r11.getParent() instanceof ViewGroup) == false) goto L31;
        ViewParent r6 = r11.getParent();     // Catch: Exception -> L26
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L26
        ((ViewGroup) r6).removeView(r11);     // Catch: Exception -> L26
    L26:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L31;
        throw e;
    L34:
        b1(this, false, null, null, 6, null);
        ViewGroup r12 = this.B;
        if (r12 != null) goto L37;
        return;
    L37:
        if (r12.getParent() == null) goto L48;
        if ((r12.getParent() instanceof ViewGroup) == false) goto L48;
        ViewParent r7 = r12.getParent();     // Catch: Exception -> L42
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L42
        ((ViewGroup) r7).removeView(r12);     // Catch: Exception -> L42
    L42:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L48;
        throw e;
    L48:
        if (r12.getVisibility() == 8) goto L59;
        r12.setVisibility(8);
        return;
    L59:
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.live.a
    @NotNull
    public ViewGroup Q() {
        return this.M;
    }

    public final void Q0(boolean r4, int r5, boolean r6) {
        this.U = r4;
        this.O = r5;
        com.yy.base.logger.m.l("RadioPage", "setRadioPageMode " + r5, new Object[0]);
        switch(r5) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L7;
            case 3: goto L10;
            case 4: goto L10;
            case 5: goto L11;
            case 6: goto L11;
            case 7: goto L7;
            case 8: goto L10;
            case 9: goto L10;
            case 10: goto L8;
            case 11: goto L5;
            default: goto L11;
        };
    L5:
        if (r4 == false) goto L10;
    L6:
        L0(true);
        goto L10
    L7:
        M0(r5);
        h0().bringToFront();
        goto L11
    L8:
        if (r4 == true) goto L6;
    L10:
        M0(r5);
    L11:
        H0();
        Z(r6);
    }

    public final void R0(boolean r5, boolean r6) {
        int r2 = 0;
        com.yy.base.logger.m.l("RadioPage", "linkMicVideoSize isLinkMic: %b", new Object[]{Boolean.valueOf(r5)});
        d1(r5, r6);
        AbsChannelWindow r7 = r();
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        if (r0.isTranslucent(r()) == false) goto L6;
        if (r5 == false) goto L6;
        Context r8 = r7.getContext();
        Intrinsics.f(r8, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView((Activity) r8, this.y, r());
    L7:
        YYLinearLayout r9 = this.y;
        if (r9 == null) goto L29;
        ViewGroup.LayoutParams r10 = r9.getLayoutParams();
        if ((r10 instanceof ViewGroup.MarginLayoutParams) == false) goto L12;
        ViewGroup.MarginLayoutParams r11 = (ViewGroup.MarginLayoutParams) r10;
    L13:
        if (r11 == null) goto L15;
        r2 = r11.topMargin;
    L15:
        YYFrameLayout r12 = w0();
        if (r12 == null) goto L22;
        ViewGroup.LayoutParams r1 = r12.getLayoutParams();
        if (r1 == null) goto L21;
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r1;
        ((ViewGroup.MarginLayoutParams) r3).topMargin = r2;
        r12.setLayoutParams(r3);
        goto L22
    L21:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L22:
        ViewGroup r13 = t0();
        if (r13 == null) goto L29;
        ViewGroup.LayoutParams r4 = r13.getLayoutParams();
        if (r4 == null) goto L28;
        ConstraintLayout.LayoutParams r14 = (ConstraintLayout.LayoutParams) r4;
        ((ViewGroup.MarginLayoutParams) r14).topMargin = r2;
        r13.setLayoutParams(r14);
        goto L29
    L28:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L12:
        r11 = null;
    L29:
        YYLinearLayout r15 = this.y;
        if (r15 == null) goto L32;
        r15.requestLayout();
    L32:
        H0();
        return;
    L6:
        Context r16 = r7.getContext();
        Intrinsics.f(r16, "null cannot be cast to non-null type android.app.Activity");
        r0.resetView((Activity) r16, this.y);
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.h
    public void S1(boolean r4) {
        if (r4 != this.t) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("RadioPage", "showHideLoading show:" + r4, new Object[0]);
        this.t = r4;
        com.yy.base.taskexecutor.u.Y(this.Y);
        if (r4 == false) goto L8;
        com.yy.base.taskexecutor.u.X(this.Y, BeautyFuzzyView.f.b());
        return;
    L8:
        this.Y.run();
    }

    public final void T0(boolean r6) {
        YYImageView r0 = d0();
        if (r0 == null) goto L9;
        com.yy.base.logger.m.l("RadioPage", "setVideoModeBackBtnVisible: " + r6, new Object[0]);
        if (r6 == false) goto L7;
        r0.setVisibility(0);
        return;
    L7:
        r0.setVisibility(4);
        return;
    }

    public void U0(@NotNull Drawable r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "bitmapToSet");
        com.yy.base.logger.m.l("RadioPage", "showFuzzyBg room:" + n().e() + ' ' + hashCode(), new Object[0]);
        if (this.s != null) goto L5;
        this.s = (RecycleImageView) m(R.id.mLiveAnchorFuzzyBG);
    L5:
        RecycleImageView r6 = this.s;
        if (r6 == null) goto L8;
        Drawable r7 = r6.getDrawable();
    L10:
        if (Intrinsics.c(r7, r4) == true) goto L14;
        RecycleImageView r8 = this.s;
        if (r8 == null) goto L14;
        r8.setImageDrawable(r4);
    L14:
        RecycleImageView r9 = this.s;
        if (r9 != null) goto L17;
        return;
    L17:
        if (r9.getVisibility() == 0) goto L21;
        r9.setVisibility(0);
        return;
    L21:
        return;
    L8:
        r7 = null;
        goto L10
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.j
    public void U1(boolean r4) {
        com.yy.base.logger.m.l("RadioPage", "hideOrShowPreviewView show:" + r4, new Object[0]);
        if (r4 == false) goto L5;
        q();
    L5:
        if (r4 == true) goto L7;
        this.N.removeAllViews();
    L7:
        RecycleImageView r0 = this.s;
        if (r0 == null) goto L14;
        Intrinsics.e(r0);
        if (r0.getVisibility() != 0) goto L15;
        if (r4 == false) goto L16;
        z0();
        return;
    L16:
        return;
    L15:
        return;
    }

    public void V0(boolean r6) {
        if (l0() != null) goto L5;
        return;
    L5:
        int r0 = 0;
        if (r6 == true) goto L8;
        this.P = false;
        if (this.Q == false) goto L17;
        SVGAImageView r1 = l0();
        if (r1 == null) goto L16;
        r1.I();
    L16:
        this.Q = false;
    L17:
        SVGAImageView r2 = l0();
        if (r2 == null) goto L27;
        if (r6 == true) goto L21;
        r0 = 8;
        if (r2.getVisibility() == 8) goto L29;
    L25:
        r2.setVisibility(r0);
        return;
    L29:
        return;
    L21:
        if (r2.getVisibility() != 0) goto L25;
        return;
    L27:
        return;
    L8:
        if (this.P == false) goto L10;
        return;
    L10:
        this.P = true;
        DyResLoader r3 = DyResLoader.a;
        SVGAImageView r4 = l0();
        Intrinsics.e(r4);
        com.yy.hiyo.dyres.inner.d r5 = com.yy.hiyo.channel.plugins.radio.a.g;
        Intrinsics.checkNotNullExpressionValue(r5, "live_carton_anim");
        r3.k(r4, r5, new b(this));
        goto L17
    }

    @NotNull
    public Activity a0() {
        return getActivityContext();
    }

    public final void a1(boolean r10, @Nullable Boolean r11, @Nullable String r12) {
        if (com.yy.appbase.extension.a.a(r11) == true) goto L5;
    L31:
        RecycleImageView r13 = this.K;
        if (r13 != null) goto L34;
    L47:
        if (r10 == false) goto L68;
        SVGAImageView r14 = this.f955J;
        if (r14 != null) goto L51;
        YYSvgaImageView r15 = new YYSvgaImageView(getActivityContext());
        this.f955J = r15;
        Intrinsics.e(r15);
        r15.setLoops(-1);
    L62:
        FrameLayout.LayoutParams r16 = new FrameLayout.LayoutParams(CommonExtensionsKt.d(40).intValue(), CommonExtensionsKt.d(Double.valueOf(22.5d)).intValue());
        r16.gravity = 17;
        ViewGroup r17 = this.B;
        Intrinsics.e(r17);
        r17.addView(this.f955J, r16);
        SVGAImageView r18 = this.f955J;
        if (r18 != null) goto L65;
        return;
    L65:
        if (r18.getVisibility() == 0) goto L67;
        r18.setVisibility(0);
    L67:
        com.yy.framework.core.ui.svga.i.m(r18, "loading.svga", true);
        return;
    L51:
        Intrinsics.e(r14);
        if (r14.getParent() == null) goto L62;
        if ((r14.getParent() instanceof ViewGroup) == false) goto L62;
        ViewParent r19 = r14.getParent();     // Catch: Exception -> L57
        Intrinsics.f(r19, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L57
        ((ViewGroup) r19).removeView(r14);     // Catch: Exception -> L57
    L57:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L62;
        throw e;
    L68:
        SVGAImageView r110 = this.f955J;
        if (r110 != null) goto L71;
        return;
    L71:
        if (r110.getVisibility() == 8) goto L73;
        r110.setVisibility(8);
    L73:
        r110.I();
        if (r110.getParent() != null) goto L76;
        return;
    L76:
        if ((r110.getParent() instanceof ViewGroup) == false) goto L96;
        ViewParent r111 = r110.getParent();     // Catch: Exception -> L79
        Intrinsics.f(r111, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L79
        ((ViewGroup) r111).removeView(r110);     // Catch: Exception -> L79
        return;
    L79:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L98;
        throw e;
    L98:
        return;
    L96:
        return;
    L34:
        if (r13.getVisibility() == 8) goto L37;
        r13.setVisibility(8);
    L37:
        if (r13.getParent() == null) goto L47;
        if ((r13.getParent() instanceof ViewGroup) == false) goto L47;
        ViewParent r112 = r13.getParent();     // Catch: Exception -> L42
        Intrinsics.f(r112, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L42
        ((ViewGroup) r112).removeView(r13);     // Catch: Exception -> L42
    L42:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L47;
        throw e;
    L5:
        if (TextUtils.isEmpty(r12) == true) goto L31;
        RecycleImageView r113 = this.K;
        if (r113 != null) goto L9;
        RecycleImageView r114 = new RecycleImageView(getActivityContext());
        this.K = r114;
        Intrinsics.e(r114);
        r114.setScaleType(ImageView.ScaleType.CENTER_CROP);
    L20:
        FrameLayout.LayoutParams r115 = new FrameLayout.LayoutParams(-1, -1);
        r115.gravity = 17;
        ViewGroup r7 = this.B;
        Intrinsics.e(r7);
        r7.addView(this.K, r115);
        RecycleImageView r116 = this.K;
        if (r116 == null) goto L47;
        if (r116.getVisibility() == 0) goto L25;
        r116.setVisibility(0);
    L25:
        String r117 = r12 + x1.t(75, true);
        BitmapDrawable r8 = com.yy.hiyo.channel.module.main.enter.p.b(r117);
        if (r8 != null) goto L29;
        com.yy.base.imageloader.g.M(r116, r117, -1);
        goto L47
    L29:
        if (Intrinsics.c(r116.getDrawable(), r8) == true) goto L47;
        r116.setImageDrawable(r8);
        goto L47
    L9:
        Intrinsics.e(r113);
        if (r113.getParent() == null) goto L20;
        if ((r113.getParent() instanceof ViewGroup) == false) goto L20;
        ViewParent r9 = r113.getParent();     // Catch: Exception -> L15
        Intrinsics.f(r9, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L15
        ((ViewGroup) r9).removeView(r113);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L20;
        throw e;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.a
    public void c(@Nullable AbsChannelWindow r1, @Nullable com.yy.hiyo.channel.cbase.i r2) {
        B(r2);
        C(r1);
    }

    @NotNull
    public final ViewGroup c0() {
        ViewGroup r0 = b0();
        Intrinsics.e(r0);
        return r0;
    }

    public final void c1() {
        R0(this.T, true);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.a
    public void d(@Nullable Drawable r2, boolean r3, boolean r4) {
        S1(true);
        if (A0() == false) goto L5;
        if (r4 == true) goto L5;
        return;
    L5:
        if (r2 == null) goto L9;
        U0(r2, r3);
        return;
    }

    @Nullable
    public final YYLinearLayout e1() {
        return this.y;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        View r0 = r0();
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.E(r0);
    L5:
        View r1 = e0();
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.E(r1);
    L8:
        this.T = false;
        Boolean r2 = null;
        boolean r3 = true;
        if (this.O == 1) goto L11;
        Q0(false, 1, true);
        S0(this, false, false, 2, null);
    L11:
        z0();
        S1(false);
        View r4 = i0();
        if (r4 == null) goto L14;
        com.yy.weight.extensions.k.E(r4);
    L14:
        ViewGroup r5 = this.B;
        if (r5 == null) goto L22;
        if (r5.getVisibility() == 0) goto L20;
        r3 = false;
    L20:
        r2 = Boolean.valueOf(r3);
    L22:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L24;
        P0(false);
    L24:
        View r6 = m(R.id.familyHolder);
        if (r6 != null) goto L27;
    L29:
        this.V = -1;
        this.O = -1;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.U = false;
        K0(false);
        return;
    L27:
        if ((r6 instanceof YYPlaceHolderView) == true) goto L29;
        w.a.b(r6, new YYPlaceHolderView(getActivityContext()));
        goto L29
    }

    public final void g1(boolean r4, boolean r5, boolean r6) {
        com.yy.base.logger.m.l("RadioPage", "viewModeChanged v:" + r4 + ", anchor:" + r5, new Object[0]);
        if (this.q != null) goto L5;
    L6:
        this.q = (YYView) m(R.id.videoTopCover);
        this.r = (YYView) m(R.id.videoBottomCover);
    L7:
        if (r4 == false) goto L16;
        YYView r7 = this.q;
        if (r7 == null) goto L12;
        r7.setVisibility(0);
    L12:
        YYView r8 = this.r;
        if (r8 == null) goto L27;
        r8.setVisibility(0);
    L27:
        H0();
        return;
    L16:
        YYView r9 = this.q;
        if (r9 == null) goto L20;
        r9.setVisibility(8);
    L20:
        YYView r10 = this.r;
        if (r10 == null) goto L24;
        r10.setVisibility(8);
    L24:
        S1(false);
        if (r6 == true) goto L27;
        z0();
        goto L27
    L5:
        if (this.r != null) goto L7;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.j
    @NotNull
    public Activity getActivityContext() {
        Context r0 = r().getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        return (Activity) r0;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.j
    @NotNull
    public ViewGroup getPreviewView() {
        com.yy.base.taskexecutor.u.W(new s(this));
        return this.N;
    }

    @NotNull
    public final YYFrameLayout h0() {
        if (this.o != null) goto L10;
        this.o = new YYFrameLayout(r().getContext());
        View r0 = m(R.id.ktvContainerHolder);
        if ((r0 instanceof YYPlaceHolderView) == false) goto L7;
        YYFrameLayout r1 = this.o;
        Intrinsics.e(r1);
        ((YYPlaceHolderView) r0).c(r1);
        goto L10
    L7:
        if (r0 == null) goto L9;
        w r2 = w.a;
        YYFrameLayout r3 = this.o;
        Intrinsics.e(r3);
        r2.b(r0, r3);
        goto L10
    L9:
        com.yy.base.logger.m.d("RadioPage", "getKtvContainer error inflate!", new Object[0]);
    L10:
        YYFrameLayout r4 = this.o;
        Intrinsics.e(r4);
        return r4;
    }

    @Nullable
    public final View i0() {
        return m(R.id.lunMicAnchorHolder);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.live.a
    public void l3(boolean r5, @Nullable final com.yy.hiyo.voice.base.channelvoice.f r6) {
        StatusBarManager.INSTANCE.offsetView(a0(), k0(), r());
        if (r5 == false) goto L17;
        YYTextView r0 = m0();
        if (r0 == null) goto L8;
        r0.setText(x0.k(R.string.short_tips_radio_audience_lag));
    L8:
        YYImageView r1 = j0();
        if (r1 == null) goto L11;
        r1.setImageResource(R.drawable.icon_switch_code_rate);
    L11:
        View r2 = k0();
        if (r2 == null) goto L14;
        r2.setOnClickListener(new o(r6));
    L14:
        YYImageView r3 = j0();
        if (r3 == null) goto L23;
        r3.setOnClickListener(new p(r6));
    L23:
        View r7 = k0();
        if (r7 == null) goto L33;
        if (r5 == false) goto L30;
        if (r7.getVisibility() == 0) goto L34;
        r7.setVisibility(0);
        return;
    L34:
        return;
    L30:
        if (r7.getVisibility() == 8) goto L36;
        r7.setVisibility(8);
        return;
    L36:
        return;
    L33:
        return;
    L17:
        View r8 = k0();
        if (r8 == null) goto L20;
        r8.setOnClickListener(null);
    L20:
        YYImageView r9 = j0();
        if (r9 == null) goto L23;
        r9.setOnClickListener(null);
        goto L23
    }

    @NotNull
    public final View p0() {
        View r0 = o().findViewById(R.id.ll_container);
        Intrinsics.checkNotNullExpressionValue(r0, "pageView.findViewById<Co…ayout>(R.id.ll_container)");
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.h
    public void q() {
        com.yy.base.logger.m.d("RadioPage", "lyy removePLayView mPlayView:%s", new Object[]{this.n});
        View r0 = this.n;
        if (r0 != null) goto L5;
    L15:
        this.n = null;
        return;
    L5:
        if (r0.getParent() == null) goto L15;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    }

    @Nullable
    public final View q0() {
        return m(R.id.starEntryHolder);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.a
    public void release() {
        if (o() != null) goto L5;
        return;
    L5:
        if (d1.l("radio_page_recycle", 1) != 1) goto L12;
        View r0 = o();
        if (r0 == null) goto L9;
        r0.setTag(R.id.yy_not_auto_remove_all_views, Boolean.FALSE);
    L9:
        com.yy.appbase.util.u.a.x("LiveView", new q(), o(), true);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.live.a
    @NotNull
    public ViewGroup s() {
        ViewGroup r0 = this.B;
        Intrinsics.e(r0);
        return r0;
    }

    @NotNull
    public ViewGroup s0() {
        return this.N;
    }

    @NotNull
    public final ViewGroup u0() {
        ViewGroup r0 = t0();
        Intrinsics.e(r0);
        return r0;
    }

    @NotNull
    public final ViewGroup v0() {
        YYFrameLayout r0 = w0();
        Intrinsics.e(r0);
        return r0;
    }

    public final void y0(boolean r9, int r10, int r11, boolean r12) {
        if (r10 > r11) goto L7;
        if (r12 == true) goto L7;
        boolean r2 = false;
    L8:
        com.yy.base.logger.m.l("RadioPage", "handleVideoSizeChange isower: %b, isLandscape: %b, landscape: %b, mVideoMode: %d, width: %d, height: %d, watchingTwoVideo: %b", new Object[]{Boolean.valueOf(r9), Boolean.valueOf(this.T), Boolean.valueOf(r2), Integer.valueOf(this.O), Integer.valueOf(r10), Integer.valueOf(r11), Boolean.valueOf(r12)});
        this.U = r9;
        ViewGroup r13 = s0();
        if ((r13 instanceof AspectRatioFrameLayout) == false) goto L12;
        if (r11 == 0) goto L12;
        ((AspectRatioFrameLayout) r13).setAspectRatio(r10 / r11);
    L12:
        int r14 = this.O;
        if (r14 == 2) goto L24;
        if (r14 != 4) goto L16;
        return;
    L16:
        if (r14 == 9) goto L26;
        if (r14 == 7) goto L29;
        if (r9 == false) goto L21;
        return;
    L21:
        if (this.T == r2) goto L28;
        this.T = r2;
        S0(this, r2, false, 2, null);
        return;
    L28:
        return;
    L29:
        return;
    L26:
        return;
    L24:
        return;
    L7:
        r2 = true;
        goto L8
    }

    public void z0() {
        com.yy.base.logger.m.l("RadioPage", "hideFuzzyBg " + hashCode(), new Object[0]);
        RecycleImageView r0 = this.s;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getVisibility() == 8) goto L9;
        r0.setVisibility(8);
        return;
    }
}
