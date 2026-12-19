package com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.util.u;
import com.yy.appbase.util.v;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.game.gamemodule.pkgame.gameresult.GameResultTipsManager;
import com.yy.game.gamemodule.pkgame.gameresult.l;
import com.yy.game.gamemodule.pkgame.gameresult.n;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.GameResultBean;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import com.yy.hiyo.game.framework.bean.GameCooperationRank;
import com.yy.hiyo.game.framework.bean.GameResultMsgBean;
import com.yy.weight.YYPlaceHolderView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public class GameResultPagerWithGallery extends YYConstraintLayout implements n {

    @NotNull
    public static final a m = null;

    @NotNull
    private final l d;

    @NotNull
    private final GameInfo f;

    @NotNull
    private final com.yy.game.databinding.k g;
    private boolean h;
    private boolean i;

    @Nullable
    private Runnable j;
    private int k;
    private com.yy.game.module.gameroom.topbar.a l;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface AnimState {
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface BubbleType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface PopDirection {
    }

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
            int[] r0 = new int[GameDef.PKGameInviteStatus.values().length];
            r0[GameDef.PKGameInviteStatus.JOIN_GAME.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[GameDef.PKGameInviteStatus.PLAY_AGAIN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[GameDef.PKGameInviteStatus.JOIN_OTHER_GAME.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[GameDef.PKGameInviteStatus.WAIT_OPPOENT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    public static final class c extends com.yy.appbase.callback.f {
        final /* synthetic */ View a;

        c(View r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            View r3 = this.a;
            if (r3 == null) goto L6;
            com.yy.weight.extensions.k.E(r3);
            return;
        }
    }

    public static final class d implements Animation.AnimationListener {
        final /* synthetic */ GameResultPagerWithGallery a;

        d(GameResultPagerWithGallery r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r2) {
            GameResultPagerWithGallery.K3(this.a, 2);
            if (GameResultPagerWithGallery.C3(this.a) == false) goto L6;
            GameResultPagerWithGallery.J3(this.a);
            return;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r1) {
        }
    }

    public static final class e implements Animation.AnimationListener {
        final /* synthetic */ View a;
        final /* synthetic */ Function0<Unit> b;

        e(View r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r1) {
            View r2 = this.a;
            if (r2 == null) goto L5;
            com.yy.weight.extensions.k.E(r2);
        L5:
            Function0<Unit> r3 = this.b;
            if (r3 == null) goto L9;
            r3.invoke();
            return;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r1) {
        }
    }

    public static final class f implements Function0<Unit> {
        final /* synthetic */ GameResultPagerWithGallery a;

        f(GameResultPagerWithGallery r1) {
            this.a = r1;
        }

        public void a() {
            if (GameResultPagerWithGallery.B3(this.a) == null) goto L8;
            Runnable r0 = GameResultPagerWithGallery.B3(this.a);
            if (r0 == null) goto L9;
            r0.run();
            return;
        L9:
            return;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.a;
        }
    }

    public static final class g implements Function0<Unit> {
        final /* synthetic */ GameResultPagerWithGallery a;

        g(GameResultPagerWithGallery r1) {
            this.a = r1;
        }

        public void a() {
            GameResultPagerWithGallery.M3(this.a);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.a;
        }
    }

    public static final class h implements Animation.AnimationListener {
        final /* synthetic */ Function0<Unit> a;

        h(Function0<Unit> r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r1) {
            Function0<Unit> r2 = this.a;
            if (r2 == null) goto L6;
            r2.invoke();
            return;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r1) {
        }
    }

    public static final class i implements Function0<Unit> {
        final /* synthetic */ GameResultPagerWithGallery a;

        i(GameResultPagerWithGallery r1) {
            this.a = r1;
        }

        public void a() {
            GameResultPagerWithGallery.L3(this.a, null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.a;
        }
    }

    public static final class j implements Function0<Unit> {
        final /* synthetic */ GameResultPagerWithGallery a;

        j(GameResultPagerWithGallery r1) {
            this.a = r1;
        }

        public void a() {
            if (GameResultPagerWithGallery.H3(this.a) == true) goto L6;
            GameResultPagerWithGallery r0 = this.a;
            r0.Q3(r0.getBinding().m);
            GameResultPagerWithGallery r1 = this.a;
            r1.Q3(r1.getBinding().j);
            GameResultPagerWithGallery r2 = this.a;
            GameResultPagerWithGallery.z3(r2, r2.getBinding().g);
            GameResultPagerWithGallery.D3(this.a);
            return;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.a;
        }
    }

    public static final class k extends com.yy.appbase.callback.f {
        final /* synthetic */ Function0<Unit> a;

        k(Function0<Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            Function0<Unit> r3 = this.a;
            if (r3 == null) goto L6;
            r3.invoke();
            return;
        }
    }

    static {
        m = new a(null);
    }

    public GameResultPagerWithGallery(@Nullable Context r3, @NotNull l r4, @NotNull GameInfo r5) {
        Intrinsics.checkNotNullParameter(r4, "mUiCallbacks");
        Intrinsics.checkNotNullParameter(r5, "mGameInfo");
        super(r3);
        this.d = r4;
        this.f = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.game.databinding.k r8 = com.yy.game.databinding.k.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Gam…ryLayoutBinding::inflate)");
        this.g = r8;
        a4();
        FontUtils.d(r8.m, FontUtils.b(FontUtils.FontType.HagoTitle));
        YYTextView r9 = r8.q;
        FontUtils.FontType r10 = FontUtils.FontType.CaptainAmerica;
        FontUtils.d(r9, FontUtils.b(r10));
        FontUtils.d(r8.o, FontUtils.b(r10));
        r8.m.setOnClickListener(new com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.f(this));
        r8.g.setBtnSayHelloClickListener(new com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.g(this));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60128938").p("function_id", "new_result_page_show"));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = com.yy.game.databinding.k.c(r11, this, true);
        goto L7
    }

    public static final /* synthetic */ Runnable B3(GameResultPagerWithGallery r0) {
        return r0.j;
    }

    public static final /* synthetic */ boolean C3(GameResultPagerWithGallery r0) {
        return r0.h;
    }

    public static final /* synthetic */ void D3(GameResultPagerWithGallery r0) {
        r0.Y3();
    }

    public static final /* synthetic */ boolean H3(GameResultPagerWithGallery r0) {
        return r0.c4();
    }

    public static final /* synthetic */ void J3(GameResultPagerWithGallery r0) {
        r0.d4();
    }

    public static final /* synthetic */ void K3(GameResultPagerWithGallery r0, int r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void L3(GameResultPagerWithGallery r0, Runnable r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void M3(GameResultPagerWithGallery r0) {
        r0.t4();
    }

    private final void N3() {
        T3();
        if (v.c("game_result_click_both", 500) == true) goto L5;
        return;
    L5:
        this.d.PH(!Intrinsics.c(x0.k(R.string.joingame), this.g.m.getText().toString()));
        String r0 = this.d.K2().getExtendValue("mpl_id", "").toString();
        if (r0.length() <= 0) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        com.yy.game.gamemodule.activity.mpl.k r2 = com.yy.game.gamemodule.activity.mpl.k.a;
        String r3 = this.d.K2().getGameInfo().gid;
        Intrinsics.checkNotNullExpressionValue(r3, "mUiCallbacks.gamePlayContext.gameInfo.gid");
        r2.a(r3, r0, 1, 2);
        return;
    L12:
        return;
    L8:
        r1 = false;
        goto L9
    }

    private final void O3(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60128938").p("function_id", "bubble_show").p("bubble_type", String.valueOf(r4)));
    }

    private final void P3(UserInfoKS r4) {
        List<String> r0 = r4.album;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        this.d.l4(r4.uid);
        return;
    L12:
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    private final void R3(View r4) {
        ObjectAnimator r0 = com.yy.base.ani.g.b(r4, "alpha", new float[]{1.0f, 0.0f});
        r0.setDuration(200);
        r0.start();
        r0.addListener(new c(r4));
    }

    private final void S3(View r4) {
        if (c4() == false) goto L5;
        return;
    L5:
        Animation r0 = AnimationUtils.loadAnimation(getContext(), R.anim.game_result_gallery_layout_show_anim);
        r0.setDuration(400);
        if (r4 == null) goto L8;
        com.yy.weight.extensions.k.Y(r4);
    L8:
        YYImageView r1 = this.g.h;
        if (r1 == null) goto L11;
        com.yy.weight.extensions.k.Y(r1);
    L11:
        if (r4 == null) goto L13;
        r4.startAnimation(r0);
    L13:
        r0.setAnimationListener(new d(this));
    }

    private final void T3() {
        W3(this, this.g.g.getBinding().h, 1, 0, null, 12, null);
    }

    private final void V3(View r5, int r6, long r7, Function0<Unit> r9) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L10:
        r0 = false;
    L11:
        if (r0 == false) goto L15;
        if (r9 == null) goto L22;
        r9.invoke();
        return;
    L22:
        return;
    L15:
        if (r6 != 0) goto L17;
        Context r8 = getContext();
        int r1 = R.anim.game_result_msg_exit_up_anim;
    L18:
        Animation r10 = AnimationUtils.loadAnimation(r8, r1);
        r10.setDuration(r7);
        r10.setAnimationListener(new e(r5, r9));
        if (r5 == null) goto L23;
        r5.startAnimation(r10);
        return;
    L23:
        return;
    L17:
        r8 = getContext();
        r1 = R.anim.game_result_msg_exit_down_anim;
        goto L18
    L5:
        if (r5.getVisibility() != 8) goto L7;
        boolean r2 = true;
    L8:
        if (r2 != true) goto L10;
    L7:
        r2 = false;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void W3(GameResultPagerWithGallery r6, View r7, int r8, long r9, Function0 r11, int r12, Object r13) {
        if (r13 != null) goto L12;
        if ((r12 & 4) == 0) goto L6;
        r9 = 400;
    L6:
        long r3 = r9;
        if ((r12 & 8) == 0) goto L9;
        r11 = null;
    L9:
        r6.V3(r7, r8, r3, r11);
        return;
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideMsgWindow");
    }

    private final void X3() {
        W3(this, this.g.l, 0, 0, new f(this), 4, null);
    }

    private final void Y3() {
        final View r0 = findViewById(R.id.pk_tools_holder);
        if ((r0 instanceof YYPlaceHolderView) == true) goto L6;
        m.d("GameResultPagerNew", "initPkToolsBar not support", new Object[0]);
        n4();
        return;
    L6:
        ((com.yy.game.gamemodule.pkgame.tools.b) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.b.class)).AH((YYPlaceHolderView) r0, new GameResultPagerWithGallery$initPkToolsBar$1(r0, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a4() {
        View r0 = this.d.gc();
        if ((r0 instanceof com.yy.game.module.gameroom.topbar.a) == false) goto L5;
        this.l = (com.yy.game.module.gameroom.topbar.a) r0;
    L5:
        ConstraintLayout.LayoutParams r1 = new ConstraintLayout.LayoutParams(-1, -2);
        r1.setMargins(0, x0.d(R.dimen.ver_game_result_top_padding), 0, 0);
        r1.q = 0;
        r1.s = 0;
        r1.h = 0;
        addView(r0, r1);
    }

    private final boolean c4() {
        return u.j(this);
    }

    private final void d4() {
        if (this.k == 2) goto L5;
        return;
    L5:
        YYTextView r0 = this.g.g.getBinding().h;
        if (r0 == null) goto L8;
        r0.setText(R.string.game_result_others_enter_chat_page_tips);
    L8:
        f4(this, this.g.g.getBinding().h, 0, 0, null, 12, null);
    }

    private final void e4(View r2, int r3, long r4, Function0<Unit> r6) {
        if (r2 == null) goto L4;
        r2.clearAnimation();
    L4:
        if (r2 == null) goto L6;
        com.yy.weight.extensions.k.Y(r2);
    L6:
        if (r3 != 0) goto L8;
        Context r5 = getContext();
        int r0 = R.anim.game_result_msg_pop_up_anim;
    L9:
        Animation r7 = AnimationUtils.loadAnimation(r5, r0);
        r7.setDuration(r4);
        r7.setAnimationListener(new h(r6));
        if (r2 == null) goto L13;
        r2.startAnimation(r7);
        return;
    L13:
        return;
    L8:
        r5 = getContext();
        r0 = R.anim.game_result_msg_pop_down_anim;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void f4(GameResultPagerWithGallery r6, View r7, int r8, long r9, Function0 r11, int r12, Object r13) {
        if (r13 != null) goto L12;
        if ((r12 & 4) == 0) goto L6;
        r9 = 400;
    L6:
        long r3 = r9;
        if ((r12 & 8) == 0) goto L9;
        r11 = null;
    L9:
        r6.e4(r7, r8, r3, r11);
        return;
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popMsgWindow");
    }

    private static /* synthetic */ void getMAnimState$annotations() {
    }

    private final float getTranslationDistance() {
        ViewGroup.LayoutParams r0 = this.g.g.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        return (((((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r0)).topMargin + ((((w0.i() * 290) / 360) * 27) / 29)) + CommonExtensionsKt.d(56).floatValue()) + CommonExtensionsKt.d(16).floatValue()) - CommonExtensionsKt.d(273).floatValue();
    }

    private final void i4(final GameResultMsgBean r3) {
        this.j = new com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.e(r3, this);
        Animation r4 = this.g.l.getAnimation();
        boolean r0 = true;
        if (r4 != null) goto L5;
    L7:
        boolean r5 = false;
    L8:
        if (r5 == false) goto L17;
        Animation r6 = this.g.l.getAnimation();
        if (r6 != null) goto L12;
    L14:
        r0 = false;
    L15:
        if (r0 == false) goto L17;
        return;
    L12:
        if (r6.hasEnded() == true) goto L14;
    L17:
        Runnable r7 = this.j;
        if (r7 == null) goto L21;
        r7.run();
        return;
    L21:
        return;
    L5:
        if (r4.hasStarted() != true) goto L7;
        r5 = true;
        goto L8
    }

    private static final void j4(GameResultMsgBean r8, GameResultPagerWithGallery r9) {
        Intrinsics.checkNotNullParameter(r8, "$msg");
        Intrinsics.checkNotNullParameter(r9, "this$0");
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r0 == null) goto L10;
        GameInfo r10 = r0.getGameInfoByGid(r8.c());
        if (r10 != null) goto L7;
        return;
    L7:
        if (r9.c4() == true) goto L12;
        r9.O3(3);
        r9.g.l.setGameInfo(r10);
        f4(r9, r9.g.l, 1, 0, new i(r9), 4, null);
        return;
    L12:
        return;
    }

    private static final void l4(GameResultPagerWithGallery r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        String r0 = GameResultTipsManager.Instance.getPlayAgainTips();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L10:
        r1 = false;
    L11:
        if (r1 == false) goto L17;
        YYTextView r5 = r4.g.m;
        if (r5 == null) goto L18;
        r5.setText(r0);
        return;
    L18:
        return;
    L17:
        return;
    L5:
        if (r0.length() <= 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 != true) goto L10;
    L7:
        r3 = false;
        goto L8
    }

    private final void o4(long r2) {
        if (this.k == 0) goto L5;
        return;
    L5:
        this.k = 1;
        postDelayed(new com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.d(this), r2);
    }

    private static final void p4(GameResultPagerWithGallery r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (r7.c4() == false) goto L5;
        return;
    L5:
        r7.R3(r7.g.d);
        r7.R3(r7.g.q);
        r7.R3(r7.g.o);
        r7.R3(r7.g.f);
        float r0 = r7.getTranslationDistance();
        r7.u4(r7.g.k, r0, new j(r7));
        v4(r7, r7.g.i, r0, null, 4, null);
        v4(r7, r7.g.p, r0, null, 4, null);
        v4(r7, r7.g.n, r0, null, 4, null);
        v4(r7, r7.g.c, r0, null, 4, null);
    }

    public static /* synthetic */ void r3(GameResultPagerWithGallery r0, View r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void s3(GameResultPagerWithGallery r0, View r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void t3(GameResultPagerWithGallery r0) {
        p4(r0);
    }

    private final void t4() {
        this.g.g.getBinding().h.setText(R.string.game_result_others_send_msg_tips);
        f4(this, this.g.g.getBinding().h, 0, 0, null, 12, null);
        O3(2);
    }

    public static /* synthetic */ void u3(GameResultPagerWithGallery r0) {
        l4(r0);
    }

    private final void u4(View r4, float r5, Function0<Unit> r6) {
        ObjectAnimator r7 = com.yy.base.ani.g.b(r4, "translationY", new float[]{0.0f, r5});
        r7.setDuration(600);
        r7.start();
        r7.addListener(new k(r6));
    }

    public static /* synthetic */ void v3(GameResultMsgBean r0, GameResultPagerWithGallery r1) {
        j4(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void v4(GameResultPagerWithGallery r0, View r1, float r2, Function0 r3, int r4, Object r5) {
        if (r5 != null) goto L9;
        if ((r4 & 4) == 0) goto L6;
        r3 = null;
    L6:
        r0.u4(r1, r2, r3);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: translationDownAnim");
    }

    private static final void w3(GameResultPagerWithGallery r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.N3();
    }

    private static final void y3(GameResultPagerWithGallery r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60128938").p("function_id", "say_hello_click"));
        com.yy.game.bean.a r4 = new com.yy.game.bean.a();
        r4.c(r2.d.K2());
        r4.d(r2.i);
        com.yy.framework.core.v.r().m(com.yy.appbase.growth.l.i0, r4);
        r2.d.tq();
        r2.T3();
    }

    public static final /* synthetic */ void z3(GameResultPagerWithGallery r0, View r1) {
        r0.S3(r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void B1(@Nullable String r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public boolean C2() {
        T3();
        return false;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void D1(int r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void E1() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void F1(@Nullable UserInfoKS r1, @Nullable UserInfoKS r2, @Nullable UserInfoKS r3, @Nullable UserInfoKS r4) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void G1(boolean r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void J1(boolean r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void K1() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void L1(@Nullable String r1, @Nullable com.yy.hiyo.game.coins.a r2) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void M1() {
        com.yy.game.gamemodule.pkgame.gameresult.m.a(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void M2(@Nullable EmojiBean r1, int r2) {
    }

    public void Q3(@Nullable View r4) {
        ObjectAnimator r0 = com.yy.base.ani.g.b(r4, "alpha", new float[]{0.0f, 1.0f});
        r0.setDuration(400);
        if (r4 == null) goto L5;
        com.yy.weight.extensions.k.Y(r4);
    L5:
        r0.start();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void R0(int r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.l(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void R1() {
        YYTextView r0 = this.g.m;
        if (r0 == null) goto L7;
        r0.setEnabled(false);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void R2(long r1) {
        if (this.h == false) goto L5;
        return;
    L5:
        this.h = true;
        d4();
        O3(1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void S0() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void U2() {
        if (e0.j() == false) goto L5;
        YYTextView r0 = this.g.m;
        float r2 = 15.0f;
    L6:
        r0.setTextSize(2, r2);
        this.g.m.setText(R.string.game_result_play_with_real_people);
        this.g.m.setBackgroundResource(R.drawable.shape_game_result_bottom_btn_bg_n);
        return;
    L5:
        r0 = this.g.m;
        r2 = 18.0f;
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void W0() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void X0(GameInfo r1, List r2) {
        com.yy.game.gamemodule.pkgame.gameresult.m.o(this, r1, r2);
    }

    public void Y0(@Nullable UserInfoKS r4, @Nullable UserInfoKS r5) {
        if (r4 == null) goto L4;
        GameResultAvatarWithStateLayout r0 = this.g.k;
        String r1 = r4.avatar;
        Intrinsics.checkNotNullExpressionValue(r1, "myinfo.avatar");
        r0.setData(r1);
        this.g.p.setText(r4.nick);
    L4:
        if (r5 == null) goto L7;
        GameResultAvatarWithStateLayout r6 = this.g.i;
        String r2 = r5.avatar;
        Intrinsics.checkNotNullExpressionValue(r2, "otherinfo.avatar");
        r6.setData(r2);
        this.g.n.setText(r5.nick);
        this.g.g.setUserInfo(r5);
        P3(r5);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void Z0() {
        com.yy.base.taskexecutor.u.X(new com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.c(this), 500);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void a3(@Nullable UserInfoKS r2) {
        if (r2 == null) goto L5;
        this.g.g.setUserInfo(r2);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void c1(@Nullable ViewGroup r1) {
        if (r1 == null) goto L5;
        r1.addView(this);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void c3(int r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void d1() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void e1(int r6, int r7) {
        this.g.q.setText(String.valueOf(r6));
        this.g.o.setText(String.valueOf(r7));
        GameResultBean r0 = this.d.getResult();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.isDraw() == false) goto L9;
        this.g.q.setBackgroundResource(R.drawable.game_result_record_score_tie);
        this.g.o.setBackgroundResource(R.drawable.game_result_record_score_tie);
        this.g.d.setImageResource(R.drawable.game_result_record_banner_tie);
        GameResultAvatarWithStateLayout r1 = this.g.k;
        GameResultState r2 = GameResultState.TIE;
        r1.setResultState(r2);
        this.g.i.setResultState(r2);
    L8:
        this.g.j.r(r6, r7, r2);
        o4(1000);
        return;
    L9:
        List<String> r3 = r0.getWinners();
        boolean r4 = true;
        if (r3 != null) goto L12;
    L14:
        r4 = false;
    L16:
        if (r4 == false) goto L18;
        this.g.q.setBackgroundResource(R.drawable.game_result_record_score_win);
        this.g.o.setBackgroundResource(R.drawable.game_result_record_score_lose);
        this.g.d.setImageResource(R.drawable.game_result_record_banner_win);
        GameResultAvatarWithStateLayout r5 = this.g.k;
        r2 = GameResultState.WIN;
        r5.setResultState(r2);
        GameResultAvatarWithStateLayout r8 = this.g.i;
        GameResultState r9 = GameResultState.LOSE;
    L19:
        r8.setResultState(r9);
        goto L8
    L18:
        this.g.q.setBackgroundResource(R.drawable.game_result_record_score_lose);
        this.g.o.setBackgroundResource(R.drawable.game_result_record_score_win);
        this.g.d.setImageResource(R.drawable.game_result_record_banner_lose);
        GameResultAvatarWithStateLayout r10 = this.g.k;
        r2 = GameResultState.LOSE;
        r10.setResultState(r2);
        r8 = this.g.i;
        r9 = GameResultState.WIN;
        goto L19
    L12:
        if (r3.contains(String.valueOf(com.yy.appbase.account.b.n())) != true) goto L14;
        goto L14
    }

    @NotNull
    protected final com.yy.game.databinding.k getBinding() {
        return this.g;
    }

    @NotNull
    public final GameInfo getMGameInfo() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ boolean h2(String r1) {
        return com.yy.game.gamemodule.pkgame.gameresult.m.e(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void k1(boolean r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.i(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void l1(int r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void m2(@Nullable GameDef.PKGameInviteStatus r5) {
        this.g.m.setEnabled(true);
        if (this.d.E8() == false) goto L6;
        U2();
        return;
    L6:
        this.g.m.setTextSize(2, 20.0f);
        this.g.m.setBackgroundResource(R.drawable.shape_game_result_bottom_btn_bg_n);
        if (r5 != null) goto L9;
        int r6 = -1;
    L11:
        if (r6 == 1) goto L21;
        if (r6 != 2) goto L14;
        YYTextView r7 = this.g.m;
        int r0 = R.string.play_again;
    L20:
        r7.setText(r0);
        return;
    L14:
        if (r6 == 3) goto L21;
        if (r6 != 4) goto L24;
        this.g.m.setEnabled(false);
        r7 = this.g.m;
        r0 = R.string.wait_for_oppent;
        goto L20
    L24:
        return;
    L21:
        this.g.m.setText(R.string.joingame);
        this.g.m.setBackgroundResource(R.drawable.shape_game_result_bottom_btn_bg_c);
        return;
    L9:
        r6 = b.a[r5.ordinal()];
        goto L11
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void n3(boolean r1, String r2, List r3) {
        com.yy.game.gamemodule.pkgame.gameresult.m.n(this, r1, r2, r3);
    }

    protected void n4() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void o1() {
        X3();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j = null;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void onHidden() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void onShow() {
    }

    public void p1(@Nullable LinkedList<GameResultMsgBean> r9) {
        Integer r0 = null;
        if (r9 == null) goto L5;
        GameResultMsgBean r10 = r9.getLast();
    L6:
        StringBuilder r1 = new StringBuilder();
        r1.append("onMessageArrived ");
        if (r10 == null) goto L9;
        Integer r2 = Integer.valueOf(r10.d());
    L10:
        r1.append(r2);
        m.l("GameResultPagerWithGallery", r1.toString(), new Object[0]);
        if (r10 == null) goto L14;
        r0 = Integer.valueOf(r10.d());
    L14:
        if (r0 != null) goto L17;
    L25:
        if (r0 != null) goto L28;
        return;
    L28:
        if (r0.intValue() != 1) goto L33;
        i4(r10);
        return;
    L33:
        return;
    L17:
        if (r0.intValue() != 0) goto L25;
        if (this.i == false) goto L21;
        return;
    L21:
        this.i = true;
        if (this.g.g.s3() == false) goto L24;
        W3(this, this.g.g.getBinding().h, 1, 0, new g(this), 4, null);
        return;
    L24:
        t4();
        return;
    L9:
        r2 = null;
        goto L10
    L5:
        r10 = null;
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void r1(boolean r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.k(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    @NotNull
    public CharSequence s1(@Nullable GameDef.PKGameInviteStatus r1, @Nullable String r2) {
        return "";
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void setPlayAgainEnable(boolean r2) {
        YYTextView r3 = this.g.m;
        if (r3 == null) goto L7;
        r3.setEnabled(false);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void u2(int r1, int r2, int r3) {
        com.yy.game.gamemodule.pkgame.gameresult.m.b(this, r1, r2, r3);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void v1(@Nullable BarrageInfo r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void v2(@Nullable GameCooperationRank r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void w1(int r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void x1(@Nullable GameDef.GameResult r1, boolean r2, int r3) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void y0(int r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.j(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public boolean y1() {
        this.d.Pc(15, j0.h());
        return true;
    }

    public void z2(@Nullable LinkedList<GameResultMsgBean> r1) {
    }
}
