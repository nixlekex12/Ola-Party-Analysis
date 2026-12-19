package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class z extends RecyclerView.o {
    RecyclerView a;
    private Scroller b;
    private final RecyclerView.q c;

    class a extends RecyclerView.q {
        boolean a;
        final /* synthetic */ z b;

        a(z r1) {
            this.b = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView r1, int r2) {
            super.onScrollStateChanged(r1, r2);
            if (r2 == 0) goto L5;
            return;
        L5:
            if (this.a == false) goto L9;
            this.a = false;
            this.b.l();
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView r1, int r2, int r3) {
            if (r2 != 0) goto L4;
            if (r3 != 0) goto L4;
            return;
        L4:
            this.a = true;
        }
    }

    class b extends p {
        final /* synthetic */ z a;

        b(z r1, Context r2) {
            this.a = r1;
            super(r2);
        }

        @Override // androidx.recyclerview.widget.p
        protected float calculateSpeedPerPixel(DisplayMetrics r2) {
            return 100.0f / r2.densityDpi;
        }

        @Override // androidx.recyclerview.widget.p, androidx.recyclerview.widget.RecyclerView.w
        protected void onTargetFound(View r3, RecyclerView.x r4, RecyclerView.w.a r5) {
            z r6 = this.a;
            RecyclerView r0 = r6.a;
            if (r0 != null) goto L5;
            return;
        L5:
            int[] r7 = r6.c(r0.getLayoutManager(), r3);
            int r8 = r7[0];
            int r9 = r7[1];
            int r1 = calculateTimeForDeceleration(Math.max(Math.abs(r8), Math.abs(r9)));
            if (r1 <= 0) goto L9;
            r5.d(r8, r9, r1, this.mDecelerateInterpolator);
            return;
        }
    }

    public z() {
        this.c = new a(this);
    }

    private void g() {
        this.a.removeOnScrollListener(this.c);
        this.a.setOnFlingListener(null);
    }

    private void j() throws IllegalStateException {
        if (this.a.getOnFlingListener() != null) goto L7;
        this.a.addOnScrollListener(this.c);
        this.a.setOnFlingListener(this);
        return;
    L7:
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    private boolean k(@NonNull RecyclerView.m r3, int r4, int r5) {
        if ((r3 instanceof RecyclerView.w.b) == true) goto L5;
        return false;
    L5:
        RecyclerView.w r0 = e(r3);
        if (r0 != null) goto L8;
        return false;
    L8:
        int r6 = i(r3, r4, r5);
        if (r6 != (-1)) goto L11;
        return false;
    L11:
        r0.setTargetPosition(r6);
        r3.startSmoothScroll(r0);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean a(int r5, int r6) {
        RecyclerView.m r0 = this.a.getLayoutManager();
        if (r0 != null) goto L6;
        return false;
    L6:
        if (this.a.getAdapter() != null) goto L8;
        return false;
    L8:
        int r2 = this.a.getMinFlingVelocity();
        if (Math.abs(r6) > r2) goto L13;
        if (Math.abs(r5) > r2) goto L13;
        return false;
    L13:
        if (k(r0, r5, r6) == false) goto L17;
        return true;
    L17:
        return false;
    }

    public void b(@Nullable RecyclerView r3) throws IllegalStateException {
        RecyclerView r0 = this.a;
        if (r0 != r3) goto L5;
        return;
    L5:
        if (r0 == null) goto L7;
        g();
    L7:
        this.a = r3;
        if (r3 == null) goto L11;
        j();
        this.b = new Scroller(this.a.getContext(), new DecelerateInterpolator());
        l();
        return;
    }

    @Nullable
    public abstract int[] c(@NonNull RecyclerView.m r1, @NonNull View r2);

    public int[] d(int r11, int r12) {
        this.b.fling(0, 0, r11, r12, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.b.getFinalX(), this.b.getFinalY()};
    }

    @Nullable
    protected RecyclerView.w e(@NonNull RecyclerView.m r1) {
        return f(r1);
    }

    @Nullable
    @Deprecated
    protected p f(@NonNull RecyclerView.m r2) {
        if ((r2 instanceof RecyclerView.w.b) == true) goto L7;
        return null;
    L7:
        return new b(this, this.a.getContext());
    }

    @Nullable
    public abstract View h(RecyclerView.m r1);

    public abstract int i(RecyclerView.m r1, int r2, int r3);

    void l() {
        RecyclerView r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        RecyclerView.m r1 = r0.getLayoutManager();
        if (r1 != null) goto L8;
        return;
    L8:
        View r2 = h(r1);
        if (r2 != null) goto L11;
        return;
    L11:
        int[] r3 = c(r1, r2);
        int r4 = r3[0];
        if (r4 == 0) goto L14;
    L15:
        this.a.smoothScrollBy(r4, r3[1]);
        return;
    L14:
        if (r3[1] != 0) goto L15;
    }
}
