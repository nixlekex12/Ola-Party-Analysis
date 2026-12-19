package com.yy.game.module.matchgame.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends com.yy.game.module.matchgame.ui.a {

    @NotNull
    public static final a f0 = null;

    @NotNull
    private final com.yy.hiyo.game.framework.match.d O;
    private YYImageView P;
    private CircleImageView Q;
    private ViewGroup R;
    private YYTextView S;
    private CircleImageView T;
    private YYImageView U;
    private CircleImageView V;
    private ViewGroup W;
    private YYTextView a0;
    private CircleImageView b0;
    private YYTextView c0;
    private YYImageView d0;

    @Nullable
    private com.yy.base.callback.a<Boolean> e0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ h a;
        final /* synthetic */ int b;

        b(h r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            h.bd(this.a, this.b, 500);
            YYImageView r5 = h.Sc(this.a);
            if (r5 != null) goto L5;
            Intrinsics.x("ivLight");
            r5 = null;
        L5:
            r5.setAlpha(0.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            YYImageView r3 = h.Sc(this.a);
            if (r3 != null) goto L5;
            Intrinsics.x("ivLight");
            r3 = null;
        L5:
            r3.setAlpha(1.0f);
        }
    }

    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ h a;

        c(h r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            ViewGroup r3 = this.a.c;
            Intrinsics.checkNotNullExpressionValue(r3, "mMineLayout");
            k.Y(r3);
        }
    }

    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ h a;

        d(h r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            com.yy.base.callback.a r3 = h.ad(this.a);
            if (r3 == null) goto L6;
            r3.onResponse(Boolean.TRUE);
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            ViewGroup r3 = this.a.d;
            Intrinsics.checkNotNullExpressionValue(r3, "mOtherLayout");
            k.Y(r3);
        }
    }

    public static final class e implements com.yy.base.imageloader.g.d {
        final /* synthetic */ h a;

        e(h r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r3) {
            CircleImageView r0 = h.Tc(this.a);
            CircleImageView r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("ivMyAvatar");
            r0 = null;
        L5:
            r0.setImageBitmap(r3);
            CircleImageView r2 = h.Uc(this.a);
            if (r2 != null) goto L8;
            Intrinsics.x("ivMySmallAvatar");
        L9:
            r1.setImageBitmap(r3);
            h.cd(this.a);
            return;
        L8:
            r1 = r2;
            goto L9
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class f implements com.yy.base.imageloader.g.d {
        final /* synthetic */ h a;

        f(h r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r3) {
            CircleImageView r0 = h.Vc(this.a);
            CircleImageView r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("ivOtherAvatar");
            r0 = null;
        L5:
            r0.setImageBitmap(r3);
            CircleImageView r2 = h.Yc(this.a);
            if (r2 != null) goto L8;
            Intrinsics.x("ivOtherSmallAvatar");
        L9:
            r1.setImageBitmap(r3);
            h.dd(this.a);
            return;
        L8:
            r1 = r2;
            goto L9
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    static {
        f0 = new a(null);
    }

    public h(@Nullable Context r2, @NotNull com.yy.hiyo.game.framework.match.d r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "matchGameUICallbacks");
        super(r2, r3, r4);
        this.O = r3;
    }

    public static final /* synthetic */ YYImageView Sc(h r0) {
        return r0.d0;
    }

    public static final /* synthetic */ CircleImageView Tc(h r0) {
        return r0.Q;
    }

    public static final /* synthetic */ CircleImageView Uc(h r0) {
        return r0.T;
    }

    public static final /* synthetic */ CircleImageView Vc(h r0) {
        return r0.V;
    }

    public static final /* synthetic */ CircleImageView Yc(h r0) {
        return r0.b0;
    }

    public static final /* synthetic */ com.yy.base.callback.a ad(h r0) {
        return r0.e0;
    }

    public static final /* synthetic */ void bd(h r0, int r1, long r2) {
        r0.ed(r1, r2);
    }

    public static final /* synthetic */ void cd(h r0) {
        r0.gd();
    }

    public static final /* synthetic */ void dd(h r0) {
        r0.hd();
    }

    private final void ed(int r5, long r6) {
        if (isAttachToWindow() == true) goto L5;
        return;
    L5:
        YYImageView r0 = this.d0;
        YYImageView r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("ivLight");
        r0 = null;
    L8:
        r0.setTranslationX(0.0f);
        YYImageView r2 = this.d0;
        if (r2 != null) goto L11;
        Intrinsics.x("ivLight");
    L12:
        r1.animate().translationX(r5).setDuration(800).setInterpolator(new LinearInterpolator()).setListener(new b(this, r5)).setStartDelay(r6).start();
        return;
    L11:
        r1 = r2;
        goto L12
    }

    private final void gd() {
        if (isAttachToWindow() == true) goto L5;
        return;
    L5:
        this.c.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        ViewGroup r0 = this.c;
        r0.setTranslationX(-r0.getMeasuredWidth());
        this.c.animate().translationX(0.0f).setDuration(400).setListener(new c(this)).start();
    }

    private final void hd() {
        if (isAttachToWindow() == true) goto L5;
        return;
    L5:
        this.d.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        ViewGroup r0 = this.d;
        r0.setTranslationX(r0.getMeasuredWidth());
        this.d.animate().translationX(0.0f).setDuration(400).setListener(new d(this)).start();
    }

    private final void id() {
        SVGAImageView r0 = (SVGAImageView) findViewById(R.id.matchAvatarSvga);
        r0.setLoops(-1);
        Intrinsics.checkNotNullExpressionValue(r0, "svgaView");
        k.Y(r0);
        com.yy.hiyo.dyres.inner.d r1 = com.yy.game.a.a0;
        Intrinsics.checkNotNullExpressionValue(r1, "pk_match_laoding");
        ViewExtensionsKt.k(r0, r1);
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void A8(int r1) {
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void Bb(int r1) {
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void J9(boolean r1, int r2) {
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void T3() {
        com.yy.hiyo.game.framework.match.d r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.YF() == true) goto L11;
        YYImageView r1 = this.n;
        if (r1 == null) goto L12;
        r1.setVisibility(8);
        return;
    L12:
        return;
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void Ta(@NotNull UserInfoKS r6) {
        Intrinsics.checkNotNullParameter(r6, "bean");
        YYImageView r0 = this.P;
        YYTextView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("ivMyShot");
        r0 = null;
    L5:
        r0.setScaleX(-1.0f);
        CircleImageView r2 = this.Q;
        if (r2 != null) goto L8;
        Intrinsics.x("ivMyAvatar");
        r2 = null;
    L8:
        k.Y(r2);
        String r3 = r6.avatar;
        if (r3 != null) goto L11;
    L14:
        boolean r4 = true;
    L15:
        if (r4 == false) goto L17;
        m.d("ThreeDShotMatchPage", "updateMyInfoView avatar is null", new Object[0]);
    L18:
        YYTextView r5 = this.S;
        if (r5 != null) goto L21;
        Intrinsics.x("tvMyName");
    L22:
        r1.setText(r6.nick);
        id();
        return;
    L21:
        r1 = r5;
        goto L22
    L17:
        com.yy.base.imageloader.g.I(getContext(), r6.avatar, new e(this), 80, 80);
        goto L18
    L11:
        if (kotlin.text.h.C(r3) == true) goto L14;
        r4 = false;
        goto L15
    }

    @Override // com.yy.game.module.matchgame.ui.a
    public void createView(@Nullable Context r7) {
        View r8 = View.inflate(r7, getLayoutId(), this);
        this.b = r8;
        RecycleImageView r9 = (RecycleImageView) r8.findViewById(R.id.imgBg);
        this.E = r9;
        DyResLoader r0 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r1 = getBgRes();
        Intrinsics.checkNotNullExpressionValue(r1, "bgRes");
        r0.g(r9, r1, false);
        this.c = (ViewGroup) this.b.findViewById(R.id.mylayout);
        this.d = (ViewGroup) this.b.findViewById(R.id.otherlayout);
        this.n = (YYImageView) this.b.findViewById(R.id.btn_cancel);
        this.o = (TextView) this.b.findViewById(R.id.tv_match_status);
        this.x = (RoundImageView) this.b.findViewById(R.id.img_pk_icon);
        View r10 = this.b.findViewById(R.id.tv_game_name);
        Intrinsics.checkNotNullExpressionValue(r10, "mRoot.findViewById(R.id.tv_game_name)");
        this.c0 = (YYTextView) r10;
        View r11 = this.b.findViewById(R.id.iv_flash_light);
        Intrinsics.checkNotNullExpressionValue(r11, "mRoot.findViewById(R.id.iv_flash_light)");
        this.d0 = (YYImageView) r11;
        Bc();
        View r12 = this.c.findViewById(R.id.iv_shot);
        Intrinsics.checkNotNullExpressionValue(r12, "mMineLayout.findViewById(R.id.iv_shot)");
        this.P = (YYImageView) r12;
        View r13 = this.c.findViewById(R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(r13, "mMineLayout.findViewById(R.id.iv_avatar)");
        this.Q = (CircleImageView) r13;
        View r14 = this.c.findViewById(R.id.name_container);
        Intrinsics.checkNotNullExpressionValue(r14, "mMineLayout.findViewById(R.id.name_container)");
        this.R = (ViewGroup) r14;
        View r15 = this.c.findViewById(R.id.iv_nick);
        Intrinsics.checkNotNullExpressionValue(r15, "mMineLayout.findViewById(R.id.iv_nick)");
        this.S = (YYTextView) r15;
        View r16 = this.c.findViewById(R.id.iv_avatar_small);
        Intrinsics.checkNotNullExpressionValue(r16, "mMineLayout.findViewById(R.id.iv_avatar_small)");
        this.T = (CircleImageView) r16;
        View r17 = this.d.findViewById(R.id.iv_shot);
        Intrinsics.checkNotNullExpressionValue(r17, "mOtherLayout.findViewById(R.id.iv_shot)");
        this.U = (YYImageView) r17;
        View r18 = this.d.findViewById(R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(r18, "mOtherLayout.findViewById(R.id.iv_avatar)");
        this.V = (CircleImageView) r18;
        View r19 = this.d.findViewById(R.id.name_container);
        Intrinsics.checkNotNullExpressionValue(r19, "mOtherLayout.findViewById(R.id.name_container)");
        this.W = (ViewGroup) r19;
        View r20 = this.d.findViewById(R.id.iv_nick);
        Intrinsics.checkNotNullExpressionValue(r20, "mOtherLayout.findViewById(R.id.iv_nick)");
        this.a0 = (YYTextView) r20;
        View r21 = this.d.findViewById(R.id.iv_avatar_small);
        Intrinsics.checkNotNullExpressionValue(r21, "mOtherLayout.findViewById(R.id.iv_avatar_small)");
        this.b0 = (CircleImageView) r21;
        YYImageView r22 = this.P;
        CircleImageView r2 = null;
        if (r22 != null) goto L5;
        Intrinsics.x("ivMyShot");
        r22 = null;
    L5:
        k.E(r22);
        CircleImageView r23 = this.Q;
        if (r23 != null) goto L8;
        Intrinsics.x("ivMyAvatar");
    L9:
        k.E(r2);
        ViewGroup r24 = this.c;
        Intrinsics.checkNotNullExpressionValue(r24, "mMineLayout");
        k.E(r24);
        ViewGroup r25 = this.d;
        Intrinsics.checkNotNullExpressionValue(r25, "mOtherLayout");
        k.E(r25);
        return;
    L8:
        r2 = r23;
        goto L9
    }

    @Override // com.yy.game.module.matchgame.ui.a
    protected int getLayoutId() {
        return R.layout.layout_3d_shot_match_page;
    }

    @NotNull
    public final com.yy.hiyo.game.framework.match.d getMatchGameUICallbacks() {
        return this.O;
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public boolean j7() {
        return true;
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void m2(@NotNull UserInfoKS r6) {
        Intrinsics.checkNotNullParameter(r6, "bean");
        String r0 = r6.avatar;
        if (com.yy.appbase.extensions.f.f(r6) == true) goto L5;
    L7:
        CircleImageView r1 = this.V;
        YYTextView r2 = null;
        if (r1 != null) goto L10;
        Intrinsics.x("ivOtherAvatar");
        r1 = null;
    L10:
        k.Y(r1);
        com.yy.base.imageloader.g.I(getContext(), r0, new f(this), 80, 80);
        YYTextView r3 = this.a0;
        if (r3 != null) goto L13;
        Intrinsics.x("tvOtherName");
    L14:
        r2.setText(r6.nick);
        return;
    L13:
        r2 = r3;
        goto L14
    L5:
        if (CommonExtensionsKt.k(r6.avatar3d) == false) goto L7;
        r0 = r6.avatar3d;
        goto L7
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void mb() {
        super.mb();
        ((SVGAImageView) findViewById(R.id.matchAvatarSvga)).I();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        YYImageView r0 = this.d0;
        if (r0 != null) goto L5;
        Intrinsics.x("ivLight");
        r0 = null;
    L5:
        r0.animate().cancel();
        this.c.animate().cancel();
        this.d.animate().cancel();
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void p7(@Nullable GameInfo r5) {
        YYTextView r0 = this.c0;
        YYTextView r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("tvGameName");
        r0 = null;
    L5:
        if (r5 == null) goto L7;
        String r6 = r5.getGname();
    L8:
        r0.setText(r6);
        YYTextView r7 = this.c0;
        if (r7 != null) goto L11;
        Intrinsics.x("tvGameName");
        r7 = null;
    L11:
        r7.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        YYTextView r8 = this.c0;
        if (r8 != null) goto L14;
        Intrinsics.x("tvGameName");
    L15:
        ed(r2.getMeasuredWidth() - CommonExtensionsKt.d(46).intValue(), 0);
        return;
    L14:
        r2 = r8;
        goto L15
    L7:
        r6 = null;
        goto L8
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void setMatchAnimEndListener(@Nullable com.yy.base.callback.a<Boolean> r1) {
        this.e0 = r1;
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void t8(@Nullable GameDef.MatchStatus r1, @Nullable String r2) {
    }
}
