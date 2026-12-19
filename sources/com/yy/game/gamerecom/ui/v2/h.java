package com.yy.game.gamerecom.ui.v2;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.game.gamerecom.domain.SaveGameRecordUseCase;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements i {

    @NotNull
    private final List<String> a;
    private final String b;

    @Nullable
    private RecommendGameFloatView c;

    @NotNull
    private final Runnable d;

    public static final class a extends com.yy.appbase.callback.f {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            RecommendGameFloatView r3 = h.d(this.a);
            if (r3 == null) goto L6;
            r3.onDestroy();
            return;
        }
    }

    public h() {
        List<String> r0 = r.p(new String[]{x0.k(R.string.tips_recommend_game_text_1), x0.k(R.string.tips_recommend_game_text_2), x0.k(R.string.tips_recommend_game_text_3)});
        this.a = r0;
        this.b = r0.get(kotlin.ranges.l.l(new IntRange(0, 2), Random.Default));
        this.d = new f(this);
    }

    public static /* synthetic */ void b(RelativeLayout r0, h r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void c(h r0) {
        e(r0);
    }

    public static final /* synthetic */ RecommendGameFloatView d(h r0) {
        return r0.c;
    }

    private static final void e(h r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        float r0 = w0.d(155.0f);
        if (e0.f() == true) goto L6;
        r0 = -r0;
    L6:
        ObjectAnimator r1 = com.yy.base.ani.g.b(r6.c, View.TRANSLATION_X.getName(), new float[]{0.0f, r0});
        r1.setDuration(300);
        r1.addListener(new a(r6));
        r1.start();
    }

    private static final void f(RelativeLayout r4, h r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.base.logger.m.l("FloatViewComponent", "start animation.", new Object[0]);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(w0.d(155.0f), -2);
        r0.addRule(21);
        r0.addRule(15);
        r4.addView(r5.c, r0);
        RecommendGameFloatView r6 = r5.c;
        if (r6 == null) goto L5;
        r6.J3();
    L5:
        float r7 = w0.d(155.0f);
        if (e0.f() == true) goto L9;
        r7 = -r7;
    L9:
        TranslateAnimation r1 = new TranslateAnimation(r7, 0.0f, 0.0f, 0.0f);
        r1.setDuration(300);
        r1.setFillAfter(true);
        RecommendGameFloatView r8 = r5.c;
        if (r8 == null) goto L12;
        r8.startAnimation(r1);
    L12:
        u.X(r5.d, 5000);
    }

    @Override // com.yy.game.gamerecom.ui.v2.i
    public void a(@Nullable final RelativeLayout r7, @NotNull List<com.yy.game.gamerecom.bean.a> r8, @Nullable com.yy.game.gamerecom.a r9) {
        Intrinsics.checkNotNullParameter(r8, "datas");
        if (r7 != null) goto L7;
        com.yy.base.logger.m.d("FloatViewComponent", "container can not be null.", new Object[0]);
        return;
    L7:
        if (this.c == null) goto L10;
        com.yy.base.logger.m.d("FloatViewComponent", "had been created.", new Object[0]);
    L10:
        if (r8.isEmpty() == false) goto L13;
        com.yy.base.logger.m.d("FloatViewComponent", "data can not be null or empty.", new Object[0]);
        return;
    L13:
        Iterator<T> r10 = r8.iterator();
    L15:
        if (r10.hasNext() == false) goto L19;
        Object r0 = r10.next();
        if ((((com.yy.game.gamerecom.bean.a) r0) instanceof com.yy.game.gamerecom.bean.c) == false) goto L15;
    L20:
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.game.gamerecom.bean.RecomGame");
        com.yy.game.gamerecom.bean.c r1 = (com.yy.game.gamerecom.bean.c) r0;
        Context r3 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "container.context");
        String r4 = this.b;
        Intrinsics.checkNotNullExpressionValue(r4, "randomText");
        this.c = new RecommendGameFloatView(r3, r1, r4, r9);
        u.X(new g(r7, this), 500);
        SaveGameRecordUseCase r11 = SaveGameRecordUseCase.a;
        String r12 = r1.a().gid;
        Intrinsics.checkNotNullExpressionValue(r12, "firstGame.gameInfo.gid");
        SaveGameRecordUseCase.d(r11, r12, false, 2, null);
        return;
    L19:
        r0 = null;
        goto L20
    }

    @Override // com.yy.game.gamerecom.ui.v2.i
    public void onDestroy() {
        u.Y(this.d);
        RecommendGameFloatView r0 = this.c;
        if (r0 == null) goto L5;
        r0.clearAnimation();
    L5:
        RecommendGameFloatView r1 = this.c;
        if (r1 == null) goto L9;
        r1.onDestroy();
        return;
    }
}
