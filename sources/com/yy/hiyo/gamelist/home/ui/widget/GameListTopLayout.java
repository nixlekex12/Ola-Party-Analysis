package com.yy.hiyo.gamelist.home.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.s0;
import com.yy.base.utils.t1;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.databinding.w;
import com.yy.hiyo.newhome.v5.GameListTopUserInfoData;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import net.ihago.money.api.appconfigcenter.PictureType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
@SourceDebugExtension
public final class GameListTopLayout extends YYConstraintLayout implements com.yy.hiyo.newhome.v5.a.InterfaceC2203a {

    @NotNull
    private static final a k = null;

    @NotNull
    private final w d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @Nullable
    private GameListTopUserInfoData g;
    private boolean h;

    @Nullable
    private i i;

    @NotNull
    private Runnable j;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.callback.f {
        final /* synthetic */ GameListTopLayout a;
        final /* synthetic */ View b;

        b(GameListTopLayout r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            super.onAnimationEnd(r4);
            m.l("GameListTopLayout", "startHideAnim end", new Object[0]);
            GameListTopLayout.z3(this.a, false);
            k.E(this.b);
            GameListTopLayout.B3(this.a);
        }
    }

    public static final class c extends com.yy.appbase.callback.f {
        final /* synthetic */ GameListTopLayout a;
        final /* synthetic */ View b;
        final /* synthetic */ int c;

        c(GameListTopLayout r1, View r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            this.a.Q3(this.b, this.c + 1);
        }
    }

    public static final class d extends com.yy.appbase.callback.f {
        final /* synthetic */ GameListTopLayout a;
        final /* synthetic */ View b;

        d(GameListTopLayout r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            this.a.Q3(this.b, 0);
        }
    }

    static {
        k = new a(null);
    }

