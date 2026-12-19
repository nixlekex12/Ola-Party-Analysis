package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g extends y {
    private static TimeInterpolator sDefaultInterpolator;
    ArrayList<RecyclerView.a0> mAddAnimations;
    ArrayList<ArrayList<RecyclerView.a0>> mAdditionsList;
    ArrayList<RecyclerView.a0> mChangeAnimations;
    ArrayList<ArrayList<i>> mChangesList;
    ArrayList<RecyclerView.a0> mMoveAnimations;
    ArrayList<ArrayList<j>> mMovesList;
    private ArrayList<RecyclerView.a0> mPendingAdditions;
    private ArrayList<i> mPendingChanges;
    private ArrayList<j> mPendingMoves;
    private ArrayList<RecyclerView.a0> mPendingRemovals;
    ArrayList<RecyclerView.a0> mRemoveAnimations;

    class a implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ g b;

        a(g r1, ArrayList r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            j r1 = (j) r0.next();
            this.b.animateMoveImpl(r1.a, r1.b, r1.c, r1.d, r1.e);
            goto L4
        L6:
            this.a.clear();
            this.b.mMovesList.remove(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ g b;

        b(g r1, ArrayList r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            i r1 = (i) r0.next();
            this.b.animateChangeImpl(r1);
            goto L4
        L6:
            this.a.clear();
            this.b.mChangesList.remove(this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ g b;

        c(g r1, ArrayList r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            RecyclerView.a0 r1 = (RecyclerView.a0) r0.next();
            this.b.animateAddImpl(r1);
            goto L4
        L6:
            this.a.clear();
            this.b.mAdditionsList.remove(this.a);
        }
    }

    class d extends AnimatorListenerAdapter {
        final /* synthetic */ RecyclerView.a0 a;
        final /* synthetic */ ViewPropertyAnimator b;
        final /* synthetic */ View c;
        final /* synthetic */ g d;

        d(g r1, RecyclerView.a0 r2, ViewPropertyAnimator r3, View r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            this.b.setListener(null);
            this.c.setAlpha(1.0f);
            this.d.dispatchRemoveFinished(this.a);
            this.d.mRemoveAnimations.remove(this.a);
            this.d.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r2) {
            this.d.dispatchRemoveStarting(this.a);
        }
    }

    class e extends AnimatorListenerAdapter {
        final /* synthetic */ RecyclerView.a0 a;
        final /* synthetic */ View b;
        final /* synthetic */ ViewPropertyAnimator c;
        final /* synthetic */ g d;

        e(g r1, RecyclerView.a0 r2, View r3, ViewPropertyAnimator r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r2) {
            this.b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            this.c.setListener(null);
            this.d.dispatchAddFinished(this.a);
            this.d.mAddAnimations.remove(this.a);
            this.d.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r2) {
            this.d.dispatchAddStarting(this.a);
        }
    }

    class f extends AnimatorListenerAdapter {
        final /* synthetic */ RecyclerView.a0 a;
        final /* synthetic */ int b;
        final /* synthetic */ View c;
        final /* synthetic */ int d;
        final /* synthetic */ ViewPropertyAnimator f;
        final /* synthetic */ g g;

        f(g r1, RecyclerView.a0 r2, int r3, View r4, int r5, ViewPropertyAnimator r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r2) {
            if (this.b == 0) goto L6;
            this.c.setTranslationX(0.0f);
        L6:
            if (this.d == 0) goto L9;
            this.c.setTranslationY(0.0f);
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            this.f.setListener(null);
            this.g.dispatchMoveFinished(this.a);
            this.g.mMoveAnimations.remove(this.a);
            this.g.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r2) {
            this.g.dispatchMoveStarting(this.a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$g, reason: collision with other inner class name */
    class C0082g extends AnimatorListenerAdapter {
        final /* synthetic */ i a;
        final /* synthetic */ ViewPropertyAnimator b;
        final /* synthetic */ View c;
        final /* synthetic */ g d;

        C0082g(g r1, i r2, ViewPropertyAnimator r3, View r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            this.b.setListener(null);
            this.c.setAlpha(1.0f);
            this.c.setTranslationX(0.0f);
            this.c.setTranslationY(0.0f);
            this.d.dispatchChangeFinished(this.a.a, true);
            this.d.mChangeAnimations.remove(this.a.a);
            this.d.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r3) {
            this.d.dispatchChangeStarting(this.a.a, true);
        }
    }

    class h extends AnimatorListenerAdapter {
        final /* synthetic */ i a;
        final /* synthetic */ ViewPropertyAnimator b;
        final /* synthetic */ View c;
        final /* synthetic */ g d;

        h(g r1, i r2, ViewPropertyAnimator r3, View r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            this.b.setListener(null);
            this.c.setAlpha(1.0f);
            this.c.setTranslationX(0.0f);
            this.c.setTranslationY(0.0f);
            this.d.dispatchChangeFinished(this.a.b, false);
            this.d.mChangeAnimations.remove(this.a.b);
            this.d.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r3) {
            this.d.dispatchChangeStarting(this.a.b, false);
        }
    }

    private static class i {
        public RecyclerView.a0 a;
        public RecyclerView.a0 b;
        public int c;
        public int d;
        public int e;
        public int f;

        private i(RecyclerView.a0 r1, RecyclerView.a0 r2) {
            this.a = r1;
            this.b = r2;
        }

        i(RecyclerView.a0 r1, RecyclerView.a0 r2, int r3, int r4, int r5, int r6) {
            this(r1, r2);
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.a + ", newHolder=" + this.b + ", fromX=" + this.c + ", fromY=" + this.d + ", toX=" + this.e + ", toY=" + this.f + '}';
        }
    }

    private static class j {
        public RecyclerView.a0 a;
        public int b;
        public int c;
        public int d;
        public int e;

        j(RecyclerView.a0 r1, int r2, int r3, int r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }
    }

    public g() {
        this.mPendingRemovals = new ArrayList();
        this.mPendingAdditions = new ArrayList();
        this.mPendingMoves = new ArrayList();
        this.mPendingChanges = new ArrayList();
        this.mAdditionsList = new ArrayList();
        this.mMovesList = new ArrayList();
        this.mChangesList = new ArrayList();
        this.mAddAnimations = new ArrayList();
        this.mMoveAnimations = new ArrayList();
        this.mRemoveAnimations = new ArrayList();
        this.mChangeAnimations = new ArrayList();
    }

    private void animateRemoveImpl(RecyclerView.a0 r5) {
        View r0 = r5.itemView;
        ViewPropertyAnimator r1 = r0.animate();
        this.mRemoveAnimations.add(r5);
        r1.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new d(this, r5, r1, r0)).start();
    }

    private void endChangeAnimation(List<i> r4, RecyclerView.a0 r5) {
        int r0 = r4.size() - 1;
    L3:
        if (r0 < 0) goto L12;
        i r1 = r4.get(r0);
        if (endChangeAnimationIfNecessary(r1, r5) == false) goto L11;
        if (r1.a != null) goto L11;
        if (r1.b != null) goto L11;
        r4.remove(r1);
    L11:
        r0 = r0 - 1;
        goto L3
    }

    private void endChangeAnimationIfNecessary(i r2) {
        RecyclerView.a0 r0 = r2.a;
        if (r0 == null) goto L5;
        endChangeAnimationIfNecessary(r2, r0);
    L5:
        RecyclerView.a0 r1 = r2.b;
        if (r1 == null) goto L9;
        endChangeAnimationIfNecessary(r2, r1);
        return;
    }

    private boolean endChangeAnimationIfNecessary(i r5, RecyclerView.a0 r6) {
        boolean r3 = false;
        if (r5.b != r6) goto L6;
        r5.b = null;
    L8:
        r6.itemView.setAlpha(1.0f);
        r6.itemView.setTranslationX(0.0f);
        r6.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(r6, r3);
        return true;
    L6:
        if (r5.a != r6) goto L10;
        r5.a = null;
        r3 = true;
        goto L8
    L10:
        return false;
    }

    private void resetAnimation(RecyclerView.a0 r3) {
        if (sDefaultInterpolator != null) goto L5;
        sDefaultInterpolator = new ValueAnimator().getInterpolator();
    L5:
        r3.itemView.animate().setInterpolator(sDefaultInterpolator);
        endAnimation(r3);
    }

    @Override // androidx.recyclerview.widget.y
    public boolean animateAdd(RecyclerView.a0 r3) {
        resetAnimation(r3);
        r3.itemView.setAlpha(0.0f);
        this.mPendingAdditions.add(r3);
        return true;
    }

    void animateAddImpl(RecyclerView.a0 r6) {
        View r0 = r6.itemView;
        ViewPropertyAnimator r1 = r0.animate();
        this.mAddAnimations.add(r6);
        r1.alpha(1.0f).setDuration(getAddDuration()).setListener(new e(this, r6, r0, r1)).start();
    }

    @Override // androidx.recyclerview.widget.y
    public boolean animateChange(RecyclerView.a0 r10, RecyclerView.a0 r11, int r12, int r13, int r14, int r15) {
        if (r10 == r11) goto L4;
        float r0 = r10.itemView.getTranslationX();
        float r1 = r10.itemView.getTranslationY();
        float r2 = r10.itemView.getAlpha();
        resetAnimation(r10);
        int r3 = (int) ((r14 - r12) - r0);
        int r4 = (int) ((r15 - r13) - r1);
        r10.itemView.setTranslationX(r0);
        r10.itemView.setTranslationY(r1);
        r10.itemView.setAlpha(r2);
        if (r11 == null) goto L8;
        resetAnimation(r11);
        r11.itemView.setTranslationX(-r3);
        r11.itemView.setTranslationY(-r4);
        r11.itemView.setAlpha(0.0f);
    L8:
        this.mPendingChanges.add(new i(r10, r11, r12, r13, r14, r15));
        return true;
    L4:
        return animateMove(r10, r12, r13, r14, r15);
    }

    void animateChangeImpl(i r7) {
        RecyclerView.a0 r0 = r7.a;
        View r1 = null;
        if (r0 != null) goto L5;
        View r2 = null;
    L6:
        RecyclerView.a0 r3 = r7.b;
        if (r3 == null) goto L10;
        r1 = r3.itemView;
    L10:
        if (r2 == null) goto L12;
        ViewPropertyAnimator r4 = r2.animate().setDuration(getChangeDuration());
        this.mChangeAnimations.add(r7.a);
        r4.translationX(r7.e - r7.c);
        r4.translationY(r7.f - r7.d);
        r4.alpha(0.0f).setListener(new C0082g(this, r7, r4, r2)).start();
    L12:
        if (r1 == null) goto L15;
        ViewPropertyAnimator r5 = r1.animate();
        this.mChangeAnimations.add(r7.b);
        r5.translationX(0.0f).translationY(0.0f).setDuration(getChangeDuration()).alpha(1.0f).setListener(new h(this, r7, r5, r1)).start();
        return;
    L15:
        return;
    L5:
        r2 = r0.itemView;
        goto L6
    }

    @Override // androidx.recyclerview.widget.y
    public boolean animateMove(RecyclerView.a0 r9, int r10, int r11, int r12, int r13) {
        View r0 = r9.itemView;
        int r4 = r10 + ((int) r0.getTranslationX());
        int r5 = r11 + ((int) r9.itemView.getTranslationY());
        resetAnimation(r9);
        int r14 = r12 - r4;
        int r15 = r13 - r5;
        if (r14 != 0) goto L7;
        if (r15 != 0) goto L7;
        dispatchMoveFinished(r9);
        return false;
    L7:
        if (r14 == 0) goto L9;
        r0.setTranslationX(-r14);
    L9:
        if (r15 == 0) goto L11;
        r0.setTranslationY(-r15);
    L11:
        this.mPendingMoves.add(new j(r9, r4, r5, r12, r13));
        return true;
    }

    void animateMoveImpl(RecyclerView.a0 r8, int r9, int r10, int r11, int r12) {
        View r4 = r8.itemView;
        int r3 = r11 - r9;
        int r5 = r12 - r10;
        if (r3 == 0) goto L5;
        r4.animate().translationX(0.0f);
    L5:
        if (r5 == 0) goto L7;
        r4.animate().translationY(0.0f);
    L7:
        ViewPropertyAnimator r6 = r4.animate();
        this.mMoveAnimations.add(r8);
        r6.setDuration(getMoveDuration()).setListener(new f(this, r8, r3, r4, r5, r6)).start();
    }

    @Override // androidx.recyclerview.widget.y
    public boolean animateRemove(RecyclerView.a0 r2) {
        resetAnimation(r2);
        this.mPendingRemovals.add(r2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean canReuseUpdatedViewHolder(@NonNull RecyclerView.a0 r2, @NonNull List<Object> r3) {
        if (r3.isEmpty() == true) goto L5;
    L8:
        return true;
    L5:
        if (super.canReuseUpdatedViewHolder(r2, r3) == true) goto L8;
        return false;
    }

    void cancelAll(List<RecyclerView.a0> r3) {
        int r0 = r3.size() - 1;
    L3:
        if (r0 < 0) goto L5;
        r3.get(r0).itemView.animate().cancel();
        r0 = r0 - 1;
        goto L3
    }

    void dispatchFinishedWhenDone() {
        if (isRunning() == true) goto L6;
        dispatchAnimationsFinished();
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimation(RecyclerView.a0 r8) {
        View r0 = r8.itemView;
        r0.animate().cancel();
        int r1 = this.mPendingMoves.size();
    L3:
        r1 = r1 - 1;
        if (r1 < 0) goto L9;
        if (this.mPendingMoves.get(r1).a != r8) goto L3;
        r0.setTranslationY(0.0f);
        r0.setTranslationX(0.0f);
        dispatchMoveFinished(r8);
        this.mPendingMoves.remove(r1);
        goto L3
    L9:
        endChangeAnimation(this.mPendingChanges, r8);
        if (this.mPendingRemovals.remove(r8) == false) goto L13;
        r0.setAlpha(1.0f);
        dispatchRemoveFinished(r8);
    L13:
        if (this.mPendingAdditions.remove(r8) == false) goto L15;
        r0.setAlpha(1.0f);
        dispatchAddFinished(r8);
    L15:
        int r2 = this.mChangesList.size() - 1;
    L16:
        if (r2 < 0) goto L21;
        ArrayList<i> r4 = this.mChangesList.get(r2);
        endChangeAnimation(r4, r8);
        if (r4.isEmpty() == false) goto L20;
        this.mChangesList.remove(r2);
    L20:
        r2 = r2 - 1;
        goto L16
    L21:
        int r3 = this.mMovesList.size() - 1;
    L22:
        if (r3 < 0) goto L32;
        ArrayList<j> r5 = this.mMovesList.get(r3);
        int r6 = r5.size() - 1;
    L24:
        if (r6 < 0) goto L31;
        if (r5.get(r6).a == r8) goto L27;
        r6 = r6 - 1;
        goto L24
    L27:
        r0.setTranslationY(0.0f);
        r0.setTranslationX(0.0f);
        dispatchMoveFinished(r8);
        r5.remove(r6);
        if (r5.isEmpty() == false) goto L31;
        this.mMovesList.remove(r3);
    L31:
        r3 = r3 - 1;
        goto L22
    L32:
        int r7 = this.mAdditionsList.size() - 1;
    L33:
        if (r7 < 0) goto L40;
        ArrayList<RecyclerView.a0> r9 = this.mAdditionsList.get(r7);
        if (r9.remove(r8) == false) goto L39;
        r0.setAlpha(1.0f);
        dispatchAddFinished(r8);
        if (r9.isEmpty() == false) goto L39;
        this.mAdditionsList.remove(r7);
    L39:
        r7 = r7 - 1;
        goto L33
    L40:
        this.mRemoveAnimations.remove(r8);
        this.mAddAnimations.remove(r8);
        this.mChangeAnimations.remove(r8);
        this.mMoveAnimations.remove(r8);
        dispatchFinishedWhenDone();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimations() {
        int r0 = this.mPendingMoves.size();
    L3:
        r0 = r0 - 1;
        if (r0 < 0) goto L6;
        j r2 = this.mPendingMoves.get(r0);
        View r3 = r2.a.itemView;
        r3.setTranslationY(0.0f);
        r3.setTranslationX(0.0f);
        dispatchMoveFinished(r2.a);
        this.mPendingMoves.remove(r0);
        goto L3
    L6:
        int r1 = this.mPendingRemovals.size() - 1;
    L7:
        if (r1 < 0) goto L9;
        dispatchRemoveFinished(this.mPendingRemovals.get(r1));
        this.mPendingRemovals.remove(r1);
        r1 = r1 - 1;
        goto L7
    L9:
        int r4 = this.mPendingAdditions.size();
    L10:
        r4 = r4 - 1;
        if (r4 < 0) goto L13;
        RecyclerView.a0 r5 = this.mPendingAdditions.get(r4);
        r5.itemView.setAlpha(1.0f);
        dispatchAddFinished(r5);
        this.mPendingAdditions.remove(r4);
        goto L10
    L13:
        int r6 = this.mPendingChanges.size() - 1;
    L14:
        if (r6 < 0) goto L16;
        endChangeAnimationIfNecessary(this.mPendingChanges.get(r6));
        r6 = r6 - 1;
        goto L14
    L16:
        this.mPendingChanges.clear();
        if (isRunning() == true) goto L19;
        return;
    L19:
        int r7 = this.mMovesList.size() - 1;
    L20:
        if (r7 < 0) goto L28;
        ArrayList<j> r8 = this.mMovesList.get(r7);
        int r9 = r8.size() - 1;
    L22:
        if (r9 < 0) goto L27;
        j r10 = r8.get(r9);
        View r11 = r10.a.itemView;
        r11.setTranslationY(0.0f);
        r11.setTranslationX(0.0f);
        dispatchMoveFinished(r10.a);
        r8.remove(r9);
        if (r8.isEmpty() == false) goto L26;
        this.mMovesList.remove(r8);
    L26:
        r9 = r9 - 1;
        goto L22
    L27:
        r7 = r7 - 1;
        goto L20
    L28:
        int r12 = this.mAdditionsList.size() - 1;
    L29:
        if (r12 < 0) goto L37;
        ArrayList<RecyclerView.a0> r13 = this.mAdditionsList.get(r12);
        int r14 = r13.size() - 1;
    L31:
        if (r14 < 0) goto L36;
        RecyclerView.a0 r15 = r13.get(r14);
        r15.itemView.setAlpha(1.0f);
        dispatchAddFinished(r15);
        r13.remove(r14);
        if (r13.isEmpty() == false) goto L35;
        this.mAdditionsList.remove(r13);
    L35:
        r14 = r14 - 1;
        goto L31
    L36:
        r12 = r12 - 1;
        goto L29
    L37:
        int r16 = this.mChangesList.size() - 1;
    L38:
        if (r16 < 0) goto L46;
        ArrayList<i> r17 = this.mChangesList.get(r16);
        int r18 = r17.size() - 1;
    L40:
        if (r18 < 0) goto L45;
        endChangeAnimationIfNecessary(r17.get(r18));
        if (r17.isEmpty() == false) goto L44;
        this.mChangesList.remove(r17);
    L44:
        r18 = r18 - 1;
        goto L40
    L45:
        r16 = r16 - 1;
        goto L38
    L46:
        cancelAll(this.mRemoveAnimations);
        cancelAll(this.mMoveAnimations);
        cancelAll(this.mAddAnimations);
        cancelAll(this.mChangeAnimations);
        dispatchAnimationsFinished();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean isRunning() {
        if (this.mPendingAdditions.isEmpty() == true) goto L5;
    L26:
        return true;
    L5:
        if (this.mPendingChanges.isEmpty() == false) goto L26;
        if (this.mPendingMoves.isEmpty() == false) goto L26;
        if (this.mPendingRemovals.isEmpty() == false) goto L26;
        if (this.mMoveAnimations.isEmpty() == false) goto L26;
        if (this.mRemoveAnimations.isEmpty() == false) goto L26;
        if (this.mAddAnimations.isEmpty() == false) goto L26;
        if (this.mChangeAnimations.isEmpty() == false) goto L26;
        if (this.mMovesList.isEmpty() == false) goto L26;
        if (this.mAdditionsList.isEmpty() == false) goto L26;
        if (this.mChangesList.isEmpty() == false) goto L26;
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void runPendingAnimations() {
        boolean r0 = !this.mPendingRemovals.isEmpty();
        boolean r1 = !this.mPendingMoves.isEmpty();
        boolean r2 = !this.mPendingChanges.isEmpty();
        boolean r3 = !this.mPendingAdditions.isEmpty();
        if (r0 == true) goto L8;
        if (r1 == true) goto L8;
        if (r3 == true) goto L8;
        if (r2 == true) goto L8;
        return;
    L8:
        Iterator<RecyclerView.a0> r4 = this.mPendingRemovals.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        animateRemoveImpl(r4.next());
        goto L10
    L12:
        this.mPendingRemovals.clear();
        if (r1 == false) goto L18;
        ArrayList<j> r5 = new ArrayList();
        r5.addAll(this.mPendingMoves);
        this.mMovesList.add(r5);
        this.mPendingMoves.clear();
        a r6 = new a(this, r5);
        if (r0 == false) goto L17;
        ViewCompat.q0(r5.get(0).a.itemView, r6, getRemoveDuration());
        goto L18
    L17:
        r6.run();
    L18:
        if (r2 == false) goto L23;
        ArrayList<i> r7 = new ArrayList();
        r7.addAll(this.mPendingChanges);
        this.mChangesList.add(r7);
        this.mPendingChanges.clear();
        b r8 = new b(this, r7);
        if (r0 == false) goto L22;
        ViewCompat.q0(r7.get(0).a.itemView, r8, getRemoveDuration());
        goto L23
    L22:
        r8.run();
    L23:
        if (r3 == false) goto L42;
        ArrayList<RecyclerView.a0> r9 = new ArrayList();
        r9.addAll(this.mPendingAdditions);
        this.mAdditionsList.add(r9);
        this.mPendingAdditions.clear();
        c r10 = new c(this, r9);
        if (r0 == true) goto L30;
        if (r1 == true) goto L30;
        if (r2 == true) goto L30;
        r10.run();
        return;
    L30:
        long r11 = 0;
        if (r0 == false) goto L33;
        long r12 = getRemoveDuration();
    L34:
        if (r1 == false) goto L36;
        long r13 = getMoveDuration();
    L37:
        if (r2 == false) goto L39;
        r11 = getChangeDuration();
    L39:
        ViewCompat.q0(r9.get(0).itemView, r10, r12 + Math.max(r13, r11));
        return;
    L36:
        r13 = 0;
        goto L37
    L33:
        r12 = 0;
        goto L34
    }
}
