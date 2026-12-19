package com.yy.hiyo.channel.plugins.multivideo.bottombar;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.bottombar.BottomMvp$MicType;
import com.yy.hiyo.channel.component.bottombar.BottomMvp$Type;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.d0;
import com.yy.hiyo.channel.component.bottombar.v2.widget.ActViewPageContainer;
import com.yy.hiyo.channel.component.textgroup.gameplay.l;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.giftbox.GiftBoxView;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.appconfigcenter.BubbleNotify;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerShake;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class f extends YYConstraintLayout implements com.yy.hiyo.channel.component.bottombar.f, com.yy.hiyo.channel.component.bottombar.c, View.OnClickListener {

    @NotNull
    public static final a y = null;
    private static final long z = 0;

    @Nullable
    private YYLinearLayout d;

    @Nullable
    private YYLinearLayout f;

    @Nullable
    private RecycleImageView g;

    @Nullable
    private RecycleImageView h;

    @Nullable
    private YYTextView i;

    @Nullable
    private GiftBoxView j;

    @Nullable
    private YYTextView k;

    @Nullable
    private View l;

    @Nullable
    private View m;

    @Nullable
    private RecycleImageView n;

    @Nullable
    private YYTextView o;

    @Nullable
    private ActViewPageContainer p;

    @Nullable
    private BottomPresenter q;

    @Nullable
    private d0 r;

    @Nullable
    private RecycleImageView s;

    @Nullable
    private RecycleImageView t;

    @Nullable
    private RecycleImageView u;

    @Nullable
    private com.yy.weight.bubble.g v;
    private int w;
    private int x;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Function0<Unit> {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        public void a() {
            BottomPresenter r0 = f.r3(this.a);
            if (r0 == null) goto L6;
            r0.ig();
            return;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.a;
        }
    }

    static {
        y = new a(null);
        z = 300;
    }

    public f(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.w = 1;
    }

    private final SharedPreferences getMultiVideoSp() {
        return com.yy.hiyo.voice.base.channelvoice.c.a.a();
    }

    public static /* synthetic */ void getRecordViewType$annotations() {
    }

    private static /* synthetic */ void getViewType$annotations() {
    }

    public static final /* synthetic */ BottomPresenter r3(f r0) {
        return r0.q;
    }

    private final void s3() {
        View.inflate(getContext(), R.layout.layout_channel_multi_video_bottom, this);
        this.d = (YYLinearLayout) findViewById(R.id.ll_root);
        this.f = (YYLinearLayout) findViewById(R.id.ll_icon_root);
        this.g = (RecycleImageView) findViewById(R.id.iv_add);
        this.h = (RecycleImageView) findViewById(R.id.iv_face);
        this.j = (GiftBoxView) findViewById(R.id.gift_box);
        this.i = (YYTextView) findViewById(R.id.tv_as_et);
        this.k = (YYTextView) findViewById(R.id.tv_bottom_support);
        this.s = (RecycleImageView) findViewById(R.id.iv_speak);
        this.t = (RecycleImageView) findViewById(R.id.iv_effect);
        this.u = (RecycleImageView) findViewById(R.id.iv_closeVideo);
        this.l = findViewById(R.id.bg_input);
        this.m = findViewById(R.id.join_layout);
        this.n = (RecycleImageView) findViewById(R.id.join_iv);
        this.o = (YYTextView) findViewById(R.id.join_text);
        this.p = (ActViewPageContainer) findViewById(R.id.activityImageLayout);
        com.yy.weight.press.c.e(new View[]{this.g, this.h, this.i, this.s, this.t, this.u, this.m});
        RecycleImageView r0 = this.g;
        Intrinsics.e(r0);
        r0.setOnClickListener(this);
        RecycleImageView r1 = this.h;
        Intrinsics.e(r1);
        r1.setOnClickListener(this);
        YYTextView r2 = this.i;
        Intrinsics.e(r2);
        r2.setOnClickListener(this);
        GiftBoxView r3 = this.j;
        Intrinsics.e(r3);
        r3.setOnClickListener(this);
        RecycleImageView r4 = this.s;
        Intrinsics.e(r4);
        r4.setOnClickListener(this);
        RecycleImageView r5 = this.t;
        Intrinsics.e(r5);
        r5.setOnClickListener(this);
        RecycleImageView r6 = this.u;
        Intrinsics.e(r6);
        r6.setOnClickListener(this);
        View r7 = this.m;
        Intrinsics.e(r7);
        r7.setOnClickListener(this);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.E2("9");
        ActViewPageContainer r8 = this.p;
        if (r8 == null) goto L6;
        r8.setMCountdownCompleteCallback(new b(this));
    L6:
        GiftBoxView r9 = this.j;
        if (r9 == null) goto L10;
        r9.k0();
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void B7(boolean r1, int r2, @Nullable UserInfo r3) {
        com.yy.hiyo.channel.component.bottombar.f.a.S(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public boolean D2() {
        return com.yy.hiyo.channel.component.bottombar.f.a.j(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void F3(@Nullable RoomDynamicBannerShake r2) {
        ActViewPageContainer r0 = this.p;
        if (r0 == null) goto L6;
        r0.F3(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void F8(@NotNull GameInfo r2, @NotNull l r3) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        Intrinsics.checkNotNullParameter(r3, "launchCallback");
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void G3(@FloatRange float r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void I2(@NotNull BottomMvp$MicType r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.Q(this, r1);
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
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void La(int r4) {
        BottomPresenter r0 = this.q;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L18;
        YYTextView r2 = this.k;
        if (r2 == null) goto L12;
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
    L13:
        Intrinsics.f(r3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) r3;
        ((ViewGroup.MarginLayoutParams) r5).height = r4;
        YYTextView r6 = this.k;
        if (r6 == null) goto L19;
        r6.setLayoutParams(r5);
        return;
    L19:
        return;
    L12:
        r3 = null;
        goto L13
    L18:
        return;
    L5:
        if (r0.La() != 1) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void Lb(@NotNull com.yy.hiyo.dyres.inner.d r2) {
        Intrinsics.checkNotNullParameter(r2, "dResource");
        GiftBoxView r0 = this.j;
        if (r0 == null) goto L6;
        r0.Lb(r2);
        return;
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
    public void T1(int r2, int r3) {
        View r0 = this.l;
        if (r0 == null) goto L5;
        r0.setBackgroundResource(r2);
    L5:
        View r4 = this.l;
        if (r4 == null) goto L8;
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
    L9:
        if (r5 == null) goto L13;
        r5.height = w0.d(r3);
        return;
    L13:
        return;
    L8:
        r5 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public boolean U3() {
        return com.yy.hiyo.channel.component.bottombar.f.a.k(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void U4(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        YYTextView r0 = this.o;
        if (r0 == null) goto L7;
        r0.setText(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void Wb() {
        com.yy.hiyo.channel.component.bottombar.f.a.E(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void X4(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.l(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void b4(int r6, @Nullable List<? extends ActivityAction> r7) {
        if (r7 != null) goto L7;
        ActViewPageContainer r8 = this.p;
        if (r8 == null) goto L56;
        k.E(r8);
        return;
    L56:
        return;
    L7:
        if (r6 != 0) goto L9;
        ActViewPageContainer r9 = this.p;
        if (r9 == null) goto L58;
        k.E(r9);
        return;
    L58:
        return;
    L9:
        if (r6 != 1) goto L59;
        ActViewPageContainer r10 = this.p;
        if (r10 == null) goto L14;
        k.Y(r10);
    L14:
        ActViewPageContainer r11 = this.p;
        if (r11 == null) goto L17;
        r11.w3(r7, this.r);
    L17:
        Iterator<T> r12 = r7.iterator();
    L18:
        int r2 = 0;
        if (r12.hasNext() == false) goto L26;
        Object r1 = r12.next();
        if (((ActivityAction) r1).countdownRemainSeconds <= 0) goto L23;
        boolean r3 = true;
    L24:
        if (r3 == false) goto L18;
    L27:
        ActivityAction r4 = (ActivityAction) r1;
        ActViewPageContainer r13 = this.p;
        if (r13 == null) goto L41;
        ViewGroup.LayoutParams r5 = r13.getLayoutParams();
        if (r5 == null) goto L40;
        LinearLayout.LayoutParams r14 = (LinearLayout.LayoutParams) r5;
        if (r4 == null) goto L34;
        int r15 = com.yy.appbase.f.e;
    L35:
        r14.width = r15 + com.yy.appbase.f.B;
        if (r7.size() <= 1) goto L38;
        r2 = com.yy.appbase.f.E;
    L38:
        r14.topMargin = r2;
        r13.setLayoutParams(r14);
        goto L41
    L34:
        r15 = com.yy.appbase.f.d;
        goto L35
    L40:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    L41:
        StringBuilder r16 = new StringBuilder();
        Iterator<T> r17 = r7.iterator();
    L43:
        if (r17.hasNext() == false) goto L45;
        r16.append(((ActivityAction) r17.next()).id);
        r16.append("#");
        goto L43
    L45:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "dynamic_resource_location_show").p("active_id", r16.toString()));
        return;
    L23:
        r3 = false;
        goto L24
    L26:
        r1 = null;
        goto L27
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void db(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.V(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void e5(boolean r2) {
        if (r2 == false) goto L7;
        View r3 = this.m;
        if (r3 == null) goto L6;
        k.Y(r3);
    L6:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.E2("9");
        return;
    L7:
        View r4 = this.m;
        if (r4 == null) goto L12;
        k.E(r4);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        com.yy.weight.bubble.g r0 = this.v;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        this.v = null;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void f1(boolean r2) {
        if (r2 == false) goto L8;
        YYLinearLayout r3 = this.d;
        if (r3 == null) goto L9;
        r3.setVisibility(8);
        return;
    L9:
        return;
    }

    @Nullable
    public final View getAddView() {
        return this.g;
    }

    @Nullable
    public View getDressUpPageEntrance() {
        return com.yy.hiyo.channel.component.bottombar.f.a.b(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.param.c getDressUpParam() {
        return null;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.param.c getDynamicParam() {
        ActViewPageContainer r0 = this.p;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getDynamicParam();
    }

    @Nullable
    public View getGameView() {
        return com.yy.hiyo.channel.component.bottombar.f.a.c(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public View getGiftBox() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @NotNull
    public com.yy.hiyo.wallet.base.revenue.gift.param.c getGiftButtonParam() {
        GiftBoxView r0 = this.j;
        Intrinsics.e(r0);
        com.yy.hiyo.wallet.base.revenue.gift.param.c r1 = r0.getGiftAnimDesParam();
        Intrinsics.checkNotNullExpressionValue(r1, "giftView!!.giftAnimDesParam");
        return r1;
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

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public int getMicAbsoluteXPosition() {
        return 0;
    }

    public int getMicLevel() {
        return 0;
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

    public final int getRecordViewType() {
        return this.x;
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
        return Integer.valueOf(this.w);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public int getViewVisible() {
        return com.yy.hiyo.channel.component.bottombar.f.a.h(this);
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

    @Override // com.yy.hiyo.channel.component.bottombar.c
    public void i2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (this.i != null) goto L5;
        return;
    L5:
        if (p1.E(r3) == false) goto L9;
        YYTextView r4 = this.i;
        if (r4 == null) goto L15;
        r4.setText(R.string.tips_input_hint);
        return;
    L15:
        return;
    L9:
        YYTextView r0 = this.i;
        if (r0 == null) goto L17;
        r0.setText(EmojiManager.INSTANCE.getExpressionString(r3).toString());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void ib(@Nullable ActivityAction r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.T(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void j1(boolean r2) {
        if (r2 == false) goto L10;
        RecycleImageView r3 = this.n;
        if (r3 == null) goto L6;
        r3.setImageResource(R.drawable.icon_input_video);
    L6:
        YYTextView r4 = this.o;
        if (r4 == null) goto L9;
        r4.setTextColor(x0.b(R.color.color_0b0505));
    L9:
        com.yy.weight.press.c.b(this.m);
        return;
    L10:
        RecycleImageView r5 = this.n;
        if (r5 == null) goto L13;
        r5.setImageResource(R.drawable.icon_input_video_disable);
    L13:
        YYTextView r6 = this.o;
        if (r6 == null) goto L16;
        r6.setTextColor(x0.b(R.color.color_cccccc));
    L16:
        com.yy.weight.press.c.a(this.m);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void l2(@NotNull BubbleNotify r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.G(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void l8() {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void m1(@Nullable String r7, long r8, long r10) {
        GiftBoxView r0 = this.j;
        if (r0 == null) goto L6;
        r0.o0(r7, r8, r10);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void n8(@Nullable List<String> r1, @Nullable List<String> r2, int r3, int r4) {
        com.yy.hiyo.channel.component.bottombar.f.a.F(this, r1, r2, r3, r4);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "v");
        int r4 = r3.getId();
        boolean r0 = true;
        if (r4 != R.id.iv_add) goto L8;
        d0 r5 = this.r;
        if (r5 == null) goto L47;
        r5.C(1);
        return;
    L47:
        return;
    L8:
        if (r4 != R.id.gift_box) goto L16;
        d0 r6 = this.r;
        if (r6 == null) goto L12;
        r6.r();
    L12:
        GiftBoxView r7 = this.j;
        if (r7 == null) goto L49;
        r7.b0();
        return;
    L49:
        return;
    L16:
        if (r4 != R.id.tv_as_et) goto L19;
    L22:
        if (r0 == false) goto L27;
        d0 r8 = this.r;
        if (r8 == null) goto L51;
        r8.l();
        return;
    L51:
        return;
    L27:
        if (r4 != R.id.iv_face) goto L32;
        d0 r9 = this.r;
        if (r9 == null) goto L53;
        r9.f();
        return;
    L53:
        return;
    L32:
        if (r4 != R.id.join_layout) goto L37;
        d0 r10 = this.r;
        if (r10 == null) goto L55;
        r10.d();
        return;
    L55:
        return;
    L37:
        if (r4 != R.id.iv_effect) goto L42;
        d0 r11 = this.r;
        if (r11 == null) goto L57;
        r11.o();
        return;
    L57:
        return;
    L42:
        if (r4 != R.id.iv_closeVideo) goto L59;
        d0 r12 = this.r;
        if (r12 == null) goto L60;
        r12.n();
        return;
    L60:
        return;
    L59:
        return;
    L19:
        if (r4 == R.id.iv_speak) goto L22;
        r0 = false;
        goto L22
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        GiftBoxView r0 = this.j;
        if (r0 == null) goto L5;
        r0.m0();
    L5:
        com.yy.weight.bubble.g r1 = this.v;
        if (r1 == null) goto L8;
        r1.dismiss();
    L8:
        this.v = null;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void onPause() {
        GiftBoxView r0 = this.j;
        if (r0 == null) goto L5;
        r0.onPause();
    L5:
        ActViewPageContainer r1 = this.p;
        if (r1 == null) goto L9;
        r1.onPause();
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void onResume() {
        GiftBoxView r0 = this.j;
        if (r0 == null) goto L5;
        r0.onResume();
    L5:
        ActViewPageContainer r1 = this.p;
        if (r1 == null) goto L9;
        r1.onResume();
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void pb(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "filterList");
        GiftBoxView r0 = this.j;
        if (r0 == null) goto L6;
        r0.pb(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void q1(int r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        YYTextView r3 = this.i;
        if (r3 == null) goto L7;
        r3.setText(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void q3(int r1, boolean r2) {
        RecycleImageView r3 = this.g;
        if (r3 == null) goto L5;
        r3.setBackgroundResource(r1);
    L5:
        RecycleImageView r4 = this.s;
        if (r4 == null) goto L8;
        r4.setBackgroundResource(r1);
    L8:
        RecycleImageView r5 = this.t;
        if (r5 == null) goto L11;
        r5.setBackgroundResource(r1);
    L11:
        RecycleImageView r6 = this.u;
        if (r6 == null) goto L15;
        r6.setBackgroundResource(r1);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void q5(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.U(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setAddBtnIconRes(@DrawableRes int r2) {
        RecycleImageView r0 = this.g;
        if (r0 == null) goto L6;
        r0.setImageResource(r2);
        return;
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
    public void setBgColor(int r2) {
        YYLinearLayout r0 = this.d;
        if (r0 == null) goto L6;
        r0.setBackgroundResource(r2);
        return;
    }

    public void setBigFace(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setCameraShare(int r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.s(this, r1);
    }

    public final void setCloseVideoBtnVisible(boolean r3) {
        if (r3 == false) goto L8;
        RecycleImageView r4 = this.u;
        if (r4 == null) goto L7;
        r4.setVisibility(0);
    L7:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "close_videoin_show"));
        return;
    L8:
        RecycleImageView r5 = this.u;
        if (r5 == null) goto L14;
        r5.setVisibility(4);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setFaceView(int r2) {
        boolean r0 = true;
        if (r2 == 0) goto L10;
        if (r2 != 1) goto L15;
        RecycleImageView r3 = this.h;
        if (r3 == null) goto L16;
        r0 = false;
    L13:
        r3.setEnabled(r0);
        return;
    L16:
        return;
    L15:
        return;
    L10:
        r3 = this.h;
        if (r3 != null) goto L13;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setGiftRedDot(boolean r2) {
        GiftBoxView r0 = this.j;
        if (r0 == null) goto L6;
        r0.setGiftRedDot(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setImRedDot(int r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.t(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setInputView(int r4) {
        if (r4 != 0) goto L5;
        View r5 = this.l;
        if (r5 == null) goto L27;
        r5.setVisibility(8);
    L27:
        RecycleImageView r6 = this.g;
        if (r6 == null) goto L31;
        r6.setVisibility(0);
    L31:
        RecycleImageView r7 = this.s;
        if (r7 == null) goto L35;
        r7.setVisibility(0);
    L35:
        RecycleImageView r8 = this.t;
        if (r8 == null) goto L43;
        r8.setVisibility(0);
        return;
    L43:
        return;
    L5:
        if (r4 != 1) goto L41;
        View r9 = this.l;
        if (r9 == null) goto L11;
        r9.setVisibility(0);
    L11:
        RecycleImageView r10 = this.g;
        if (r10 == null) goto L15;
        r10.setVisibility(8);
    L15:
        RecycleImageView r11 = this.s;
        if (r11 == null) goto L19;
        r11.setVisibility(8);
    L19:
        RecycleImageView r12 = this.t;
        if (r12 == null) goto L42;
        r12.setVisibility(8);
        return;
    L42:
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setMicView(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setOnViewClickListener(@NotNull d0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.r = r2;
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
        this.q = (BottomPresenter) r2;
        s3();
        BottomPresenter r3 = this.q;
        if (r3 == null) goto L5;
        r3.di(this);
    L5:
        BottomPresenter r4 = this.q;
        if (r4 == null) goto L9;
        r4.Si();
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.component.bottombar.e) r1);
    }

    public void setRecordView(int r1) {
    }

    public final void setRecordViewType(int r1) {
        this.x = r1;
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
        this.w = r1;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setViewVisible(boolean r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.B(this, r1);
    }

    public final void t3() {
        if (getMultiVideoSp().getBoolean("mask_tip", true) == false) goto L6;
        View r0 = View.inflate(getContext(), R.layout.dialog_channel_common_guide, null);
        r0.setBackgroundColor(x0.b(R.color.white));
        BubbleTextView r3 = (BubbleTextView) r0.findViewById(R.id.create_bubble_tv);
        r3.setText(x0.k(R.string.tips_change_mask));
        r3.setFillColor(x0.b(R.color.white));
        r3.setTextColor(x0.b(R.color.color_333333));
        r3.setCornerRadius(w0.d(5.0f));
        r3.setGravity(8388611);
        r3.setTextAlignment(5);
        com.yy.weight.bubble.g r2 = new com.yy.weight.bubble.g(r0, r3);
        this.v = r2;
        r2.r(this.g, BubbleStyle.ArrowDirection.Down, 0);
        SharedPreferences.Editor r1 = getMultiVideoSp().edit();
        Intrinsics.checkNotNullExpressionValue(r1, "editor");
        r1.putBoolean("mask_tip", false);
        r1.apply();
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void u1(@NotNull String r1) {
        com.yy.hiyo.channel.component.bottombar.f.a.H(this, r1);
    }

    public final boolean u3() {
        RecycleImageView r0 = this.u;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L9;
        return true;
    L9:
        return false;
    }

    public final void v3() {
        View r0 = View.inflate(getContext(), R.layout.dialog_channel_common_guide, null);
        r0.setBackgroundColor(x0.b(R.color.white));
        BubbleTextView r2 = (BubbleTextView) r0.findViewById(R.id.create_bubble_tv);
        r2.setText(x0.k(R.string.tips_close_anchor_video));
        r2.setFillColor(x0.b(R.color.white));
        r2.setTextColor(x0.b(R.color.color_333333));
        r2.setCornerRadius(w0.d(5.0f));
        r2.setGravity(8388611);
        r2.setTextAlignment(5);
        com.yy.weight.bubble.g r1 = new com.yy.weight.bubble.g(r0, r2);
        this.v = r1;
        r1.r(this.u, BubbleStyle.ArrowDirection.Down, 0);
    }
}
