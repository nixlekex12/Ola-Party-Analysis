package com.yy.hiyo.channel.component.bottombar.virtual;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import biz.UserInfo;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.component.bottombar.BottomMvp$MicType;
import com.yy.hiyo.channel.component.bottombar.BottomMvp$Type;
import com.yy.hiyo.channel.component.bottombar.d0;
import com.yy.hiyo.channel.databinding.t1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.appconfigcenter.BubbleNotify;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerShake;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class n extends YYConstraintLayout implements com.yy.hiyo.channel.component.bottombar.f, com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.a {

    @NotNull
    public static final a i = null;

    @NotNull
    private final t1 d;

    @Nullable
    private com.yy.hiyo.channel.component.bottombar.e f;
    private int g;

    @Nullable
    private d0 h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[BottomMvp$MicType.values().length];
            r0[BottomMvp$MicType.FULL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[BottomMvp$MicType.UP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[BottomMvp$MicType.DOWN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    static {
        i = new a(null);
    }

    public n(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        t1 r7 = t1.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…mVirtualBinding::inflate)");
        this.d = r7;
        this.g = -1;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = t1.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void B3(n r0, View r1) {
        S3(r0, r1);
    }

    private final void D3() {
        this.d.b.setOnClickListener(new m(this));
    }

    private static final void H3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d0 r2 = r0.h;
        if (r2 == null) goto L6;
        r2.p();
        return;
    }

    private final void J3() {
        this.d.f.setOnClickListener(new k(this));
    }

    private static final void K3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d0 r2 = r0.h;
        if (r2 == null) goto L6;
        r2.s();
        return;
    }

    private final void L3() {
        this.d.c.setOnClickListener(new g(this));
    }

    private static final void M3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d0 r2 = r0.h;
        if (r2 == null) goto L6;
        r2.t();
        return;
    }

    private final void N3() {
        this.d.d.setOnClickListener(new h(this));
    }

    private static final void O3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d0 r2 = r0.h;
        if (r2 == null) goto L6;
        r2.i();
        return;
    }

    private final void P3() {
        this.d.h.setOnClickListener(new f(this));
    }

    private static final void Q3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d0 r2 = r0.h;
        if (r2 == null) goto L6;
        r2.l();
        return;
    }

    private final void R3() {
        Drawable r0 = this.d.i.getDrawable();
        if (r0 == null) goto L6;
        r0.setLevel(2);
    L6:
        this.g = 2;
        this.d.i.setImageResource(R.drawable.bottombar_mic_3d_party);
        this.d.i.setOnClickListener(new i(this));
        this.d.i.setOnLongClickListener(new j(this));
    }

    private static final void S3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d0 r2 = r0.h;
        if (r2 == null) goto L6;
        r2.g();
        return;
    }

    private static final boolean T3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d0 r2 = r0.h;
        if (r2 == null) goto L7;
        r2.z();
        return true;
    L7:
        return true;
    }

    private final void V3() {
        this.d.g.setOnClickListener(new l(this));
    }

    private static final void W3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d0 r2 = r0.h;
        if (r2 == null) goto L6;
        r2.r();
        return;
    }

    private final void X3() {
        this.d.j.setOnClickListener(new e(this));
    }

    private static final void Y3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d0 r2 = r0.h;
        if (r2 == null) goto L6;
        r2.B();
        return;
    }

    private final com.yy.hiyo.wallet.base.revenue.gift.param.c getGiftAnimDesParam() {
        int[] r0 = new int[2];
        View r1 = getGiftBox();
        if (r1 != null) goto L6;
        return null;
    L6:
        r1.getLocationInWindow(r0);
        return com.yy.hiyo.wallet.base.revenue.gift.param.c.e().g(r1.getMeasuredHeight()).h(r1.getMeasuredWidth()).i(r0[0]).j(r0[1]).f();
    }

    public static /* synthetic */ void r3(n r0, View r1) {
        M3(r0, r1);
    }

    public static /* synthetic */ void s3(n r0, View r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ boolean t3(n r0, View r1) {
        return T3(r0, r1);
    }

    public static /* synthetic */ void u3(n r0, View r1) {
        W3(r0, r1);
    }

    public static /* synthetic */ void v3(n r0, View r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void w3(n r0, View r1) {
        Y3(r0, r1);
    }

    public static /* synthetic */ void y3(n r0, View r1) {
        O3(r0, r1);
    }

    public static /* synthetic */ void z3(n r0, View r1) {
        Q3(r0, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void B7(boolean r1, int r2, @Nullable UserInfo r3) {
        com.yy.hiyo.channel.component.bottombar.f.a.S(this, r1, r2, r3);
    }

    public void C3() {
        com.yy.weight.press.c.b(this.d.i);
        R3();
        J3();
        X3();
        P3();
        V3();
        N3();
        D3();
        L3();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public boolean D2() {
        return com.yy.hiyo.channel.component.bottombar.f.a.j(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void F3(@Nullable RoomDynamicBannerShake r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.m(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void F8(@NotNull GameInfo r2, @NotNull com.yy.hiyo.channel.component.textgroup.gameplay.l r3) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        Intrinsics.checkNotNullParameter(r3, "launchCallback");
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void G3(@FloatRange float r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void I2(@NotNull BottomMvp$MicType r3) {
        Intrinsics.checkNotNullParameter(r3, "micType");
        this.d.d.setVisibility(0);
        int r4 = b.a[r3.ordinal()];
        if (r4 != 1) goto L5;
        RecycleImageView r5 = this.d.d;
        int r0 = R.drawable.bottom_party_3d_full_mic_btn;
    L12:
        r5.setImageResource(r0);
        return;
    L5:
        if (r4 != 2) goto L7;
        r5 = this.d.d;
        r0 = R.drawable.bottom_party_3d_up_mic_btn;
        goto L12
    L7:
        if (r4 != 3) goto L14;
        r5 = this.d.d;
        r0 = R.drawable.bottom_party_3d_down_mic_btn;
        goto L12
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void I4(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void Ka(@NotNull GameInfo r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.L(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void L9(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.I(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void La(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void Lb(@NotNull com.yy.hiyo.dyres.inner.d r2) {
        Intrinsics.checkNotNullParameter(r2, "dResource");
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void N7(@NotNull com.yy.appbase.floatnotice.a r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.P(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void P4(@NotNull String r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.D(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void P9(@NotNull BottomMvp$Type r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void R7(int r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.R(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void T1(int r1, int r2) {
        com.yy.hiyo.channel.component.bottombar.f.a.v(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public boolean U3() {
        return com.yy.hiyo.channel.component.bottombar.f.a.k(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void U4(@NotNull String r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.N(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void Wb() {
        com.yy.hiyo.channel.component.bottombar.f.a.E(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void X4(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.l(this, r1);
    }

    public final boolean a4() {
        if (this.d.b.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void b4(int r1, @Nullable List<? extends ActivityAction> r2) {
        com.yy.hiyo.channel.component.bottombar.f.a.J(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void db(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.V(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void e5(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.O(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void f1(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.n(this, r1);
    }

    @NotNull
    protected final t1 getBinding() {
        return this.d;
    }

    @Nullable
    public View getDressUpPageEntrance() {
        return this.d.j;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.param.c getDressUpParam() {
        int[] r0 = new int[2];
        View r1 = getDressUpPageEntrance();
        if (r1 != null) goto L6;
        return null;
    L6:
        r1.getLocationInWindow(r0);
        return com.yy.hiyo.wallet.base.revenue.gift.param.c.e().g(r1.getMeasuredHeight()).h(r1.getMeasuredWidth()).i(r0[0]).j(r0[1]).f();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.param.c getDynamicParam() {
        return null;
    }

    @Nullable
    public View getGameView() {
        return com.yy.hiyo.channel.component.bottombar.f.a.c(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public View getGiftBox() {
        return this.d.g;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.param.c getGiftButtonParam() {
        return getGiftAnimDesParam();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public View getInputTv() {
        return com.yy.hiyo.channel.component.bottombar.f.a.d(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public View getInputView() {
        return com.yy.hiyo.channel.component.bottombar.f.a.e(this);
    }

    protected final int getMMicLevel() {
        return this.g;
    }

    @Nullable
    protected final com.yy.hiyo.channel.component.bottombar.e getMPresenter() {
        return this.f;
    }

    @Nullable
    protected final d0 getMViewClickListener() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public int getMicAbsoluteXPosition() {
        RecycleImageView r0 = this.d.i;
        if (r0 != null) goto L5;
        return 0;
    L5:
        int[] r3 = new int[2];
        r0.getLocationOnScreen(r3);
        return r3[0] + (this.d.i.getWidth() / 2);
    }

    public int getMicLevel() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public RecycleImageView getPkView() {
        return com.yy.hiyo.channel.component.bottombar.f.a.f(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public View getPluginContainer() {
        return null;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.param.c getPluginParam() {
        return null;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @NotNull
    public Rect getRecordIconRect() {
        return new Rect();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public View getShowArrowView() {
        return com.yy.hiyo.channel.component.bottombar.f.a.g(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @NotNull
    public Integer getViewType() {
        return 4;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public int getViewVisible() {
        return getVisibility();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void h3(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.M(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void h4(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.C(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void hb(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.K(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void hideMatchingView() {
        com.yy.hiyo.channel.component.bottombar.f.a.i(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void ib(@Nullable ActivityAction r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.T(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void j1(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void l2(@NotNull BubbleNotify r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.G(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void l8() {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void m1(@Nullable String r1, long r2, long r4) {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void n8(@Nullable List<String> r1, @Nullable List<String> r2, int r3, int r4) {
        com.yy.hiyo.channel.component.bottombar.f.a.F(this, r1, r2, r3, r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.g == (-1)) goto L9;
        Drawable r0 = this.d.i.getDrawable();
        if (r0 == null) goto L10;
        r0.setLevel(this.g);
        return;
    L10:
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void onPause() {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void onResume() {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void pb(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "filterList");
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void q1(int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "tips");
        com.yy.base.logger.m.l("VirtualBottomView", "updateInputBannedState bannedState:" + r3, new Object[0]);
        RecycleImageView r5 = this.d.h;
        if (r3 <= 2) goto L5;
        int r6 = R.drawable.bottom_party_3d_un_input_btn;
    L6:
        r5.setImageResource(r6);
        return;
    L5:
        r6 = R.drawable.bottom_party_3d_input_btn;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void q3(int r1, boolean r2) {
        com.yy.hiyo.channel.component.bottombar.f.a.A(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void q5(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.U(this, r1);
    }

    public final void setActionVisible(boolean r2) {
        RecycleImageView r0 = this.d.b;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setAddBtnIconRes(@DrawableRes int r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.o(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setAddRedCount(int r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.p(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setAddView(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setBg(@Nullable String r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.q(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setBgColor(int r1) {
    }

    public void setBigFace(int r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.r(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setCameraShare(int r2) {
        if (r2 != 1) goto L5;
        RecycleImageView r3 = this.d.f;
        int r0 = 0;
    L6:
        r3.setVisibility(r0);
        return;
    L5:
        r3 = this.d.f;
        r0 = 8;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setFaceView(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setGiftRedDot(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setImRedDot(int r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.t(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setInputView(int r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.u(this, r1);
    }

    protected final void setMMicLevel(int r1) {
        this.g = r1;
    }

    protected final void setMPresenter(@Nullable com.yy.hiyo.channel.component.bottombar.e r1) {
        this.f = r1;
    }

    protected final void setMViewClickListener(@Nullable d0 r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setMicView(int r5) {
        com.yy.base.logger.m.l("Party3dBottomView", "setMicView micType:" + r5, new Object[0]);
        if (r5 == 0) goto L27;
        int r0 = 1;
        if (r5 == 1) goto L23;
        r0 = 2;
        if (r5 == 2) goto L20;
        r0 = 3;
        if (r5 != 3) goto L11;
        this.d.i.setVisibility(0);
        Drawable r6 = this.d.i.getDrawable();
        if (r6 == null) goto L28;
        r6.setLevel(0);
    L28:
        this.g = this.d.i.getDrawable().getLevel();
        return;
    L11:
        if (r5 != 4) goto L28;
        this.d.i.setVisibility(0);
        Drawable r7 = this.d.i.getDrawable();
        if (r7 == null) goto L28;
    L26:
        r7.setLevel(r0);
        goto L28
    L20:
        this.d.i.setVisibility(0);
        r7 = this.d.i.getDrawable();
        if (r7 != null) goto L26;
    L23:
        this.d.i.setVisibility(0);
        r7 = this.d.i.getDrawable();
        if (r7 != null) goto L26;
    L27:
        this.d.i.setVisibility(8);
        goto L28
    }

    public final void setOnPropContainerVisibleListener(@Nullable Function1<? super Boolean, Unit> r2) {
        this.d.g.setOnPropContainerVisibleListener(r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setOnViewClickListener(@NotNull d0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.h = r2;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setPaidLiveInviteView(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.w(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setPluginView(int r1) {
    }

    public void setPresenter(@NotNull com.yy.hiyo.channel.component.bottombar.e r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.f = (BaseVirtualBottomPresenter) r2;
        C3();
        BaseVirtualBottomPresenter r3 = (BaseVirtualBottomPresenter) this.f;
        if (r3 == null) goto L6;
        r3.Si();
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.component.bottombar.e) r1);
    }

    public void setRecordView(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setSeatWaitingViewVisible(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.x(this, r1);
    }

    public void setShareView(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setUpMicView(int r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.y(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setUpWaitMicVIew(int r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.z(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setViewType(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setViewVisible(boolean r1) {
        if (r1 == false) goto L4;
        com.yy.weight.extensions.k.Y(this);
        return;
    L4:
        com.yy.weight.extensions.k.J(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void u1(@NotNull String r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.H(this, r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.a
    public boolean z0() {
        return true;
    }
}
