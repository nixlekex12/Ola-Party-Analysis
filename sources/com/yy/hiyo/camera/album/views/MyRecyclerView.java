package com.yy.hiyo.camera.album.views;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class MyRecyclerView extends YYRecyclerView {
    private boolean A;
    private float B;
    private long C;

    @Nullable
    private com.yy.hiyo.camera.album.interfaces.c D;
    private int E;
    private int F;
    private int G;
    private int H;

    @Nullable
    private a I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f921J;
    private int K;

    @Nullable
    private LinearLayoutManager L;

    @NotNull
    private final f M;
    private final long f;
    private boolean g;
    private boolean h;

    @Nullable
    private e i;

    @Nullable
    private c j;

    @NotNull
    private Handler k;

    @NotNull
    private ScaleGestureDetector l;
    private boolean m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private boolean z;

    public interface a {
        void a();

        void b();
    }

    public static final class b extends ScaleGestureDetector.SimpleOnScaleGestureListener {

        @NotNull
        private final d a;
        private final float b;
        private final float c;

        public b(@NotNull d r2) {
            Intrinsics.checkNotNullParameter(r2, "gestureListener");
            this.a = r2;
            this.b = -0.4f;
            this.c = 0.15f;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(@NotNull ScaleGestureDetector r8) {
            Intrinsics.checkNotNullParameter(r8, "detector");
            d r0 = this.a;
            if ((System.currentTimeMillis() - r0.b()) >= 1000) goto L5;
            return false;
        L5:
            float r1 = r0.d() - r8.getScaleFactor();
            boolean r4 = true;
            if (r1 >= this.b) goto L17;
            if (r0.d() != 1.0f) goto L10;
            boolean r2 = true;
        L11:
            if (r2 == false) goto L17;
            e r3 = r0.a();
            if (r3 == null) goto L15;
            r3.zoomIn();
        L15:
            r0.c(r8.getScaleFactor());
        L26:
            return false;
        L10:
            r2 = false;
        L17:
            if (r1 <= this.c) goto L26;
            if (r0.d() == 1.0f) goto L22;
            r4 = false;
        L22:
            if (r4 == false) goto L26;
            e r5 = r0.a();
            if (r5 == null) goto L15;
            r5.zoomOut();
            goto L15
        }
    }

    public interface c {
        void a(int r1);

        void b(int r1, int r2, int r3, int r4);
    }

    public interface d {
        @Nullable
        e a();

        long b();

        void c(float r1);

        float d();
    }

    public interface e {
        void zoomIn();

        void zoomOut();
    }

    public MyRecyclerView(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "attrs");
        super(r3, r4);
        this.f = 25;
        this.k = new Handler();
        this.n = -1;
        this.B = 1.0f;
        this.G = -1;
        this.r = getContext().getResources().getDimensionPixelSize(R.dimen.dragselect_hotspot_height);
        if ((getLayoutManager() instanceof LinearLayoutManager) == false) goto L5;
        RecyclerView.m r5 = getLayoutManager();
        Intrinsics.f(r5, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        this.L = (LinearLayoutManager) r5;
    L5:
        g r6 = new g(this);
        this.l = new ScaleGestureDetector(getContext(), new b(r6));
        this.M = new f(this);
    }

    public static final /* synthetic */ long b(MyRecyclerView r2) {
        return r2.f;
    }

    public static final /* synthetic */ Handler c(MyRecyclerView r0) {
        return r0.k;
    }

    public static final /* synthetic */ int d(MyRecyclerView r0) {
        return r0.y;
    }

    public static final /* synthetic */ float e(MyRecyclerView r0) {
        return r0.B;
    }

    public static final /* synthetic */ boolean f(MyRecyclerView r0) {
        return r0.A;
    }

    public static final /* synthetic */ boolean g(MyRecyclerView r0) {
        return r0.z;
    }

    public static final /* synthetic */ long h(MyRecyclerView r2) {
        return r2.C;
    }

    public static final /* synthetic */ e i(MyRecyclerView r0) {
        return r0.i;
    }

    public static final /* synthetic */ void j(MyRecyclerView r0, float r1) {
        r0.B = r1;
    }

    private final int k(MotionEvent r2) {
        View r3 = findChildViewUnder(r2.getX(), r2.getY());
        if (r3 != null) goto L7;
        return -1;
    L7:
        if (r3.getTag() == null) goto L13;
        if ((r3.getTag() instanceof RecyclerView.a0) == false) goto L13;
        Object r4 = r3.getTag();
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
        return ((RecyclerView.a0) r4).getAdapterPosition();
    L13:
        throw new IllegalStateException("Make sure your adapter makes a call to super.onBindViewHolder(), and doesn't override itemView tags.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent r9) {
        Intrinsics.checkNotNullParameter(r9, "ev");
        if (this.m == false) goto L73;
    L5:
        int r0 = r9.getAction();
        if (r0 != 1) goto L8;
    L70:
        this.m = false;
        this.z = false;
        this.A = false;
        this.k.removeCallbacks(this.M);
        this.B = 1.0f;
        this.C = System.currentTimeMillis();
        return true;
    L8:
        if (r0 == 2) goto L13;
        if (r0 == 3) goto L70;
    L67:
        if (this.g == true) goto L69;
        return true;
    L69:
        return this.l.onTouchEvent(r9);
    L13:
        if (this.m == false) goto L67;
        int r1 = k(r9);
        if (this.r <= (-1)) goto L44;
        float r4 = this.u;
        float r6 = this.v;
        float r7 = r9.getY();
        if (r4 <= r7) goto L19;
    L21:
        boolean r5 = false;
    L22:
        if (r5 == false) goto L28;
        this.A = false;
        if (this.z == true) goto L26;
        this.z = true;
        this.k.removeCallbacks(this.M);
        this.k.postDelayed(this.M, this.f);
    L26:
        int r10 = (int) ((this.v - this.u) - (r9.getY() - this.u));
    L27:
        this.y = r10 / 2;
        goto L44
    L28:
        float r8 = this.w;
        float r11 = this.x;
        float r12 = r9.getY();
        if (r8 <= r12) goto L31;
    L33:
        boolean r13 = false;
    L34:
        if (r13 == false) goto L40;
        this.z = false;
        if (this.A == true) goto L38;
        this.A = true;
        this.k.removeCallbacks(this.M);
        this.k.postDelayed(this.M, this.f);
    L38:
        float r14 = r9.getY();
        int r2 = this.x;
        r10 = (int) ((r14 + r2) - (this.w + r2));
        goto L27
    L40:
        if (this.z == false) goto L42;
    L43:
        this.k.removeCallbacks(this.M);
        this.z = false;
        this.A = false;
        goto L44
    L42:
        if (this.A == false) goto L44;
    L31:
        if (r12 > r11) goto L33;
        r13 = true;
        goto L34
    L19:
        if (r7 > r6) goto L21;
        r5 = true;
    L44:
        if (r1 != (-1)) goto L46;
    L65:
        return true;
    L46:
        if (this.n == r1) goto L65;
        this.n = r1;
        if (this.o != (-1)) goto L51;
        this.o = r1;
    L51:
        if (this.p != (-1)) goto L54;
        this.p = r1;
    L54:
        if (r1 <= this.p) goto L57;
        this.p = r1;
    L57:
        if (r1 >= this.o) goto L59;
        this.o = r1;
    L59:
        c r15 = this.j;
        if (r15 == null) goto L62;
        r15.b(this.q, r1, this.o, this.p);
    L62:
        int r16 = this.q;
        int r3 = this.n;
        if (r16 != r3) goto L65;
        this.o = r3;
        this.p = r3;
        goto L65
    L73:
        super.dispatchTouchEvent(r9);     // Catch: Exception -> L72
        goto L5
    }

    @Nullable
    public final a getEndlessScrollListener() {
        return this.I;
    }

    @Nullable
    public final com.yy.hiyo.camera.album.interfaces.c getRecyclerScrollCallback() {
        return this.D;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        int r3 = this.r;
        if (r3 <= (-1)) goto L6;
        int r4 = this.s;
        this.u = r4;
        this.v = r4 + r3;
        this.w = (getMeasuredHeight() - this.r) - this.t;
        this.x = getMeasuredHeight() - this.t;
        return;
    }

    @Override // android.view.View
    protected void onScrollChanged(int r2, int r3, int r4, int r5) {
        super.onScrollChanged(r2, r3, r4, r5);
        if (this.D != null) goto L5;
        return;
    L5:
        if (getChildCount() <= 0) goto L21;
        int r6 = getChildAdapterPosition(getChildAt(0));
        View r7 = getChildAt(0);
        if (r7 != null) goto L9;
        return;
    L9:
        if (this.E >= r6) goto L11;
        this.F += this.G;
    L11:
        if (r6 != 0) goto L14;
        this.G = r7.getHeight();
        this.F = 0;
    L14:
        if (this.G >= 0) goto L16;
        this.G = 0;
    L16:
        int r8 = this.F - r7.getTop();
        this.H = r8;
        com.yy.hiyo.camera.album.interfaces.c r9 = this.D;
        if (r9 == null) goto L23;
        r9.a(r8);
        return;
    L23:
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int r2) {
        super.onScrollStateChanged(r2);
        if (this.I != null) goto L5;
        return;
    L5:
        if (this.f921J != 0) goto L7;
        RecyclerView.Adapter r0 = getAdapter();
        Intrinsics.e(r0);
        this.f921J = r0.getItemCount();
    L7:
        if (r2 != 0) goto L25;
        LinearLayoutManager r3 = this.L;
        if (r3 == null) goto L11;
        int r4 = r3.findLastVisibleItemPosition();
    L13:
        if (r4 != this.K) goto L15;
    L17:
        LinearLayoutManager r5 = this.L;
        if (r5 == null) goto L20;
        int r6 = r5.findFirstVisibleItemPosition();
    L21:
        if (r6 != 0) goto L26;
        a r7 = this.I;
        Intrinsics.e(r7);
        r7.a();
        return;
    L26:
        return;
    L20:
        r6 = -1;
        goto L21
    L15:
        if (r4 != (this.f921J - 1)) goto L17;
        this.K = r4;
        a r8 = this.I;
        Intrinsics.e(r8);
        r8.b();
        goto L17
    L11:
        r4 = 0;
        goto L13
    }

    public final void setDragSelectActive(int r2) {
        if (this.m == false) goto L5;
        return;
    L5:
        if (this.h == false) goto L13;
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = r2;
        this.m = true;
        c r0 = this.j;
        if (r0 == null) goto L12;
        r0.a(r2);
        return;
    L12:
        return;
    }

    public final void setEndlessScrollListener(@Nullable a r1) {
        this.I = r1;
    }

    public final void setRecyclerScrollCallback(@Nullable com.yy.hiyo.camera.album.interfaces.c r1) {
        this.D = r1;
    }

    public final void setupDragListener(@Nullable c r2) {
        if (r2 == null) goto L4;
        boolean r0 = true;
    L5:
        this.h = r0;
        this.j = r2;
        return;
    L4:
        r0 = false;
        goto L5
    }

    public final void setupZoomListener(@Nullable e r2) {
        if (r2 == null) goto L4;
        boolean r0 = true;
    L5:
        this.g = r0;
        this.i = r2;
        return;
    L4:
        r0 = false;
        goto L5
    }
}
