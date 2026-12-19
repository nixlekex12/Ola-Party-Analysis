package com.yy.game.gamemodule.pkgame.gameresult.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.GameResultMsgBean;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.image.CircleImageView;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class l extends r {

    @Nullable
    private final com.yy.game.gamemodule.pkgame.gameresult.l s0;

    @Nullable
    private com.yy.weight.bubble.k t0;

    @Nullable
    private com.yy.weight.bubble.k u0;

    @Nullable
    private FollowView v0;

    @Nullable
    private FollowView w0;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ YYSvgaImageView a;

        a(YYSvgaImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            this.a.setLoops(1);
            this.a.setClearsAfterStop(false);
            this.a.G(1, false);
        }
    }

    public static final class b implements com.yy.weight.bubble.l {
        b() {
        }

        @Override // com.yy.weight.bubble.l
        public void onDismiss() {
            com.yy.base.logger.m.l("GameResultPagerNew", "showDrawerEntryBubble onDismiss", new Object[0]);
        }
    }

    public l(@Nullable Context r3, @Nullable com.yy.game.gamemodule.pkgame.gameresult.l r4, @Nullable GameInfo r5) {
        super(r3, r4, r5);
        this.s0 = r4;
        GameResultAvatarView r6 = this.M;
        if (r6 == null) goto L11;
        View r7 = r6.w;
        if (r7 == null) goto L11;
        ViewGroup.LayoutParams r0 = r7.getLayoutParams();
        if (r0 == null) goto L10;
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        r1.topMargin = w0.d(50);
        r7.setLayoutParams(r1);
        goto L11
    L10:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L11:
        GameResultAvatarView r8 = this.N;
        if (r8 == null) goto L20;
        View r9 = r8.w;
        if (r9 == null) goto L20;
        ViewGroup.LayoutParams r2 = r9.getLayoutParams();
        if (r2 == null) goto L19;
        RelativeLayout.LayoutParams r10 = (RelativeLayout.LayoutParams) r2;
        r10.topMargin = w0.d(50);
        r9.setLayoutParams(r10);
        goto L20
    L19:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L20:
        View r11 = this.q0;
        if (r11 == null) goto L23;
        r11.setPadding(0, 0, 0, w0.d(10));
    L23:
        GameResultAvatarView r12 = this.M;
        if (r12 == null) goto L28;
        YYPlaceHolderView r13 = r12.n;
        if (r13 == null) goto L28;
        FollowView r14 = d2(r13);
        this.v0 = r14;
        this.M.d0(r14);
    L28:
        GameResultAvatarView r15 = this.N;
        if (r15 == null) goto L34;
        YYPlaceHolderView r16 = r15.n;
        if (r16 == null) goto L35;
        FollowView r17 = d2(r16);
        this.w0 = r17;
        this.N.d0(r17);
        return;
    L35:
        return;
    }

    public static /* synthetic */ void U1(YYSvgaImageView r0, l r1, View r2) {
        c2(r0, r1, r2);
    }

    private final void Z1(LinearLayout r3) {
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(-2, -2);
        r0.setMargins(0, 0, 0, 0);
        r3.addView(this.l, r0);
    }

    private final void a2(Context r6, LinearLayout r7) {
        ViewGroup.LayoutParams r0 = new LinearLayout.LayoutParams(w0.d(44.0f), w0.d(30.0f));
        final YYSvgaImageView r1 = new YYSvgaImageView(r6);
        r1.setFillMode(SVGAImageView.FillMode.Forward);
        r1.setOnClickListener(new k(r1, this));
        r7.addView(r1, r0);
        View r2 = new YYView(r6);
        r2.setBackgroundColor(com.yy.base.utils.i.e("#33ffffff"));
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(w0.d(1.0f), w0.d(13.0f));
        r8.setMargins(w0.d(14.0f), 0, w0.d(14.0f), 0);
        r7.addView(r2, r8);
        DyResLoader r9 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r10 = com.yy.game.a.l0;
        Intrinsics.checkNotNullExpressionValue(r10, "wofangdianzan");
        r9.k(r1, r10, new a(r1));
    }

    private static final void c2(YYSvgaImageView r0, l r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$svgaLikeNew");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.A();
        r1.C0();
        r0.setEnabled(false);
    }

    private final FollowView d2(YYPlaceHolderView r5) {
        if (r5 == null) goto L8;
        ViewGroup.LayoutParams r0 = r5.getLayoutParams();
        if (r0 == null) goto L7;
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        r1.addRule(1, -1);
        r1.addRule(3, R.id.layout_name);
        r1.addRule(14, -1);
        r5.setLayoutParams(r1);
        goto L8
    L7:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L8:
        View r2 = View.inflate(getContext(), R.layout.layout_game_result_follow_new, null);
        if ((r2 instanceof FollowView) == false) goto L14;
        if (r5 == null) goto L13;
        r5.c(r2);
        FollowView r6 = (FollowView) r2;
        r6.Cc();
        ViewGroup.LayoutParams r3 = r6.getLayoutParams();
        r3.width = w0.d(40.0f);
        r3.height = w0.d(24.0f);
        r6.setLayoutParams(r3);
    L13:
        return (FollowView) r2;
    L14:
        return null;
    }

    private final void e2(GameResultMsgBean r5, com.yy.weight.bubble.k r6) {
        RecycleImageView r0 = (RecycleImageView) r6.getContentView().findViewById(R.id.game_img);
        TextView r7 = (TextView) r6.getContentView().findViewById(R.id.game_result_im1_tv);
        if (p1.G(r5.b()) == false) goto L8;
        if (r0 == null) goto L7;
        r0.setVisibility(0);
    L7:
        float r2 = 40;
        com.yy.base.imageloader.g.C(r0, r5.b(), w0.d(r2), w0.d(r2));
    L12:
        if (TextUtils.isEmpty(r5.b()) == false) goto L16;
        if (r7 == null) goto L21;
        CharSequence r8 = EmojiManager.INSTANCE.getExpressionString(r5.a().toString());
    L19:
        r7.setText(r8);
        return;
    L21:
        return;
    L16:
        if (r7 == null) goto L22;
        r8 = r5.a();
        goto L19
    L22:
        return;
    L8:
        if (r0 == null) goto L12;
        r0.setVisibility(8);
        goto L12
    }

    private final com.yy.weight.bubble.k f2(GameResultMsgBean r6, CircleImageView r7, com.yy.weight.bubble.k r8) {
        if (r8 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L11;
        e2(r6, r8);
        return r8;
    L11:
        View r9 = View.inflate(getContext(), R.layout.game_result_msg_bubble, null);
        BubbleLinearLayout r3 = (BubbleLinearLayout) r9.findViewById(R.id.msg_layout_1);
        Intrinsics.checkNotNullExpressionValue(r9, "createBubbleView");
        Intrinsics.checkNotNullExpressionValue(r3, "linearLayout");
        com.yy.weight.bubble.k r4 = new com.yy.weight.bubble.k(r9, r3);
        e2(r6, r4);
        r4.setFocusable(false);
        r4.setCancelOnTouchOutside(false);
        r4.setCancelOnTouch(false);
        r4.setCancelOnLater(0);
        r4.setOnDismissListener(new b());
        r4.Bc(r7, this, BubbleStyle.ArrowDirection.Down, w0.d(1));
        return r4;
    L5:
        if (r8.isShowing() != true) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r
    protected void C1() {
        YYLinearLayout r0 = this.o0;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.Y(r0);
    L5:
        com.yy.game.gamemodule.pkgame.gameresult.l r1 = this.h;
        if (r1 == null) goto L8;
        r1.i2("like_show");
    L8:
        com.yy.game.gamemodule.pkgame.gameresult.l r2 = this.h;
        if (r2 == null) goto L12;
        r2.i2("emoji_show");
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r
    public void G0() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r, com.yy.game.gamemodule.pkgame.gameresult.n
    public void S0() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r
    protected void V0() {
        super.V0();
        RecycleImageView r0 = this.j;
        Intrinsics.checkNotNullExpressionValue(r0, "mTopBg");
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L7;
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) r1;
        r2.height = w0.d(320);
        r0.setLayoutParams(r2);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r, com.yy.game.gamemodule.pkgame.gameresult.n
    public void Y0(@Nullable UserInfoKS r5, @Nullable UserInfoKS r6) {
        super.Y0(r5, r6);
        if (r5 == null) goto L7;
        FollowView r1 = this.v0;
        if (r1 == null) goto L7;
        r1.lc(r5.uid, com.yy.hiyo.relation.base.follow.c.a.b("51"));
    L7:
        if (r6 == null) goto L12;
        FollowView r7 = this.w0;
        if (r7 == null) goto L13;
        r7.lc(r6.uid, com.yy.hiyo.relation.base.follow.c.a.b("51"));
        return;
    L13:
        return;
    }

    @Nullable
    public final com.yy.game.gamemodule.pkgame.gameresult.l getUiCallbacks() {
        return this.s0;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r, com.yy.game.gamemodule.pkgame.gameresult.ui.BaseResultPager, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r, com.yy.game.gamemodule.pkgame.gameresult.n
    public void p1(@Nullable LinkedList<GameResultMsgBean> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.size() <= 0) goto L19;
        U();
        E0();
        GameResultAvatarView r0 = this.N;
        if (r0 == null) goto L17;
        CircleImageView r1 = r0.d;
        if (r1 != null) goto L11;
        return;
    L11:
        if (r4.size() <= 1) goto L13;
        GameResultMsgBean r5 = r4.getLast();
    L14:
        GameResultMsgBean r6 = r5;
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.MessageBody.MSG);
        this.t0 = f2(r6, r1, this.t0);
        return;
    L13:
        r5 = r4.getFirst();
        goto L14
    L17:
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r
    protected void u0(@Nullable Context r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        YYLinearLayout r1 = new YYLinearLayout(r4);
        this.o0 = r1;
        r1.setOrientation(0);
        this.o0.setGravity(17);
        r0.addRule(3, R.id.game_result_top_bg);
        r0.addRule(2, R.id.btnContainer);
        View r2 = this.i;
        if ((r2 instanceof ViewGroup) == false) goto L7;
        ViewGroup r3 = (ViewGroup) r2;
    L8:
        if (r3 == null) goto L10;
        r3.addView(this.o0, r0);
    L10:
        YYLinearLayout r5 = this.o0;
        Intrinsics.checkNotNullExpressionValue(r5, "mExpressContainer");
        a2(r4, r5);
        YYLinearLayout r6 = this.o0;
        Intrinsics.checkNotNullExpressionValue(r6, "mExpressContainer");
        Z1(r6);
        YYLinearLayout r7 = this.o0;
        if (r7 == null) goto L14;
        com.yy.weight.extensions.k.E(r7);
        return;
    L14:
        return;
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r, com.yy.game.gamemodule.pkgame.gameresult.n
    public void z2(@Nullable LinkedList<GameResultMsgBean> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.size() > 0) goto L7;
        return;
    L7:
        if (this.g == false) goto L9;
        this.M.b0();
    L9:
        GameResultAvatarView r0 = this.M;
        if (r0 == null) goto L20;
        CircleImageView r1 = r0.d;
        if (r1 != null) goto L14;
        return;
    L14:
        if (r4.size() <= 1) goto L16;
        GameResultMsgBean r5 = r4.getLast();
    L17:
        GameResultMsgBean r6 = r5;
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.MessageBody.MSG);
        this.u0 = f2(r6, r1, this.u0);
        return;
    L16:
        r5 = r4.getFirst();
        goto L17
    }
}
