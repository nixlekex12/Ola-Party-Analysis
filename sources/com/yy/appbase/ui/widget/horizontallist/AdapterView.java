package com.yy.appbase.ui.widget.horizontallist;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Adapter;
import com.yy.base.utils.q1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AdapterView<T extends Adapter> extends ViewGroup {
    private AdapterView<T>.g A;
    protected boolean B;

    @ViewDebug.ExportedProperty(category = "scrolling")
    protected int a;
    protected int b;
    protected int c;
    protected long d;
    protected long f;
    protected boolean g;
    int h;
    private int i;
    protected boolean j;
    f k;
    d l;
    e m;
    public boolean n;

    @ViewDebug.ExportedProperty(category = "list")
    protected int o;
    protected long p;

    @ViewDebug.ExportedProperty(category = "list")
    protected int q;
    protected long r;
    private View s;

    @ViewDebug.ExportedProperty(category = "list")
    protected int t;
    protected int u;
    AccessibilityManager v;
    protected int w;
    protected long x;
    private boolean y;
    private boolean z;

    static /* synthetic */ class a {
    }

    public static class b implements ContextMenu.ContextMenuInfo {
        public View a;
        public int b;
        public long c;

        public b(View r1, int r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    class c extends DataSetObserver {
        private Parcelable a;
        final /* synthetic */ AdapterView b;

        c(AdapterView r1) {
            this.b = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AdapterView r0 = this.b;
            r0.n = true;
            r0.u = r0.t;
            r0.t = r0.getAdapter().getCount();
            if (this.b.getAdapter().hasStableIds() == false) goto L11;
            Parcelable r1 = this.a;
            if (r1 == null) goto L11;
            AdapterView r2 = this.b;
            if (r2.u != 0) goto L11;
            if (r2.t <= 0) goto L11;
            AdapterView.a(r2, r1);
            this.a = null;
        L12:
            this.b.e();
            this.b.requestLayout();
            return;
        L11:
            this.b.p();
            goto L12
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AdapterView r0 = this.b;
            r0.n = true;
            if (r0.getAdapter().hasStableIds() == false) goto L5;
            this.a = AdapterView.b(this.b);
        L5:
            AdapterView r1 = this.b;
            r1.u = r1.t;
            r1.t = 0;
            r1.q = -1;
            r1.r = Long.MIN_VALUE;
            r1.o = -1;
            r1.p = Long.MIN_VALUE;
            r1.g = false;
            r1.e();
            this.b.requestLayout();
        }
    }

    public interface d {
        void a(AdapterView<?> r1, View r2, int r3, long r4);
    }

    public interface e {
        boolean a(AdapterView<?> r1, View r2, int r3, long r4);
    }

    public interface f {
        void a(AdapterView<?> r1);

        void b(AdapterView<?> r1, View r2, int r3, long r4);
    }

    private class g implements Runnable {
        final /* synthetic */ AdapterView a;

        private g(AdapterView r1) {
            this.a = r1;
        }

        /* synthetic */ g(AdapterView r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            AdapterView r0 = this.a;
            if (r0.n == true) goto L5;
            AdapterView.c(r0);
            AdapterView.d(this.a);
            return;
        L5:
            if (r0.getAdapter() == null) goto L9;
            this.a.post(this);
            return;
        }
    }

    public AdapterView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.d = Long.MIN_VALUE;
        this.o = -1;
        this.p = Long.MIN_VALUE;
        this.q = -1;
        this.r = Long.MIN_VALUE;
        this.w = -1;
        this.x = Long.MIN_VALUE;
    }

    @TargetApi(16)
    public AdapterView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.d = Long.MIN_VALUE;
        this.o = -1;
        this.p = Long.MIN_VALUE;
        this.q = -1;
        this.r = Long.MIN_VALUE;
        this.w = -1;
        this.x = Long.MIN_VALUE;
        if (getImportantForAccessibility() != 0) goto L6;
        setImportantForAccessibility(1);
    L6:
        if (isInEditMode() == true) goto L9;
        this.v = q1.a(getContext());
        return;
    }

    static /* synthetic */ void a(AdapterView r0, Parcelable r1) {
        r0.onRestoreInstanceState(r1);
    }

    static /* synthetic */ Parcelable b(AdapterView r0) {
        return r0.onSaveInstanceState();
    }

    static /* synthetic */ void c(AdapterView r0) {
        r0.h();
    }

    static /* synthetic */ void d(AdapterView r0) {
        r0.n();
    }

    private void h() {
        if (this.k != null) goto L5;
        return;
    L5:
        int r4 = getSelectedItemPosition();
        if (r4 < 0) goto L8;
        View r3 = getSelectedView();
        this.k.b(this, r3, r4, getAdapter().getItemId(r4));
        return;
    L8:
        this.k.a(this);
    }

    private boolean l() {
        Adapter r0 = getAdapter();
        if (r0 == null) goto L12;
        int r1 = r0.getCount();
        if (r1 > 0) goto L7;
        return false;
    L7:
        if (getFirstVisiblePosition() <= 0) goto L9;
    L10:
        return true;
    L9:
        if (getLastVisiblePosition() < (r1 - 1)) goto L10;
        return false;
    L12:
        return false;
    }

    private void n() {
        if (q1.a(getContext()).isEnabled() == true) goto L6;
        return;
    L6:
        if (getSelectedItemPosition() < 0) goto L9;
        sendAccessibilityEvent(4);
        return;
    }

    @SuppressLint({"WrongCall"})
    private void r(boolean r7) {
        if (k() == false) goto L6;
        r7 = false;
    L6:
        if (r7 == false) goto L14;
        View r8 = this.s;
        if (r8 == null) goto L10;
        r8.setVisibility(0);
        setVisibility(8);
    L12:
        if (this.n == false) goto L19;
        onLayout(false, getLeft(), getTop(), getRight(), getBottom());
        return;
    L19:
        return;
    L10:
        setVisibility(0);
        goto L12
    L14:
        View r9 = this.s;
        if (r9 == null) goto L17;
        r9.setVisibility(8);
    L17:
        setVisibility(0);
    }

    @Override // android.view.ViewGroup
    public void addView(View r2) {
        throw new UnsupportedOperationException("addView(View) is not supported in AdapterView");
    }

    @Override // android.view.ViewGroup
    public void addView(View r1, int r2) {
        throw new UnsupportedOperationException("addView(View, int) is not supported in AdapterView");
    }

    @Override // android.view.ViewGroup
    public void addView(View r1, int r2, ViewGroup.LayoutParams r3) {
        throw new UnsupportedOperationException("addView(View, int, LayoutParams) is not supported in AdapterView");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View r1, ViewGroup.LayoutParams r2) {
        throw new UnsupportedOperationException("addView(View, LayoutParams) is not supported in AdapterView");
    }

    @Override // android.view.ViewGroup
    protected boolean canAnimate() {
        if (super.canAnimate() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.t <= 0) goto L7;
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r3) {
        View r0 = getSelectedView();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getVisibility() == 0) goto L7;
        return false;
    L7:
        if (r0.dispatchPopulateAccessibilityEvent(r3) == false) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> r1) {
        dispatchThawSelfOnly(r1);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> r1) {
        dispatchFreezeSelfOnly(r1);
    }

    protected void e() {
        Adapter r0 = getAdapter();
        boolean r1 = false;
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L11;
    L14:
        boolean r4 = true;
    L15:
        if (r4 == true) goto L17;
    L19:
        boolean r5 = false;
    L20:
        super.setFocusableInTouchMode(r5);
        if (r4 == true) goto L23;
    L25:
        boolean r6 = false;
    L26:
        super.setFocusable(r6);
        if (this.s == null) goto L34;
        if (r0 != null) goto L30;
    L31:
        r1 = true;
    L32:
        r(r1);
        return;
    L30:
        if (r0.isEmpty() == false) goto L32;
    L34:
        return;
    L23:
        if (this.y == false) goto L25;
        r6 = true;
        goto L26
    L17:
        if (this.z == false) goto L19;
        r5 = true;
        goto L20
    L11:
        if (k() == true) goto L14;
        r4 = false;
        goto L15
    L5:
        if (r0.getCount() == 0) goto L8;
        r3 = false;
        goto L9
    }

    protected void f() {
        if (this.q == this.w) goto L5;
    L6:
        q();
        this.w = this.q;
        this.x = this.r;
        return;
    L5:
        if (this.r != this.x) goto L6;
    }

    int g() {
        int r1 = this.t;
        if (r1 != 0) goto L5;
        return -1;
    L5:
        long r3 = this.d;
        int r5 = this.c;
        if (r3 != Long.MIN_VALUE) goto L8;
        return -1;
    L8:
        int r2 = r1 - 1;
        int r6 = Math.min(r2, Math.max(0, r5));
        long r8 = SystemClock.uptimeMillis() + 100;
        Adapter r10 = getAdapter();
        if (r10 != null) goto L11;
        return -1;
    L11:
        int r11 = r6;
        int r12 = r11;
    L12:
        boolean r13 = false;
    L14:
        if (SystemClock.uptimeMillis() > r8) goto L36;
        if (r10.getItemId(r6) == r3) goto L17;
        if (r11 != r2) goto L20;
        boolean r14 = true;
    L21:
        if (r12 != 0) goto L23;
        boolean r15 = true;
    L24:
        if (r14 == false) goto L27;
        if (r15 == true) goto L36;
    L27:
        if (r15 == true) goto L35;
        if (r13 == false) goto L31;
        if (r14 == false) goto L35;
    L31:
        if (r14 == true) goto L34;
        if (r13 == true) goto L14;
        if (r15 == true) goto L14;
    L34:
        r12 = r12 - 1;
        r6 = r12;
        r13 = true;
    L35:
        r11 = r11 + 1;
        r6 = r11;
        goto L12
    L23:
        r15 = false;
        goto L24
    L20:
        r14 = false;
        goto L21
    L17:
        return r6;
    L36:
        return -1;
    }

    public abstract T getAdapter();

    @ViewDebug.CapturedViewProperty
    public int getCount() {
        return this.t;
    }

    public View getEmptyView() {
        return this.s;
    }

    public int getFirstVisiblePosition() {
        return this.a;
    }

    public int getLastVisiblePosition() {
        return (this.a + getChildCount()) - 1;
    }

    public final d getOnItemClickListener() {
        return this.l;
    }

    public final e getOnItemLongClickListener() {
        return this.m;
    }

    public final f getOnItemSelectedListener() {
        return this.k;
    }

    public Object getSelectedItem() {
        Adapter r0 = getAdapter();
        int r1 = getSelectedItemPosition();
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.getCount() <= 0) goto L11;
        if (r1 >= 0) goto L8;
        return null;
    L8:
        return r0.getItem(r1);
    L11:
        return null;
    }

    @ViewDebug.CapturedViewProperty
    public long getSelectedItemId() {
        return this.p;
    }

    @ViewDebug.CapturedViewProperty
    public int getSelectedItemPosition() {
        return this.o;
    }

    public abstract View getSelectedView();

    public long i(int r3) {
        Adapter r0 = getAdapter();
        if (r0 == null) goto L7;
        if (r3 < 0) goto L7;
        return r0.getItemId(r3);
    L7:
        return Long.MIN_VALUE;
    }

    public int j(View r5) {
    L15:
        View r1 = (View) r5.getParent();     // Catch: ClassCastException -> L14
        if (r1.equals(this) == true) goto L6;
        r5 = r1;
        goto L15
    L6:
        int r2 = getChildCount();
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L13;
        if (getChildAt(r3).equals(r5) == true) goto L11;
        r3 = r3 + 1;
        goto L7
    L11:
        return this.a + r3;
    L13:
        return -1;
    }

    boolean k() {
        return false;
    }

    protected int m(int r1, boolean r2) {
        return r1;
    }

    public boolean o(View r8, int r9, long r10) {
        if (this.l == null) goto L9;
        playSoundEffect(0);
        if (r8 == null) goto L7;
        r8.sendAccessibilityEvent(1);
    L7:
        this.l.a(this, r8, r9, r10);
        return true;
    L9:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.A);
    }

    @Override // android.view.View
    @TargetApi(14)
    public void onInitializeAccessibilityEvent(AccessibilityEvent r2) {
        super.onInitializeAccessibilityEvent(r2);
        r2.setClassName(AdapterView.class.getName());
        r2.setScrollable(l());
        View r0 = getSelectedView();
        if (r0 == null) goto L5;
        r2.setEnabled(r0.isEnabled());
    L5:
        r2.setCurrentItemIndex(getSelectedItemPosition());
        r2.setFromIndex(getFirstVisiblePosition());
        r2.setToIndex(getLastVisiblePosition());
        r2.setItemCount(getCount());
    }

    @Override // android.view.View
    @TargetApi(14)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r2) {
        super.onInitializeAccessibilityNodeInfo(r2);
        r2.setClassName(AdapterView.class.getName());
        r2.setScrollable(l());
        View r0 = getSelectedView();
        if (r0 == null) goto L6;
        r2.setEnabled(r0.isEnabled());
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        this.i = getWidth();
    }

    @Override // android.view.ViewGroup
    @TargetApi(14)
    public boolean onRequestSendAccessibilityEvent(View r2, AccessibilityEvent r3) {
        if (super.onRequestSendAccessibilityEvent(r2, r3) == false) goto L6;
        AccessibilityEvent r0 = AccessibilityEvent.obtain();
        onInitializeAccessibilityEvent(r0);
        r2.dispatchPopulateAccessibilityEvent(r0);
        r3.appendRecord(r0);
        return true;
    L6:
        return false;
    }

    public void p() {
        if (getChildCount() <= 0) goto L21;
        this.g = true;
        this.f = this.i;
        int r1 = this.q;
        if (r1 < 0) goto L10;
        View r0 = getChildAt(r1 - this.a);
        this.d = this.p;
        this.c = this.o;
        if (r0 == null) goto L9;
        this.b = r0.getLeft();
    L9:
        this.h = 0;
        return;
    L10:
        View r2 = getChildAt(0);
        Adapter r3 = getAdapter();
        int r4 = this.a;
        if (r4 >= 0) goto L13;
    L15:
        long r5 = -1;
    L16:
        this.d = r5;
        this.c = this.a;
        if (r2 == null) goto L19;
        this.b = r2.getLeft();
    L19:
        this.h = 1;
        return;
    L13:
        if (r4 >= r3.getCount()) goto L15;
        r5 = r3.getItemId(this.a);
        goto L16
    }

    void q() {
        if (this.k != null) goto L7;
        if (q1.a(getContext()).isEnabled() == true) goto L7;
        return;
    L7:
        if (this.j == true) goto L13;
        if (this.B == true) goto L13;
        h();
        n();
        return;
    L13:
        if (this.A != null) goto L15;
        this.A = new g(this, null);
    L15:
        post(this.A);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        throw new UnsupportedOperationException("removeAllViews() is not supported in AdapterView");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View r2) {
        throw new UnsupportedOperationException("removeView(View) is not supported in AdapterView");
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int r2) {
        throw new UnsupportedOperationException("removeViewAt(int) is not supported in AdapterView");
    }

    public abstract void setAdapter(T r1);

    @TargetApi(16)
    public void setEmptyView(View r3) {
        this.s = r3;
        boolean r0 = true;
        if (r3 != null) goto L5;
    L7:
        Adapter r4 = getAdapter();
        if (r4 != null) goto L10;
    L13:
        r(r0);
        return;
    L10:
        if (r4.isEmpty() == true) goto L13;
        r0 = false;
        goto L13
    L5:
        if (r3.getImportantForAccessibility() != 0) goto L7;
        r3.setImportantForAccessibility(1);
        goto L7
    }

    @Override // android.view.View
    public void setFocusable(boolean r4) {
        Adapter r0 = getAdapter();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        this.y = r4;
        if (r4 == true) goto L12;
        this.z = false;
    L12:
        if (r4 == false) goto L17;
        if (r2 == true) goto L15;
    L18:
        super.setFocusable(r1);
        return;
    L15:
        if (k() == true) goto L18;
    L17:
        r1 = false;
        goto L18
    L5:
        if (r0.getCount() == 0) goto L8;
        r2 = false;
        goto L9
    }

    @Override // android.view.View
    public void setFocusableInTouchMode(boolean r4) {
        Adapter r0 = getAdapter();
        boolean r1 = false;
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        this.z = r4;
        if (r4 == false) goto L12;
        this.y = true;
    L12:
        if (r4 == false) goto L17;
        if (r2 == true) goto L15;
    L16:
        r1 = true;
        goto L17
    L15:
        if (k() == true) goto L16;
    L17:
        super.setFocusableInTouchMode(r1);
        return;
    L5:
        if (r0.getCount() == 0) goto L8;
        r2 = false;
        goto L9
    }

    protected void setNextSelectedPositionInt(int r4) {
        this.o = r4;
        long r0 = i(r4);
        this.p = r0;
        if (this.g == true) goto L5;
        return;
    L5:
        if (this.h != 0) goto L10;
        if (r4 < 0) goto L11;
        this.c = r4;
        this.d = r0;
        return;
    L11:
        return;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener r2) {
        throw new RuntimeException("Don't call setOnClickListener for an AdapterView. You probably want setOnItemClickListener instead");
    }

    public void setOnItemClickListener(d r1) {
        this.l = r1;
    }

    public void setOnItemLongClickListener(e r2) {
        if (isLongClickable() == true) goto L5;
        setLongClickable(true);
    L5:
        this.m = r2;
    }

    public void setOnItemSelectedListener(f r1) {
        this.k = r1;
    }

    protected void setSelectedPositionInt(int r3) {
        this.q = r3;
        this.r = i(r3);
    }

    public abstract void setSelection(int r1);
}
