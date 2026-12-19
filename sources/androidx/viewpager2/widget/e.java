package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class e extends RecyclerView.q {
    private ViewPager2.i a;

    @NonNull
    private final ViewPager2 b;

    @NonNull
    private final RecyclerView c;

    @NonNull
    private final LinearLayoutManager d;
    private int f;
    private int g;
    private a h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;

    private static final class a {
        int a;
        float b;
        int c;

        a() {
        }

        void a() {
            this.a = -1;
            this.b = 0.0f;
            this.c = 0;
        }
    }

    e(@NonNull ViewPager2 r1) {
        this.b = r1;
        RecyclerView r2 = r1.k;
        this.c = r2;
        this.d = (LinearLayoutManager) r2.getLayoutManager();
        this.h = new a();
        o();
    }

    private void d(int r2, float r3, int r4) {
        ViewPager2.i r0 = this.a;
        if (r0 == null) goto L6;
        r0.onPageScrolled(r2, r3, r4);
        return;
    }

    private void e(int r2) {
        ViewPager2.i r0 = this.a;
        if (r0 == null) goto L6;
        r0.onPageSelected(r2);
        return;
    }

    private void f(int r3) {
        if (this.f != 3) goto L8;
        if (this.g != 0) goto L8;
        return;
    L8:
        if (this.g != r3) goto L10;
        return;
    L10:
        this.g = r3;
        ViewPager2.i r0 = this.a;
        if (r0 == null) goto L14;
        r0.onPageScrollStateChanged(r3);
        return;
    }

    private int g() {
        return this.d.findFirstVisibleItemPosition();
    }

    private boolean l() {
        int r0 = this.f;
        if (r0 != 1) goto L5;
        return true;
    L5:
        if (r0 == 4) goto L10;
        return false;
    L10:
        return true;
    }

    private void o() {
        this.f = 0;
        this.g = 0;
        this.h.a();
        this.i = -1;
        this.j = -1;
        this.k = false;
        this.l = false;
        this.n = false;
        this.m = false;
    }

    private void q(boolean r3) {
        this.n = r3;
        if (r3 == false) goto L5;
        int r4 = 4;
    L6:
        this.f = r4;
        int r5 = this.j;
        if (r5 == (-1)) goto L10;
        this.i = r5;
        this.j = -1;
    L12:
        f(1);
        return;
    L10:
        if (this.i != (-1)) goto L12;
        this.i = g();
        goto L12
    L5:
        r4 = 1;
        goto L6
    }

    private void r() {
        a r0 = this.h;
        int r1 = this.d.findFirstVisibleItemPosition();
        r0.a = r1;
        if (r1 != (-1)) goto L6;
        r0.a();
        return;
    L6:
        View r2 = this.d.findViewByPosition(r1);
        if (r2 != null) goto L10;
        r0.a();
        return;
    L10:
        int r3 = this.d.getLeftDecorationWidth(r2);
        int r4 = this.d.getRightDecorationWidth(r2);
        int r5 = this.d.getTopDecorationHeight(r2);
        int r6 = this.d.getBottomDecorationHeight(r2);
        ViewGroup.LayoutParams r7 = r2.getLayoutParams();
        if ((r7 instanceof ViewGroup.MarginLayoutParams) == false) goto L13;
        ViewGroup.MarginLayoutParams r8 = (ViewGroup.MarginLayoutParams) r7;
        r3 = r3 + r8.leftMargin;
        r4 = r4 + r8.rightMargin;
        r5 = r5 + r8.topMargin;
        r6 = r6 + r8.bottomMargin;
    L13:
        int r9 = (r2.getHeight() + r5) + r6;
        int r10 = (r2.getWidth() + r3) + r4;
        if (this.d.getOrientation() != 0) goto L16;
        boolean r11 = true;
    L17:
        if (r11 == false) goto L22;
        int r12 = (r2.getLeft() - r3) - this.c.getPaddingLeft();
        if (this.b.d() == false) goto L21;
        r12 = -r12;
    L21:
        r9 = r10;
    L23:
        int r13 = -r12;
        r0.c = r13;
        if (r13 < 0) goto L26;
        if (r9 != 0) goto L33;
        float r14 = 0.0f;
    L34:
        r0.b = r14;
        return;
    L33:
        r14 = r13 / r9;
        goto L34
    L26:
        if (new androidx.viewpager2.widget.a(this.d).d() == false) goto L30;
        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
    L30:
        throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", new Object[]{Integer.valueOf(r0.c)}));
    L22:
        r12 = (r2.getTop() - r5) - this.c.getPaddingTop();
        goto L23
    L16:
        r11 = false;
        goto L17
    }

    double h() {
        r();
        a r0 = this.h;
        return ((double) r0.a) + ((double) r0.b);
    }

    int i() {
        return this.g;
    }

    boolean j() {
        return this.n;
    }

    boolean k() {
        if (this.g != 0) goto L5;
        return true;
    L5:
        return false;
    }

    void m() {
        this.m = true;
    }

    void n(int r3, boolean r4) {
        if (r4 == false) goto L5;
        int r5 = 2;
    L6:
        this.f = r5;
        boolean r6 = false;
        this.n = false;
        if (this.j == r3) goto L9;
        r6 = true;
    L9:
        this.j = r3;
        f(2);
        if (r6 == false) goto L13;
        e(r3);
        return;
    L13:
        return;
    L5:
        r5 = 3;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(@NonNull RecyclerView r6, int r7) {
        boolean r1 = true;
        if (this.f == 1) goto L5;
    L6:
        if (r7 != 1) goto L10;
        q(false);
        return;
    L10:
        if (l() == false) goto L17;
        if (r7 != 2) goto L17;
        if (this.l == false) goto L46;
        f(2);
        this.k = true;
        return;
    L46:
        return;
    L17:
        if (l() == false) goto L33;
        if (r7 != 0) goto L33;
        r();
        if (this.l == true) goto L24;
        int r8 = this.h.a;
        if (r8 == (-1)) goto L30;
        d(r8, 0.0f, 0);
    L30:
        if (r1 == false) goto L33;
        f(0);
        o();
        goto L33
    L24:
        a r9 = this.h;
        if (r9.c != 0) goto L29;
        int r4 = this.i;
        int r10 = r9.a;
        if (r4 == r10) goto L30;
        e(r10);
        goto L30
    L29:
        r1 = false;
    L33:
        if (this.f != 2) goto L47;
        if (r7 == 0) goto L36;
        return;
    L36:
        if (this.m == false) goto L49;
        r();
        a r11 = this.h;
        if (r11.c != 0) goto L50;
        int r12 = this.j;
        int r13 = r11.a;
        if (r12 == r13) goto L44;
        if (r13 != (-1)) goto L43;
        r13 = 0;
    L43:
        e(r13);
    L44:
        f(0);
        o();
        return;
    L50:
        return;
    L49:
        return;
    L47:
        return;
    L5:
        if (this.g == 1) goto L10;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrolled(@NonNull RecyclerView r4, int r5, int r6) {
        this.l = true;
        r();
        if (this.k == false) goto L24;
        this.k = false;
        if (r6 > 0) goto L14;
        if (r6 != 0) goto L13;
        if (r5 >= 0) goto L9;
        boolean r7 = true;
    L11:
        if (r7 != this.b.d()) goto L13;
    L9:
        r7 = false;
    L13:
        boolean r8 = false;
    L15:
        if (r8 == false) goto L19;
        a r9 = this.h;
        if (r9.c == 0) goto L19;
        int r10 = r9.a + 1;
    L20:
        this.j = r10;
        if (this.i != r10) goto L28;
    L29:
        a r11 = this.h;
        int r12 = r11.a;
        if (r12 != (-1)) goto L32;
        r12 = 0;
    L32:
        d(r12, r11.b, r11.c);
        a r13 = this.h;
        int r14 = r13.a;
        int r0 = this.j;
        if (r14 == r0) goto L36;
        if (r0 == (-1)) goto L36;
        return;
    L36:
        if (r13.c == 0) goto L38;
        return;
    L38:
        if (this.g == 1) goto L43;
        f(0);
        o();
        return;
    L43:
        return;
    L28:
        e(r10);
    L19:
        r10 = this.h.a;
    L14:
        r8 = true;
        goto L15
    L24:
        if (this.f != 0) goto L29;
        r10 = this.h.a;
        if (r10 != (-1)) goto L28;
        r10 = 0;
        goto L28
    }

    void p(ViewPager2.i r1) {
        this.a = r1;
    }
}
