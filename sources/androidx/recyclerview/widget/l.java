package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l extends RecyclerView.l implements RecyclerView.n {
    androidx.core.view.q A;
    private f B;
    private final RecyclerView.p C;
    private Rect D;
    private long E;
    final List<View> a;
    private final float[] b;
    RecyclerView.a0 c;
    float d;
    float f;
    private float g;
    private float h;
    float i;
    float j;
    private float k;
    private float l;
    int m;

    @NonNull
    e n;
    private int o;
    int p;

    @VisibleForTesting
    List<g> q;
    private int r;
    RecyclerView s;
    final Runnable t;
    VelocityTracker u;
    private List<RecyclerView.a0> v;
    private List<Integer> w;
    private RecyclerView.j x;
    View y;
    int z;

    class a implements Runnable {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            l r0 = this.a;
            if (r0.c != null) goto L5;
            return;
        L5:
            if (r0.v() == false) goto L12;
            l r1 = this.a;
            RecyclerView.a0 r2 = r1.c;
            if (r2 == null) goto L9;
            r1.q(r2);
        L9:
            l r3 = this.a;
            r3.s.removeCallbacks(r3.t);
            ViewCompat.p0(this.a.s, this);
            return;
        }
    }

    class b implements RecyclerView.p {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public boolean onInterceptTouchEvent(@NonNull RecyclerView r6, @NonNull MotionEvent r7) {
            this.a.A.a(r7);
            int r8 = r7.getActionMasked();
            if (r8 != 0) goto L13;
            this.a.m = r7.getPointerId(0);
            this.a.d = r7.getX();
            this.a.f = r7.getY();
            this.a.r();
            l r9 = this.a;
            if (r9.c != null) goto L22;
            g r10 = r9.j(r7);
            if (r10 == null) goto L22;
            l r2 = this.a;
            r2.d -= r10.k;
            r2.f -= r10.l;
            r2.i(r10.f, true);
            if (this.a.a.remove(r10.f.itemView) == false) goto L11;
            l r3 = this.a;
            r3.n.clearView(r3.s, r10.f);
        L11:
            this.a.w(r10.f, r10.g);
            l r11 = this.a;
            r11.C(r7, r11.p, 0);
        L22:
            VelocityTracker r12 = this.a.u;
            if (r12 == null) goto L26;
            r12.addMovement(r7);
        L26:
            if (this.a.c != null) goto L30;
            return false;
        L30:
            return true;
        L13:
            if (r8 == 3) goto L21;
            if (r8 == 1) goto L21;
            int r4 = this.a.m;
            if (r4 == (-1)) goto L22;
            int r5 = r7.findPointerIndex(r4);
            if (r5 < 0) goto L22;
            this.a.f(r8, r7, r5);
        L21:
            l r13 = this.a;
            r13.m = -1;
            r13.w(null, 0);
            goto L22
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void onRequestDisallowInterceptTouchEvent(boolean r3) {
            if (r3 == true) goto L4;
            return;
        L4:
            this.a.w(null, 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void onTouchEvent(@NonNull RecyclerView r8, @NonNull MotionEvent r9) {
            this.a.A.a(r9);
            VelocityTracker r10 = this.a.u;
            if (r10 == null) goto L6;
            r10.addMovement(r9);
        L6:
            if (this.a.m != (-1)) goto L8;
            return;
        L8:
            int r11 = r9.getActionMasked();
            int r1 = r9.findPointerIndex(this.a.m);
            if (r1 < 0) goto L11;
            this.a.f(r11, r9, r1);
        L11:
            l r2 = this.a;
            RecyclerView.a0 r3 = r2.c;
            if (r3 != null) goto L14;
            return;
        L14:
            int r4 = 0;
            if (r11 != 1) goto L17;
        L33:
            this.a.w(null, 0);
            this.a.m = -1;
            return;
        L17:
            if (r11 != 2) goto L19;
            if (r1 < 0) goto L37;
            r2.C(r9, r2.p, r1);
            this.a.q(r3);
            l r12 = this.a;
            r12.s.removeCallbacks(r12.t);
            this.a.t.run();
            this.a.s.invalidate();
            return;
        L37:
            return;
        L19:
            if (r11 != 3) goto L21;
            VelocityTracker r13 = r2.u;
            if (r13 == null) goto L33;
            r13.clear();
            goto L33
        L21:
            if (r11 != 6) goto L39;
            int r14 = r9.getActionIndex();
            int r0 = r9.getPointerId(r14);
            l r5 = this.a;
            if (r0 != r5.m) goto L35;
            if (r14 != 0) goto L27;
            r4 = 1;
        L27:
            r5.m = r9.getPointerId(r4);
            l r6 = this.a;
            r6.C(r9, r6.p, r14);
            return;
        L35:
            return;
        }
    }

    class c extends g {
        final /* synthetic */ int p;
        final /* synthetic */ RecyclerView.a0 q;
        final /* synthetic */ l r;

        c(l r10, RecyclerView.a0 r11, int r12, int r13, float r14, float r15, float r16, float r17, int r18, RecyclerView.a0 r19) {
            this.r = r10;
            this.p = r18;
            this.q = r19;
            super(r11, r12, r13, r14, r15, r16, r17);
        }

        @Override // androidx.recyclerview.widget.l.g, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            super.onAnimationEnd(r3);
            if (this.m == false) goto L6;
            return;
        L6:
            if (this.p > 0) goto L8;
            l r4 = this.r;
            r4.n.clearView(r4.s, this.q);
        L11:
            l r5 = this.r;
            View r0 = r5.y;
            View r1 = this.q.itemView;
            if (r0 != r1) goto L15;
            r5.u(r1);
            return;
        L15:
            return;
        L8:
            this.r.a.add(this.q.itemView);
            this.j = true;
            int r6 = this.p;
            if (r6 <= 0) goto L11;
            this.r.s(this, r6);
            goto L11
        }
    }

    class d implements Runnable {
        final /* synthetic */ g a;
        final /* synthetic */ int b;
        final /* synthetic */ l c;

        d(l r1, g r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView r0 = this.c.s;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.isAttachedToWindow() == false) goto L20;
            g r1 = this.a;
            if (r1.m == false) goto L9;
            return;
        L9:
            if (r1.f.getAbsoluteAdapterPosition() == (-1)) goto L22;
            RecyclerView.ItemAnimator r2 = this.c.s.getItemAnimator();
            if (r2 == null) goto L15;
            if (r2.isRunning(null) == false) goto L15;
        L17:
            this.c.s.post(this);
            return;
        L15:
            if (this.c.o() == true) goto L17;
            this.c.n.onSwiped(this.a.f, this.b);
            return;
        L22:
            return;
        }
    }

    public static abstract class e {
        private static final Interpolator sDragScrollInterpolator = null;
        private static final Interpolator sDragViewScrollCapInterpolator = null;
        private int mCachedMaxScrollSpeed;

        class a implements Interpolator {
            a() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float r2) {
                return (((r2 * r2) * r2) * r2) * r2;
            }
        }

        class b implements Interpolator {
            b() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float r3) {
                float r4 = r3 - 1.0f;
                return ((((r4 * r4) * r4) * r4) * r4) + 1.0f;
            }
        }

        static {
            sDragScrollInterpolator = new a();
            sDragViewScrollCapInterpolator = new b();
        }

        public e() {
            this.mCachedMaxScrollSpeed = -1;
        }

        public static int convertToRelativeDirection(int r3, int r4) {
            int r1 = r3 & 789516;
            if (r1 != 0) goto L5;
            return r3;
        L5:
            int r5 = r3 & (~r1);
            if (r4 != 0) goto L10;
            int r6 = r1 << 2;
        L9:
            return r5 | r6;
        L10:
            int r7 = r1 << 1;
            r5 = r5 | ((-789517) & r7);
            r6 = (r7 & 789516) << 2;
            goto L9
        }

        @NonNull
        public static m getDefaultUIUtil() {
            return n.a;
        }

        private int getMaxDragScroll(RecyclerView r3) {
            if (this.mCachedMaxScrollSpeed != (-1)) goto L6;
            this.mCachedMaxScrollSpeed = r3.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
        L6:
            return this.mCachedMaxScrollSpeed;
        }

        public static int makeFlag(int r0, int r1) {
            return r1 << (r0 * 8);
        }

        public static int makeMovementFlags(int r2, int r3) {
            int r0 = makeFlag(0, r3 | r2);
            int r4 = makeFlag(1, r3) | r0;
            return makeFlag(2, r2) | r4;
        }

        public boolean canDropOver(@NonNull RecyclerView r1, @NonNull RecyclerView.a0 r2, @NonNull RecyclerView.a0 r3) {
            return true;
        }

        public RecyclerView.a0 chooseDropTarget(@NonNull RecyclerView.a0 r15, @NonNull List<RecyclerView.a0> r16, int r17, int r18) {
            int r1 = r17 + r15.itemView.getWidth();
            int r2 = r18 + r15.itemView.getHeight();
            int r3 = r17 - r15.itemView.getLeft();
            int r4 = r18 - r15.itemView.getTop();
            int r5 = r16.size();
            RecyclerView.a0 r6 = null;
            int r7 = -1;
            int r8 = 0;
        L3:
            if (r8 >= r5) goto L38;
            RecyclerView.a0 r10 = r16.get(r8);
            if (r3 <= 0) goto L13;
            int r11 = r10.itemView.getRight() - r1;
            if (r11 >= 0) goto L13;
            if (r10.itemView.getRight() <= r15.itemView.getRight()) goto L13;
            int r12 = Math.abs(r11);
            if (r12 <= r7) goto L13;
            r6 = r10;
            r7 = r12;
        L13:
            if (r3 >= 0) goto L21;
            int r13 = r10.itemView.getLeft() - r17;
            if (r13 <= 0) goto L21;
            if (r10.itemView.getLeft() >= r15.itemView.getLeft()) goto L21;
            int r14 = Math.abs(r13);
            if (r14 <= r7) goto L21;
            r6 = r10;
            r7 = r14;
        L21:
            if (r4 >= 0) goto L29;
            int r19 = r10.itemView.getTop() - r18;
            if (r19 <= 0) goto L29;
            if (r10.itemView.getTop() >= r15.itemView.getTop()) goto L29;
            int r110 = Math.abs(r19);
            if (r110 <= r7) goto L29;
            r6 = r10;
            r7 = r110;
        L29:
            if (r4 <= 0) goto L37;
            int r111 = r10.itemView.getBottom() - r2;
            if (r111 >= 0) goto L37;
            if (r10.itemView.getBottom() <= r15.itemView.getBottom()) goto L37;
            int r112 = Math.abs(r111);
            if (r112 <= r7) goto L37;
            r6 = r10;
            r7 = r112;
        L37:
            r8 = r8 + 1;
            goto L3
        L38:
            return r6;
        }

        public void clearView(@NonNull RecyclerView r1, @NonNull RecyclerView.a0 r2) {
            n.a.c(r2.itemView);
        }

        public int convertToAbsoluteDirection(int r4, int r5) {
            int r1 = r4 & 3158064;
            if (r1 != 0) goto L5;
            return r4;
        L5:
            int r6 = r4 & (~r1);
            if (r5 != 0) goto L10;
            int r7 = r1 >> 2;
        L9:
            return r6 | r7;
        L10:
            int r8 = r1 >> 1;
            r6 = r6 | ((-3158065) & r8);
            r7 = (r8 & 3158064) >> 2;
            goto L9
        }

        final int getAbsoluteMovementFlags(RecyclerView r1, RecyclerView.a0 r2) {
            return convertToAbsoluteDirection(getMovementFlags(r1, r2), ViewCompat.G(r1));
        }

        public long getAnimationDuration(@NonNull RecyclerView r1, int r2, float r3, float r4) {
            RecyclerView.ItemAnimator r5 = r1.getItemAnimator();
            if (r5 != null) goto L8;
            if (r2 != 8) goto L6;
            return 200;
        L6:
            return 250;
        L8:
            if (r2 != 8) goto L11;
            return r5.getMoveDuration();
        L11:
            return r5.getRemoveDuration();
        }

        public int getBoundingBoxMargin() {
            return 0;
        }

        public float getMoveThreshold(@NonNull RecyclerView.a0 r1) {
            return 0.5f;
        }

        public abstract int getMovementFlags(@NonNull RecyclerView r1, @NonNull RecyclerView.a0 r2);

        public float getSwipeEscapeVelocity(float r1) {
            return r1;
        }

        public float getSwipeThreshold(@NonNull RecyclerView.a0 r1) {
            return 0.5f;
        }

        public float getSwipeVelocityThreshold(float r1) {
            return r1;
        }

        boolean hasDragFlag(RecyclerView r1, RecyclerView.a0 r2) {
            if ((getAbsoluteMovementFlags(r1, r2) & 16711680) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        boolean hasSwipeFlag(RecyclerView r1, RecyclerView.a0 r2) {
            if ((getAbsoluteMovementFlags(r1, r2) & 65280) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public int interpolateOutOfBoundsScroll(@NonNull RecyclerView r5, int r6, int r7, int r8, long r9) {
            int r10 = getMaxDragScroll(r5);
            int r11 = Math.abs(r7);
            float r1 = 1.0f;
            int r12 = (int) ((((int) Math.signum(r7)) * r10) * sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (r11 * 1.0f) / r6)));
            if (r9 > 2000) goto L6;
            r1 = r9 / 2000.0f;
        L6:
            int r13 = (int) (r12 * sDragScrollInterpolator.getInterpolation(r1));
            if (r13 != 0) goto L12;
            if (r7 <= 0) goto L10;
            return 1;
        L10:
            return -1;
        L12:
            return r13;
        }

        public boolean isItemViewSwipeEnabled() {
            return true;
        }

        public boolean isLongPressDragEnabled() {
            return true;
        }

        public void onChildDraw(@NonNull Canvas r9, @NonNull RecyclerView r10, @NonNull RecyclerView.a0 r11, float r12, float r13, int r14, boolean r15) {
            n.a.b(r9, r10, r11.itemView, r12, r13, r14, r15);
        }

        public void onChildDrawOver(@NonNull Canvas r9, @NonNull RecyclerView r10, RecyclerView.a0 r11, float r12, float r13, int r14, boolean r15) {
            n.a.d(r9, r10, r11.itemView, r12, r13, r14, r15);
        }

        void onDraw(Canvas r14, RecyclerView r15, RecyclerView.a0 r16, List<g> r17, int r18, float r19, float r20) {
            int r9 = r17.size();
            int r10 = 0;
        L3:
            if (r10 >= r9) goto L5;
            g r0 = r17.get(r10);
            r0.e();
            int r12 = r14.save();
            onChildDraw(r14, r15, r0.f, r0.k, r0.l, r0.g, false);
            r14.restoreToCount(r12);
            r10 = r10 + 1;
            goto L3
        L5:
            if (r16 == null) goto L9;
            int r11 = r14.save();
            onChildDraw(r14, r15, r16, r19, r20, r18, true);
            r14.restoreToCount(r11);
            return;
        }

        void onDrawOver(Canvas r15, RecyclerView r16, RecyclerView.a0 r17, List<g> r18, int r19, float r20, float r21) {
            int r10 = r18.size();
            boolean r11 = false;
            int r12 = 0;
        L3:
            if (r12 >= r10) goto L5;
            g r0 = r18.get(r12);
            int r13 = r15.save();
            onChildDrawOver(r15, r16, r0.f, r0.k, r0.l, r0.g, false);
            r15.restoreToCount(r13);
            r12 = r12 + 1;
            goto L3
        L5:
            if (r17 == null) goto L7;
            int r14 = r15.save();
            onChildDrawOver(r15, r16, r17, r20, r21, r19, true);
            r15.restoreToCount(r14);
        L7:
            int r110 = r10 - 1;
        L8:
            if (r110 < 0) goto L17;
            g r1 = r18.get(r110);
            boolean r2 = r1.n;
            if (r2 == true) goto L12;
        L14:
            if (r2 == true) goto L16;
            r11 = true;
        L16:
            r110 = r110 - 1;
            goto L8
        L12:
            if (r1.j == true) goto L14;
            r18.remove(r110);
            goto L16
        L17:
            if (r11 == false) goto L25;
            r16.invalidate();
            return;
        }

        public abstract boolean onMove(@NonNull RecyclerView r1, @NonNull RecyclerView.a0 r2, @NonNull RecyclerView.a0 r3);

        /* JADX WARN: Multi-variable type inference failed */
        public void onMoved(@NonNull RecyclerView r2, @NonNull RecyclerView.a0 r3, int r4, @NonNull RecyclerView.a0 r5, int r6, int r7, int r8) {
            RecyclerView.m r9 = r2.getLayoutManager();
            if ((r9 instanceof i) == false) goto L7;
            ((i) r9).prepareForDrop(r3.itemView, r5.itemView, r7, r8);
            return;
        L7:
            if (r9.canScrollHorizontally() == false) goto L15;
            if (r9.getDecoratedLeft(r5.itemView) > r2.getPaddingLeft()) goto L12;
            r2.scrollToPosition(r6);
        L12:
            if (r9.getDecoratedRight(r5.itemView) < (r2.getWidth() - r2.getPaddingRight())) goto L15;
            r2.scrollToPosition(r6);
        L15:
            if (r9.canScrollVertically() == true) goto L17;
            return;
        L17:
            if (r9.getDecoratedTop(r5.itemView) > r2.getPaddingTop()) goto L20;
            r2.scrollToPosition(r6);
        L20:
            if (r9.getDecoratedBottom(r5.itemView) < (r2.getHeight() - r2.getPaddingBottom())) goto L24;
            r2.scrollToPosition(r6);
            return;
        }

        public void onSelectedChanged(@Nullable RecyclerView.a0 r1, int r2) {
            if (r1 == null) goto L5;
            n.a.a(r1.itemView);
            return;
        }

        public abstract void onSwiped(@NonNull RecyclerView.a0 r1, int r2);
    }

    private class f extends GestureDetector.SimpleOnGestureListener {
        private boolean a;
        final /* synthetic */ l b;

        f(l r1) {
            this.b = r1;
            this.a = true;
        }

        void a() {
            this.a = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent r1) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent r4) {
            if (this.a == true) goto L5;
            return;
        L5:
            View r0 = this.b.k(r4);
            if (r0 == null) goto L18;
            RecyclerView.a0 r1 = this.b.s.getChildViewHolder(r0);
            if (r1 == null) goto L19;
            l r2 = this.b;
            if (r2.n.hasDragFlag(r2.s, r1) == true) goto L12;
            return;
        L12:
            int r3 = r4.getPointerId(0);
            int r5 = this.b.m;
            if (r3 != r5) goto L20;
            int r6 = r4.findPointerIndex(r5);
            float r7 = r4.getX(r6);
            float r8 = r4.getY(r6);
            l r9 = this.b;
            r9.d = r7;
            r9.f = r8;
            r9.j = 0.0f;
            r9.i = 0.0f;
            if (r9.n.isLongPressDragEnabled() == false) goto L21;
            this.b.w(r1, 2);
            return;
        L21:
            return;
        L20:
            return;
        L19:
            return;
        }
    }

    @VisibleForTesting
    static class g implements Animator.AnimatorListener {
        final float a;
        final float b;
        final float c;
        final float d;
        final RecyclerView.a0 f;
        final int g;

        @VisibleForTesting
        final ValueAnimator h;
        final int i;
        boolean j;
        float k;
        float l;
        boolean m;
        boolean n;
        private float o;

        class a implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ g a;

            a(g r1) {
                this.a = r1;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator r2) {
                this.a.c(r2.getAnimatedFraction());
            }
        }

        g(RecyclerView.a0 r1, int r2, int r3, float r4, float r5, float r6, float r7) {
            this.g = r3;
            this.i = r2;
            this.f = r1;
            this.a = r4;
            this.b = r5;
            this.c = r6;
            this.d = r7;
            ValueAnimator r8 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
            this.h = r8;
            r8.addUpdateListener(new a(this));
            r8.setTarget(r1.itemView);
            r8.addListener(this);
            c(0.0f);
        }

        public void a() {
            this.h.cancel();
        }

        public void b(long r2) {
            this.h.setDuration(r2);
        }

        public void c(float r1) {
            this.o = r1;
        }

        public void d() {
            this.f.setIsRecyclable(false);
            this.h.start();
        }

        public void e() {
            float r0 = this.a;
            float r1 = this.c;
            if (r0 != r1) goto L5;
            float r2 = this.f.itemView.getTranslationX();
        L6:
            this.k = r2;
            float r3 = this.b;
            float r4 = this.d;
            if (r3 != r4) goto L9;
            float r5 = this.f.itemView.getTranslationY();
        L10:
            this.l = r5;
            return;
        L9:
            r5 = r3 + (this.o * (r4 - r3));
            goto L10
        L5:
            r2 = r0 + (this.o * (r1 - r0));
            goto L6
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
            c(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            if (this.n == true) goto L5;
            this.f.setIsRecyclable(true);
        L5:
            this.n = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    public static abstract class h extends e {
        private int a;
        private int b;

        public h(int r1, int r2) {
            this.a = r2;
            this.b = r1;
        }

        public int a(@NonNull RecyclerView r1, @NonNull RecyclerView.a0 r2) {
            return this.b;
        }

        public int b(@NonNull RecyclerView r1, @NonNull RecyclerView.a0 r2) {
            return this.a;
        }

        @Override // androidx.recyclerview.widget.l.e
        public int getMovementFlags(@NonNull RecyclerView r2, @NonNull RecyclerView.a0 r3) {
            return e.makeMovementFlags(a(r2, r3), b(r2, r3));
        }
    }

    public interface i {
        void prepareForDrop(@NonNull View r1, @NonNull View r2, int r3, int r4);
    }

    public l(@NonNull e r4) {
        this.a = new ArrayList();
        this.b = new float[2];
        this.c = null;
        this.m = -1;
        this.o = 0;
        this.q = new ArrayList();
        this.t = new a(this);
        this.x = null;
        this.y = null;
        this.z = -1;
        this.C = new b(this);
        this.n = r4;
    }

    private void A() {
        f r0 = this.B;
        if (r0 == null) goto L6;
        r0.a();
        this.B = null;
    L6:
        if (this.A == null) goto L9;
        this.A = null;
        return;
    }

    private int B(RecyclerView.a0 r6) {
        if (this.o != 2) goto L5;
        return 0;
    L5:
        int r0 = this.n.getMovementFlags(this.s, r6);
        int r2 = (this.n.convertToAbsoluteDirection(r0, ViewCompat.G(this.s)) & 65280) >> 8;
        if (r2 != 0) goto L8;
        return 0;
    L8:
        int r1 = (r0 & 65280) >> 8;
        if (Math.abs(this.i) <= Math.abs(this.j)) goto L20;
        int r3 = e(r6, r2);
        if (r3 > 0) goto L13;
        int r7 = g(r6, r2);
        if (r7 <= 0) goto L29;
        return r7;
    L29:
        return 0;
    L13:
        if ((r1 & r3) == 0) goto L15;
        return r3;
    L15:
        return e.convertToRelativeDirection(r3, ViewCompat.G(this.s));
    L20:
        int r4 = g(r6, r2);
        if (r4 <= 0) goto L23;
        return r4;
    L23:
        int r8 = e(r6, r2);
        if (r8 <= 0) goto L29;
        if ((r1 & r8) == 0) goto L28;
        return r8;
    L28:
        return e.convertToRelativeDirection(r8, ViewCompat.G(this.s));
    }

    private void b() {
    }

    private int e(RecyclerView.a0 r9, int r10) {
        if ((r10 & 12) == 0) goto L29;
        int r1 = 8;
        if (this.i <= 0.0f) goto L7;
        int r0 = 8;
    L8:
        VelocityTracker r4 = this.u;
        if (r4 != null) goto L11;
    L24:
        float r2 = this.s.getWidth() * this.n.getSwipeThreshold(r9);
        if ((r10 & r0) != 0) goto L27;
        return 0;
    L27:
        if (Math.abs(this.i) <= r2) goto L32;
        return r0;
    L32:
        return 0;
    L11:
        if (this.m <= (-1)) goto L24;
        r4.computeCurrentVelocity(1000, this.n.getSwipeVelocityThreshold(this.h));
        float r5 = this.u.getXVelocity(this.m);
        float r6 = this.u.getYVelocity(this.m);
        if (r5 > 0.0f) goto L16;
        r1 = 4;
    L16:
        float r3 = Math.abs(r5);
        if ((r1 & r10) == 0) goto L24;
        if (r0 != r1) goto L24;
        if (r3 < this.n.getSwipeEscapeVelocity(this.g)) goto L24;
        if (r3 <= Math.abs(r6)) goto L24;
        return r1;
    L7:
        r0 = 4;
        goto L8
    L29:
        return 0;
    }

    private int g(RecyclerView.a0 r9, int r10) {
        if ((r10 & 3) == 0) goto L29;
        int r1 = 2;
        if (this.j <= 0.0f) goto L7;
        int r0 = 2;
    L8:
        VelocityTracker r4 = this.u;
        if (r4 != null) goto L11;
    L24:
        float r2 = this.s.getHeight() * this.n.getSwipeThreshold(r9);
        if ((r10 & r0) != 0) goto L27;
        return 0;
    L27:
        if (Math.abs(this.j) <= r2) goto L32;
        return r0;
    L32:
        return 0;
    L11:
        if (this.m <= (-1)) goto L24;
        r4.computeCurrentVelocity(1000, this.n.getSwipeVelocityThreshold(this.h));
        float r5 = this.u.getXVelocity(this.m);
        float r6 = this.u.getYVelocity(this.m);
        if (r6 > 0.0f) goto L16;
        r1 = 1;
    L16:
        float r3 = Math.abs(r6);
        if ((r1 & r10) == 0) goto L24;
        if (r1 != r0) goto L24;
        if (r3 < this.n.getSwipeEscapeVelocity(this.g)) goto L24;
        if (r3 <= Math.abs(r5)) goto L24;
        return r1;
    L7:
        r0 = 1;
        goto L8
    L29:
        return 0;
    }

    private void h() {
        this.s.removeItemDecoration(this);
        this.s.removeOnItemTouchListener(this.C);
        this.s.removeOnChildAttachStateChangeListener(this);
        int r0 = this.q.size() - 1;
    L3:
        if (r0 < 0) goto L5;
        g r1 = this.q.get(0);
        r1.a();
        this.n.clearView(this.s, r1.f);
        r0 = r0 - 1;
        goto L3
    L5:
        this.q.clear();
        this.y = null;
        this.z = -1;
        t();
        A();
    }

    private List<RecyclerView.a0> l(RecyclerView.a0 r17) {
        RecyclerView.a0 r1 = r17;
        List<RecyclerView.a0> r2 = this.v;
        if (r2 != null) goto L5;
        this.v = new ArrayList();
        this.w = new ArrayList();
    L6:
        int r3 = this.n.getBoundingBoxMargin();
        int r4 = Math.round(this.k + this.i) - r3;
        int r5 = Math.round(this.l + this.j) - r3;
        int r6 = r3 * 2;
        int r7 = (r1.itemView.getWidth() + r4) + r6;
        int r8 = (r1.itemView.getHeight() + r5) + r6;
        int r9 = (r4 + r7) / 2;
        int r10 = (r5 + r8) / 2;
        RecyclerView.m r11 = this.s.getLayoutManager();
        int r12 = r11.getChildCount();
        int r13 = 0;
    L7:
        if (r13 >= r12) goto L30;
        View r14 = r11.getChildAt(r13);
        if (r14 == r1.itemView) goto L28;
        if (r14.getBottom() < r5) goto L28;
        if (r14.getTop() > r8) goto L28;
        if (r14.getRight() < r4) goto L28;
        if (r14.getLeft() > r7) goto L28;
        RecyclerView.a0 r15 = this.s.getChildViewHolder(r14);
        if (this.n.canDropOver(this.s, this.c, r15) == false) goto L28;
        int r16 = Math.abs(r9 - ((r14.getLeft() + r14.getRight()) / 2));
        int r18 = Math.abs(r10 - ((r14.getTop() + r14.getBottom()) / 2));
        int r19 = (r16 * r16) + (r18 * r18);
        int r110 = this.v.size();
        int r111 = 0;
        int r112 = 0;
    L23:
        if (r111 >= r110) goto L27;
        if (r19 <= this.w.get(r111).intValue()) goto L27;
        r112 = r112 + 1;
        r111 = r111 + 1;
    L27:
        this.v.add(r112, r15);
        this.w.add(r112, Integer.valueOf(r19));
    L28:
        r13 = r13 + 1;
        r1 = r17;
        goto L7
    L30:
        return this.v;
    L5:
        r2.clear();
        this.w.clear();
        goto L6
    }

    private RecyclerView.a0 m(MotionEvent r7) {
        RecyclerView.m r0 = this.s.getLayoutManager();
        int r1 = this.m;
        if (r1 != (-1)) goto L5;
        return null;
    L5:
        int r2 = r7.findPointerIndex(r1);
        float r3 = r7.getX(r2) - this.d;
        float r4 = r7.getY(r2) - this.f;
        float r5 = Math.abs(r3);
        float r6 = Math.abs(r4);
        int r8 = this.r;
        if (r5 >= r8) goto L11;
        if (r6 >= r8) goto L11;
        return null;
    L11:
        if (r5 <= r6) goto L16;
        if (r0.canScrollHorizontally() == false) goto L16;
        return null;
    L16:
        if (r6 > r5) goto L18;
    L20:
        View r9 = k(r7);
        if (r9 != null) goto L24;
        return null;
    L24:
        return this.s.getChildViewHolder(r9);
    L18:
        if (r0.canScrollVertically() == false) goto L20;
        return null;
    }

    private void n(float[] r4) {
        if ((this.p & 12) == 0) goto L5;
        r4[0] = (this.k + this.i) - this.c.itemView.getLeft();
    L7:
        if ((this.p & 3) == 0) goto L9;
        r4[1] = (this.l + this.j) - this.c.itemView.getTop();
        return;
    L9:
        r4[1] = this.c.itemView.getTranslationY();
        return;
    L5:
        r4[0] = this.c.itemView.getTranslationX();
        goto L7
    }

    private static boolean p(View r1, float r2, float r3, float r4, float r5) {
        if (r2 >= r4) goto L5;
    L11:
        return false;
    L5:
        if (r2 > (r4 + r1.getWidth())) goto L11;
        if (r3 < r5) goto L11;
        if (r3 > (r5 + r1.getHeight())) goto L11;
        return true;
    }

    private void t() {
        VelocityTracker r0 = this.u;
        if (r0 == null) goto L6;
        r0.recycle();
        this.u = null;
        return;
    }

    private void x() {
        this.r = ViewConfiguration.get(this.s.getContext()).getScaledTouchSlop();
        this.s.addItemDecoration(this);
        this.s.addOnItemTouchListener(this.C);
        this.s.addOnChildAttachStateChangeListener(this);
        z();
    }

    private void z() {
        this.B = new f(this);
        this.A = new androidx.core.view.q(this.s.getContext(), this.B);
    }

    void C(MotionEvent r2, int r3, int r4) {
        float r0 = r2.getX(r4);
        float r5 = r2.getY(r4);
        float r1 = r0 - this.d;
        this.i = r1;
        this.j = r5 - this.f;
        if ((r3 & 4) != 0) goto L6;
        this.i = Math.max(0.0f, r1);
    L6:
        if ((r3 & 8) != 0) goto L9;
        this.i = Math.min(0.0f, this.i);
    L9:
        if ((r3 & 1) != 0) goto L12;
        this.j = Math.max(0.0f, this.j);
    L12:
        if ((r3 & 2) != 0) goto L15;
        this.j = Math.min(0.0f, this.j);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void a(@NonNull View r3) {
        u(r3);
        RecyclerView.a0 r4 = this.s.getChildViewHolder(r3);
        if (r4 != null) goto L5;
        return;
    L5:
        RecyclerView.a0 r0 = this.c;
        if (r0 == null) goto L9;
        if (r4 != r0) goto L9;
        w(null, 0);
        return;
    L9:
        i(r4, false);
        if (this.a.remove(r4.itemView) == false) goto L14;
        this.n.clearView(this.s, r4);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void c(@NonNull View r1) {
    }

    public void d(@Nullable RecyclerView r2) {
        RecyclerView r0 = this.s;
        if (r0 != r2) goto L5;
        return;
    L5:
        if (r0 == null) goto L7;
        h();
    L7:
        this.s = r2;
        if (r2 == null) goto L11;
        Resources r3 = r2.getResources();
        this.g = r3.getDimension(R.dimen.item_touch_helper_swipe_escape_velocity);
        this.h = r3.getDimension(R.dimen.item_touch_helper_swipe_escape_max_velocity);
        x();
        return;
    }

    void f(int r9, MotionEvent r10, int r11) {
        if (this.c == null) goto L5;
        return;
    L5:
        if (r9 == 2) goto L7;
        return;
    L7:
        if (this.o != 2) goto L9;
        return;
    L9:
        if (this.n.isItemViewSwipeEnabled() == true) goto L12;
        return;
    L12:
        if (this.s.getScrollState() != 1) goto L14;
        return;
    L14:
        RecyclerView.a0 r12 = m(r10);
        if (r12 != null) goto L17;
        return;
    L17:
        int r2 = (this.n.getAbsoluteMovementFlags(this.s, r12) & 65280) >> 8;
        if (r2 != 0) goto L20;
        return;
    L20:
        float r3 = r10.getX(r11);
        float r13 = r10.getY(r11);
        float r4 = r3 - this.d;
        float r14 = r13 - this.f;
        float r5 = Math.abs(r4);
        float r6 = Math.abs(r14);
        int r7 = this.r;
        if (r5 >= r7) goto L26;
        if (r6 >= r7) goto L26;
        return;
    L26:
        if (r5 <= r6) goto L38;
        if (r4 >= 0.0f) goto L33;
        if ((r2 & 4) != 0) goto L33;
        return;
    L33:
        if (r4 > 0.0f) goto L35;
    L47:
        this.j = 0.0f;
        this.i = 0.0f;
        this.m = r10.getPointerId(0);
        w(r12, 1);
        return;
    L35:
        if ((r2 & 8) != 0) goto L47;
        return;
    L38:
        if (r14 >= 0.0f) goto L43;
        if ((r2 & 1) != 0) goto L43;
        return;
    L43:
        if (r14 <= 0.0f) goto L47;
        if ((r2 & 2) != 0) goto L47;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r1, View r2, RecyclerView r3, RecyclerView.x r4) {
        r1.setEmpty();
    }

    void i(RecyclerView.a0 r4, boolean r5) {
        int r0 = this.q.size() - 1;
    L3:
        if (r0 < 0) goto L12;
        g r1 = this.q.get(r0);
        if (r1.f == r4) goto L6;
        r0 = r0 - 1;
        goto L3
    L6:
        r1.m |= r5;
        if (r1.n == true) goto L9;
        r1.a();
    L9:
        this.q.remove(r0);
        return;
    }

    g j(MotionEvent r5) {
        if (this.q.isEmpty() == false) goto L5;
        return null;
    L5:
        View r6 = k(r5);
        int r0 = this.q.size() - 1;
    L6:
        if (r0 < 0) goto L11;
        g r2 = this.q.get(r0);
        if (r2.f.itemView == r6) goto L9;
        r0 = r0 - 1;
        goto L6
    L9:
        return r2;
    L11:
        return null;
    }

    View k(MotionEvent r6) {
        float r0 = r6.getX();
        float r7 = r6.getY();
        RecyclerView.a0 r1 = this.c;
        if (r1 == null) goto L7;
        View r2 = r1.itemView;
        if (p(r2, r0, r7, this.k + this.i, this.l + this.j) == false) goto L7;
        return r2;
    L7:
        int r3 = this.q.size() - 1;
    L8:
        if (r3 < 0) goto L14;
        g r4 = this.q.get(r3);
        View r5 = r4.f.itemView;
        if (p(r5, r0, r7, r4.k, r4.l) == true) goto L11;
        r3 = r3 - 1;
        goto L8
    L11:
        return r5;
    L14:
        return this.s.findChildViewUnder(r0, r7);
    }

    boolean o() {
        int r0 = this.q.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (this.q.get(r2).n == false) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(Canvas r10, RecyclerView r11, RecyclerView.x r12) {
        this.z = -1;
        if (this.c == null) goto L5;
        n(this.b);
        float[] r13 = this.b;
        float r0 = r13[0];
        float r8 = r13[1];
        float r7 = r0;
    L6:
        this.n.onDraw(r10, r11, this.c, this.q, this.o, r7, r8);
        return;
    L5:
        r7 = 0.0f;
        r8 = 0.0f;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDrawOver(Canvas r10, RecyclerView r11, RecyclerView.x r12) {
        if (this.c == null) goto L5;
        n(this.b);
        float[] r13 = this.b;
        float r0 = r13[0];
        float r8 = r13[1];
        float r7 = r0;
    L6:
        this.n.onDrawOver(r10, r11, this.c, this.q, this.o, r7, r8);
        return;
    L5:
        r7 = 0.0f;
        r8 = 0.0f;
        goto L6
    }

    void q(RecyclerView.a0 r11) {
        if (this.s.isLayoutRequested() == false) goto L6;
        return;
    L6:
        if (this.o == 2) goto L8;
        return;
    L8:
        float r0 = this.n.getMoveThreshold(r11);
        int r8 = (int) (this.k + this.i);
        int r9 = (int) (this.l + this.j);
        if (Math.abs(r9 - r11.itemView.getTop()) < (r11.itemView.getHeight() * r0)) goto L11;
    L13:
        List<RecyclerView.a0> r1 = l(r11);
        if (r1.size() != 0) goto L16;
        return;
    L16:
        RecyclerView.a0 r6 = this.n.chooseDropTarget(r11, r1, r8, r9);
        if (r6 != null) goto L20;
        this.v.clear();
        this.w.clear();
        return;
    L20:
        int r7 = r6.getAbsoluteAdapterPosition();
        int r5 = r11.getAbsoluteAdapterPosition();
        if (this.n.onMove(this.s, r11, r6) == false) goto L24;
        this.n.onMoved(this.s, r11, r5, r6, r7, r8, r9);
        return;
    L24:
        return;
    L11:
        if (Math.abs(r8 - r11.itemView.getLeft()) >= (r11.itemView.getWidth() * r0)) goto L13;
    }

    void r() {
        VelocityTracker r0 = this.u;
        if (r0 == null) goto L5;
        r0.recycle();
    L5:
        this.u = VelocityTracker.obtain();
    }

    void s(g r3, int r4) {
        this.s.post(new d(this, r3, r4));
    }

    void u(View r2) {
        if (r2 != this.y) goto L8;
        this.y = null;
        if (this.x == null) goto L9;
        this.s.setChildDrawingOrderCallback(null);
        return;
    L9:
        return;
    }

    boolean v() {
        if (this.c != null) goto L6;
        this.E = Long.MIN_VALUE;
        return false;
    L6:
        long r5 = System.currentTimeMillis();
        long r7 = this.E;
        if (r7 != Long.MIN_VALUE) goto L9;
        long r8 = 0;
    L10:
        RecyclerView.m r1 = this.s.getLayoutManager();
        if (this.D != null) goto L13;
        this.D = new Rect();
    L13:
        r1.calculateItemDecorationsForChild(this.c.itemView, this.D);
        if (r1.canScrollHorizontally() == false) goto L24;
        int r9 = (int) (this.k + this.i);
        int r11 = (r9 - this.D.left) - this.s.getPaddingLeft();
        float r12 = this.i;
        if (r12 >= 0.0f) goto L20;
        if (r11 >= 0) goto L20;
        int r13 = r11;
    L26:
        if (r1.canScrollVertically() == false) goto L36;
        int r2 = (int) (this.l + this.j);
        int r10 = (r2 - this.D.top) - this.s.getPaddingTop();
        float r14 = this.j;
        if (r14 >= 0.0f) goto L32;
        if (r10 >= 0) goto L32;
        int r3 = r10;
    L37:
        if (r13 == 0) goto L39;
        r13 = this.n.interpolateOutOfBoundsScroll(this.s, this.c.itemView.getWidth(), r13, this.s.getWidth(), r8);
    L39:
        int r15 = r13;
        if (r3 == 0) goto L42;
        e r16 = this.n;
        RecyclerView r17 = this.s;
        int r18 = this.c.itemView.getHeight();
        int r19 = this.s.getHeight();
        int r20 = r16.interpolateOutOfBoundsScroll(r17, r18, r3, r19, r8);
        int r110 = r15;
        r3 = r20;
    L43:
        if (r110 != 0) goto L49;
        if (r3 != 0) goto L49;
        this.E = Long.MIN_VALUE;
        return false;
    L49:
        if (this.E != Long.MIN_VALUE) goto L51;
        this.E = r5;
    L51:
        this.s.scrollBy(r110, r3);
        return true;
    L42:
        r110 = r15;
    L32:
        if (r14 <= 0.0f) goto L36;
        r3 = ((r2 + this.c.itemView.getHeight()) + this.D.bottom) - (this.s.getHeight() - this.s.getPaddingBottom());
        if (r3 > 0) goto L37;
    L36:
        r3 = 0;
    L20:
        if (r12 <= 0.0f) goto L24;
        int r21 = ((r9 + this.c.itemView.getWidth()) + this.D.right) - (this.s.getWidth() - this.s.getPaddingRight());
        if (r21 <= 0) goto L24;
        r13 = r21;
    L24:
        r13 = 0;
        goto L26
    L9:
        r8 = r5 - r7;
        goto L10
    }

    void w(@Nullable RecyclerView.a0 r24, int r25) {
        if (r24 == this.c) goto L5;
    L7:
        this.E = Long.MIN_VALUE;
        int r4 = this.o;
        i(r24, true);
        this.o = r25;
        if (r25 != 2) goto L13;
        if (r24 == null) goto L12;
        this.y = r24.itemView;
        b();
        goto L13
    L12:
        throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
    L13:
        int r16 = (1 << ((r25 * 8) + 8)) - 1;
        RecyclerView.a0 r9 = this.c;
        if (r9 != null) goto L16;
        boolean r8 = false;
    L42:
        if (r24 == null) goto L47;
        this.p = (this.n.getAbsoluteMovementFlags(this.s, r24) & r16) >> (this.o * 8);
        this.k = r24.itemView.getLeft();
        this.l = r24.itemView.getTop();
        this.c = r24;
        if (r25 != 2) goto L47;
        r24.itemView.performHapticFeedback(0);
    L47:
        ViewParent r0 = this.s.getParent();
        if (r0 != null) goto L50;
    L54:
        if (r8 == true) goto L56;
        this.s.getLayoutManager().requestSimpleAnimationsInNextLayout();
    L56:
        this.n.onSelectedChanged(this.c, this.o);
        this.s.invalidate();
        return;
    L50:
        if (this.c == null) goto L52;
        boolean r14 = true;
    L53:
        r0.requestDisallowInterceptTouchEvent(r14);
        goto L54
    L52:
        r14 = false;
        goto L53
    L16:
        if (r9.itemView.getParent() == null) goto L39;
        if (r4 != 2) goto L19;
        int r7 = 0;
    L20:
        t();
        if (r7 == 1) goto L32;
        if (r7 == 2) goto L32;
        if (r7 == 4) goto L30;
        if (r7 == 8) goto L30;
        if (r7 == 16) goto L30;
        if (r7 == 32) goto L30;
        float r17 = 0.0f;
    L31:
        float r18 = 0.0f;
    L33:
        if (r4 != 2) goto L35;
        int r6 = 8;
    L38:
        n(this.b);
        float[] r1 = this.b;
        float r19 = r1[0];
        float r20 = r1[1];
        c r5 = new c(this, r9, r6, r4, r19, r20, r17, r18, r7, r9);
        r5.b(this.n.getAnimationDuration(this.s, r6, r17 - r19, r18 - r20));
        this.q.add(r5);
        r5.d();
        r8 = true;
    L40:
        this.c = null;
        goto L42
    L35:
        if (r7 <= 0) goto L37;
        r6 = 2;
        goto L38
    L37:
        r6 = 4;
    L30:
        r17 = Math.signum(this.i) * this.s.getWidth();
    L32:
        r18 = Math.signum(this.j) * this.s.getHeight();
        r17 = 0.0f;
        goto L33
    L19:
        r7 = B(r9);
        goto L20
    L39:
        u(r9.itemView);
        this.n.clearView(this.s, r9);
        r8 = false;
        goto L40
    L5:
        if (r25 != this.o) goto L7;
    }

    public void y(@NonNull RecyclerView.a0 r4) {
        if (this.n.hasDragFlag(this.s, r4) == true) goto L7;
        Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
        return;
    L7:
        if (r4.itemView.getParent() == this.s) goto L10;
        Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
        return;
    L10:
        r();
        this.j = 0.0f;
        this.i = 0.0f;
        w(r4, 2);
    }
}
