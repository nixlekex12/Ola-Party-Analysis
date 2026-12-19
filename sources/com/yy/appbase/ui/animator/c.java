package com.yy.appbase.ui.animator;

import android.animation.Animator;
import android.animation.AnimatorSet;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.ani.f;
import com.yy.base.ani.g;

/* JADX INFO: loaded from: classes5.dex */
public class c extends com.yy.appbase.ui.animator.b {

    class a implements Animator.AnimatorListener {
        final /* synthetic */ RecyclerView.a0 a;
        final /* synthetic */ c b;

        a(c r1, RecyclerView.a0 r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r2) {
            this.a.itemView.setVisibility(0);
        }
    }

    class b implements Animator.AnimatorListener {
        final /* synthetic */ RecyclerView.a0 a;
        final /* synthetic */ c b;

        b(c r1, RecyclerView.a0 r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r2) {
            this.a.itemView.setVisibility(0);
        }
    }

    public c() {
    }

    @Override // com.yy.appbase.ui.animator.b
    protected void animateAddImpl(RecyclerView.a0 r7) {
        AnimatorSet r0 = f.a();
        com.yy.base.ani.a.c(r0, r7.itemView, "");
        r0.playTogether(new Animator[]{g.b(r7.itemView, "scaleX", new float[]{0.3f, 1.0f}), g.b(r7.itemView, "scaleY", new float[]{0.3f, 1.0f})});
        r0.setDuration(400);
        r0.setInterpolator(new androidx.interpolator.view.animation.c());
        r0.addListener(new b(this, r7));
        r0.start();
    }

    @Override // com.yy.appbase.ui.animator.b
    protected void animateRemoveImpl(RecyclerView.a0 r7) {
        AnimatorSet r0 = f.a();
        com.yy.base.ani.a.c(r0, r7.itemView, "");
        r0.playTogether(new Animator[]{g.b(r7.itemView, "scaleX", new float[]{1.0f, 0.3f, 0.0f}), g.b(r7.itemView, "scaleY", new float[]{1.0f, 0.3f, 0.0f})});
        r0.setDuration(400);
        r0.setInterpolator(new androidx.interpolator.view.animation.a());
        r0.addListener(new a(this, r7));
        r0.start();
        com.yy.base.ani.a.c(r0, r7.itemView, "ScaleInLeftAnimator");
    }

    @Override // com.yy.appbase.ui.animator.b
    protected void p(RecyclerView.a0 r3) {
        ViewCompat.O0(r3.itemView, 0.0f);
        ViewCompat.U0(r3.itemView, 0.0f);
        ViewCompat.V0(r3.itemView, 0.0f);
    }

    @Override // com.yy.appbase.ui.animator.b
    protected void r(RecyclerView.a0 r2) {
        ViewCompat.O0(r2.itemView, 0.0f);
    }
}
