package com.yy.hiyo.channel.component.bottombar.v2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import biz.UserInfo;
import com.bumptech.glide.load.DataSource;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.l0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.p1;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.component.bottombar.BottomMvp$MicType;
import com.yy.hiyo.channel.component.bottombar.BottomMvp$Type;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.d0;
import com.yy.hiyo.channel.component.bottombar.v2.widget.ActViewPageContainer;
import com.yy.hiyo.channel.component.tag.LinkTagPresenter;
import com.yy.hiyo.channel.pk.MatchingTipView;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.giftbox.GiftBoxView;
import com.yy.weight.RoundFrameLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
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
public final class BottomViewV2 extends YYConstraintLayout implements y, com.yy.hiyo.channel.component.bottombar.c, View.OnClickListener, com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    @NotNull
    public static final b i0 = null;
    private static final long j0 = 0;

    @Nullable
    private GiftBoxView A;

    @Nullable
    private YYTextView B;

    @Nullable
    private View C;

    @NotNull
    private YYView D;

    @NotNull
    private View E;

    @NotNull
    private View F;

    @NotNull
    private YYTextView G;

    @NotNull
    private RoundFrameLayout H;

    @NotNull
    private RecycleImageView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private ProgressBar f935J;

    @NotNull
    private RecycleImageView K;

    @NotNull
    private YYConstraintLayout L;

    @NotNull
    private YYTextView M;

    @NotNull
    private RecycleImageView N;

    @NotNull
    private CircleImageView O;

    @Nullable
    private Runnable P;

    @Nullable
    private AnimatorSet Q;
    private int R;

    @Nullable
    private BottomPresenter S;

    @Nullable
    private d0 T;

    @NotNull
    private ActViewPageContainer U;

    @NotNull
    private MatchingTipView V;
    private boolean W;
    private boolean a0;

    @Nullable
    private RecycleImageView b0;

    @NotNull
    private Map<Integer, PopupWindow> c0;

    @NotNull
    private YYLinearLayout d;

    @Nullable
    private Runnable d0;
    private int e0;

    @Nullable
    private YYLinearLayout f;
    private int f0;

    @NotNull
    private RecycleImageView g;
    private int g0;

    @NotNull
    private RecycleImageView h;
    private int h0;

    @NotNull
    private YYFrameLayout i;

    @NotNull
    private YYTextView j;

    @NotNull
    private View k;

    @Nullable
    private RecycleImageView l;

    @NotNull
    private RecycleImageView m;

    @NotNull
    private RecycleImageView n;

    @NotNull
    private RecycleImageView o;

    @NotNull
    private RecycleImageView p;

    @NotNull
    private RecycleImageView q;

    @NotNull
    private RecycleImageView r;

    @NotNull
    private RecycleImageView s;

    @NotNull
    private ViewGroup t;

    @NotNull
    private View u;

    @NotNull
    private YYTextView v;

    @Nullable
    private RecycleImageView w;

    @Nullable
    private RecycleImageView x;

    @Nullable
    private ViewGroup y;

    @Nullable
    private YYTextView z;

    public static final class a implements Function0<Unit> {
        final /* synthetic */ BottomViewV2 a;

        a(BottomViewV2 r1) {
            this.a = r1;
        }

        public void a() {
            BottomPresenter r0 = BottomViewV2.Q3(this.a);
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

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.base.imageloader.g.f {
        final /* synthetic */ BottomViewV2 a;

        c(BottomViewV2 r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            BottomViewV2 r3 = this.a;
            BottomViewV2.T3(r3, BottomViewV2.R3(r3));
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public static final class d extends ClickableSpan {
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h a;
        final /* synthetic */ BottomViewV2 b;

        d(com.yy.framework.core.ui.dialog.frame.h r1, BottomViewV2 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "widget");
            this.a.a();
            BottomPresenter r3 = BottomViewV2.Q3(this.b);
            if (r3 == null) goto L11;
            LinkTagPresenter r4 = (LinkTagPresenter) r3.getPresenter(LinkTagPresenter.class);
            if (r4 == null) goto L12;
            BottomPresenter r0 = BottomViewV2.Q3(this.b);
            Intrinsics.e(r0);
            String r1 = r0.getChannel().w3().a().tagInfo.getTagId();
            if (r1 != null) goto L9;
            r1 = "";
        L9:
            r4.rf(r1);
            return;
        L12:
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint r2) {
            Intrinsics.checkNotNullParameter(r2, "ds");
            r2.setColor(r2.linkColor);
            r2.setUnderlineText(false);
        }
    }

    public static final class e implements l0 {
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h a;

        e(com.yy.framework.core.ui.dialog.frame.h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.l0
        public void onOk() {
            this.a.a();
        }
    }

    @SourceDebugExtension
    public static final class f implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;

        public f(View r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            this.a.removeOnAttachStateChangeListener(this);
            com.yy.weight.extensions.k.E(r2);
        }
    }

    static {
        i0 = new b(null);
        j0 = 300;
    }

    public BottomViewV2(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.R = -1;
        this.c0 = new LinkedHashMap();
        this.e0 = 1;
        View.inflate(r2, R.layout.layout_channel_bottom_channel_v2, this);
        View r3 = findViewById(R.id.ll_root);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.ll_root)");
        this.d = (YYLinearLayout) r3;
        this.f = (YYLinearLayout) findViewById(R.id.ll_icon_root);
        View r4 = findViewById(R.id.iv_arrow);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.iv_arrow)");
        this.g = (RecycleImageView) r4;
        View r5 = findViewById(R.id.iv_add);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.iv_add)");
        this.h = (RecycleImageView) r5;
        View r6 = findViewById(R.id.add_container);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.add_container)");
        this.i = (YYFrameLayout) r6;
        View r7 = findViewById(R.id.tv_add_red_count);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.tv_add_red_count)");
        this.j = (YYTextView) r7;
        this.l = (RecycleImageView) findViewById(R.id.iv_face);
        View r8 = findViewById(R.id.iv_mic);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.iv_mic)");
        this.m = (RecycleImageView) r8;
        View r9 = findViewById(R.id.iv_voice_up_mic);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.iv_voice_up_mic)");
        this.n = (RecycleImageView) r9;
        View r10 = findViewById(R.id.iv_voice_up_wait_mic);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.iv_voice_up_wait_mic)");
        this.o = (RecycleImageView) r10;
        View r11 = findViewById(R.id.iv_pk);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.iv_pk)");
        this.p = (RecycleImageView) r11;
        this.w = (RecycleImageView) findViewById(R.id.iv_plugin);
        this.x = (RecycleImageView) findViewById(R.id.toolsActIcon);
        this.y = (ViewGroup) findViewById(R.id.plugin_container);
        View r12 = findViewById(R.id.iv_input_entrance);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.iv_input_entrance)");
        this.q = (RecycleImageView) r12;
        View r13 = findViewById(R.id.iv_panel_show_input);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.iv_panel_show_input)");
        this.r = (RecycleImageView) r13;
        View r14 = findViewById(R.id.iv_im);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.iv_im)");
        this.s = (RecycleImageView) r14;
        View r15 = findViewById(R.id.im_container);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.im_container)");
        this.t = (ViewGroup) r15;
        View r16 = findViewById(R.id.im_red);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.im_red)");
        this.u = r16;
        View r17 = findViewById(R.id.tv_im_red_count);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.tv_im_red_count)");
        this.v = (YYTextView) r17;
        GiftBoxView r18 = (GiftBoxView) findViewById(R.id.gift_box);
        this.A = r18;
        if (r18 == null) goto L5;
        r18.Z();
    L5:
        this.z = (YYTextView) findViewById(R.id.tv_as_et);
        this.B = (YYTextView) findViewById(R.id.tv_bottom_support);
        View r19 = findViewById(R.id.view_plugin_red);
        Intrinsics.checkNotNullExpressionValue(r19, "findViewById(R.id.view_plugin_red)");
        this.D = (YYView) r19;
        View r20 = findViewById(R.id.iv_record);
        Intrinsics.checkNotNullExpressionValue(r20, "findViewById(R.id.iv_record)");
        this.E = r20;
        View r21 = findViewById(R.id.activityImageLayout);
        Intrinsics.checkNotNullExpressionValue(r21, "findViewById(R.id.activityImageLayout)");
        this.U = (ActViewPageContainer) r21;
        View r22 = findViewById(R.id.pkMatchingLayout);
        Intrinsics.checkNotNullExpressionValue(r22, "findViewById(R.id.pkMatchingLayout)");
        this.V = (MatchingTipView) r22;
        View r23 = findViewById(R.id.iv_share);
        Intrinsics.checkNotNullExpressionValue(r23, "findViewById(R.id.iv_share)");
        this.F = r23;
        View r24 = findViewById(R.id.view_add_red);
        Intrinsics.checkNotNullExpressionValue(r24, "findViewById(R.id.view_add_red)");
        this.k = r24;
        this.C = findViewById(R.id.bg_input);
        View r25 = findViewById(R.id.guestJoinTv);
        Intrinsics.checkNotNullExpressionValue(r25, "findViewById(R.id.guestJoinTv)");
        this.G = (YYTextView) r25;
        View r26 = findViewById(R.id.gameEntryContainer);
        Intrinsics.checkNotNullExpressionValue(r26, "findViewById(R.id.gameEntryContainer)");
        this.H = (RoundFrameLayout) r26;
        View r27 = findViewById(R.id.gameEntry);
        Intrinsics.checkNotNullExpressionValue(r27, "findViewById(R.id.gameEntry)");
        this.I = (RecycleImageView) r27;
        View r28 = findViewById(R.id.gameEntryLoading);
        Intrinsics.checkNotNullExpressionValue(r28, "findViewById(R.id.gameEntryLoading)");
        this.f935J = (ProgressBar) r28;
        View r29 = findViewById(R.id.iv_game_card);
        Intrinsics.checkNotNullExpressionValue(r29, "findViewById(R.id.iv_game_card)");
        this.K = (RecycleImageView) r29;
        View r30 = findViewById(R.id.waiting_mic_container);
        Intrinsics.checkNotNullExpressionValue(r30, "findViewById(R.id.waiting_mic_container)");
        this.L = (YYConstraintLayout) r30;
        View r31 = findViewById(R.id.v_waiting_mic_red);
        Intrinsics.checkNotNullExpressionValue(r31, "findViewById(R.id.v_waiting_mic_red)");
        this.M = (YYTextView) r31;
        View r32 = findViewById(R.id.iv_waiting_mic_def);
        Intrinsics.checkNotNullExpressionValue(r32, "findViewById(R.id.iv_waiting_mic_def)");
        this.N = (RecycleImageView) r32;
        View r33 = findViewById(R.id.iv_waiting_mic_user);
        Intrinsics.checkNotNullExpressionValue(r33, "findViewById(R.id.iv_waiting_mic_user)");
        this.O = (CircleImageView) r33;
        com.yy.weight.extensions.k.H(this.M);
        this.U.setMCountdownCompleteCallback(new a(this));
        d4();
    }

    private final void A4() {
        T4(new BottomViewV2$showBubbleWindow$1(this));
    }

    public static /* synthetic */ void B3(PopupWindow r0) {
        M4(r0);
    }

    public static /* synthetic */ void C3(BottomViewV2 r0, View r1) {
        v4(r0, r1);
    }

    private static final void C4(com.yy.weight.bubble.g r1) {
        Intrinsics.checkNotNullParameter(r1, "$popupWindow");
        r1.dismiss();
    }

    public static /* synthetic */ void D3(com.yy.hiyo.channel.component.textgroup.gameplay.l r0, GameInfo r1, PopupWindow r2, View r3) {
        L4(r0, r1, r2, r3);
    }

    private final void E4() {
        View r0 = View.inflate(getContext(), R.layout.dialog_channel_voicefilter_guide, null);
        View r1 = r0.findViewById(R.id.create_bubble_tv);
        Intrinsics.checkNotNullExpressionValue(r1, "createBubbleView.findVie…Id(R.id.create_bubble_tv)");
        BubbleTextView r2 = (BubbleTextView) r1;
        r2.setText(x0.k(R.string.title_close_voice_filter_guide_tips));
        r2.setFillColor(com.yy.base.utils.i.e("#e6000000"));
        r2.setCornerRadius(w0.d(3.0f));
        final com.yy.weight.bubble.g r3 = new com.yy.weight.bubble.g(r0, r2);
        r3.r(this.m, BubbleStyle.ArrowDirection.Down, w0.d(5.0f));
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.component.bottombar.v2.e(r3), 5000);
    }

    private static final void G4(com.yy.weight.bubble.g r1) {
        Intrinsics.checkNotNullParameter(r1, "$bubbleWindow");
        r1.dismiss();
    }

    public static /* synthetic */ void H3(com.yy.weight.bubble.g r0) {
        G4(r0);
    }

    private final void H4(boolean r5) {
        if (r5 == false) goto L5;
        ObjectAnimator r6 = com.yy.base.ani.g.a(this.f, View.TRANSLATION_X, new float[]{0.0f});
        r6.setDuration(j0);
        DecelerateInterpolator r0 = new DecelerateInterpolator();
    L6:
        r6.setInterpolator(r0);
        r6.start();
        return;
    L5:
        YYLinearLayout r7 = this.f;
        Intrinsics.e(r7);
        int r8 = r7.getWidth() - this.g.getWidth();
        YYLinearLayout r2 = this.f;
        Intrinsics.e(r2);
        r6 = com.yy.base.ani.g.a(this.f, View.TRANSLATION_X, new float[]{r8 - r2.getPaddingLeft()});
        r6.setDuration(j0);
        r0 = new DecelerateInterpolator();
        goto L6
    }

    public static /* synthetic */ void J3(Function1 r0, BottomViewV2 r1, MyChannelControlConfig r2) {
        Y4(r0, r1, r2);
    }

    public static /* synthetic */ boolean K3(BottomViewV2 r0, View r1) {
        return Y3(r0, r1);
    }

    private static final void K4(BottomViewV2 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.U.onResume();
        if (r2.c0.containsKey(2) == false) goto L6;
        r2.c0.remove(2);
        return;
    }

    public static /* synthetic */ void L3(BottomViewV2 r0, String r1) {
        i4(r0, r1);
    }

    private static final void L4(com.yy.hiyo.channel.component.textgroup.gameplay.l r0, GameInfo r1, PopupWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "$launchCallback");
        Intrinsics.checkNotNullParameter(r1, "$gameInfo");
        Intrinsics.checkNotNullParameter(r2, "$popupWindow");
        r0.a(r1.gid, null);
        r2.dismiss();
    }

    public static /* synthetic */ void M3(BottomViewV2 r0, PopupWindow r1, View r2) {
        O4(r0, r1, r2);
    }

    private static final void M4(PopupWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "$popupWindow");
        r1.dismiss();
    }

    public static /* synthetic */ void N3(BottomViewV2 r0) {
        h5(r0);
    }

    public static /* synthetic */ void O3(BottomViewV2 r0) {
        y4(r0);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.yy.hiyo.mvp.base.h] */
    private static final void O4(BottomViewV2 r3, PopupWindow r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$popupWindow");
        BottomPresenter r6 = r3.S;
        if (r6 == null) goto L7;
        Intrinsics.e(r6);
        if (((com.yy.hiyo.channel.cbase.context.c) r6.getMvpContext()).isDestroy() == true) goto L7;
        com.yy.hiyo.im.d r7 = (com.yy.hiyo.im.d) ServiceManagerProxy.getService(com.yy.hiyo.im.d.class);
        BottomPresenter r1 = r3.S;
        Intrinsics.e(r1);
        com.yy.hiyo.im.s r0 = new com.yy.hiyo.im.s((com.yy.hiyo.channel.cbase.context.c) r1.getMvpContext());
        r0.d("4");
        r7.Tx(r0);
        BottomPresenter r8 = r3.S;
        Intrinsics.e(r8);
        BottomPresenter r9 = (BottomPresenter) r8.getMvpContext().getPresenter(BottomPresenter.class);
        com.yy.hiyo.channel.cbase.channelhiido.a r10 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        r10.g2(r9.uh(), r9.eg(), "4");
        r10.e2(r9.uh(), r9.eg(), "4");
    L7:
        r4.dismiss();
    }

    public static final /* synthetic */ boolean P3(BottomViewV2 r0) {
        return r0.V3();
    }

    public static final /* synthetic */ BottomPresenter Q3(BottomViewV2 r0) {
        return r0.S;
    }

    public static final /* synthetic */ int R3(BottomViewV2 r0) {
        return r0.e0;
    }

    private static final void R4(BottomViewV2 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.c0.remove(1);
        r2.b0 = null;
    }

    public static final /* synthetic */ void S3(BottomViewV2 r0, View r1, BubbleNotify r2) {
        r0.j4(r1, r2);
    }

    private static final void S4(PopupWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "$popupWindow");
        r1.dismiss();
    }

    public static final /* synthetic */ void T3(BottomViewV2 r0, int r1) {
        r0.d5(r1);
    }

    private final void T4(final Function1<? super Boolean, Unit> r3) {
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).SJ(new com.yy.hiyo.channel.component.bottombar.v2.d(r3, this));
    }

    private final boolean V3() {
        BottomPresenter r0 = this.S;
        if (r0 == null) goto L16;
        e0 r1 = r0.getChannel();
        if (r1 != null) goto L7;
        return false;
    L7:
        if (r1.t3().O(com.yy.appbase.account.b.n()) == true) goto L11;
        if (r1.t3().N() == true) goto L11;
        return false;
    L11:
        if (r1.x().z0() == true) goto L13;
        return false;
    L13:
        if (d1.g("key_new_roomui_tool_guide", false) == true) goto L20;
        return true;
    L20:
        return false;
    L16:
        return false;
    }

    private final Pair<View, BubbleTextView> W3(String r4) {
        View r0 = View.inflate(getContext(), R.layout.dialog_channel_common_guide, null);
        BubbleTextView r1 = (BubbleTextView) r0.findViewById(R.id.create_bubble_tv);
        r1.setText(r4);
        r1.setFillColor(x0.b(R.color.color_E6FFFFFF));
        r1.setTextColor(x0.b(R.color.color_black));
        r1.setCornerRadius(w0.d(5.0f));
        return new Pair(r0, r1);
    }

    private final void X3() {
        boolean r3 = true;
        com.yy.weight.press.c.e(new View[]{this.g, this.h, this.l, this.m, this.p, this.w, this.z, this.t, this.r});
        this.g.setOnClickListener(this);
        this.h.setOnClickListener(this);
        RecycleImageView r0 = this.l;
        Intrinsics.e(r0);
        r0.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.o.setOnClickListener(this);
        ((YYLinearLayout) findViewById(R.id.ll_pk)).setOnClickListener(this);
        RecycleImageView r1 = this.w;
        Intrinsics.e(r1);
        r1.setOnClickListener(this);
        YYTextView r2 = this.z;
        Intrinsics.e(r2);
        r2.setOnClickListener(this);
        this.q.setOnClickListener(this);
        this.r.setOnClickListener(this);
        RecycleImageView r4 = this.x;
        if (r4 == null) goto L5;
        r4.setOnClickListener(this);
    L5:
        this.t.setOnClickListener(this);
        GiftBoxView r5 = this.A;
        Intrinsics.e(r5);
        r5.setOnClickListener(this);
        if (a4() == false) goto L8;
        com.yy.weight.extensions.k.E(this.U);
    L8:
        ChannelInfo r6 = getChanelInfo();
        if (r6 != null) goto L11;
    L13:
        r3 = false;
    L14:
        if (r3 == false) goto L18;
        ViewGroup r7 = this.y;
        if (r7 == null) goto L18;
        com.yy.weight.extensions.k.E(r7);
    L18:
        this.H.setOnClickListener(this);
        this.m.setOnLongClickListener(new g(this));
        this.G.setOnClickListener(this);
        Drawable r8 = this.m.getDrawable();
        if (r8 == null) goto L22;
        r8.setLevel(2);
    L22:
        this.R = 2;
        this.g.setSelected(false);
        this.K.setOnClickListener(this);
        this.L.setOnClickListener(this);
        GiftBoxView r9 = this.A;
        if (r9 == null) goto L25;
        r9.k0();
    L25:
        g5();
        return;
    L11:
        if (r6.isAmongUs() != true) goto L13;
        goto L13
    }

    private static final boolean Y3(BottomViewV2 r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.S == null) goto L17;
        Drawable r5 = r3.m.getDrawable();
        boolean r1 = false;
        if (r5 != null) goto L7;
    L9:
        if (r1 == true) goto L14;
        BottomPresenter r6 = r3.S;
        Intrinsics.e(r6);
        if (r6.getChannel().f3().a().isSupportVoiceFilter == false) goto L17;
        if (r3.m.getDrawable().getLevel() != 1) goto L17;
    L14:
        d0 r7 = r3.T;
        if (r7 == null) goto L17;
        r7.z();
        goto L17
    L7:
        if (r5.getLevel() != 3) goto L9;
        r1 = true;
    L17:
        return true;
    }

    private static final void Y4(Function1 r2, BottomViewV2 r3, MyChannelControlConfig r4) {
        Intrinsics.checkNotNullParameter(r2, "$callback");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        boolean r0 = true;
        if (r4.canScreenLive == false) goto L26;
        BottomPresenter r5 = r3.S;
        Boolean r1 = null;
        if (r5 == null) goto L11;
        e0 r6 = r5.getChannel();
        if (r6 == null) goto L11;
        p1 r7 = r6.s3();
        if (r7 == null) goto L11;
        Boolean r8 = Boolean.valueOf(r7.Wc());
    L13:
        if (com.yy.appbase.extension.a.a(r8) == false) goto L26;
        BottomPresenter r9 = r3.S;
        if (r9 == null) goto L22;
        e0 r10 = r9.getChannel();
        if (r10 == null) goto L22;
        com.yy.hiyo.channel.base.service.d1 r11 = r10.t3();
        if (r11 == null) goto L22;
        r1 = Boolean.valueOf(r11.N());
    L22:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L26;
        if (d1.g("key_show_screen_live_guide", true) == false) goto L26;
    L27:
        r2.invoke(Boolean.valueOf(r0));
        return;
    L11:
        r8 = null;
    L26:
        r0 = false;
        goto L27
    }

    private final boolean a4() {
        ChannelInfo r0 = getChanelInfo();
        if (r0 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == true) goto L17;
        if (r0 != null) goto L11;
    L13:
        boolean r1 = false;
    L14:
        if (r1 == true) goto L17;
        return false;
    L11:
        if (r0.isAmongUsUser() != true) goto L13;
        r1 = true;
    L17:
        return true;
    L5:
        if (r0.isAmongUs() != true) goto L7;
        r3 = true;
        goto L8
    }

    private final void a5(View r6) {
        AnimatorSet r0 = this.Q;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isRunning());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L11;
        AnimatorSet r2 = this.Q;
        if (r2 == null) goto L11;
        r2.end();
    L11:
        ObjectAnimator r3 = com.yy.base.ani.g.b(r6, "scaleX", new float[]{0.9f, 1.0f, 0.9f, 1.0f});
        r3.setDuration(3000);
        ObjectAnimator r4 = com.yy.base.ani.g.b(r6, "scaleY", new float[]{0.9f, 1.0f, 0.9f, 1.0f});
        r4.setDuration(3000);
        AnimatorSet r5 = com.yy.base.ani.f.a();
        this.Q = r5;
        com.yy.base.ani.a.c(r5, r6, "");
        AnimatorSet r7 = this.Q;
        Intrinsics.e(r7);
        r7.setInterpolator(new DecelerateInterpolator());
        r7.playTogether(new Animator[]{r3, r4});
        r7.start();
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void c4() {
        Collection<PopupWindow> r0 = this.c0.values();
        this.c0.clear();
        if ((!r0.isEmpty()) == false) goto L8;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        ((PopupWindow) r1.next()).dismiss();
        goto L6
    L10:
        return;
    }

    private final void c5() {
        AnimatorSet r0 = this.Q;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isRunning());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L11;
        AnimatorSet r2 = this.Q;
        if (r2 == null) goto L11;
        r2.end();
    L11:
        this.Q = null;
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void d4() {
        com.yy.weight.extensions.k.E(this.g);
        com.yy.weight.extensions.k.E(this.k);
        com.yy.weight.extensions.k.E(this.r);
        com.yy.weight.extensions.k.E(this.H);
        com.yy.weight.extensions.k.E(this.f935J);
        com.yy.weight.extensions.k.E(this.m);
        com.yy.weight.extensions.k.E(this.n);
        com.yy.weight.extensions.k.E(this.o);
        com.yy.weight.extensions.k.E(this.D);
        com.yy.weight.extensions.k.E(this.p);
        com.yy.weight.extensions.k.E(this.E);
        com.yy.weight.extensions.k.E(this.V);
        com.yy.weight.extensions.k.E(this.G);
        com.yy.weight.extensions.k.E(this.t);
    }

    private final void d5(int r4) {
        setFaceIvSize(35);
        int r0 = R.drawable.bottombar_face_white;
        boolean r1 = true;
        if (r4 != 1) goto L5;
        RecycleImageView r5 = this.l;
        if (r5 == null) goto L41;
    L35:
        com.yy.weight.extensions.k.r(r5, r0);
        return;
    L41:
        return;
    L5:
        if (r4 != 2) goto L7;
        BottomPresenter r6 = this.S;
        if (r6 == null) goto L26;
        e0 r7 = r6.getChannel();
        if (r7 == null) goto L26;
        com.yy.hiyo.channel.base.service.y r8 = r7.x();
        if (r8 == null) goto L26;
        if (r8.z0() != true) goto L26;
    L27:
        r5 = this.l;
        if (r1 == false) goto L31;
        if (r5 == null) goto L39;
        r0 = R.drawable.bottombar_face_white2;
        goto L35
    L39:
        return;
    L31:
        if (r5 != null) goto L35;
        return;
    L26:
        r1 = false;
        goto L27
    L7:
        if (r4 != 3) goto L9;
        r5 = this.l;
        if (r5 != null) goto L35;
        return;
    L9:
        if (r4 != 4) goto L42;
        r5 = this.l;
        if (r5 == null) goto L37;
        r0 = R.drawable.bottombar_face_black;
        goto L35
    L37:
        return;
    }

    private final boolean e4() {
        String r0 = com.yy.appbase.account.b.v();
        if (kotlin.text.h.z("AE", r0, true) == false) goto L5;
        return true;
    L5:
        if (kotlin.text.h.z("VN", r0, true) == false) goto L7;
        return true;
    L7:
        if (kotlin.text.h.z("TH", r0, true) == false) goto L9;
        return true;
    L9:
        if (kotlin.text.h.z("SA", r0, true) == false) goto L11;
        return true;
    L11:
        if (kotlin.text.h.z("EG", r0, true) == false) goto L13;
        return true;
    L13:
        if (kotlin.text.h.z("BR", r0, true) == false) goto L15;
        return true;
    L15:
        if (kotlin.text.h.z("IN", r0, true) == false) goto L17;
        return true;
    L17:
        if (kotlin.text.h.z("ID", r0, true) == true) goto L28;
        return false;
    L28:
        return true;
    }

    private final void f4(BottomPresenter r4) {
        com.yy.base.logger.m.l("BottomView", "observeFaceIcon", new Object[0]);
        r4.kg().j(r4.mo770getLifeCycleOwner(), new q(this));
    }

    private final void f5() {
        View r0 = this.C;
        ViewGroup.LayoutParams r1 = null;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
    L7:
        if ((r2 instanceof LinearLayout.LayoutParams) == false) goto L12;
        ((ViewGroup.LayoutParams) ((LinearLayout.LayoutParams) r2)).height = w0.d(35.0f);
        View r3 = this.C;
        if (r3 == null) goto L12;
        r3.setLayoutParams(r2);
    L12:
        RecycleImageView r4 = this.l;
        if (r4 == null) goto L16;
        r1 = r4.getLayoutParams();
    L16:
        if ((r1 instanceof LinearLayout.LayoutParams) == false) goto L22;
        LinearLayout.LayoutParams r5 = (LinearLayout.LayoutParams) r1;
        ((ViewGroup.LayoutParams) r5).height = w0.d(35.0f);
        ((ViewGroup.LayoutParams) r5).width = w0.d(35.0f);
        r5.setMarginEnd(0);
        RecycleImageView r6 = this.l;
        if (r6 == null) goto L23;
        r6.setLayoutParams(r1);
        return;
    L23:
        return;
    L22:
        return;
    L5:
        r2 = null;
        goto L7
    }

    private final void g5() {
        BottomPresenter r0 = this.S;
        boolean r1 = true;
        if (r0 == null) goto L11;
        e0 r2 = r0.getChannel();
        if (r2 == null) goto L11;
        com.yy.hiyo.channel.base.service.y r3 = r2.x();
        if (r3 == null) goto L11;
        if (r3.z0() != true) goto L11;
    L12:
        RecycleImageView r4 = this.w;
        if (r1 == false) goto L16;
        if (r4 == null) goto L20;
        int r5 = R.drawable.icon_act_new_more;
    L18:
        r4.setImageResource(r5);
        return;
    L20:
        return;
    L16:
        if (r4 == null) goto L21;
        r5 = R.drawable.icon_act;
        goto L18
    L21:
        return;
    L11:
        r1 = false;
        goto L12
    }

    private final ChannelInfo getChanelInfo() {
        BottomPresenter r0 = this.S;
        if (r0 == null) goto L9;
        e0 r1 = r0.getChannel();
        if (r1 == null) goto L9;
        ChannelDetailInfo r2 = r1.t();
        if (r2 == null) goto L9;
        return r2.baseInfo;
    L9:
        return null;
    }

    private final int getMicDrawable() {
        BottomPresenter r0 = this.S;
        boolean r1 = true;
        if (r0 == null) goto L11;
        e0 r2 = r0.getChannel();
        if (r2 == null) goto L11;
        com.yy.hiyo.channel.base.service.y r3 = r2.x();
        if (r3 == null) goto L11;
        if (r3.z0() != true) goto L11;
    L12:
        if (r1 == false) goto L15;
        return R.drawable.bottombar_mic_white_v3;
    L15:
        return R.drawable.bottombar_mic_white_v2;
    L11:
        r1 = false;
        goto L12
    }

    public static /* synthetic */ void getRecordViewType$annotations() {
    }

    private static /* synthetic */ void getViewType$annotations() {
    }

    private static final void h5(BottomViewV2 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c5();
        com.yy.weight.extensions.k.Y(r1.N);
        com.yy.weight.extensions.k.E(r1.O);
        r1.P = null;
    }

    private static final void i4(BottomViewV2 r4, String r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("BottomView", "observeFaceIcon url " + r5, new Object[0]);
        if (r5 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        r4.d5(r4.e0);
        return;
    L11:
        RecycleImageView r1 = r4.l;
        if (r1 == null) goto L16;
        r4.setFaceIvSize(24);
        com.yy.base.imageloader.g.s0(r1, r5).g(false).v(new c(r4)).m();
        return;
    L16:
        return;
    L5:
        if (r5.length() == 0) goto L8;
        r0 = false;
        goto L9
    }

    private final void j4(View r4, final BubbleNotify r5) {
        BottomPresenter r0 = this.S;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        r4.setOnClickListener(new r(this, r5));
        PopupWindow r6 = this.c0.get(2);
        if ((r6 instanceof com.yy.weight.bubble.g) == false) goto L13;
        com.yy.weight.bubble.g r7 = (com.yy.weight.bubble.g) r6;
    L14:
        if (r7 == null) goto L17;
        r7.r(this.U, BubbleStyle.ArrowDirection.Down, com.yy.appbase.f.B);
        return;
    L17:
        return;
    L13:
        r7 = null;
        goto L14
    L5:
        if (r0.Rf() != true) goto L7;
        goto L7
    }

    private static final void l4(BottomViewV2 r0, BubbleNotify r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$bubbleNotify");
        PopupWindow r3 = r0.c0.get(2);
        if (r3 == null) goto L5;
        r3.dismiss();
    L5:
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L11;
        i0 r5 = (i0) r4.U(i0.class);
        if (r5 == null) goto L12;
        r5.nO(r1.url);
        return;
    L12:
        return;
    }

    private final void n4() {
        d0 r0 = this.T;
        if (r0 == null) goto L6;
        r0.q();
        return;
    }

    private final void o4() {
        d0 r0 = this.T;
        if (r0 == null) goto L6;
        r0.u();
        return;
    }

    private static final void p4(BottomViewV2 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.G.getVisibility() == 0) goto L6;
        r1.d.setVisibility(0);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.E2("9");
        return;
    }

    public static /* synthetic */ void r3(com.yy.weight.bubble.g r0) {
        C4(r0);
    }

    public static /* synthetic */ void s3(BottomViewV2 r0, View r1) {
        w4(r0, r1);
    }

    private final void setFaceIvSize(int r3) {
        RecycleImageView r0 = this.l;
        if (r0 == null) goto L11;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L12;
        float r4 = r3;
        r1.width = w0.d(r4);
        r1.height = w0.d(r4);
        RecycleImageView r5 = this.l;
        if (r5 == null) goto L13;
        r5.setLayoutParams(r1);
        return;
    L13:
        return;
    L12:
        return;
    }

    private final void setMoreBtnVisibility(int r3) {
        ViewGroup r0 = this.y;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == true) goto L10;
        if (r3 != 0) goto L10;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.C0();
    L10:
        ViewGroup r2 = this.y;
        if (r2 == null) goto L15;
        r2.setVisibility(r3);
        return;
    L15:
        return;
    L5:
        if (r0.getVisibility() != r3) goto L7;
        r1 = true;
        goto L7
    }

    private final void setRecordViewVisible(boolean r2) {
        if (this.f0 != 0) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        View r3 = this.E;
        int r0 = 0;
    L8:
        r3.setVisibility(r0);
        return;
    L7:
        r3 = this.E;
        r0 = 8;
        goto L8
    }

    private final void setUpMicViewVisible(boolean r3) {
        if (this.g0 != 0) goto L6;
        this.n.setVisibility(8);
        return;
    L6:
        if (r3 == false) goto L8;
        this.n.setVisibility(0);
        return;
    L8:
        this.n.setVisibility(8);
    }

    private final void setUpWaitMicVisible(boolean r3) {
        if (this.h0 != 0) goto L6;
        this.o.setVisibility(8);
        return;
    L6:
        if (r3 == false) goto L8;
        this.o.setVisibility(0);
        return;
    L8:
        this.o.setVisibility(8);
    }

    public static /* synthetic */ void t3(BottomViewV2 r0, BubbleNotify r1, View r2) {
        l4(r0, r1, r2);
    }

    private final void t4() {
        if (this.S == null) goto L15;
        boolean r2 = true;
        if (d1.g("key_show_voice_filter_close_tips" + com.yy.appbase.account.b.n(), true) == false) goto L15;
        Drawable r0 = this.m.getDrawable();
        if (r0 != null) goto L9;
    L11:
        r2 = false;
    L12:
        if (r2 == false) goto L15;
        E4();
        d1.u("key_show_voice_filter_close_tips" + com.yy.appbase.account.b.n(), false);
        return;
    L9:
        if (r0.getLevel() != 3) goto L11;
    L15:
        d0 r1 = this.T;
        if (r1 == null) goto L19;
        r1.g();
        return;
    }

    public static /* synthetic */ void u3(PopupWindow r0) {
        S4(r0);
    }

    private final void u4() {
        if (this.S != null) goto L6;
        return;
    L6:
        if (this.a0 == false) goto L8;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.B1();
    L8:
        BottomPresenter r0 = this.S;
        Intrinsics.e(r0);
        if (r0.getChannel().w3().a().enableSwitchMode == false) goto L13;
        d0 r1 = this.T;
        if (r1 == null) goto L17;
        r1.h();
        return;
    L17:
        return;
    L13:
        BottomPresenter r2 = this.S;
        Intrinsics.e(r2);
        if (r2.getChannel().t3().I8(com.yy.appbase.account.b.n()) == false) goto L19;
        BottomPresenter r3 = this.S;
        Intrinsics.e(r3);
        com.yy.framework.core.ui.dialog.frame.h r4 = new com.yy.framework.core.ui.dialog.frame.h(((com.yy.hiyo.channel.cbase.context.c) r3.getMvpContext()).getContext());
        String r5 = x0.k(R.string.title_tag_plugin_click);
        String r8 = x0.k(R.string.title_tag_plugin_click_content);
        Intrinsics.checkNotNullExpressionValue(r5, "text");
        Intrinsics.checkNotNullExpressionValue(r8, RemoteMessageConst.Notification.CONTENT);
        int r6 = kotlin.text.h.n0(r5, r8, 0, false, 6, null);
        int r7 = r8.length() + r6;
        SpannableString r9 = new SpannableString(r5);
        r9.setSpan(com.yy.weight.span.f.d().a(true).c(-16739841).e(17).b(), r6, r7, 17);
        r9.setSpan(new d(r4, this), r6, r7, 17);
        r4.x(com.yy.appbase.ui.dialog.l.c().l(true).r(false).p(r9).n(new e(r4)).j());
        return;
    }

    public static /* synthetic */ void v3(BottomViewV2 r0) {
        R4(r0);
    }

    private static final void v4(BottomViewV2 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        d0 r3 = r1.T;
        if (r3 == null) goto L5;
        r3.c();
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.d r4 = com.yy.hiyo.channel.cbase.channelhiido.d.a;
        BottomPresenter r5 = r1.S;
        if (r5 == null) goto L8;
        String r6 = r5.e();
    L9:
        r4.e(r6, 1);
        return;
    L8:
        r6 = null;
        goto L9
    }

    public static /* synthetic */ void w3(BottomViewV2 r0) {
        z4(r0);
    }

    private static final void w4(BottomViewV2 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        d0 r3 = r1.T;
        if (r3 == null) goto L5;
        r3.c();
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.d r4 = com.yy.hiyo.channel.cbase.channelhiido.d.a;
        BottomPresenter r5 = r1.S;
        if (r5 == null) goto L8;
        String r6 = r5.e();
    L9:
        r4.e(r6, 2);
        return;
    L8:
        r6 = null;
        goto L9
    }

    private final void x4(int r4, boolean r5) {
        RecycleImageView r0 = this.h;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L17;
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r1;
        float r6 = r4;
        r2.setMarginEnd(w0.d(r6));
        r2.setMarginStart(w0.d(r6));
        r0.setLayoutParams(r2);
        ViewGroup.LayoutParams r3 = this.F.getLayoutParams();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) r3).setMarginEnd(w0.d(r6));
        ViewGroup.LayoutParams r7 = null;
        if (r5 == false) goto L10;
        ViewGroup r8 = this.y;
        if (r8 == null) goto L9;
        r7 = r8.getLayoutParams();
    L9:
        Intrinsics.f(r7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams r9 = (LinearLayout.LayoutParams) r7;
        float r10 = 5.0f;
    L14:
        r9.setMarginEnd(w0.d(r10));
        return;
    L10:
        ViewGroup r11 = this.y;
        if (r11 == null) goto L13;
        r7 = r11.getLayoutParams();
    L13:
        Intrinsics.f(r7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        r9 = (LinearLayout.LayoutParams) r7;
        r10 = 10.0f;
        goto L14
    L17:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static /* synthetic */ void y3(BottomViewV2 r0) {
        K4(r0);
    }

    private static final void y4(BottomViewV2 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        PopupWindow r0 = r2.c0.get(3);
        if (r0 == null) goto L6;
        r0.dismiss();
        r2.c0.remove(3);
        return;
    }

    public static /* synthetic */ void z3(BottomViewV2 r0) {
        p4(r0);
    }

    private static final void z4(BottomViewV2 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PopupWindow r2 = r1.c0.get(6);
        if (r2 == null) goto L6;
        r2.dismiss();
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void B7(boolean r4, int r5, @Nullable UserInfo r6) {
        boolean r1 = true;
        if (this.L.getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        return;
    L8:
        Runnable r2 = this.P;
        if (r2 == null) goto L11;
        com.yy.base.taskexecutor.u.Y(r2);
    L11:
        if (r4 == false) goto L26;
        if (r5 <= 0) goto L26;
        com.yy.weight.extensions.k.Y(this.M);
        this.M.setText(String.valueOf(r5));
        String r7 = null;
        if (r6 == null) goto L16;
        String r8 = r6.avatar;
    L18:
        if (TextUtils.isEmpty(r8) == true) goto L24;
        com.yy.weight.extensions.k.E(this.N);
        com.yy.weight.extensions.k.Y(this.O);
        CircleImageView r9 = this.O;
        if (r6 == null) goto L22;
        r7 = r6.avatar;
    L22:
        Intrinsics.e(r7);
        float r10 = 35;
        HgImageLoader.t(r9).l(r7).y(w0.d(r10), w0.d(r10)).m();
        this.P = new s(this);
        a5(this.O);
        com.yy.base.taskexecutor.u.X(this.P, 5000);
    L28:
        BottomPresenter r11 = this.S;
        if (r11 == null) goto L37;
        e0 r12 = r11.getChannel();
        if (r12 == null) goto L37;
        com.yy.hiyo.channel.base.service.y r13 = r12.x();
        if (r13 == null) goto L37;
        if (r13.z0() != true) goto L37;
    L38:
        if (r1 == false) goto L41;
        this.N.setBackgroundResource(R.drawable.icon_channel_up_mic_new);
        return;
    L41:
        return;
    L37:
        r1 = false;
        goto L38
    L24:
        if (this.P != null) goto L28;
        com.yy.weight.extensions.k.Y(this.N);
    L27:
        com.yy.weight.extensions.k.E(this.O);
        goto L28
    L16:
        r8 = null;
    L26:
        com.yy.weight.extensions.k.Y(this.N);
        com.yy.weight.extensions.k.E(this.M);
        goto L27
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public boolean D2() {
        return this.a0;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void F3(@Nullable RoomDynamicBannerShake r2) {
        this.U.F3(r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void F8(@NotNull final GameInfo r6, @NotNull final com.yy.hiyo.channel.component.textgroup.gameplay.l r7) {
        Intrinsics.checkNotNullParameter(r6, "gameInfo");
        Intrinsics.checkNotNullParameter(r7, "launchCallback");
        View r0 = View.inflate(getContext(), R.layout.layout_channel_game_guide, null);
        YYTextView r1 = (YYTextView) r0.findViewById(R.id.launchTv);
        com.yy.base.imageloader.g.K((RoundImageView) r0.findViewById(R.id.gameIconIv), r6.getIconUrl(), R.drawable.icon_default_photo);
        final PopupWindow r2 = new PopupWindow(r0, w0.d(300.0f), w0.d(65.0f));
        r1.setOnClickListener(new j(r7, r6, r2));
        boolean r8 = true;
        r2.setOutsideTouchable(true);
        RecycleImageView r9 = this.p;
        if (r9 != null) goto L5;
        return;
    L5:
        if (r9.getVisibility() != 0) goto L33;
        int r10 = w0.d(60.0f);
        int r3 = w0.d(46.0f);
        if (SystemUtils.v(getContext()) == false) goto L9;
        r3 = r3 + SystemUtils.i(getContext());
    L9:
        ViewGroup r4 = this.y;
        if (r4 != null) goto L12;
    L14:
        boolean r5 = false;
    L15:
        if (r5 == true) goto L17;
    L20:
        ViewGroup r11 = this.y;
        if (r11 != null) goto L23;
    L25:
        r8 = false;
    L26:
        if (r8 == false) goto L28;
    L29:
        float r12 = 25.0f;
    L19:
        r10 = w0.d(r12);
    L30:
        r2.showAtLocation(this.d, 8388693, r10, r3);
        com.yy.base.taskexecutor.u.X(new k(r2), 5000);
        return;
    L28:
        if (this.E.getVisibility() != 8) goto L30;
    L23:
        if (r11.getVisibility() != 8) goto L25;
    L17:
        if (this.E.getVisibility() != 8) goto L20;
        r12 = 0.0f;
        goto L19
    L12:
        if (r4.getVisibility() != 8) goto L14;
        r5 = true;
        goto L15
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void G3(@FloatRange float r6) {
        if (r6 >= 0.1d) goto L6;
        this.f935J.setVisibility(8);
        return;
    L6:
        this.f935J.setVisibility(0);
        this.f935J.setProgress((int) (r6 * 10));
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void I2(@NotNull BottomMvp$MicType r1) {
        y.a.k(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void I4(boolean r3) {
        if (r3 == false) goto L5;
        this.G.setVisibility(0);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.E2("9");
        this.d.setVisibility(8);
        return;
    L5:
        this.G.setVisibility(8);
        this.d.setVisibility(0);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void Ka(@NotNull GameInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "gameInfo");
        com.yy.base.imageloader.g.K(this.I, r3.getIconUrl(), R.drawable.icon_game_default);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void L9(boolean r3) {
        int r1 = 8;
        if (e4() == true) goto L6;
        this.D.setVisibility(8);
        return;
    L6:
        YYView r0 = this.D;
        if (r3 == false) goto L9;
        r1 = 0;
    L9:
        r0.setVisibility(r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void La(int r4) {
        BottomPresenter r0 = this.S;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L18;
        YYTextView r2 = this.B;
        if (r2 == null) goto L12;
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
    L13:
        Intrinsics.f(r3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) r3;
        ((ViewGroup.MarginLayoutParams) r5).height = r4;
        YYTextView r6 = this.B;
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
        GiftBoxView r0 = this.A;
        if (r0 == null) goto L6;
        r0.Lb(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void N7(@NotNull com.yy.appbase.floatnotice.a r6) {
        Intrinsics.checkNotNullParameter(r6, "notice");
        if (r6.l() <= 0) goto L6;
        MatchingTipView r0 = this.V;
        r0.setNoticeData(r6);
        r0.setOnMatchListener(r6.p());
        com.yy.weight.extensions.k.Y(r0);
        com.yy.weight.extensions.k.E(this.U);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void P4(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "text");
        PopupWindow r0 = this.c0.get(6);
        if ((r0 instanceof com.yy.weight.bubble.g) == true) goto L5;
    L8:
        Pair<View, BubbleTextView> r7 = W3(r6);
        com.yy.weight.bubble.g r1 = new com.yy.weight.bubble.g(r7.getFirst(), r7.getSecond());
        r1.r(this.l, BubbleStyle.ArrowDirection.Down, 0);
        this.c0.put(6, r1);
        com.yy.base.logger.m.l("BottomViewV2", "showBigFaceBubbleWindow", new Object[0]);
        com.yy.base.taskexecutor.u.X(new h(this), 5000);
        return;
    L5:
        if (((com.yy.weight.bubble.g) r0).isShowing() == false) goto L8;
        com.yy.base.logger.m.l("BottomViewV2", "showBigFaceBubbleWindow return", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void P9(@NotNull BottomMvp$Type r9) {
        Intrinsics.checkNotNullParameter(r9, "type");
        YYLinearLayout r0 = (YYLinearLayout) findViewById(R.id.ll_pk);
        YYTextView r1 = (YYTextView) findViewById(R.id.tv_pk_close);
        View r2 = findViewById(R.id.iv_pk);
        Intrinsics.checkNotNullExpressionValue(r1, "close");
        com.yy.weight.extensions.k.Z(r1);
        if (r9 != BottomMvp$Type.NORMAL) goto L6;
        r0.setPadding(0, 0, 0, 0);
        r0.setBackgroundToNull();
        com.yy.weight.extensions.k.F(r1);
        Intrinsics.checkNotNullExpressionValue(r0, "container");
        com.yy.weight.extensions.k.E(r0);
        return;
    L6:
        if (r9 != BottomMvp$Type.CLOSE) goto L10;
        r0.setPadding(w0.d(5.0f), 0, w0.d(10.0f), 0);
        r0.setBackground(x0.e(R.drawable.bg_pk_close));
        int r10 = R.string.dialog_audience_closeed_btn;
    L8:
        r1.setText(x0.k(r10));
        com.yy.weight.extensions.k.Z(r1);
        Intrinsics.checkNotNullExpressionValue(r0, "container");
        com.yy.weight.extensions.k.Y(r0);
        return;
    L10:
        if (r9 != BottomMvp$Type.PLAY) goto L13;
        r0.setPadding(w0.d(5.0f), 0, w0.d(10.0f), 0);
        r0.setBackground(x0.e(R.drawable.bg_pk_play_img));
        r10 = R.string.dialog_audience_play_btn;
        goto L8
    L13:
        if (r9 != BottomMvp$Type.HIDE) goto L18;
        r0.setPadding(0, 0, 0, 0);
        r0.setBackgroundToNull();
        com.yy.weight.extensions.k.F(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "ivPk");
        com.yy.weight.extensions.k.F(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void R7(int r2) {
        if (r2 <= 0) goto L6;
        this.a0 = true;
        RecycleImageView r0 = this.w;
        if (r0 == null) goto L8;
        r0.setImageResource(r2);
        return;
    L8:
        return;
    L6:
        this.a0 = false;
        g5();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void T1(int r2, int r3) {
        View r0 = this.C;
        if (r0 == null) goto L5;
        r0.setBackgroundResource(r2);
    L5:
        View r4 = this.C;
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
        PopupWindow r0 = this.c0.get(2);
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isShowing();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void U4(@NotNull String r1) {
        y.a.i(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void Wb() {
        String r0 = x0.k(R.string.short_tips_close_game);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.short_tips_close_game)");
        Pair<View, BubbleTextView> r1 = W3(r0);
        View r2 = r1.getFirst();
        BubbleTextView r3 = r1.getSecond();
        r3.setCornerRadius(w0.d(5.0f));
        r3.setGravity(8388611);
        r3.setTextAlignment(5);
        final com.yy.weight.bubble.g r4 = new com.yy.weight.bubble.g(r2, r3);
        r4.r(getGameView(), BubbleStyle.ArrowDirection.Down, 0);
        this.c0.put(5, r4);
        ViewGroup.LayoutParams r5 = r3.getLayoutParams();
        if ((r5 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        ((ViewGroup.MarginLayoutParams) r5).setMarginEnd(w0.d(10.0f));
        r3.setLayoutParams(r5);
    L5:
        com.yy.base.taskexecutor.u.X(new t(r4), 5000);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void X4(boolean r1) {
        if (r1 == false) goto L7;
        View r2 = this.C;
        if (r2 == null) goto L6;
        com.yy.weight.extensions.k.E(r2);
    L6:
        com.yy.weight.extensions.k.Y(this.q);
        return;
    L7:
        View r3 = this.C;
        if (r3 == null) goto L10;
        com.yy.weight.extensions.k.Y(r3);
    L10:
        com.yy.weight.extensions.k.E(this.q);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void b4(int r6, @Nullable List<? extends ActivityAction> r7) {
        int r0 = 0;
        if (r7 != null) goto L5;
    L42:
        com.yy.weight.extensions.k.E(this.U);
        this.W = false;
        return;
    L5:
        if (a4() == true) goto L42;
        if (r6 != 0) goto L9;
        com.yy.weight.extensions.k.E(this.U);
        this.W = false;
        return;
    L9:
        if (r6 != 1) goto L51;
        this.W = true;
        if (this.V.getVisibility() == 0) goto L14;
        com.yy.weight.extensions.k.Y(this.U);
    L14:
        Iterator<T> r8 = r7.iterator();
    L16:
        if (r8.hasNext() == false) goto L23;
        Object r2 = r8.next();
        if (((ActivityAction) r2).countdownRemainSeconds <= 0) goto L20;
        boolean r3 = true;
    L21:
        if (r3 == false) goto L16;
    L24:
        ActivityAction r4 = (ActivityAction) r2;
        this.U.w3(r7, this.T);
        ActViewPageContainer r9 = this.U;
        ViewGroup.LayoutParams r5 = r9.getLayoutParams();
        if (r5 == null) goto L39;
        LinearLayout.LayoutParams r10 = (LinearLayout.LayoutParams) r5;
        if (r4 == null) goto L29;
        int r11 = com.yy.appbase.f.e;
    L30:
        r10.width = r11 + com.yy.appbase.f.B;
        if (r7.size() <= 1) goto L33;
        r0 = com.yy.appbase.f.E;
    L33:
        r10.topMargin = r0;
        r9.setLayoutParams(r10);
        StringBuilder r12 = new StringBuilder();
        Iterator<T> r13 = r7.iterator();
    L35:
        if (r13.hasNext() == false) goto L37;
        r12.append(((ActivityAction) r13.next()).id);
        r12.append("#");
        goto L35
    L37:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "dynamic_resource_location_show").p("active_id", r12.toString()));
        return;
    L29:
        r11 = com.yy.appbase.f.d;
        goto L30
    L39:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    L20:
        r3 = false;
        goto L21
    L23:
        r2 = null;
        goto L24
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void db(boolean r2) {
        if (r2 == false) goto L6;
        this.r.setImageResource(R.drawable.input_text_new_icon);
        com.yy.weight.extensions.k.Y(this.r);
        View r3 = this.C;
        if (r3 == null) goto L10;
    L5:
        com.yy.weight.extensions.k.E(r3);
        return;
    L10:
        return;
    L6:
        View r4 = this.C;
        if (r4 == null) goto L9;
        com.yy.weight.extensions.k.Y(r4);
    L9:
        r3 = this.r;
        goto L5
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void e5(boolean r1) {
        y.a.j(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        c4();
        this.U.ec();
        this.a0 = false;
        this.S = null;
        this.T = null;
        this.W = false;
        this.e0 = 1;
        this.f0 = 0;
        this.g0 = 0;
        this.h0 = 0;
        d4();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void f1(boolean r3) {
        Runnable r0 = this.d0;
        if (r0 == null) goto L6;
        com.yy.base.taskexecutor.u.Y(r0);
    L6:
        if (this.d0 != null) goto L8;
        this.d0 = new l(this);
    L8:
        if (r3 == false) goto L10;
        this.d.setVisibility(8);
        return;
    L10:
        com.yy.base.taskexecutor.u.X(this.d0, 80);
    }

    @NotNull
    public final View getAddView() {
        return this.h;
    }

    @Nullable
    public final Integer getAddViewType() {
        Object r0 = this.h.getTag();
        if ((r0 instanceof Integer) == true) goto L7;
        return null;
    L7:
        return (Integer) r0;
    }

    @Nullable
    public View getDressUpPageEntrance() {
        return y.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.param.c getDressUpParam() {
        return null;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.param.c getDynamicParam() {
        if (this.U.getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L10;
        return null;
    L10:
        return this.U.getDynamicParam();
    L5:
        r0 = false;
        goto L6
    }

    @Nullable
    public View getGameView() {
        return findViewById(R.id.ll_pk);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public View getGiftBox() {
        return this.A;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @NotNull
    public com.yy.hiyo.wallet.base.revenue.gift.param.c getGiftButtonParam() {
        GiftBoxView r0 = this.A;
        Intrinsics.e(r0);
        com.yy.hiyo.wallet.base.revenue.gift.param.c r1 = r0.getGiftAnimDesParam();
        Intrinsics.checkNotNullExpressionValue(r1, "giftView!!.giftAnimDesParam");
        return r1;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public View getInputTv() {
        return this.z;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public View getInputView() {
        BottomPresenter r0 = this.S;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.xh());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L10;
        return this.q;
    L10:
        return this.C;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public int getMicAbsoluteXPosition() {
        int[] r1 = new int[2];
        this.m.getLocationOnScreen(r1);
        return r1[0] + (this.m.getWidth() / 2);
    }

    public int getMicLevel() {
        return this.R;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public RecycleImageView getPkView() {
        return y.a.b(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public View getPluginContainer() {
        return this.y;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.param.c getPluginParam() {
        RecycleImageView r0 = this.w;
        if (r0 == null) goto L6;
        int[] r1 = new int[2];
        r0.getLocationInWindow(r1);
        return com.yy.hiyo.wallet.base.revenue.gift.param.c.e().g(r0.getMeasuredHeight()).h(r0.getMeasuredWidth()).i(r1[0]).j(r1[1]).f();
    L6:
        return null;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @NotNull
    public Rect getRecordIconRect() {
        Rect r0 = new Rect();
        View r1 = this.E;
        if (r1.getVisibility() != 0) goto L5;
        r1.getGlobalVisibleRect(r0);
    L5:
        return r0;
    }

    public final int getRecordViewType() {
        return this.f0;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @Nullable
    public View getShowArrowView() {
        BottomPresenter r0 = this.S;
        boolean r1 = true;
        if (r0 == null) goto L11;
        e0 r2 = r0.getChannel();
        if (r2 == null) goto L11;
        com.yy.hiyo.channel.base.service.y r3 = r2.x();
        if (r3 == null) goto L11;
        if (r3.z0() != true) goto L11;
    L12:
        if (r1 == false) goto L16;
        return this.w;
    L16:
        return this.h;
    L11:
        r1 = false;
        goto L12
    }

    public final int getUpMicViewType() {
        return this.g0;
    }

    public final int getUpWaitMicViewType() {
        return this.h0;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    @NotNull
    public Integer getViewType() {
        return Integer.valueOf(this.e0);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public int getViewVisible() {
        return y.a.c(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void h3(boolean r2) {
        ViewGroup r0 = this.t;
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
    public void h4(boolean r5) {
        boolean r0 = true;
        if (r5 == false) goto L13;
        PopupWindow r6 = this.c0.get(3);
        if (r6 != null) goto L7;
    L9:
        r0 = false;
    L10:
        if (r0 == false) goto L12;
        return;
    L12:
        String r7 = x0.k(R.string.tips_audience_filter_guide);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.tips_audience_filter_guide)");
        Pair<View, BubbleTextView> r8 = W3(r7);
        com.yy.weight.bubble.g r1 = new com.yy.weight.bubble.g(r8.getFirst(), r8.getSecond());
        r1.r(getShowArrowView(), BubbleStyle.ArrowDirection.Down, CommonExtensionsKt.d(10).intValue());
        this.c0.put(3, r1);
        com.yy.base.taskexecutor.u.X(new i(this), 10000);
        return;
    L7:
        if (r6.isShowing() != true) goto L9;
    L13:
        PopupWindow r9 = this.c0.get(3);
        if (r9 != null) goto L16;
    L18:
        r0 = false;
    L19:
        if (r0 == false) goto L25;
        PopupWindow r10 = this.c0.get(3);
        if (r10 == null) goto L26;
        r10.dismiss();
        return;
    L26:
        return;
    L25:
        return;
    L16:
        if (r9.isShowing() != true) goto L18;
        goto L18
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void hb(boolean r1) {
        if (r1 == false) goto L7;
        View r2 = this.C;
        if (r2 == null) goto L6;
        com.yy.weight.extensions.k.E(r2);
    L6:
        com.yy.weight.extensions.k.Y(this.q);
        com.yy.weight.extensions.k.Y(this.K);
        return;
    L7:
        View r3 = this.C;
        if (r3 == null) goto L10;
        com.yy.weight.extensions.k.Y(r3);
    L10:
        com.yy.weight.extensions.k.E(this.q);
        com.yy.weight.extensions.k.E(this.K);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void hideMatchingView() {
        com.yy.weight.extensions.k.E(this.V);
        if (this.W == true) goto L5;
        return;
    L5:
        if (a4() == true) goto L9;
        com.yy.weight.extensions.k.Y(this.U);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c
    public void i2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (this.z != null) goto L5;
        return;
    L5:
        if (com.yy.base.utils.p1.E(r3) == false) goto L9;
        YYTextView r4 = this.z;
        if (r4 == null) goto L15;
        r4.setText(R.string.tips_input_hint);
        return;
    L15:
        return;
    L9:
        YYTextView r0 = this.z;
        if (r0 == null) goto L17;
        r0.setText(EmojiManager.INSTANCE.getExpressionString(r3).toString());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void ib(@Nullable ActivityAction r4) {
        if (r4 != null) goto L6;
        RecycleImageView r5 = this.x;
        if (r5 == null) goto L22;
        com.yy.weight.extensions.k.E(r5);
        return;
    L22:
        return;
    L6:
        RecycleImageView r0 = this.x;
        boolean r1 = true;
        if (r0 != null) goto L9;
    L14:
        r1 = false;
    L15:
        if (r1 == true) goto L17;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.A3();
    L17:
        RecycleImageView r2 = this.x;
        if (r2 == null) goto L20;
        com.yy.weight.extensions.k.Y(r2);
    L20:
        float r3 = 40;
        com.yy.base.imageloader.g.C(this.x, r4.iconUrl, w0.d(r3), w0.d(r3));
        return;
    L9:
        if (r0.getVisibility() != 0) goto L11;
        boolean r6 = true;
    L12:
        if (r6 != true) goto L14;
    L11:
        r6 = false;
        goto L12
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void j1(boolean r2) {
        this.G.setEnabled(r2);
        if (r2 == false) goto L5;
        this.G.setBackground(x0.e(R.drawable.bg_bottom_guest_join));
        this.G.setTextColor(com.yy.base.utils.i.e("#ffc102"));
        YYTextView r3 = this.G;
        int r0 = R.string.title_general_page_join_group;
    L6:
        r3.setText(x0.k(r0));
        return;
    L5:
        this.G.setBackground(x0.e(R.drawable.bg_d3d3d3_24_corner));
        this.G.setTextColor(com.yy.base.utils.i.e("#ffffff"));
        r3 = this.G;
        r0 = R.string.btn_bottom_guest_join_approving;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void l2(@NotNull final BubbleNotify r7) {
        Intrinsics.checkNotNullParameter(r7, "bubbleNotify");
        PopupWindow r0 = this.c0.get(2);
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        String r2 = r7.text;
        Intrinsics.checkNotNullExpressionValue(r2, "bubbleNotify.text");
        Pair<View, BubbleTextView> r3 = W3(r2);
        final View r4 = r3.getFirst();
        final com.yy.weight.bubble.g r5 = new com.yy.weight.bubble.g(r4, r3.getSecond());
        r5.setFocusable(false);
        r5.m(true);
        BottomPresenter r6 = this.S;
        if (r6 == null) goto L13;
        AbsChannelWindow r8 = r6.ef();
    L14:
        r5.n(r8);
        r5.k(10000);
        r5.setOnDismissListener(new u(this));
        this.c0.put(2, r5);
        ActViewPageContainer r9 = this.U;
        Long r10 = r7.activity_id;
        if (r10 != null) goto L17;
        long r11 = -1;
    L18:
        r9.v3(r11, new BottomViewV2$showDynaBubbleWindow$2(r5, this, r4, r7));
        return;
    L17:
        r11 = r10.longValue();
        goto L18
    L13:
        r8 = null;
        goto L14
    L5:
        if (r0.isShowing() != true) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void l8() {
        if (this.g.isSelected() == false) goto L5;
        YYTextView r0 = this.z;
        Intrinsics.e(r0);
        r0.setVisibility(0);
        this.g.setSelected(false);
        H4(true);
        return;
    L5:
        this.g.setSelected(true);
        H4(false);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void m1(@Nullable String r7, long r8, long r10) {
        GiftBoxView r0 = this.A;
        if (r0 == null) goto L6;
        r0.o0(r7, r8, r10);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void n8(@Nullable List<String> r2, @Nullable List<String> r3, int r4, int r5) {
        y.a.h(this, r2, r3, r4, r5);
        GiftBoxView r0 = this.A;
        if (r0 == null) goto L5;
        r0.n8(r2, r3, r4, r5);
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.u1();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.R == (-1)) goto L9;
        Drawable r0 = this.m.getDrawable();
        if (r0 == null) goto L10;
        r0.setLevel(this.R);
        return;
    L10:
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "v");
        int r0 = r4.getId();
        boolean r1 = true;
        if (r0 != R.id.iv_arrow) goto L8;
        d0 r5 = this.T;
        if (r5 == null) goto L114;
        r5.x(!this.g.isSelected());
        return;
    L114:
        return;
    L8:
        if (r0 != R.id.iv_add) goto L13;
        d0 r2 = this.T;
        if (r2 == null) goto L116;
        Object r6 = r4.getTag();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Int");
        r2.C(((Integer) r6).intValue());
        return;
    L116:
        return;
    L13:
        if (r0 != R.id.iv_pk) goto L16;
    L14:
        boolean r7 = true;
    L19:
        if (r7 == false) goto L24;
        d0 r8 = this.T;
        if (r8 == null) goto L118;
        r8.w();
        return;
    L118:
        return;
    L24:
        if (r0 != R.id.iv_plugin) goto L27;
        u4();
        return;
    L27:
        if (r0 != R.id.gift_box) goto L43;
        d0 r9 = this.T;
        if (r9 == null) goto L31;
        r9.r();
    L31:
        GiftBoxView r10 = this.A;
        if (r10 == null) goto L34;
        r10.b0();
    L34:
        GiftBoxView r11 = this.A;
        if (r11 != null) goto L37;
    L39:
        r1 = false;
    L40:
        if (r1 == false) goto L121;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.t1();
        return;
    L121:
        return;
    L37:
        if (r11.f0() != true) goto L39;
    L43:
        if (r0 != R.id.iv_input_entrance) goto L46;
    L44:
        boolean r12 = true;
    L49:
        if (r12 == false) goto L52;
    L55:
        if (r1 == false) goto L60;
        d0 r13 = this.T;
        if (r13 == null) goto L123;
        r13.l();
        return;
    L123:
        return;
    L60:
        if (r0 != R.id.iv_face) goto L65;
        d0 r14 = this.T;
        if (r14 == null) goto L125;
        r14.f();
        return;
    L125:
        return;
    L65:
        if (r0 != R.id.iv_mic) goto L68;
        t4();
        return;
    L68:
        if (r0 != R.id.iv_voice_up_mic) goto L71;
        n4();
        return;
    L71:
        if (r0 != R.id.iv_voice_up_wait_mic) goto L74;
        o4();
        return;
    L74:
        if (r0 != R.id.guestJoinTv) goto L79;
        d0 r15 = this.T;
        if (r15 == null) goto L130;
        r15.d();
        return;
    L130:
        return;
    L79:
        if (r0 != R.id.gameEntry) goto L84;
        d0 r16 = this.T;
        if (r16 == null) goto L132;
    L82:
        r16.k();
        return;
    L132:
        return;
    L84:
        if (r0 != R.id.gameEntryContainer) goto L89;
        r16 = this.T;
        if (r16 != null) goto L82;
        return;
    L89:
        if (r0 != R.id.pkMatchingLayout) goto L94;
        d0 r17 = this.T;
        if (r17 == null) goto L135;
        r17.e();
        return;
    L135:
        return;
    L94:
        if (r0 != R.id.iv_game_card) goto L99;
        d0 r18 = this.T;
        if (r18 == null) goto L137;
        r18.v();
        return;
    L137:
        return;
    L99:
        if (r0 != R.id.waiting_mic_container) goto L104;
        d0 r19 = this.T;
        if (r19 == null) goto L139;
        r19.m();
        return;
    L139:
        return;
    L104:
        if (r0 != R.id.im_container) goto L109;
        d0 r20 = this.T;
        if (r20 == null) goto L141;
        r20.A();
        return;
    L141:
        return;
    L109:
        if (r0 != R.id.toolsActIcon) goto L143;
        d0 r21 = this.T;
        if (r21 == null) goto L144;
        r21.j();
        return;
    L144:
        return;
    L143:
        return;
    L52:
        if (r0 == R.id.iv_panel_show_input) goto L55;
        r1 = false;
        goto L55
    L46:
        if (r0 == R.id.tv_as_et) goto L44;
        r12 = false;
        goto L49
    L16:
        if (r0 == R.id.ll_pk) goto L14;
        r7 = false;
        goto L19
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        GiftBoxView r0 = this.A;
        if (r0 == null) goto L5;
        r0.m0();
    L5:
        c4();
        Runnable r1 = this.P;
        if (r1 == null) goto L9;
        c5();
        r1.run();
        com.yy.base.taskexecutor.u.Y(r1);
        this.P = null;
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void onPause() {
        GiftBoxView r0 = this.A;
        if (r0 == null) goto L5;
        r0.onPause();
    L5:
        this.U.onPause();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void onResume() {
        GiftBoxView r0 = this.A;
        if (r0 == null) goto L5;
        r0.onResume();
    L5:
        this.U.onResume();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void pb(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "filterList");
        GiftBoxView r0 = this.A;
        if (r0 == null) goto L6;
        r0.pb(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void q1(int r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        YYTextView r3 = this.z;
        if (r3 == null) goto L7;
        r3.setText(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void q3(int r2, boolean r3) {
        this.h.setBackgroundResource(r2);
        this.m.setBackgroundResource(r2);
        RecycleImageView r0 = this.w;
        if (r0 == null) goto L5;
        r0.setBackgroundResource(r2);
    L5:
        this.F.setBackgroundResource(r2);
        this.q.setBackgroundResource(r2);
        this.r.setBackgroundResource(r2);
        this.t.setBackgroundResource(r2);
        BottomPresenter r1 = this.S;
        if (r1 == null) goto L8;
        r1.Eh(r2, r3);
    L8:
        if (r2 != 0) goto L10;
        int r4 = 5;
    L11:
        x4(r4, r3);
        return;
    L10:
        r4 = 10;
        goto L11
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void q5(boolean r5) {
        com.yy.base.logger.m.l("BottomView2", "voicePanelEntryShow:" + r5, new Object[0]);
        Boolean r0 = null;
        if (r5 == false) goto L16;
        com.yy.weight.extensions.k.Y(this.r);
        BottomPresenter r6 = this.S;
        if (r6 == null) goto L8;
        r0 = Boolean.valueOf(r6.xh());
    L8:
        if (com.yy.appbase.extension.a.a(r0) == false) goto L12;
        View r7 = this.C;
        if (r7 == null) goto L15;
        com.yy.weight.extensions.k.E(r7);
    L15:
        com.yy.weight.extensions.k.E(this.q);
        return;
    L12:
        View r8 = this.C;
        if (r8 == null) goto L15;
        com.yy.weight.extensions.k.J(r8);
        goto L15
    L16:
        com.yy.weight.extensions.k.E(this.r);
        RecycleImageView r9 = this.l;
        if (r9 == null) goto L19;
        ViewGroup.LayoutParams r10 = r9.getLayoutParams();
    L21:
        if ((r10 instanceof LinearLayout.LayoutParams) == false) goto L23;
        ((LinearLayout.LayoutParams) r10).setMarginEnd(0);
    L23:
        BottomPresenter r11 = this.S;
        if (r11 == null) goto L27;
        r0 = Boolean.valueOf(r11.xh());
    L27:
        if (com.yy.appbase.extension.a.a(r0) == false) goto L32;
        View r12 = this.C;
        if (r12 == null) goto L31;
        com.yy.weight.extensions.k.E(r12);
    L31:
        com.yy.weight.extensions.k.Y(this.q);
        return;
    L32:
        View r13 = this.C;
        if (r13 == null) goto L15;
        com.yy.weight.extensions.k.Y(r13);
        goto L15
    L19:
        r10 = null;
        goto L21
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setAddBtnIconRes(@DrawableRes int r2) {
        this.h.setImageResource(r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setAddRedCount(int r3) {
        if (r3 != 0) goto L5;
        com.yy.weight.extensions.k.Y(this.k);
    L4:
        com.yy.weight.extensions.k.E(this.j);
        return;
    L5:
        if (r3 <= 0) goto L11;
        com.yy.weight.extensions.k.E(this.k);
        YYTextView r0 = this.j;
        if (r3 > 99) goto L9;
        String r4 = String.valueOf(r3);
    L10:
        r0.setText(r4);
        com.yy.weight.extensions.k.Y(this.j);
        return;
    L9:
        r4 = "99+";
        goto L10
    L11:
        com.yy.weight.extensions.k.E(this.k);
        goto L4
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setAddView(int r5) {
        com.yy.base.logger.m.l("BottomViewV2", "setAddView type: " + r5, new Object[0]);
        BottomPresenter r0 = this.S;
        if (r0 == null) goto L11;
        e0 r1 = r0.getChannel();
        if (r1 == null) goto L11;
        com.yy.hiyo.channel.base.service.y r2 = r1.x();
        if (r2 == null) goto L11;
        if (r2.z0() != true) goto L11;
        boolean r3 = true;
    L13:
        if (r3 == false) goto L16;
        this.h.setVisibility(8);
        this.i.setVisibility(8);
        return;
    L16:
        if (r5 == 0) goto L27;
        if (r5 != 1) goto L19;
        RecycleImageView r4 = this.h;
        int r6 = R.drawable.ico_bottom_add_white;
    L26:
        r4.setImageResource(r6);
        this.h.setVisibility(0);
        this.i.setVisibility(0);
    L28:
        this.h.setTag(Integer.valueOf(r5));
        return;
    L19:
        if (r5 != 2) goto L21;
        r4 = this.h;
        r6 = R.drawable.icon_room_activity;
        goto L26
    L21:
        if (r5 != 3) goto L28;
        r4 = this.h;
        r6 = R.drawable.icon_im_panel_entrance_outside;
        goto L26
    L27:
        this.h.setVisibility(8);
        this.i.setVisibility(8);
    L11:
        r3 = false;
        goto L13
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setBg(@Nullable String r2) {
        if (com.yy.base.utils.r.e(r2) == true) goto L6;
        this.d.setBackgroundColor(com.yy.base.utils.i.e(r2));
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setBgColor(int r2) {
        this.d.setBackgroundResource(r2);
    }

    public void setBigFace(int r1) {
        y.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setCameraShare(int r1) {
        y.a.e(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setFaceView(int r2) {
        boolean r0 = true;
        if (r2 == 0) goto L10;
        if (r2 != 1) goto L15;
        RecycleImageView r3 = this.l;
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
        r3 = this.l;
        if (r3 != null) goto L13;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setGiftRedDot(boolean r2) {
        GiftBoxView r0 = this.A;
        if (r0 == null) goto L6;
        r0.setGiftRedDot(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setImRedDot(int r2) {
        if (r2 >= 0) goto L5;
        com.yy.weight.extensions.k.E(this.v);
    L4:
        com.yy.weight.extensions.k.E(this.u);
        return;
    L5:
        if (r2 != 0) goto L7;
        com.yy.weight.extensions.k.E(this.v);
        com.yy.weight.extensions.k.Y(this.u);
        return;
    L7:
        com.yy.weight.extensions.k.Y(this.v);
        this.v.setText(String.valueOf(r2));
        goto L4
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setInputView(int r1) {
        y.a.f(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setMicView(int r5) {
        com.yy.base.logger.m.l("BottomViewV2", "setMicView micType:" + r5, new Object[0]);
        if (this.m.getVisibility() == 0) goto L6;
        if (r5 == 0) goto L6;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.B0();
    L6:
        int r0 = 1;
        if (r5 == 0) goto L31;
        if (r5 == 1) goto L26;
        r0 = 2;
        if (r5 == 2) goto L23;
        r0 = 3;
        if (r5 != 3) goto L14;
        this.m.setVisibility(0);
        Drawable r6 = this.m.getDrawable();
        if (r6 == null) goto L30;
        r6.setLevel(0);
    L30:
        setRecordViewVisible(false);
    L32:
        this.R = this.m.getDrawable().getLevel();
        return;
    L14:
        if (r5 != 4) goto L32;
        this.m.setVisibility(0);
        Drawable r7 = this.m.getDrawable();
        if (r7 == null) goto L30;
    L29:
        r7.setLevel(r0);
        goto L30
    L23:
        this.m.setVisibility(0);
        r7 = this.m.getDrawable();
        if (r7 != null) goto L29;
    L26:
        this.m.setVisibility(0);
        r7 = this.m.getDrawable();
        if (r7 != null) goto L29;
    L31:
        this.m.setVisibility(8);
        setRecordViewVisible(true);
        goto L32
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setOnViewClickListener(@NotNull d0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.T = r2;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setPaidLiveInviteView(boolean r4) {
        com.yy.base.logger.m.l("BottomViewV2", "setPaidLiveInviteView highLightInvite=" + r4, new Object[0]);
        View r0 = findViewById(R.id.share_paid_live);
        if (r4 == false) goto L19;
        com.yy.weight.extensions.k.E(this.F);
        if (r0 == null) goto L7;
        com.yy.weight.extensions.k.Y(r0);
    L7:
        if (r0 == null) goto L9;
        r0.setOnClickListener(new m(this));
    L9:
        if (r0 != null) goto L11;
    L14:
        com.yy.hiyo.channel.cbase.channelhiido.d r5 = com.yy.hiyo.channel.cbase.channelhiido.d.a;
        BottomPresenter r1 = this.S;
        if (r1 == null) goto L17;
        String r2 = r1.e();
    L18:
        r5.f(r2, 1);
        return;
    L17:
        r2 = null;
        goto L18
    L11:
        if (ViewCompat.a0(r0) == true) goto L13;
        com.yy.weight.extensions.k.E(r0);
        goto L14
    L13:
        r0.addOnAttachStateChangeListener(new f(r0));
        goto L14
    L19:
        if (r0 == null) goto L21;
        com.yy.weight.extensions.k.E(r0);
    L21:
        setShareView(1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setPluginView(int r3) {
        if (r3 == 0) goto L15;
        boolean r0 = true;
        if (r3 != 1) goto L18;
        ChannelInfo r4 = getChanelInfo();
        if (r4 != null) goto L9;
    L11:
        r0 = false;
    L12:
        if (r0 == false) goto L14;
        return;
    L14:
        setMoreBtnVisibility(0);
        return;
    L9:
        if (r4.isAmongUs() != true) goto L11;
    L18:
        return;
    L15:
        setMoreBtnVisibility(8);
    }

    public void setPresenter(@NotNull com.yy.hiyo.channel.component.bottombar.e r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        BottomPresenter r3 = (BottomPresenter) r2;
        this.S = r3;
        X3();
        BottomPresenter r0 = this.S;
        if (r0 == null) goto L5;
        r0.di(this);
    L5:
        BottomPresenter r1 = this.S;
        if (r1 == null) goto L8;
        r1.Si();
    L8:
        f4(r3);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.component.bottombar.e) r1);
    }

    public void setRecordView(int r2) {
        this.f0 = r2;
        if (r2 != 0) goto L5;
        setRecordViewVisible(false);
        return;
    L5:
        if (r2 != 1) goto L11;
        setRecordViewVisible(true);
        return;
    }

    public final void setRecordViewType(int r1) {
        this.f0 = r1;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setSeatWaitingViewVisible(boolean r6) {
        boolean r0 = true;
        if (r6 == true) goto L5;
    L27:
        if (r6 == false) goto L29;
    L34:
        BottomPresenter r7 = this.S;
        if (r7 == null) goto L43;
        e0 r8 = r7.getChannel();
        if (r8 == null) goto L43;
        com.yy.hiyo.channel.base.service.y r9 = r8.x();
        if (r9 == null) goto L43;
        if (r9.z0() != true) goto L43;
    L44:
        if (r0 == false) goto L47;
        this.N.setBackgroundResource(R.drawable.icon_channel_up_mic_new);
        return;
    L47:
        return;
    L43:
        r0 = false;
        goto L44
    L29:
        if (this.L.getVisibility() != 0) goto L31;
        boolean r10 = true;
    L32:
        if (r10 == false) goto L34;
        com.yy.weight.extensions.k.E(this.L);
        goto L34
    L31:
        r10 = false;
        goto L32
    L5:
        if (this.L.getVisibility() != 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == true) goto L27;
        com.yy.weight.extensions.k.Y(this.L);
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mic_line_enter_show").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
        ChannelInfo r3 = getChanelInfo();
        if (r3 == null) goto L12;
        String r4 = r3.getChannelId();
    L13:
        String r5 = "";
        if (r4 != null) goto L16;
        r4 = "";
    L16:
        com.yy.yylite.commonbase.hiido.a r12 = r11.p("room_id", r4);
        BottomPresenter r13 = this.S;
        if (r13 == null) goto L26;
        e0 r14 = r13.getChannel();
        if (r14 == null) goto L26;
        com.yy.hiyo.channel.base.service.d1 r15 = r14.t3();
        if (r15 == null) goto L26;
        String r16 = Integer.valueOf(r15.d4()).toString();
        if (r16 == null) goto L26;
        r5 = r16;
    L26:
        com.yy.yylite.commonbase.hiido.i.O(r12.p("user_role", r5));
        goto L34
    L12:
        r4 = null;
        goto L13
    L7:
        r2 = false;
        goto L8
    }

    public void setShareView(int r3) {
        if (r3 != 0) goto L4;
        View r4 = this.F;
        int r0 = 8;
    L8:
        r4.setVisibility(r0);
    L9:
        com.yy.hiyo.channel.cbase.channelhiido.d r5 = com.yy.hiyo.channel.cbase.channelhiido.d.a;
        BottomPresenter r1 = this.S;
        if (r1 == null) goto L12;
        String r2 = r1.e();
    L13:
        r5.f(r2, 2);
        this.F.setOnClickListener(new com.yy.hiyo.channel.component.bottombar.v2.f(this));
        return;
    L12:
        r2 = null;
        goto L13
    L4:
        if (r3 != 1) goto L9;
        r4 = this.F;
        r0 = 0;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setUpMicView(int r3) {
        this.g0 = r3;
        if (r3 != 0) goto L5;
        setUpMicViewVisible(false);
        return;
    L5:
        if (r3 != 1) goto L7;
        setUpMicViewVisible(true);
        return;
    L7:
        if (r3 != 2) goto L9;
        setUpMicViewVisible(true);
        RecycleImageView r4 = this.n;
        int r0 = R.drawable.icon_channel_up_mic;
    L13:
        r4.setBackgroundResource(r0);
        return;
    L9:
        if (r3 != 3) goto L19;
        setUpMicViewVisible(true);
        r4 = this.n;
        r0 = R.drawable.icon_channel_down_mic;
        goto L13
    }

    public final void setUpMicViewType(int r1) {
        this.g0 = r1;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setUpWaitMicVIew(int r3) {
        this.h0 = r3;
        if (r3 != 0) goto L5;
        setUpWaitMicVisible(false);
        return;
    L5:
        if (r3 != 1) goto L7;
        setUpWaitMicVisible(true);
        return;
    L7:
        if (r3 != 2) goto L9;
        setUpWaitMicVisible(true);
        RecycleImageView r4 = this.o;
        int r0 = R.drawable.icon_channel_up_mic;
    L13:
        r4.setBackgroundResource(r0);
        return;
    L9:
        if (r3 != 3) goto L19;
        setUpWaitMicVisible(true);
        r4 = this.o;
        r0 = R.drawable.icon_channel_down_mic;
        goto L13
    }

    public final void setUpWaitMicViewType(int r1) {
        this.h0 = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setViewType(int r10) {
        this.e0 = r10;
        Drawable r0 = this.m.getDrawable();
        if (r0 == null) goto L5;
        int r1 = r0.getLevel();
    L6:
        boolean r5 = true;
        if (r10 != 1) goto L9;
        setBgColor(R.drawable.bg_bottom_base_ffffff);
        View r6 = this.C;
        if (r6 == null) goto L74;
        r6.setBackgroundResource(R.drawable.bg_stroke_white_solid_transparent_input);
    L74:
        YYTextView r7 = this.z;
        if (r7 == null) goto L77;
        r7.setTextColor(com.yy.base.utils.i.e("#ffffff"));
    L77:
        this.m.setImageResource(R.drawable.bottombar_mic_white_v2);
        setMoreBtnVisibility(8);
        GiftBoxView r2 = this.A;
        if (r2 == null) goto L81;
        r2.setVisibility(8);
    L81:
        this.p.setVisibility(0);
        this.p.setImageResource(R.drawable.ico_bottom_pk_white);
    L82:
        d5(r10);
        BottomPresenter r11 = this.S;
        if (r11 == null) goto L85;
        Boolean r12 = Boolean.valueOf(r11.uh());
    L87:
        if (com.yy.appbase.extension.a.a(r12) == false) goto L89;
        com.yy.weight.extensions.k.E(this.k);
    L89:
        this.m.getDrawable().setLevel(r1);
        return;
    L85:
        r12 = null;
        goto L87
    L9:
        if (r10 != 2) goto L11;
        BottomPresenter r3 = this.S;
        if (r3 == null) goto L45;
        e0 r4 = r3.getChannel();
        if (r4 == null) goto L45;
        com.yy.hiyo.channel.base.service.y r8 = r4.x();
        if (r8 == null) goto L45;
        if (r8.z0() != true) goto L45;
        boolean r9 = true;
    L46:
        if (r9 == false) goto L51;
        f5();
        View r13 = this.C;
        if (r13 == null) goto L50;
        r13.setBackgroundResource(R.drawable.bg_33ffffff_input);
    L50:
        setBgColor(0);
    L55:
        YYTextView r14 = this.z;
        if (r14 == null) goto L58;
        r14.setTextColor(com.yy.base.utils.i.e("#d4ffffff"));
    L58:
        this.m.setImageResource(getMicDrawable());
        ChannelInfo r15 = getChanelInfo();
        if (r15 != null) goto L61;
    L63:
        r5 = false;
    L64:
        if (r5 == false) goto L66;
        setMoreBtnVisibility(0);
    L66:
        GiftBoxView r16 = this.A;
        if (r16 == null) goto L70;
        r16.setVisibility(0);
    L70:
        this.p.setVisibility(8);
        A4();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.l0();
        goto L82
    L61:
        if (r15.isAmongUs() == true) goto L63;
    L51:
        View r17 = this.C;
        if (r17 == null) goto L54;
        r17.setBackgroundResource(R.drawable.bg_1a000000);
    L54:
        setBgColor(R.drawable.bg_bottom_white);
    L45:
        r9 = false;
        goto L46
    L11:
        if (r10 != 3) goto L13;
        this.d.setBackgroundColor(com.yy.base.utils.i.e("#4dffc7cc"));
        YYTextView r18 = this.z;
        if (r18 == null) goto L32;
        r18.setTextColor(com.yy.base.utils.i.e("#66ffffff"));
    L32:
        this.h.setImageResource(R.drawable.ico_bottom_add_white);
        this.m.setImageResource(R.drawable.bottombar_mic_white_v2);
        this.p.setImageResource(R.drawable.ico_bottom_pk_white);
        View r19 = this.C;
        if (r19 == null) goto L35;
        r19.setBackgroundResource(R.drawable.bg_33ffffff_input);
    L35:
        setRecordView(0);
        this.G.setBackground(x0.e(R.drawable.bg_bottom_crawler_guest_join));
        this.G.setTextColor(com.yy.base.utils.i.e("#ffffff"));
        goto L82
    L13:
        if (r10 != 4) goto L82;
        setBgColor(R.drawable.bg_bottom_white_basic);
        YYTextView r20 = this.z;
        if (r20 == null) goto L18;
        r20.setBackgroundToNull();
    L18:
        View r21 = this.C;
        if (r21 == null) goto L21;
        r21.setBackgroundResource(R.drawable.bg_bcb8c6_input);
    L21:
        YYTextView r22 = this.z;
        if (r22 == null) goto L24;
        r22.setTextColor(com.yy.base.utils.i.e("#a7aab7"));
    L24:
        this.m.setImageResource(R.drawable.bottombar_mic_black);
        setMoreBtnVisibility(8);
        GiftBoxView r23 = this.A;
        if (r23 == null) goto L28;
        r23.setVisibility(8);
    L28:
        this.p.setVisibility(8);
        this.H.setVisibility(0);
        goto L82
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void setViewVisible(boolean r1) {
        y.a.g(this, r1);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [com.yy.hiyo.mvp.base.h] */
    @Override // com.yy.hiyo.channel.component.bottombar.f
    public void u1(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "headUrl");
        RecycleImageView r0 = this.b0;
        if (r0 == null) goto L6;
        com.yy.base.imageloader.g.K(r0, r7, R.drawable.icon_default_photo);
        return;
    L6:
        PopupWindow r1 = this.c0.get(1);
        if (r1 != null) goto L9;
    L11:
        View r2 = View.inflate(getContext(), R.layout.layout_channel_im_msg_bubble, null);
        this.b0 = (RecycleImageView) r2.findViewById(R.id.userIconIv);
        View r3 = r2.findViewById(R.id.content);
        com.yy.base.imageloader.g.K(this.b0, r7, R.drawable.icon_default_photo);
        float r4 = 20;
        final PopupWindow r8 = new PopupWindow(r2, w0.i() - w0.d(r4), w0.d(62));
        r3.setOnClickListener(new n(this, r8));
        this.c0.put(1, r8);
        r8.setOutsideTouchable(true);
        r8.setOnDismissListener(new o(this));
        int r5 = w0.d(r4);
        int r6 = w0.d(55);
        if (SystemUtils.v(getContext()) == false) goto L14;
        r6 = r6 + SystemUtils.i(getContext());
    L14:
        r8.showAtLocation(this.d, 8388691, r5, r6);
        com.yy.base.taskexecutor.u.X(new p(r8), 5000);
        BottomPresenter r9 = this.S;
        Intrinsics.e(r9);
        BottomPresenter r10 = (BottomPresenter) r9.getMvpContext().getPresenter(BottomPresenter.class);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.f2(r10.uh(), r10.eg(), "4");
        return;
    L9:
        if (r1.isShowing() == false) goto L11;
    }
}
