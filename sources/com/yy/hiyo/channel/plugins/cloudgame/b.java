package com.yy.hiyo.channel.plugins.cloudgame;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.w0;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends YYLinearLayout {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.cloudgame.databinding.b b;
    private final int c;
    private final int d;
    private final int f;
    private final float g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.cloudgame.b$b, reason: collision with other inner class name */
    public static final class C1572b implements Animator.AnimatorListener {
        final /* synthetic */ b a;
        final /* synthetic */ YYImageView b;

        C1572b(b r1, YYImageView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            b.u(this.a).c.removeView(this.b);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            b.u(this.a).c.removeView(this.b);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    static {
        h = new a(null);
    }

    public b(@Nullable final Context r5, @NotNull com.yy.hiyo.channel.base.service.j r6) {
        Intrinsics.checkNotNullParameter(r6, "mChannel");
        super(r5);
        this.a = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.cloudgame.databinding.b r8 = com.yy.hiyo.channel.plugins.cloudgame.databinding.b.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…GameLikeBinding::inflate)");
        this.b = r8;
        this.c = w0.d(32.0f);
        this.d = w0.d(55.0f);
        this.f = w0.d(35.0f);
        this.g = -w0.d(200.0f);
        setPadding(0, 0, 0, w0.d(14.0f));
        setOnClickListener(new com.yy.hiyo.channel.plugins.cloudgame.a(this, r5));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.cloudgame.databinding.b.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void r(b r0, Context r1, View r2) {
        s(r0, r1, r2);
    }

    private static final void s(b r2, Context r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ((com.yy.hiyo.channel.plugins.cloudgame.service.b) r2.a.c3(com.yy.hiyo.channel.plugins.cloudgame.service.b.class)).Nh();
        r2.b.d.startAnimation(AnimationUtils.loadAnimation(r3, R.anim.cloud_game_like_anim));
        r2.z();
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60133308").p("function_id", "Cloud_game_like_click").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
        int r6 = r2.a.R2().yf().mode;
        if (r6 != 1) goto L5;
    L10:
        String r7 = "3";
    L11:
        com.yy.yylite.commonbase.hiido.a r8 = r5.p("scence", r7).p("roomid", r2.a.e());
        String r9 = r2.a.R2().yf().getPluginId();
        if (r9 != null) goto L14;
        r9 = "";
    L14:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("game_type", r9));
        return;
    L5:
        if (r6 != 14) goto L7;
        r7 = "1";
        goto L11
    L7:
        if (r6 == 15) goto L10;
        r7 = "2";
        goto L11
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.cloudgame.databinding.b u(b r0) {
        return r0.b;
    }

    private final void z() {
        YYImageView r0 = new YYImageView(getContext());
        r0.setBackgroundResource(R.drawable.icon_cloud_game_like_star);
        float r1 = (float) (Math.random() * ((double) (this.d - this.c)));
        YYRelativeLayout r2 = this.b.c;
        int r4 = this.c;
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(r4, r4);
        r3.addRule(12);
        r3.addRule(20);
        r3.setMarginStart((int) r1);
        r3.bottomMargin = this.f;
        Unit r5 = Unit.a;
        r2.addView(r0, r3);
        ObjectAnimator r6 = ObjectAnimator.ofFloat(r0, "translationY", new float[]{0.0f, this.g});
        ObjectAnimator r7 = ObjectAnimator.ofFloat(r0, "scaleX", new float[]{1.0f, 0.4f});
        ObjectAnimator r8 = ObjectAnimator.ofFloat(r0, "scaleY", new float[]{1.0f, 0.4f});
        ObjectAnimator r9 = ObjectAnimator.ofFloat(r0, "alpha", new float[]{1.0f, 0.0f});
        float[] r11 = new float[4];
        r11[0] = 0.0f;
        int r12 = this.d;
        int r13 = this.c;
        if (r1 >= ((r12 - r13) / 2)) goto L5;
        float r14 = (r12 - r13) - r1;
    L6:
        r11[1] = r14;
        if (r1 < ((r12 - r13) / 2)) goto L9;
        float r15 = (r12 - r13) - r1;
    L10:
        r11[2] = r15;
        r11[3] = 0.0f;
        ObjectAnimator r10 = ObjectAnimator.ofFloat(r0, "translationX", r11);
        AnimatorSet r16 = new AnimatorSet();
        r16.setDuration(5500);
        r16.playTogether(new Animator[]{r6, r7, r8, r9, r10});
        r16.addListener(new C1572b(this, r0));
        r16.setInterpolator(new DecelerateInterpolator());
        r16.start();
        return;
    L9:
        r15 = -r1;
        goto L10
    L5:
        r14 = -r1;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
