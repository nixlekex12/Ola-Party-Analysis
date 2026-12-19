package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ListPopupWindow implements androidx.appcompat.view.menu.o {
    private static Method H;
    private static Method I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static Method f805J;
    private final d A;
    private Runnable B;
    final Handler C;
    private final Rect D;
    private Rect E;
    private boolean F;
    PopupWindow G;
    private Context a;
    private ListAdapter b;
    m1 c;
    private int d;
    private int f;
    private int g;
    private int h;
    private int i;
    private boolean j;
    private boolean k;
    private boolean l;
    private int m;
    private boolean n;
    private boolean o;
    int p;
    private View q;
    private int r;
    private DataSetObserver s;
    private View t;
    private Drawable u;
    private AdapterView.OnItemClickListener v;
    private AdapterView.OnItemSelectedListener w;
    final h x;
    private final g y;
    private final f z;

    class a extends o1 {
        final /* synthetic */ ListPopupWindow k;

        a(ListPopupWindow r1, View r2) {
            this.k = r1;
            super(r2);
        }

        @Override // androidx.appcompat.widget.o1
        public /* bridge */ /* synthetic */ androidx.appcompat.view.menu.o b() {
            return k();
        }

        public ListPopupWindow k() {
            return this.k;
        }
    }

    class b implements Runnable {
        final /* synthetic */ ListPopupWindow a;

        b(ListPopupWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            View r0 = this.a.r();
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.getWindowToken() == null) goto L9;
            this.a.show();
            return;
        }
    }

    class c implements AdapterView.OnItemSelectedListener {
        final /* synthetic */ ListPopupWindow a;

        c(ListPopupWindow r1) {
            this.a = r1;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> r1, View r2, int r3, long r4) {
            if (r3 == (-1)) goto L8;
            m1 r5 = this.a.c;
            if (r5 == null) goto L9;
            r5.setListSelectionHidden(false);
            return;
        L9:
            return;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> r1) {
        }
    }

    private class d implements Runnable {
        final /* synthetic */ ListPopupWindow a;

        d(ListPopupWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.o();
        }
    }

    private class e extends DataSetObserver {
        final /* synthetic */ ListPopupWindow a;

        e(ListPopupWindow r1) {
            this.a = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (this.a.isShowing() == false) goto L6;
            this.a.show();
            return;
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            this.a.dismiss();
        }
    }

    private class f implements AbsListView.OnScrollListener {
        final /* synthetic */ ListPopupWindow a;

        f(ListPopupWindow r1) {
            this.a = r1;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView r1, int r2, int r3, int r4) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView r1, int r2) {
            if (r2 == 1) goto L5;
            return;
        L5:
            if (this.a.y() == false) goto L7;
            return;
        L7:
            if (this.a.G.getContentView() == null) goto L12;
            ListPopupWindow r3 = this.a;
            r3.C.removeCallbacks(r3.x);
            this.a.x.run();
            return;
        }
    }

    private class g implements View.OnTouchListener {
        final /* synthetic */ ListPopupWindow a;

        g(ListPopupWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r3, MotionEvent r4) {
            int r5 = r4.getAction();
            int r0 = (int) r4.getX();
            int r6 = (int) r4.getY();
            if (r5 != 0) goto L16;
            PopupWindow r1 = this.a.G;
            if (r1 == null) goto L16;
            if (r1.isShowing() == false) goto L16;
            if (r0 < 0) goto L16;
            if (r0 >= this.a.G.getWidth()) goto L16;
            if (r6 < 0) goto L16;
            if (r6 >= this.a.G.getHeight()) goto L16;
            ListPopupWindow r7 = this.a;
            r7.C.postDelayed(r7.x, 250);
            return false;
        L16:
            if (r5 != 1) goto L21;
            ListPopupWindow r8 = this.a;
            r8.C.removeCallbacks(r8.x);
            return false;
        L21:
            return false;
        }
    }

    private class h implements Runnable {
        final /* synthetic */ ListPopupWindow a;

        h(ListPopupWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            m1 r0 = this.a.c;
            if (r0 != null) goto L5;
            return;
        L5:
            if (ViewCompat.a0(r0) == true) goto L7;
            return;
        L7:
            if (this.a.c.getCount() <= this.a.c.getChildCount()) goto L14;
            int r1 = this.a.c.getChildCount();
            ListPopupWindow r2 = this.a;
            if (r1 > r2.p) goto L15;
            r2.G.setInputMethodMode(2);
            this.a.show();
            return;
        L15:
            return;
        }
    }

    static {
        if (Build.VERSION.SDK_INT > 28) goto L11;
        H = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", new Class[]{Boolean.TYPE});     // Catch: NoSuchMethodException -> L6
    L18:
        f805J = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", new Class[]{Rect.class});     // Catch: NoSuchMethodException -> L9
    L9:
        Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
    L6:
        Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
    L11:
        if (Build.VERSION.SDK_INT > 23) goto L22;
        I = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", new Class[]{View.class, Integer.TYPE, Boolean.TYPE});     // Catch: NoSuchMethodException -> L14
        return;
    L14:
        Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
        return;
    }

    public ListPopupWindow(@NonNull Context r3) {
        this(r3, null, R.attr.listPopupWindowStyle);
    }

    public ListPopupWindow(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.listPopupWindowStyle);
    }

    public ListPopupWindow(@NonNull Context r2, @Nullable AttributeSet r3, @AttrRes int r4) {
        this(r2, r3, r4, 0);
    }

    public ListPopupWindow(@NonNull Context r4, @Nullable AttributeSet r5, @AttrRes int r6, @StyleRes int r7) {
        this.d = -2;
        this.f = -2;
        this.i = 1002;
        this.p = Integer.MAX_VALUE;
        this.x = new h(this);
        this.y = new g(this);
        this.z = new f(this);
        this.A = new d(this);
        this.D = new Rect();
        this.a = r4;
        this.C = new Handler(r4.getMainLooper());
        TypedArray r0 = r4.obtainStyledAttributes(r5, new int[]{android.R.attr.dropDownHorizontalOffset, android.R.attr.dropDownVerticalOffset}, r6, r7);
        this.g = r0.getDimensionPixelOffset(0, 0);
        int r1 = r0.getDimensionPixelOffset(1, 0);
        this.h = r1;
        if (r1 == 0) goto L5;
        this.j = true;
    L5:
        r0.recycle();
        AppCompatPopupWindow r2 = new AppCompatPopupWindow(r4, r5, r6, r7);
        this.G = r2;
        r2.setInputMethodMode(1);
    }

    private void A() {
        View r0 = this.q;
        if (r0 == null) goto L8;
        ViewParent r1 = r0.getParent();
        if ((r1 instanceof ViewGroup) == false) goto L9;
        ((ViewGroup) r1).removeView(this.q);
        return;
    L9:
        return;
    }

    private void M(boolean r5) {
        if (Build.VERSION.SDK_INT > 28) goto L9;
        Method r0 = H;
        if (r0 == null) goto L13;
        r0.invoke(this.G, new Object[]{Boolean.valueOf(r5)});     // Catch: Exception -> L8
        return;
    L8:
        Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
        return;
    L13:
        return;
    L9:
        r1.a(this.G, r5);
    }

    private int n() {
        int r1 = Integer.MIN_VALUE;
        boolean r3 = true;
        if (this.c != null) goto L25;
        Context r0 = this.a;
        this.B = new b(this);
        m1 r5 = q(r0, !this.F);
        this.c = r5;
        Drawable r6 = this.u;
        if (r6 == null) goto L7;
        r5.setSelector(r6);
    L7:
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(this.v);
        this.c.setFocusable(true);
        this.c.setFocusableInTouchMode(true);
        this.c.setOnItemSelectedListener(new c(this));
        this.c.setOnScrollListener(this.z);
        AdapterView.OnItemSelectedListener r7 = this.w;
        if (r7 == null) goto L10;
        this.c.setOnItemSelectedListener(r7);
    L10:
        m1 r8 = this.c;
        View r9 = this.q;
        if (r9 == null) goto L23;
        LinearLayout r10 = new LinearLayout(r0);
        r10.setOrientation(1);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        int r11 = this.r;
        if (r11 == 0) goto L17;
        if (r11 == 1) goto L16;
        Log.e("ListPopupWindow", "Invalid hint position " + this.r);
    L18:
        int r4 = this.f;
        if (r4 < 0) goto L21;
        int r12 = Integer.MIN_VALUE;
    L22:
        r9.measure(View.MeasureSpec.makeMeasureSpec(r4, r12), 0);
        LinearLayout.LayoutParams r13 = (LinearLayout.LayoutParams) r9.getLayoutParams();
        int r14 = (r9.getMeasuredHeight() + r13.topMargin) + r13.bottomMargin;
        View r15 = r10;
    L24:
        this.G.setContentView(r15);
    L29:
        Drawable r16 = this.G.getBackground();
        if (r16 == null) goto L34;
        r16.getPadding(this.D);
        Rect r17 = this.D;
        int r18 = r17.top;
        int r19 = r17.bottom + r18;
        if (this.j == true) goto L36;
        this.h = -r18;
    L36:
        if (this.G.getInputMethodMode() == 2) goto L39;
        r3 = false;
    L39:
        int r20 = s(r(), this.h, r3);
        if (this.n == true) goto L56;
        if (this.d == (-1)) goto L56;
        int r21 = this.f;
        if (r21 == (-2)) goto L49;
        r1 = 1073741824;
        if (r21 == (-1)) goto L49;
        int r22 = View.MeasureSpec.makeMeasureSpec(r21, 1073741824);
    L50:
        int r23 = this.c.d(r22, 0, -1, r20 - r14, -1);
        if (r23 <= 0) goto L54;
        r14 = r14 + (r19 + (this.c.getPaddingTop() + this.c.getPaddingBottom()));
    L54:
        return r23 + r14;
    L49:
        int r24 = this.a.getResources().getDisplayMetrics().widthPixels;
        Rect r25 = this.D;
        r22 = View.MeasureSpec.makeMeasureSpec(r24 - (r25.left + r25.right), r1);
    L56:
        return r20 + r19;
    L34:
        this.D.setEmpty();
        r19 = 0;
        goto L36
    L21:
        r4 = 0;
        r12 = 0;
        goto L22
    L16:
        r10.addView(r8, r2);
        r10.addView(r9);
        goto L18
    L17:
        r10.addView(r9);
        r10.addView(r8, r2);
        goto L18
    L23:
        r14 = 0;
        r15 = r8;
        goto L24
    L25:
        ViewGroup r26 = (ViewGroup) this.G.getContentView();
        View r27 = this.q;
        if (r27 == null) goto L28;
        LinearLayout.LayoutParams r28 = (LinearLayout.LayoutParams) r27.getLayoutParams();
        r14 = (r27.getMeasuredHeight() + r28.topMargin) + r28.bottomMargin;
        goto L29
    L28:
        r14 = 0;
        goto L29
    }

    private int s(View r6, int r7, boolean r8) {
        if (Build.VERSION.SDK_INT > 23) goto L12;
        Method r0 = I;
        if (r0 == null) goto L10;
        return ((Integer) r0.invoke(this.G, new Object[]{r6, Integer.valueOf(r7), Boolean.valueOf(r8)})).intValue();
    L8:
        Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
    L10:
        return this.G.getMaxAvailableHeight(r6, r7);
    L12:
        return q1.a(this.G, r6, r7, r8);
    }

    public void B(@Nullable View r1) {
        this.t = r1;
    }

    public void C(@StyleRes int r2) {
        this.G.setAnimationStyle(r2);
    }

    public void D(int r3) {
        Drawable r0 = this.G.getBackground();
        if (r0 == null) goto L5;
        r0.getPadding(this.D);
        Rect r1 = this.D;
        this.f = (r1.left + r1.right) + r3;
        return;
    L5:
        P(r3);
    }

    public void E(int r1) {
        this.m = r1;
    }

    public void F(@Nullable Rect r2) {
        if (r2 == null) goto L4;
        Rect r0 = new Rect(r2);
    L5:
        this.E = r0;
        return;
    L4:
        r0 = null;
        goto L5
    }

    public void G(int r2) {
        if (r2 < 0) goto L4;
    L10:
        this.d = r2;
        return;
    L4:
        if ((-2) == r2) goto L10;
        if ((-1) == r2) goto L10;
        throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
    }

    public void H(int r2) {
        this.G.setInputMethodMode(r2);
    }

    public void I(boolean r2) {
        this.F = r2;
        this.G.setFocusable(r2);
    }

    public void J(@Nullable PopupWindow.OnDismissListener r2) {
        this.G.setOnDismissListener(r2);
    }

    public void K(@Nullable AdapterView.OnItemClickListener r1) {
        this.v = r1;
    }

    @RestrictTo
    public void L(boolean r2) {
        this.l = true;
        this.k = r2;
    }

    public void N(int r1) {
        this.r = r1;
    }

    public void O(int r3) {
        m1 r0 = this.c;
        if (isShowing() == false) goto L9;
        if (r0 == null) goto L10;
        r0.setListSelectionHidden(false);
        r0.setSelection(r3);
        if (r0.getChoiceMode() == 0) goto L11;
        r0.setItemChecked(r3, true);
        return;
    L11:
        return;
    L10:
        return;
    }

    public void P(int r1) {
        this.f = r1;
    }

    @Override // androidx.appcompat.view.menu.o
    @Nullable
    public ListView a() {
        return this.c;
    }

    @Nullable
    public Drawable c() {
        return this.G.getBackground();
    }

    public void d(int r1) {
        this.h = r1;
        this.j = true;
    }

    @Override // androidx.appcompat.view.menu.o
    public void dismiss() {
        this.G.dismiss();
        A();
        this.G.setContentView(null);
        this.c = null;
        this.C.removeCallbacks(this.x);
    }

    public int g() {
        if (this.j == true) goto L7;
        return 0;
    L7:
        return this.h;
    }

    public int i() {
        return this.g;
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean isShowing() {
        return this.G.isShowing();
    }

    public void j(int r1) {
        this.g = r1;
    }

    public void m(@Nullable ListAdapter r3) {
        DataSetObserver r0 = this.s;
        if (r0 != null) goto L5;
        this.s = new e(this);
    L8:
        this.b = r3;
        if (r3 == null) goto L11;
        r3.registerDataSetObserver(this.s);
    L11:
        m1 r4 = this.c;
        if (r4 == null) goto L15;
        r4.setAdapter(this.b);
        return;
    L15:
        return;
    L5:
        ListAdapter r1 = this.b;
        if (r1 == null) goto L8;
        r1.unregisterDataSetObserver(r0);
        goto L8
    }

    public void o() {
        m1 r0 = this.c;
        if (r0 == null) goto L6;
        r0.setListSelectionHidden(true);
        r0.requestLayout();
        return;
    }

    public View.OnTouchListener p(View r2) {
        return new a(this, r2);
    }

    @NonNull
    m1 q(Context r2, boolean r3) {
        return new m1(r2, r3);
    }

    @Nullable
    public View r() {
        return this.t;
    }

    public void setBackgroundDrawable(@Nullable Drawable r2) {
        this.G.setBackgroundDrawable(r2);
    }

    @Override // androidx.appcompat.view.menu.o
    public void show() {
        int r0 = n();
        boolean r1 = y();
        androidx.core.widget.n.b(this.G, this.i);
        boolean r3 = true;
        if (this.G.isShowing() == true) goto L5;
        int r2 = this.f;
        if (r2 != (-1)) goto L48;
        r2 = -1;
    L50:
        int r4 = this.d;
        if (r4 != (-1)) goto L53;
        r0 = -1;
    L56:
        this.G.setWidth(r2);
        this.G.setHeight(r0);
        M(true);
        PopupWindow r5 = this.G;
        if (this.o == false) goto L59;
    L61:
        boolean r6 = false;
    L62:
        r5.setOutsideTouchable(r6);
        this.G.setTouchInterceptor(this.y);
        if (this.l == false) goto L66;
        androidx.core.widget.n.a(this.G, this.k);
    L66:
        if (Build.VERSION.SDK_INT > 28) goto L73;
        Method r7 = f805J;
        if (r7 != null) goto L83;
    L74:
        androidx.core.widget.n.c(this.G, r(), this.g, this.h, this.m);
        this.c.setSelection(-1);
        if (this.F == true) goto L77;
    L78:
        o();
    L80:
        if (this.F == true) goto L86;
        this.C.post(this.A);
        return;
    L86:
        return;
    L77:
        if (this.c.isInTouchMode() == false) goto L80;
    L83:
        r7.invoke(this.G, new Object[]{this.E});     // Catch: Exception -> L71
    L71:
        e = move-exception;
        Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
        goto L74
    L73:
        p1.a(this.G, this.E);
        goto L74
    L59:
        if (this.n == true) goto L61;
        r6 = true;
        goto L62
    L53:
        if (r4 == (-2)) goto L56;
        r0 = r4;
        goto L56
    L48:
        if (r2 != (-2)) goto L50;
        r2 = r().getWidth();
        goto L50
    L5:
        if (ViewCompat.a0(r()) == true) goto L7;
        return;
    L7:
        int r8 = this.f;
        if (r8 != (-1)) goto L10;
        r8 = -1;
    L12:
        int r9 = this.d;
        if (r9 != (-1)) goto L28;
        if (r1 == true) goto L17;
        r0 = -1;
    L17:
        if (r1 == false) goto L23;
        PopupWindow r10 = this.G;
        if (this.f != (-1)) goto L21;
        int r11 = -1;
    L22:
        r10.setWidth(r11);
        this.G.setHeight(0);
    L31:
        PopupWindow r12 = this.G;
        if (this.o == false) goto L34;
    L36:
        r3 = false;
    L37:
        r12.setOutsideTouchable(r3);
        PopupWindow r13 = this.G;
        View r14 = r();
        int r15 = this.g;
        int r16 = this.h;
        if (r8 >= 0) goto L40;
        int r17 = -1;
    L41:
        if (r0 >= 0) goto L43;
        int r18 = -1;
    L44:
        r13.update(r14, r15, r16, r17, r18);
        return;
    L43:
        r18 = r0;
        goto L44
    L40:
        r17 = r8;
        goto L41
    L34:
        if (this.n == true) goto L36;
    L21:
        r11 = 0;
        goto L22
    L23:
        PopupWindow r19 = this.G;
        if (this.f != (-1)) goto L26;
        int r20 = -1;
    L27:
        r19.setWidth(r20);
        this.G.setHeight(-1);
        goto L31
    L26:
        r20 = 0;
        goto L27
    L28:
        if (r9 == (-2)) goto L31;
        r0 = r9;
        goto L31
    L10:
        if (r8 != (-2)) goto L12;
        r8 = r().getWidth();
        goto L12
    }

    @Nullable
    public Object t() {
        if (isShowing() == true) goto L7;
        return null;
    L7:
        return this.c.getSelectedItem();
    }

    public long u() {
        if (isShowing() == true) goto L7;
        return Long.MIN_VALUE;
    L7:
        return this.c.getSelectedItemId();
    }

    public int v() {
        if (isShowing() == true) goto L7;
        return -1;
    L7:
        return this.c.getSelectedItemPosition();
    }

    @Nullable
    public View w() {
        if (isShowing() == true) goto L7;
        return null;
    L7:
        return this.c.getSelectedView();
    }

    public int x() {
        return this.f;
    }

    public boolean y() {
        if (this.G.getInputMethodMode() != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean z() {
        return this.F;
    }
}
