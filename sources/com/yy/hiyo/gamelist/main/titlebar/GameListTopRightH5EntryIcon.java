package com.yy.hiyo.gamelist.main.titlebar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.hiyo.hgimage.HgImageLoader;
import com.yy.appbase.callback.f;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.i0;
import com.yy.base.ani.g;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.t1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.gamelist.databinding.x;
import com.yy.hiyo.gamelist.home.ui.widget.i;
import com.yy.hiyo.newhome.v5.GameListTopUserInfoData;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.util.HashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameListTopRightH5EntryIcon extends YYConstraintLayout implements com.yy.hiyo.newhome.v5.a.InterfaceC2203a {

    @NotNull
    private final x d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @Nullable
    private GameListTopUserInfoData g;
    private boolean h;

    @Nullable
    private i i;

    @NotNull
    private Runnable j;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.main.titlebar.GameListTopRightH5EntryIcon$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1937a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C1937a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(g0.class, new C1937a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.a.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public static final class c extends f {
        final /* synthetic */ GameListTopRightH5EntryIcon a;
        final /* synthetic */ View b;

        c(GameListTopRightH5EntryIcon r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            super.onAnimationEnd(r4);
            m.l("HomeGameTab.GameListTopRightH5EntryIcon", "startHideAnim end", new Object[0]);
            GameListTopRightH5EntryIcon.v3(this.a, false);
            k.E(this.b);
            GameListTopRightH5EntryIcon.y3(this.a);
        }
    }

    public static final class d extends f {
        final /* synthetic */ GameListTopRightH5EntryIcon a;
        final /* synthetic */ View b;
        final /* synthetic */ int c;

        d(GameListTopRightH5EntryIcon r1, View r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            this.a.L3(this.b, this.c + 1);
        }
    }

    public static final class e extends f {
        final /* synthetic */ GameListTopRightH5EntryIcon a;
        final /* synthetic */ View b;

        e(GameListTopRightH5EntryIcon r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            this.a.L3(this.b, 0);
        }
    }

    @JvmOverloads
    public GameListTopRightH5EntryIcon(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        x r7 = x.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ntryIconBinding::inflate)");
        this.d = r7;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.j = new com.yy.hiyo.gamelist.main.titlebar.b(this);
        B3();
        ServiceManagerProxy.b(new a(new AnonymousClass1(this)));
        ServiceManagerProxy.b(new b(new AnonymousClass2(this)));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = x.b(r8, this);
        goto L7
    }

    private final void B3() {
        final View.OnClickListener r0 = new com.yy.hiyo.gamelist.main.titlebar.c(this);
        k.k(this.d.g, 0, new GameListTopRightH5EntryIcon$initListener$1(r0), 1, null);
        k.k(this.d.d, 0, new GameListTopRightH5EntryIcon$initListener$2(r0), 1, null);
    }

    private static final void C3(GameListTopRightH5EntryIcon r3, View r4) {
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
        r6 = r3.z3(r6, r2.getGameId());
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

    private final void D3(View r4, String r5) {
        Context r1 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "view.context");
        this.i = new i.a(r1).e(r4).f(r5).b();
    }

    private static final void H3(GameListTopRightH5EntryIcon r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.J3();
    }

    private final void J3() {
        String r1 = "";
        String r2 = d1.p("key_bubble_game_top_time", "");
        GameListTopUserInfoData r3 = this.g;
        if (r3 == null) goto L5;
        String r4 = r3.getBubbleContent();
    L7:
        if (r2.equals(r4) == false) goto L9;
        return;
    L9:
        CircleImageView r5 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.rivGameIcon");
        if (r5.getVisibility() != 0) goto L12;
        boolean r6 = true;
    L14:
        if (r6 == true) goto L17;
        m.l("HomeGameTab.GameListTopRightH5EntryIcon", "showPopWindow return gone", new Object[0]);
        return;
    L17:
        CircleImageView r7 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.rivGameIcon");
        GameListTopUserInfoData r8 = this.g;
        if (r8 == null) goto L21;
        String r9 = r8.getBubbleContent();
        if (r9 == null) goto L21;
    L22:
        D3(r7, r9);
        m.l("HomeGameTab.GameListTopRightH5EntryIcon", "showPopWindow", new Object[0]);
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

    private final void K3(View r7) {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r7, "");
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, r7, "");
        r2.setDuration(400);
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r3 = g.b(r7, "scaleX", new float[]{1.0f, 1.2f, 1.0f});
        ObjectAnimator r1 = g.b(r7, "scaleY", new float[]{1.0f, 1.2f, 1.0f});
        ObjectAnimator r4 = g.b(r7, "alpha", new float[]{1.0f, 0.0f});
        r2.play(r3).with(r1).with(r4);
        Intrinsics.e(r0);
        r0.play(r2);
        r0.addListener(new c(this, r7));
        r0.start();
    }

    private final void M3(View r7) {
        if (this.h == false) goto L6;
        m.l("HomeGameTab.GameListTopRightH5EntryIcon", "startShowAnim isAnim " + this.h, new Object[0]);
        return;
    L6:
        this.h = true;
        O3();
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r7, "");
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, r7, "");
        r2.setDuration(400);
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r3 = g.b(r7, "scaleX", new float[]{0.0f, 1.2f, 1.0f});
        ObjectAnimator r1 = g.b(r7, "scaleY", new float[]{0.0f, 1.2f, 1.0f});
        r2.play(r3).with(r1).with(g.b(r7, "alpha", new float[]{0.0f, 1.0f}));
        Intrinsics.e(r0);
        r0.play(r2);
        r0.addListener(new e(this, r7));
        r0.start();
    }

    private static final void N3(GameListTopRightH5EntryIcon r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        i r2 = r1.i;
        if (r2 == null) goto L6;
        r2.e();
        return;
    }

    private final void O3() {
        GameListTopUserInfoData r0 = this.g;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L9:
        if (r1 == true) goto L11;
    L13:
        CircleImageView r2 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.redPoint");
        k.E(r2);
        return;
    L11:
        if (this.h == true) goto L13;
        CircleImageView r3 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.redPoint");
        k.Y(r3);
        return;
    L5:
        if (r0.getRedPoint() != true) goto L7;
        goto L7
    }

    public static /* synthetic */ void r3(GameListTopRightH5EntryIcon r0, View r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void s3(GameListTopRightH5EntryIcon r0) {
        N3(r0);
    }

    private final void setGameListTopUserInfo(GameListTopUserInfoData r2) {
        this.g = r2;
        this.f.d(r2);
    }

    public static /* synthetic */ void t3(GameListTopRightH5EntryIcon r0) {
        H3(r0);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a u3(GameListTopRightH5EntryIcon r0) {
        return r0.f;
    }

    public static final /* synthetic */ void v3(GameListTopRightH5EntryIcon r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void w3(GameListTopRightH5EntryIcon r0, GameListTopUserInfoData r1) {
        r0.setGameListTopUserInfo(r1);
    }

    public static final /* synthetic */ void y3(GameListTopRightH5EntryIcon r0) {
        r0.O3();
    }

    private final String z3(String r3, String r4) {
        HashMap r0 = new HashMap(1);
        r0.put("gameId", r4);
        String r5 = t1.b(r3, r0);
        Intrinsics.checkNotNullExpressionValue(r5, "addParams(url, param)");
        return r5;
    }

    public final void L3(@NotNull View r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "view");
        if (r6 < 4) goto L6;
        K3(r5);
        return;
    L6:
        m.l("HomeGameTab.GameListTopRightH5EntryIcon", "startRepeatScaleAnim repeatCount " + r6, new Object[0]);
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r5, "");
        r0.setDuration(400);
        r0.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r2 = g.b(r5, "scaleX", new float[]{1.0f, 1.2f, 1.0f});
        r0.play(r2).with(g.b(r5, "scaleY", new float[]{1.0f, 1.2f, 1.0f}));
        r0.addListener(new d(this, r5, r6));
        r0.setStartDelay(1600);
        r0.start();
    }

    @Override // com.yy.hiyo.newhome.v5.a.InterfaceC2203a
    @Nullable
    public Point getTopViewLocation() {
        Rect r0 = new Rect();
        if (this.d.d.getGlobalVisibleRect(r0) == true) goto L7;
        return new Point(-1, -1);
    L7:
        return new Point(r0.left, r0.top);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a();
        com.yy.hiyo.newhome.v5.a r0 = (com.yy.hiyo.newhome.v5.a) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.a.class);
        if (r0 == null) goto L6;
        r0.sd(null);
        return;
    }

    @KvoMethodAnnotation(name = "game_anim", sourceClass = GameListTopUserInfoData.class, thread = 1)
    public final void onGameIconUpdate(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        String r6 = (String) r5.o();
        boolean r1 = false;
        m.l("HomeGameTab.GameListTopRightH5EntryIcon", "onGameIconUpdate iconUrl = " + r6, new Object[0]);
        if (r6 != null) goto L5;
    L6:
        r1 = true;
    L8:
        if (r1 == false) goto L11;
        CircleImageView r7 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.rivGameIcon");
        k.E(r7);
        return;
    L11:
        if (this.d.f.getVisibility() == 0) goto L13;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("function_id", "game_icon_show"));
    L13:
        CircleImageView r2 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.rivGameIcon");
        k.Y(r2);
        CircleImageView r3 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.rivGameIcon");
        HgImageLoader.t(r3).l(r6).y(this.d.f.getLayoutParams().width, this.d.f.getLayoutParams().height).m();
        CircleImageView r8 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.rivGameIcon");
        M3(r8);
        u.X(new com.yy.hiyo.gamelist.main.titlebar.a(this), 1000);
        return;
    L5:
        if (r6.length() != 0) goto L8;
        goto L6
    }

    @KvoMethodAnnotation(name = "icon_url", sourceClass = GameListTopUserInfoData.class, thread = 1)
    public final void onIconUpdate(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        String r6 = (String) r5.o();
        boolean r1 = false;
        m.l("HomeGameTab.GameListTopRightH5EntryIcon", "onIconUpdate " + r6, new Object[0]);
        if (r6 != null) goto L5;
    L6:
        r1 = true;
    L8:
        if (r1 == false) goto L11;
        CircleImageView r7 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.rivActivity");
        k.E(r7);
        YYSvgaImageView r8 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.svgaActivity");
        k.E(r8);
        return;
    L11:
        if (this.d.d.getVisibility() == 0) goto L13;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("function_id", "game_icon_show"));
    L13:
        CircleImageView r2 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.rivActivity");
        k.Y(r2);
        CircleImageView r3 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.rivActivity");
        HgImageLoader.t(r3).l(r6).y(this.d.d.getLayoutParams().width, this.d.d.getLayoutParams().height).m();
        return;
    L5:
        if (r6.length() != 0) goto L8;
        goto L6
    }

    @KvoMethodAnnotation(name = "red_point", sourceClass = GameListTopUserInfoData.class, thread = 1)
    public final void onRedPointUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        O3();
    }
}
