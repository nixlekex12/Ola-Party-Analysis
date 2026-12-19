package com.yy.hiyo.channel.creator.carouse;

import android.content.Context;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class CarouselLayoutManager extends RecyclerView.m implements RecyclerView.w.b {
    private boolean a;
    private Integer b;
    private Integer c;
    private final int d;
    private final boolean f;
    private int g;
    private final c h;
    private f i;
    private final List<e> j;
    private int k;
    private int l;

    @Nullable
    private CarouselSavedState m;

    protected static class CarouselSavedState implements Parcelable {
        public static final Parcelable.Creator<CarouselSavedState> CREATOR = null;
        private int mCenterItemPosition;
        private final Parcelable mSuperState;

        class a implements Parcelable.Creator<CarouselSavedState> {
            a() {
            }

            public CarouselSavedState a(Parcel r3) {
                return new CarouselSavedState(r3, null);
            }

            public CarouselSavedState[] b(int r1) {
                return new CarouselSavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ CarouselSavedState createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ CarouselSavedState[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        private CarouselSavedState(@NonNull Parcel r2) {
            this.mSuperState = r2.readParcelable(Parcelable.class.getClassLoader());
            this.mCenterItemPosition = r2.readInt();
        }

        /* synthetic */ CarouselSavedState(Parcel r1, a r2) {
            this(r1);
        }

        protected CarouselSavedState(@Nullable Parcelable r1) {
            this.mSuperState = r1;
        }

        protected CarouselSavedState(@NonNull CarouselSavedState r2) {
            this.mSuperState = r2.mSuperState;
            this.mCenterItemPosition = r2.mCenterItemPosition;
        }

        static /* synthetic */ int access$200(CarouselSavedState r0) {
            return r0.mCenterItemPosition;
        }

        static /* synthetic */ int access$202(CarouselSavedState r0, int r1) {
            r0.mCenterItemPosition = r1;
            return r1;
        }

        static /* synthetic */ Parcelable access$700(CarouselSavedState r0) {
            return r0.mSuperState;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r2, int r3) {
            r2.writeParcelable(this.mSuperState, r3);
            r2.writeInt(this.mCenterItemPosition);
        }
    }

    class a extends p {
        final /* synthetic */ CarouselLayoutManager a;

        a(CarouselLayoutManager r1, Context r2) {
            this.a = r1;
            super(r2);
        }

        @Override // androidx.recyclerview.widget.p
        public int calculateDxToMakeVisible(View r1, int r2) {
            if (this.a.canScrollHorizontally() == true) goto L7;
            return 0;
        L7:
            return this.a.q(r1);
        }

        @Override // androidx.recyclerview.widget.p
        public int calculateDyToMakeVisible(View r1, int r2) {
            if (this.a.canScrollVertically() == true) goto L7;
            return 0;
        L7:
            return this.a.q(r1);
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ CarouselLayoutManager b;

        b(CarouselLayoutManager r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            CarouselLayoutManager.a(this.b, this.a);
        }
    }

    private static class c {
        private int a;
        private int b;
        private d[] c;
        private final List<WeakReference<d>> d;

        c(int r2) {
            this.d = new ArrayList();
            this.a = r2;
        }

        static /* synthetic */ int a(c r0) {
            return r0.a;
        }

        static /* synthetic */ int b(c r0, int r1) {
            r0.a = r1;
            return r1;
        }

        static /* synthetic */ int c(c r0) {
            return r0.b;
        }

        static /* synthetic */ int d(c r0, int r1) {
            r0.b = r1;
            return r1;
        }

        static /* synthetic */ int e(c r1, int r2) {
            int r0 = r1.b + r2;
            r1.b = r0;
            return r0;
        }

        static /* synthetic */ int f(c r1, int r2) {
            int r0 = r1.b - r2;
            r1.b = r0;
            return r0;
        }

        static /* synthetic */ d[] g(c r0) {
            return r0.c;
        }

        private d h() {
            Iterator<WeakReference<d>> r0 = this.d.iterator();
        L4:
            if (r0.hasNext() == false) goto L9;
            d r1 = r0.next().get();
            r0.remove();
            if (r1 == null) goto L4;
            return r1;
        L9:
            return new d(null);
        }

        private void i() {
            int r0 = this.c.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L8;
            d[] r2 = this.c;
            if (r2[r1] != null) goto L7;
            r2[r1] = h();
        L7:
            r1 = r1 + 1;
            goto L3
        }

        private void k(@NonNull d... r6) {
            int r0 = r6.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            d r2 = r6[r1];
            this.d.add(new WeakReference(r2));
            r1 = r1 + 1;
            goto L3
        }

        void j(int r3) {
            d[] r0 = this.c;
            if (r0 != null) goto L5;
        L6:
            if (r0 == null) goto L8;
            k(r0);
        L8:
            this.c = new d[r3];
            i();
            return;
        L5:
            if (r0.length != r3) goto L6;
        }

        void l(int r2, int r3, float r4) {
            d r5 = this.c[r2];
            d.d(r5, r3);
            d.b(r5, r4);
        }
    }

    private static class d {
        private int a;
        private float b;

        private d() {
        }

        /* synthetic */ d(a r1) {
            this();
        }

        static /* synthetic */ float a(d r0) {
            return r0.b;
        }

        static /* synthetic */ float b(d r0, float r1) {
            r0.b = r1;
            return r1;
        }

        static /* synthetic */ int c(d r0) {
            return r0.a;
        }

        static /* synthetic */ int d(d r0, int r1) {
            r0.a = r1;
            return r1;
        }
    }

    public interface e {
        void a(int r1);
    }

    public interface f {
        com.yy.hiyo.channel.creator.carouse.b a(@NonNull View r1, float r2, int r3);
    }

    public CarouselLayoutManager(int r3, boolean r4) {
        this.h = new c(2);
        this.j = new ArrayList();
        this.k = -1;
        if (r3 != 0) goto L5;
    L9:
        this.d = r3;
        this.f = r4;
        this.g = -1;
        return;
    L5:
        if (1 == r3) goto L9;
        throw new IllegalArgumentException("orientation should be HORIZONTAL or VERTICAL");
    }

    static /* synthetic */ void a(CarouselLayoutManager r0, int r1) {
        r0.w(r1);
    }

    private View b(int r1, @NonNull RecyclerView.s r2) {
        View r3 = r2.o(r1);
        addView(r3);
        measureChildWithMargins(r3, 0, 0);
        return r3;
    }

    private int c(int r3, RecyclerView.x r4) {
        if (r3 < r4.c()) goto L7;
        r3 = r4.c() - 1;
    L7:
        if (1 != this.d) goto L9;
        Integer r5 = this.c;
    L11:
        return r3 * r5.intValue();
    L9:
        r5 = this.b;
        goto L11
    }

    private void e(float r2, RecyclerView.x r3) {
        int r4 = Math.round(u(r2, r3.c()));
        if (this.k == r4) goto L6;
        this.k = r4;
        new Handler(Looper.getMainLooper()).post(new b(this, r4));
        return;
    }

    private void f(int r2, int r3, int r4, int r5, @NonNull d r6, @NonNull RecyclerView.s r7, int r8) {
        View r9 = b(d.c(r6), r7);
        ViewCompat.G0(r9, r8);
        f r10 = this.i;
        if (r10 == null) goto L5;
        com.yy.hiyo.channel.creator.carouse.b r11 = r10.a(r9, d.a(r6), this.d);
    L6:
        if (r11 != null) goto L8;
        r9.layout(r2, r3, r4, r5);
        return;
    L8:
        r9.layout(Math.round(r2 + r11.c), Math.round(r3 + r11.d), Math.round(r4 + r11.c), Math.round(r5 + r11.d));
        if (Float.isNaN(r11.a) == false) goto L11;
        return;
    L11:
        if (Float.isNaN(r11.b) == false) goto L13;
        return;
    L13:
        if (Float.isInfinite(r11.a) == false) goto L15;
        return;
    L15:
        if (Float.isInfinite(r11.b) == true) goto L22;
        r9.setScaleX(r11.a);
        r9.setScaleY(r11.b);
        return;
    L22:
        return;
    L5:
        r11 = null;
        goto L6
    }

    private void g(@NonNull RecyclerView.s r6, @NonNull RecyclerView.x r7) {
        float r0 = m();
        j(r0, r7);
        detachAndScrapAttachedViews(r6);
        v(r6);
        int r1 = t();
        int r2 = n();
        if (1 != this.d) goto L5;
        i(r6, r1, r2);
    L6:
        r6.c();
        e(r0, r7);
        return;
    L5:
        h(r6, r1, r2);
        goto L6
    }

    private void h(RecyclerView.s r12, int r13, int r14) {
        int r15 = (r14 - this.c.intValue()) / 2;
        int r8 = r15 + this.c.intValue();
        int r16 = (r13 - this.b.intValue()) / 2;
        int r9 = c.g(this.h).length;
        int r10 = 0;
    L3:
        if (r10 >= r9) goto L5;
        d r5 = c.g(this.h)[r10];
        int r1 = r16 + k(d.a(r5));
        f(r1, r15, r1 + this.b.intValue(), r8, r5, r12, r10);
        r10 = r10 + 1;
        goto L3
    }

    private void i(RecyclerView.s r12, int r13, int r14) {
        int r15 = (r13 - this.b.intValue()) / 2;
        int r8 = r15 + this.b.intValue();
        int r16 = (r14 - this.c.intValue()) / 2;
        int r9 = c.g(this.h).length;
        int r10 = 0;
    L3:
        if (r10 >= r9) goto L5;
        d r5 = c.g(this.h)[r10];
        int r2 = r16 + k(d.a(r5));
        f(r15, r2, r8, r2 + this.c.intValue(), r5, r12, r10);
        r10 = r10 + 1;
        goto L3
    }

    private void j(float r12, @NonNull RecyclerView.x r13) {
        int r14 = r13.c();
        this.l = r14;
        float r15 = u(r12, r14);
        int r16 = Math.round(r15);
        if (this.f == true) goto L5;
    L14:
        int r0 = Math.max((r16 - c.a(this.h)) - 1, 0);
        int r2 = Math.min((c.a(this.h) + r16) + 1, this.l - 1);
        int r3 = (r2 - r0) + 1;
        this.h.j(r3);
        int r4 = r0;
    L15:
        if (r4 > r2) goto L28;
        c r5 = this.h;
        if (r4 != r16) goto L20;
        int r6 = r3 - 1;
    L19:
        r5.l(r6, r4, r4 - r15);
        r4 = r4 + 1;
        goto L15
    L20:
        if (r4 >= r16) goto L22;
        r6 = r4 - r0;
        goto L19
    L22:
        r6 = (r3 - (r4 - r16)) - 1;
        goto L19
    L28:
        return;
    L5:
        if (1 >= this.l) goto L14;
        int r1 = Math.min((c.a(this.h) * 2) + 3, this.l);
        this.h.j(r1);
        int r7 = r1 / 2;
        int r8 = 1;
    L7:
        if (r8 > r7) goto L9;
        float r9 = r8;
        this.h.l(r7 - r8, Math.round((r15 - r9) + this.l) % this.l, (r16 - r15) - r9);
        r8 = r8 + 1;
        goto L7
    L9:
        int r10 = r1 - 1;
        int r11 = r10;
    L11:
        if (r11 < (r7 + 1)) goto L13;
        float r17 = r11;
        float r18 = r1;
        this.h.l(r11 - 1, Math.round((r15 - r17) + r18) % this.l, ((r16 - r15) + r18) - r17);
        r11 = r11 - 1;
        goto L11
    L13:
        this.h.l(r10, r16, r16 - r15);
    }

    private float m() {
        if (o() != 0) goto L7;
        return 0.0f;
    L7:
        return (c.c(this.h) * 1.0f) / s();
    }

    private int o() {
        return s() * (this.l - 1);
    }

    private float r(int r4) {
        float r0 = u(m(), this.l) - r4;
        if (this.f == false) goto L8;
        float r5 = Math.abs(r0) - this.l;
        if (Math.abs(r0) > Math.abs(r5)) goto L7;
        return r0;
    L7:
        return Math.signum(r0) * r5;
    L8:
        return r0;
    }

    private static float u(float r1, int r2) {
    L3:
        if (0.0f <= r1) goto L6;
        r1 = r1 + r2;
    L6:
        if (Math.round(r1) < r2) goto L8;
        r1 = r1 - r2;
        goto L6
    L8:
        return r1;
    }

    private void v(RecyclerView.s r9) {
        Iterator r0 = new ArrayList(r9.k()).iterator();
    L4:
        if (r0.hasNext() == false) goto L13;
        RecyclerView.a0 r1 = (RecyclerView.a0) r0.next();
        int r2 = r1.getAdapterPosition();
        d[] r3 = c.g(this.h);
        int r4 = r3.length;
        boolean r5 = false;
        int r6 = 0;
    L6:
        if (r6 >= r4) goto L11;
        if (d.c(r3[r6]) == r2) goto L9;
        r6 = r6 + 1;
        goto L6
    L9:
        r5 = true;
    L11:
        if (r5 == true) goto L4;
        r9.B(r1.itemView);
        goto L4
    }

    private void w(int r3) {
        Iterator<e> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a(r3);
        goto L4
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollHorizontally() {
        if (getChildCount() != 0) goto L5;
    L7:
        return false;
    L5:
        if (this.d != 0) goto L7;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollVertically() {
        if (getChildCount() != 0) goto L5;
    L7:
        return false;
    L5:
        if (1 != this.d) goto L7;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    @Nullable
    public PointF computeScrollVectorForPosition(int r3) {
        if (getChildCount() != 0) goto L6;
        return null;
    L6:
        int r4 = (int) (-Math.signum(r(r3)));
        if (this.d != 0) goto L11;
        return new PointF(r4, 0.0f);
    L11:
        return new PointF(0.0f, r4);
    }

    protected double d(float r7) {
        float r8 = Math.abs(r7);
        double r0 = r8;
        if (r0 <= StrictMath.pow(1.0f / c.a(this.h), 0.3333333432674408d)) goto L7;
        r0 = r8 / c.a(this.h);
        double r2 = 0.5d;
    L6:
        return StrictMath.pow(r0, r2);
    L7:
        r2 = 2.0d;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public int getOrientation() {
        return this.d;
    }

    protected int k(float r5) {
        double r0 = d(r5);
        if (1 != this.d) goto L5;
        int r2 = n();
        Integer r3 = this.c;
    L7:
        return (int) Math.round(((double) (Math.signum(r5) * ((r2 - r3.intValue()) / 2))) * r0);
    L5:
        r2 = t();
        r3 = this.b;
        goto L7
    }

    public int l() {
        return this.k;
    }

    public int n() {
        return (getHeight() - getPaddingEnd()) - getPaddingStart();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onAdapterChanged(RecyclerView.Adapter r1, RecyclerView.Adapter r2) {
        super.onAdapterChanged(r1, r2);
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @CallSuper
    public void onLayoutChildren(@NonNull RecyclerView.s r6, @NonNull RecyclerView.x r7) {
        if (r7.c() != 0) goto L7;
        removeAndRecycleAllViews(r6);
        w(-1);
        return;
    L7:
        if (this.b != null) goto L9;
    L10:
        View r0 = r6.o(0);
        addView(r0);
        measureChildWithMargins(r0, 0, 0);
        int r3 = getDecoratedMeasuredWidth(r0);
        int r4 = getDecoratedMeasuredHeight(r0);
        removeAndRecycleView(r0, r6);
        Integer r1 = this.b;
        if (r1 != null) goto L13;
    L21:
        this.b = Integer.valueOf(r3);
        this.c = Integer.valueOf(r4);
        this.a = false;
    L23:
        if ((-1) == this.g) goto L29;
        int r2 = r7.c();
        if (r2 != 0) goto L27;
        int r5 = -1;
    L28:
        this.g = r5;
        goto L29
    L27:
        r5 = Math.max(0, Math.min(r2 - 1, this.g));
    L29:
        int r8 = this.g;
        if ((-1) == r8) goto L33;
        c.d(this.h, c(r8, r7));
        this.g = -1;
    L32:
        this.m = null;
    L41:
        g(r6, r7);
        return;
    L33:
        CarouselSavedState r9 = this.m;
        if (r9 == null) goto L37;
        c.d(this.h, c(CarouselSavedState.access$200(r9), r7));
        goto L32
    L37:
        if (r7.b() == false) goto L41;
        int r10 = this.k;
        if ((-1) == r10) goto L41;
        c.d(this.h, c(r10, r7));
        goto L41
    L13:
        if (r1.intValue() != r3) goto L17;
        if (this.c.intValue() == r4) goto L21;
    L17:
        if ((-1) != this.g) goto L21;
        if (this.m != null) goto L21;
        this.g = this.k;
        goto L21
    L9:
        if (this.a == false) goto L23;
        goto L10
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onMeasure(RecyclerView.s r2, RecyclerView.x r3, int r4, int r5) {
        this.a = true;
        super.onMeasure(r2, r3, r4, r5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof CarouselSavedState) == false) goto L5;
        CarouselSavedState r3 = (CarouselSavedState) r2;
        this.m = r3;
        r2 = CarouselSavedState.access$700(r3);
    L5:
        super.onRestoreInstanceState(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public Parcelable onSaveInstanceState() {
        if (this.m != null) goto L5;
        CarouselSavedState r0 = new CarouselSavedState(super.onSaveInstanceState());
        CarouselSavedState.access$202(r0, this.k);
        return r0;
    L5:
        return new CarouselSavedState(this.m);
    }

    public int p() {
        return (Math.round(m()) * s()) - c.c(this.h);
    }

    protected int q(@NonNull View r2) {
        return Math.round(r(getPosition(r2)) * s());
    }

    protected int s() {
        if (1 != this.d) goto L7;
        Integer r0 = this.c;
    L6:
        return r0.intValue();
    L7:
        r0 = this.b;
        goto L6
    }

    @CallSuper
    protected int scrollBy(int r3, @NonNull RecyclerView.s r4, @NonNull RecyclerView.x r5) {
        if (this.b != null) goto L5;
    L30:
        return 0;
    L5:
        if (this.c == null) goto L30;
        if (getChildCount() == 0) goto L30;
        if (r3 == 0) goto L30;
        if (this.f == false) goto L21;
        c.e(this.h, r3);
        int r0 = s() * this.l;
    L15:
        if (c.c(this.h) >= 0) goto L18;
        c.e(this.h, r0);
    L18:
        if (c.c(this.h) <= r0) goto L20;
        c.f(this.h, r0);
        goto L18
    L20:
        c.f(this.h, r3);
    L27:
        if (r3 == 0) goto L29;
        c.e(this.h, r3);
        g(r4, r5);
    L29:
        return r3;
    L21:
        int r1 = o();
        if ((c.c(this.h) + r3) >= 0) goto L25;
        r3 = -c.c(this.h);
        goto L27
    L25:
        if ((c.c(this.h) + r3) <= r1) goto L27;
        r3 = r1 - c.c(this.h);
        goto L27
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollHorizontallyBy(int r3, RecyclerView.s r4, RecyclerView.x r5) {
        if (1 != this.d) goto L7;
        return 0;
    L7:
        return scrollBy(r3, r4, r5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void scrollToPosition(int r4) {
        if (r4 < 0) goto L6;
        this.g = r4;
        requestLayout();
        return;
    L6:
        throw new IllegalArgumentException("position can't be less then 0. position is : " + r4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollVerticallyBy(int r2, @NonNull RecyclerView.s r3, @NonNull RecyclerView.x r4) {
        if (this.d != 0) goto L7;
        return 0;
    L7:
        return scrollBy(r2, r3, r4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void smoothScrollToPosition(@NonNull RecyclerView r1, @NonNull RecyclerView.x r2, int r3) {
        a r4 = new a(this, r1.getContext());
        r4.setTargetPosition(r3);
        startSmoothScroll(r4);
    }

    public int t() {
        return (getWidth() - getPaddingStart()) - getPaddingEnd();
    }

    @CallSuper
    public void x(int r2) {
        if (r2 <= 0) goto L6;
        c.b(this.h, r2);
        requestLayout();
        return;
    L6:
        throw new IllegalArgumentException("maxVisibleItems can't be less then 1");
    }

    public void y(@Nullable f r1) {
        this.i = r1;
        requestLayout();
    }
}