    public GameListTopLayout(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        w r7 = w.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…eListTopBinding::inflate)");
        this.d = r7;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.j = new com.yy.hiyo.gamelist.home.ui.widget.a(this);
        J3();
        ServiceManagerProxy.c().d(g0.class, new com.yy.hiyo.gamelist.home.ui.widget.b(this));
        com.yy.hiyo.newhome.v5.a r8 = (com.yy.hiyo.newhome.v5.a) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.a.class);
        if (r8 == null) goto L13;
        r8.sd(this);
        return;
    L13:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = w.b(r9, this);
        goto L7
    }

    public GameListTopLayout(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        w r8 = w.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…eListTopBinding::inflate)");
        this.d = r8;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.j = new com.yy.hiyo.gamelist.home.ui.widget.a(this);
        J3();
        ServiceManagerProxy.c().d(g0.class, new com.yy.hiyo.gamelist.home.ui.widget.b(this));
        com.yy.hiyo.newhome.v5.a r9 = (com.yy.hiyo.newhome.v5.a) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.a.class);
        if (r9 == null) goto L13;
        r9.sd(this);
        return;
    L13:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = w.b(r10, this);
        goto L7
    }

    public static final /* synthetic */ void B3(GameListTopLayout r0) {
        r0.T3();
    }

    private final String C3(String r3, String r4) {
        HashMap r0 = new HashMap(1);
        r0.put("gameId", r4);
        String r5 = t1.b(r3, r0);
        Intrinsics.checkNotNullExpressionValue(r5, "addParams(url, param)");
        return r5;
    }

    private final boolean D3() {
        if (com.yy.appbase.account.b.r() == false) goto L5;
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_BASE_LOGIN_OPEN_WINDOW;
        Bundle r1 = new Bundle();
        r1.putInt("key_login_source", 4);
        r0.setData(r1);
        v.r().v(r0);
        return false;
    L5:
        return true;
    }

    private final void H3(View r5, ActivityBannerInfo r6) {
        float r0 = 30;
        int r1 = w0.d(r0);
        int r2 = w0.d(r0);
        Integer r3 = r6.pic_width;
        Intrinsics.checkNotNullExpressionValue(r3, "activity.pic_width");
        if (r3.intValue() <= 0) goto L6;
        Integer r4 = r6.pic_width;
        Intrinsics.checkNotNullExpressionValue(r4, "activity.pic_width");
        r1 = w0.d(r4.floatValue());
    L6:
        Integer r7 = r6.pic_height;
        Intrinsics.checkNotNullExpressionValue(r7, "activity.pic_height");
        if (r7.intValue() <= 0) goto L10;
        Integer r8 = r6.pic_height;
        Intrinsics.checkNotNullExpressionValue(r8, "activity.pic_height");
        r2 = w0.d(r8.floatValue());
    L10:
        r5.getLayoutParams().width = r1;
        r5.getLayoutParams().height = r2;
    }

    private final void J3() {
        k.k(this.d.d, 0, new GameListTopLayout$initListener$1(this), 1, null);
        final View.OnClickListener r0 = new e(this);
        k.k(this.d.i, 0, new GameListTopLayout$initListener$2(r0), 1, null);
        k.k(this.d.g, 0, new GameListTopLayout$initListener$3(r0), 1, null);
        k.k(this.d.c, 0, new GameListTopLayout$initListener$4(this), 1, null);
        k.k(this.d.k, 0, new GameListTopLayout$initListener$5(this), 1, null);
    }

    private static final void K3(GameListTopLayout r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        GameListTopUserInfoData r5 = r3.g;
        if (r5 == null) goto L35;
        String r6 = r5.getJumpUrl();
        if (r6 == null) goto L36;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("function_id", "game_icon_click"));
        GameListTopUserInfoData r0 = r3.g;
        if (r0 == null) goto L9;
        String r1 = r0.getGameId();
    L11:
        if (CommonExtensionsKt.k(r1) == false) goto L13;
        GameListTopUserInfoData r2 = r3.g;
        Intrinsics.e(r2);
        r6 = r3.C3(r6, r2.getGameId());
    L13:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r6);
        GameListTopUserInfoData r7 = r3.g;
        boolean r8 = true;
        if (r7 != null) goto L16;
    L18:
        r8 = false;
    L19:
        if (r8 == false) goto L26;
        GameListTopUserInfoData r9 = r3.g;
        if (r9 == null) goto L23;
        int r10 = r9.getMaxActId();
    L24:
        if (r10 <= 0) goto L26;
        GameListTopUserInfoData r11 = r3.g;
        Intrinsics.e(r11);
        d1.w("key_banner_max_id", r11.getMaxActId());
        goto L26
    L23:
        r10 = -1;
    L26:
        GameListTopUserInfoData r12 = r3.g;
        if (r12 == null) goto L30;
        r12.setRedPoint(false);
    L30:
        GameListTopUserInfoData r13 = r3.g;
        if (r13 == null) goto L37;
        r13.setGameId("");
        return;
    L37:
        return;
    L16:
        if (r7.getRedPoint() != true) goto L18;
    L9:
        r1 = null;
        goto L11
    L36:
        return;
    }

    private final void L3(View r4, String r5) {
        Context r1 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "view.context");
        this.i = new i.a(r1).e(r4).f(r5).b();
    }

    private static final void M3(GameListTopLayout r2, g0 r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        UserInfoKS r4 = r3.u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r4, "service.getUserInfo(AccountUtil.getUid())");
        r2.setUserAvatar(r4.avatar);
        r2.setUserNickname(r4.nick);
    }

    private static final void N3(GameListTopLayout r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.O3();
    }

    private final void O3() {
        String r1 = "";
        String r2 = d1.p("key_bubble_game_top_time", "");
        GameListTopUserInfoData r3 = this.g;
        if (r3 == null) goto L5;
        String r4 = r3.getBubbleContent();
    L7:
        if (r2.equals(r4) == false) goto L9;
        return;
    L9:
        CircleImageView r5 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.rivGameIcon");
        if (r5.getVisibility() != 0) goto L12;
        boolean r6 = true;
    L14:
        if (r6 == true) goto L17;
        m.l("GameListTopLayout", "showPopWindow return gone", new Object[0]);
        return;
    L17:
        CircleImageView r7 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.rivGameIcon");
        GameListTopUserInfoData r8 = this.g;
        if (r8 == null) goto L21;
        String r9 = r8.getBubbleContent();
        if (r9 == null) goto L21;
    L22:
        L3(r7, r9);
        m.l("GameListTopLayout", "showPopWindow", new Object[0]);
        u.Z(this.j);
        u.X(this.j, 5000);
        GameListTopUserInfoData r10 = this.g;
        if (r10 == null) goto L28;
        String r11 = r10.getBubbleContent();
        if (r11 == null) goto L28;
        r1 = r11;
    L28:
        d1.y("key_bubble_game_top_time", r1);
        return;
    L21:
        r9 = "";
        goto L22
    L12:
        r6 = false;
        goto L14
    L5:
        r4 = null;
        goto L7
    }

    private final void P3(View r7) {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r7, "");
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, r7, "");
        r2.setDuration(400);
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r3 = com.yy.base.ani.g.b(r7, "scaleX", new float[]{1.0f, 1.2f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(r7, "scaleY", new float[]{1.0f, 1.2f, 1.0f});
        ObjectAnimator r4 = com.yy.base.ani.g.b(r7, "alpha", new float[]{1.0f, 0.0f});
        r2.play(r3).with(r1).with(r4);
        Intrinsics.e(r0);
        r0.play(r2);
        r0.addListener(new b(this, r7));
        r0.start();
    }

    private final void R3(View r7) {
        if (this.h == false) goto L6;
        m.l("GameListTopLayout", "startShowAnim isAnim " + this.h, new Object[0]);
        return;
    L6:
        this.h = true;
        T3();
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r7, "");
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, r7, "");
        r2.setDuration(400);
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r3 = com.yy.base.ani.g.b(r7, "scaleX", new float[]{0.0f, 1.2f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(r7, "scaleY", new float[]{0.0f, 1.2f, 1.0f});
        r2.play(r3).with(r1).with(com.yy.base.ani.g.b(r7, "alpha", new float[]{0.0f, 1.0f}));
        Intrinsics.e(r0);
        r0.play(r2);
        r0.addListener(new d(this, r7));
        r0.start();
    }

    private static final void S3(GameListTopLayout r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        i r2 = r1.i;
        if (r2 == null) goto L6;
        r2.e();
        return;
    }

    private final void T3() {
        GameListTopUserInfoData r0 = this.g;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L9:
        if (r1 == true) goto L11;
    L13:
        CircleImageView r2 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.redPoint");
        k.E(r2);
        return;
    L11:
        if (this.h == true) goto L13;
        CircleImageView r3 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.redPoint");
        k.Y(r3);
        return;
    L5:
        if (r0.getRedPoint() != true) goto L7;
        goto L7
    }

    public static /* synthetic */ void r3(GameListTopLayout r0) {
        S3(r0);
    }

    public static /* synthetic */ void s3(GameListTopLayout r0) {
        N3(r0);
    }

    private final void setBannerInfo(ActivityBannerInfo r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "act_entrance_show").p("act_id", String.valueOf(r4.id)));
        Integer r0 = r4.pic_type;
        int r1 = PictureType.DynamicPic.getValue();
        if (r0 != null) goto L6;
    L8:
        int r2 = PictureType.StaticPic.getValue();
        if (r0 != null) goto L12;
        return;
    L12:
        if (r0.intValue() != r2) goto L16;
        CircleImageView r3 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.rivActivity");
        k.Y(r3);
        CircleImageView r5 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.rivActivity");
        H3(r5, r4);
        CircleImageView r6 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r6, "vb.rivActivity");
        String r7 = r4.pic_url;
        Intrinsics.checkNotNullExpressionValue(r7, "activity.pic_url");
        int r8 = this.d.g.getLayoutParams().width;
        int r9 = this.d.g.getLayoutParams().height;
        HgImageLoader.t(r6).l(r7).y(r8, r9).m();
        return;
    L16:
        return;
    L6:
        if (r0.intValue() != r1) goto L8;
        YYSvgaImageView r10 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r10, "vb.svgaActivity");
        k.Y(r10);
        YYSvgaImageView r11 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r11, "vb.svgaActivity");
        H3(r11, r4);
        com.yy.framework.core.ui.svga.i.m(this.d.i, r4.pic_url, true);
    }

    private final void setUserAvatar(String r4) {
        if (r4 == null) goto L5;
        CircleImageView r0 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.civUserAvatar");
        float r1 = 30;
        HgImageLoader.t(r0).l(r4).y(w0.d(r1), w0.d(r1)).m();
        return;
    }

    private final void setUserNickname(String r2) {
        if (com.yy.appbase.account.b.r() == false) goto L5;
        this.d.k.setText(R.string.game_list_top_user_info_layout_guest_tips);
        return;
    L5:
        this.d.k.setText(r2);
    }

    public static /* synthetic */ void t3(GameListTopLayout r0, g0 r1) {
        M3(r0, r1);
    }

    public static /* synthetic */ void u3(GameListTopLayout r0, View r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void v3(GameListTopLayout r0, g0 r1) {
        w3(r0, r1);
    }

    private static final void w3(GameListTopLayout r2, g0 r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        UserInfoKS r4 = r3.u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r4, "service.getUserInfo(AccountUtil.getUid())");
        r2.f.d(r4);
    }

    public static final /* synthetic */ boolean y3(GameListTopLayout r0) {
        return r0.D3();
    }

    public static final /* synthetic */ void z3(GameListTopLayout r0, boolean r1) {
        r0.h = r1;
    }

    public final void Q3(@NotNull View r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "view");
        if (r6 < 4) goto L6;
        P3(r5);
        return;
    L6:
        m.l("GameListTopLayout", "startRepeatScaleAnim repeatCount " + r6, new Object[0]);
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r5, "");
        r0.setDuration(400);
        r0.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r2 = com.yy.base.ani.g.b(r5, "scaleX", new float[]{1.0f, 1.2f, 1.0f});
        r0.play(r2).with(com.yy.base.ani.g.b(r5, "scaleY", new float[]{1.0f, 1.2f, 1.0f}));
        r0.addListener(new c(this, r5, r6));
        r0.setStartDelay(1600);
        r0.start();
    }

    @Override // com.yy.hiyo.newhome.v5.a.InterfaceC2203a
    @Nullable
    public Point getTopViewLocation() {
        Rect r0 = new Rect();
        if (this.d.g.getGlobalVisibleRect(r0) == true) goto L7;
        return new Point(-1, -1);
    L7:
        return new Point(r0.left, r0.top);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "account_change", sourceClass = GameListTopUserInfoData.class, thread = 1)
    public final void onAccountChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        ServiceManagerProxy.c().d(g0.class, new com.yy.hiyo.gamelist.home.ui.widget.c(this));
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    public final void onAvatarUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        setUserAvatar((String) r2.o());
    }

    @KvoMethodAnnotation(name = "coin", sourceClass = GameListTopUserInfoData.class, thread = 1)
    public final void onCoinsUpdate(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        Long r5 = (Long) r4.o();
        if (r5 != null) goto L5;
        r5 = 0L;
    L5:
        long r0 = r5.longValue();
        this.d.j.setText(s0.a.c(r0));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a();
    }

    @KvoMethodAnnotation(name = "game_anim", sourceClass = GameListTopUserInfoData.class, thread = 1)
    public final void onGameIconUpdate(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        String r6 = (String) r5.o();
        if (r6 != null) goto L5;
    L8:
        boolean r0 = true;
    L10:
        if (r0 == false) goto L13;
        CircleImageView r7 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.rivGameIcon");
        k.E(r7);
        return;
    L13:
        if (this.d.h.getVisibility() == 0) goto L15;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("function_id", "game_icon_show"));
    L15:
        CircleImageView r1 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.rivGameIcon");
        k.Y(r1);
        CircleImageView r2 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.rivGameIcon");
        int r3 = this.d.h.getLayoutParams().width;
        int r4 = this.d.h.getLayoutParams().height;
        HgImageLoader.t(r2).l(r6).y(r3, r4).m();
        CircleImageView r8 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.rivGameIcon");
        R3(r8);
        u.X(new com.yy.hiyo.gamelist.home.ui.widget.d(this), 1000);
        return;
    L5:
        if (r6.length() == 0) goto L8;
        r0 = false;
        goto L10
    }

    @KvoMethodAnnotation(name = "icon_url", sourceClass = GameListTopUserInfoData.class, thread = 1)
    public final void onIconUpdate(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        String r6 = (String) r5.o();
        if (r6 != null) goto L5;
    L8:
        boolean r0 = true;
    L10:
        if (r0 == false) goto L13;
        CircleImageView r7 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.rivActivity");
        k.E(r7);
        YYSvgaImageView r8 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.svgaActivity");
        k.E(r8);
        return;
    L13:
        if (this.d.g.getVisibility() == 0) goto L15;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("function_id", "game_icon_show"));
    L15:
        CircleImageView r1 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.rivActivity");
        k.Y(r1);
        CircleImageView r2 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.rivActivity");
        int r3 = this.d.g.getLayoutParams().width;
        int r4 = this.d.g.getLayoutParams().height;
        HgImageLoader.t(r2).l(r6).y(r3, r4).m();
        return;
    L5:
        if (r6.length() == 0) goto L8;
        r0 = false;
        goto L10
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
    public final void onNickUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        setUserNickname((String) r2.o());
    }

    @KvoMethodAnnotation(name = "red_point", sourceClass = GameListTopUserInfoData.class, thread = 1)
    public final void onRedPointUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        T3();
    }

    public final void setGameListTopUserInfo(@NotNull GameListTopUserInfoData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.g = r2;
        this.f.d(r2);
    }
}
