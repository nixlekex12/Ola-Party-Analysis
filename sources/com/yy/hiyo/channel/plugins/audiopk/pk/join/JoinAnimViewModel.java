package com.yy.hiyo.channel.plugins.audiopk.pk.join;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.t;
import biz.UserInfo;
import com.yy.base.ani.f;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.pk.base.audio.bean.d;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class JoinAnimViewModel extends AbsAudioPkPresenter implements e {

    @Nullable
    private JoinAnimRootView h;
    private final int i;

    @NotNull
    private final j j;
    private long k;

    public static final class a implements Animator.AnimatorListener {
        final /* synthetic */ JoinAnimView a;
        final /* synthetic */ JoinAnimViewModel b;

        a(JoinAnimView r1, JoinAnimViewModel r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.setTextVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            if (this.a.getParent() != null) goto L7;
            JoinAnimRootView r4 = JoinAnimViewModel.rf(this.b);
            if (r4 == null) goto L7;
            r4.addView(this.a, 0);
        L7:
            this.a.setVisibility(0);
            this.a.setTextVisibility(8);
        }
    }

    @SourceDebugExtension
    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ JoinAnimView a;

        b(JoinAnimView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            JoinAnimView r4 = this.a;
            if (r4.getParent() != null) goto L5;
            return;
        L5:
            if ((r4.getParent() instanceof ViewGroup) == false) goto L16;
            ViewParent r0 = r4.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r0).removeView(r4);     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (g.f == false) goto L18;
            throw e;
        L18:
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            JoinAnimView r4 = this.a;
            if (r4.getParent() != null) goto L5;
            return;
        L5:
            if ((r4.getParent() instanceof ViewGroup) == false) goto L16;
            ViewParent r0 = r4.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r0).removeView(r4);     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (g.f == false) goto L18;
            throw e;
        L18:
            return;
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

    public JoinAnimViewModel() {
        this.i = -w0.d(20.0f);
        this.j = k.b(JoinAnimViewModel$mAnimatorSets$2.INSTANCE);
        this.k = -1;
    }

    public static /* synthetic */ void qf(JoinAnimViewModel r0, Integer r1) {
        uf(r0, r1);
    }

    public static final /* synthetic */ JoinAnimRootView rf(JoinAnimViewModel r0) {
        return r0.h;
    }

    private static final void uf(JoinAnimViewModel r0, Integer r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.zf(r0.jf().getPkGiftScore());
    }

    private final void vf() {
        Iterator<T> r0 = wf().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((AnimatorSet) r0.next()).end();
        goto L4
    L6:
        wf().clear();
    }

    private final ArrayList<AnimatorSet> wf() {
        return (ArrayList) this.j.getValue();
    }

    protected final void Af(long r1) {
        this.k = r1;
    }

    protected final void Bf(@NotNull JoinAnimView r9) {
        Intrinsics.checkNotNullParameter(r9, "view");
        ObjectAnimator r0 = com.yy.base.ani.g.a(r9, View.TRANSLATION_Y, new float[]{this.i / 2}).setDuration(250);
        Intrinsics.checkNotNullExpressionValue(r0, "ofFloat(view, View.TRANS…        .setDuration(250)");
        r0.addListener(new a(r9, this));
        ObjectAnimator r2 = com.yy.base.ani.g.d(r9, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{this.i}), PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 0.8f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 0.8f}), PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f})}).setDuration(750);
        Intrinsics.checkNotNullExpressionValue(r2, "ofPropertyValuesHolder(v…        .setDuration(750)");
        r2.addListener(new b(r9));
        AnimatorSet r3 = f.a();
        com.yy.base.ani.a.c(r3, r9, "");
        r3.playSequentially(new Animator[]{r0, r2});
        r3.start();
        wf().add(r3);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        vf();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkEnd(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        this.k = -1;
        vf();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkStart(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        this.k = -1;
        vf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void sf(@NotNull UserInfo r7, long r8, @Nullable d r10) {
        Intrinsics.checkNotNullParameter(r7, "user");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (yf() == false) goto L14;
        FragmentActivity r1 = ((AudioPkContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        JoinAnimView r11 = new JoinAnimView(r1, null, 0, 6, null);
        com.yy.hiyo.pk.base.audio.bean.m r0 = jf().getOwnTeam();
        if (r0 == null) goto L10;
        int r2 = r0.d();
    L11:
        String r9 = r7.avatar;
        Intrinsics.checkNotNullExpressionValue(r9, "user.avatar");
        r11.r(r2, r9, r8);
        Bf(r11);
        return;
    L10:
        r2 = TeamTheme.TEAM_THEME_NONE.getValue();
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "container");
        if ((r8 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r2 = ((AudioPkContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        JoinAnimRootView r0 = new JoinAnimRootView(r2, null, 0, 6, null);
        this.h = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r8).c(r0);
        tf();
    }

    protected void tf() {
        com.yy.hiyo.pk.base.audio.b r0 = kf();
        if (r0 == null) goto L8;
        t<Integer> r1 = r0.a();
        if (r1 == null) goto L9;
        r1.j(mo770getLifeCycleOwner(), new com.yy.hiyo.channel.plugins.audiopk.pk.join.a(this));
        return;
    L9:
        return;
    }

    protected final long xf() {
        return this.k;
    }

    protected final boolean yf() {
        if (jf().getPkState() >= 99) goto L5;
    L7:
        return false;
    L5:
        if (jf().getPkState() > 300) goto L7;
        return true;
    }

    protected void zf(@Nullable d r7) {
        if (jf().getPkState() == 100) goto L5;
        return;
    L5:
        if (r7 != null) goto L7;
        return;
    L7:
        if (r7.e() == true) goto L19;
        if (r7.c() == false) goto L16;
        long r2 = this.k;
        Long r0 = r7.b().uid;
        if (r0 != null) goto L14;
    L15:
        Long r1 = r7.b().uid;
        Intrinsics.checkNotNullExpressionValue(r1, "pkGiftScore.user.uid");
        this.k = r1.longValue();
        goto L16
    L14:
        if (r2 != r0.longValue()) goto L15;
    L17:
        r7.g(true);
        return;
    L16:
        sf(r7.b(), r7.a(), r7);
        goto L17
    L19:
        if (r7.c() == false) goto L29;
        long r3 = this.k;
        Long r4 = r7.b().uid;
        if (r4 != null) goto L24;
    L25:
        Long r8 = r7.b().uid;
        Intrinsics.checkNotNullExpressionValue(r8, "pkGiftScore.user.uid");
        this.k = r8.longValue();
        return;
    L24:
        if (r3 != r4.longValue()) goto L25;
        return;
    }
}
