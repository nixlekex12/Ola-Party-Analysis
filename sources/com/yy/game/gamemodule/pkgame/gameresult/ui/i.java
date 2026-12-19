package com.yy.game.gamemodule.pkgame.gameresult.ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.GameResultPagerWithGallery;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.GameResultMsgBean;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.image.CircleImageView;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class i extends GameResultPagerWithGallery {

    @NotNull
    private final com.yy.game.gamemodule.pkgame.gameresult.l n;
    private boolean o;

    @Nullable
    private com.yy.weight.bubble.k p;

    @Nullable
    private com.yy.weight.bubble.k q;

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

    public static final class b implements com.yy.hiyo.relation.base.follow.view.c {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.c
        public void a(@NotNull RelationInfo r2, @Nullable Relation r3) {
            Intrinsics.checkNotNullParameter(r2, "followStatus");
            if (r2.isFollow() == true) goto L6;
            i.y4(this.a).c.setClickable(true);
        L9:
            i.C4(this.a, true);
            return;
        L6:
            if (i.z4(this.a) == true) goto L8;
            i.y4(this.a).c.setVisibility(8);
        L8:
            i.y4(this.a).c.setClickable(false);
            goto L9
        }
    }

    public static final class c implements com.yy.weight.bubble.l {
        c() {
        }

        @Override // com.yy.weight.bubble.l
        public void onDismiss() {
            com.yy.base.logger.m.l("GameResultPagerNew", "showDrawerEntryBubble onDismiss", new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ String a;
        final /* synthetic */ UserInfoKS b;
        final /* synthetic */ i c;

        d(String r1, UserInfoKS r2, i r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "followStatus");
            if (r4.isFollow() == true) goto L5;
            com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
            String r2 = "follow_click";
        L6:
            com.yy.yylite.commonbase.hiido.i.O(r5.p("function_id", r2).p("follow_enter_type", this.a));
            UserInfoKS r6 = this.b;
            if (r6 == null) goto L11;
            i r0 = this.c;
            String r1 = x0.k(R.string.im_follow_msg);
            Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.im_follow_msg)");
            i.A4(r0, r1, r6);
            return false;
        L11:
            return false;
        L5:
            r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
            r2 = "no_follow_click";
            goto L6
        }
    }

    public i(@Nullable Context r2, @NotNull com.yy.game.gamemodule.pkgame.gameresult.l r3, @NotNull GameInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "mUiCallbacks");
        Intrinsics.checkNotNullParameter(r4, "mGameInfo");
        super(r2, r3, r4);
        this.n = r3;
        E4(r2);
    }

    public static final /* synthetic */ void A4(i r0, String r1, UserInfoKS r2) {
        r0.M4(r1, r2);
    }

    public static final /* synthetic */ void C4(i r0, boolean r1) {
        r0.o = r1;
    }

    private final void E4(Context r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        getBinding().b.setOrientation(0);
        getBinding().b.setGravity(17);
        YYLinearLayout r0 = getBinding().b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.expressContainer");
        H4(r3, r0);
        YYLinearLayout r4 = getBinding().b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.expressContainer");
        G4(r4);
        YYLinearLayout r5 = getBinding().b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.expressContainer");
        com.yy.weight.extensions.k.E(r5);
        L4();
    }

    private final void G4(LinearLayout r3) {
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(-2, -2);
        r0.setMargins(0, 0, 0, 0);
        r3.addView(this.n.sm(), r0);
    }

    private final void H4(Context r6, LinearLayout r7) {
        ViewGroup.LayoutParams r0 = new LinearLayout.LayoutParams(w0.d(44.0f), w0.d(30.0f));
        final YYSvgaImageView r1 = new YYSvgaImageView(r6);
        r1.setFillMode(SVGAImageView.FillMode.Forward);
        r1.setOnClickListener(new h(r1, this));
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

    private static final void K4(YYSvgaImageView r0, i r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$svgaLikeNew");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.A();
        r1.n.C0();
        r0.setEnabled(false);
    }

    private final void L4() {
        getBinding().c.setFollowStatusListener(new b(this));
    }

    private final void M4(final String r2, final UserInfoKS r3) {
        u.q(new g(r2, r3));
    }

    private static final void O4(String r9, UserInfoKS r10) {
        Intrinsics.checkNotNullParameter(r9, "$barrageMsg");
        Intrinsics.checkNotNullParameter(r10, "$otherUserInfo");
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r11 = com.yy.hiyo.im.n.a.J(r9, r10.uid, r10.avatar, r10.nick, null, false);
        c0 r12 = ServiceManagerProxy.d();
        Intrinsics.e(r12);
        ((com.yy.hiyo.im.r) r12.U(com.yy.hiyo.im.r.class)).wx().c((com.yy.hiyo.im.base.m) r11.first, (ImMessageDBBean) r11.second, null);
    }

    private final void R4(GameResultMsgBean r5, com.yy.weight.bubble.k r6) {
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

    private final com.yy.weight.bubble.k S4(GameResultMsgBean r6, CircleImageView r7, com.yy.weight.bubble.k r8) {
        if (r8 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L11;
        R4(r6, r8);
        return r8;
    L11:
        View r9 = View.inflate(getContext(), R.layout.game_result_msg_bubble, null);
        BubbleLinearLayout r3 = (BubbleLinearLayout) r9.findViewById(R.id.msg_layout_1);
        Intrinsics.checkNotNullExpressionValue(r9, "createBubbleView");
        Intrinsics.checkNotNullExpressionValue(r3, "linearLayout");
        com.yy.weight.bubble.k r4 = new com.yy.weight.bubble.k(r9, r3);
        R4(r6, r4);
        r4.setFocusable(false);
        r4.setCancelOnTouchOutside(false);
        r4.setCancelOnTouch(false);
        r4.setCancelOnLater(0);
        r4.setOnDismissListener(new c());
        r4.Bc(r7, this, BubbleStyle.ArrowDirection.Down, w0.d(1));
        return r4;
    L5:
        if (r8.isShowing() != true) goto L7;
        r2 = true;
        goto L8
    }

    public static /* synthetic */ void w4(String r0, UserInfoKS r1) {
        O4(r0, r1);
    }

    public static /* synthetic */ void x4(YYSvgaImageView r0, i r1, View r2) {
        K4(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.game.databinding.k y4(i r0) {
        return r0.getBinding();
    }

    public static final /* synthetic */ boolean z4(i r0) {
        return r0.o;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.GameResultPagerWithGallery, com.yy.game.gamemodule.pkgame.gameresult.n
    public void Y0(@Nullable UserInfoKS r5, @Nullable UserInfoKS r6) {
        super.Y0(r5, r6);
        FollowView r7 = getBinding().c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.followView");
        com.yy.weight.extensions.k.Y(r7);
        FollowView r8 = getBinding().c;
        if (r6 == null) goto L5;
        long r0 = r6.uid;
    L6:
        r8.lc(r0, com.yy.hiyo.relation.base.follow.c.a.b("25"));
        getBinding().c.setClickInterceptor(new d("25", r6, this));
        return;
    L5:
        r0 = 0;
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.GameResultPagerWithGallery, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.GameResultPagerWithGallery
    protected void n4() {
        super.n4();
        YYLinearLayout r0 = getBinding().b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.expressContainer");
        com.yy.weight.extensions.k.Y(r0);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.GameResultPagerWithGallery, com.yy.game.gamemodule.pkgame.gameresult.n
    public void p1(@Nullable LinkedList<GameResultMsgBean> r4) {
        super.p1(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.size() <= 0) goto L22;
        CircleImageView r0 = getBinding().i.getBinding().b;
        boolean r2 = true;
        if (r4.size() <= 1) goto L10;
        GameResultMsgBean r5 = r4.getLast();
    L11:
        GameResultMsgBean r6 = r5;
        CharSequence r1 = r6.a();
        if (r1 != null) goto L14;
    L17:
        if (r2 == false) goto L19;
        return;
    L19:
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullExpressionValue(r0, "it");
        this.p = S4(r6, r0, this.p);
        return;
    L14:
        if (r1.length() == 0) goto L17;
        r2 = false;
        goto L17
    L10:
        r5 = r4.getFirst();
        goto L11
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.GameResultPagerWithGallery, com.yy.game.gamemodule.pkgame.gameresult.n
    public void z2(@Nullable LinkedList<GameResultMsgBean> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.size() <= 0) goto L21;
        CircleImageView r0 = getBinding().k.getBinding().b;
        boolean r2 = true;
        if (r4.size() <= 1) goto L9;
        GameResultMsgBean r5 = r4.getLast();
    L10:
        GameResultMsgBean r6 = r5;
        CharSequence r1 = r6.a();
        if (r1 != null) goto L13;
    L16:
        if (r2 == false) goto L18;
        return;
    L18:
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullExpressionValue(r0, "it");
        this.q = S4(r6, r0, this.q);
        return;
    L13:
        if (r1.length() == 0) goto L16;
        r2 = false;
        goto L16
    L9:
        r5 = r4.getFirst();
        goto L10
    }
}
