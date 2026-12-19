package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.core.view.e3;
import com.live.party.R;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
class m1 extends ListView {
    private final Rect a;
    private int b;
    private int c;
    private int d;
    private int f;
    private int g;
    private Field h;
    private a i;
    private boolean j;
    private boolean k;
    private boolean l;
    private e3 m;
    private androidx.core.widget.l n;
    b o;

    private static class a extends androidx.appcompat.graphics.drawable.c {
        private boolean a;

        a(Drawable r1) {
            super(r1);
            this.a = true;
        }

        void a(boolean r1) {
            this.a = r1;
        }

        @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
        public void draw(Canvas r2) {
            if (this.a == false) goto L6;
            super.draw(r2);
            return;
        }

        @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
        public void setHotspot(float r2, float r3) {
            if (this.a == false) goto L6;
            super.setHotspot(r2, r3);
            return;
        }

        @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
        public void setHotspotBounds(int r2, int r3, int r4, int r5) {
            if (this.a == false) goto L6;
            super.setHotspotBounds(r2, r3, r4, r5);
            return;
        }

        @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
        public boolean setState(int[] r2) {
            if (this.a == true) goto L5;
            return false;
        L5:
            return super.setState(r2);
        }

        @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
        public boolean setVisible(boolean r2, boolean r3) {
            if (this.a == true) goto L5;
            return false;
        L5:
            return super.setVisible(r2, r3);
        }
    }

    private class b implements Runnable {
        final /* synthetic */ m1 a;

        b(m1 r1) {
            this.a = r1;
        }

        public void a() {
            m1 r0 = this.a;
            r0.o = null;
            r0.removeCallbacks(this);
        }

        public void b() {
            this.a.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            m1 r0 = this.a;
            r0.o = null;
            r0.drawableStateChanged();
        }
    }

    m1(@NonNull Context r3, boolean r4) {
        super(r3, null, R.attr.dropDownListViewStyle);
        this.a = new Rect();
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.f = 0;
        this.k = r4;
        setCacheColorHint(0);
        Field r5 = AbsListView.class.getDeclaredField("mIsChildViewEnabled");     // Catch: NoSuchFieldException -> L5
        this.h = r5;     // Catch: NoSuchFieldException -> L5
        r5.setAccessible(true);     // Catch: NoSuchFieldException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    private void a() {
        this.l = false;
        setPressed(false);
        drawableStateChanged();
        View r1 = getChildAt(this.g - getFirstVisiblePosition());
        if (r1 == null) goto L5;
        r1.setPressed(false);
    L5:
        e3 r0 = this.m;
        if (r0 == null) goto L9;
        r0.c();
        this.m = null;
        return;
    }

    private void b(View r3, int r4) {
        performItemClick(r3, r4, getItemIdAtPosition(r4));
    }

    private void c(Canvas r3) {
        if (this.a.isEmpty() == true) goto L8;
        Drawable r0 = getSelector();
        if (r0 == null) goto L9;
        r0.setBounds(this.a);
        r0.draw(r3);
        return;
    L9:
        return;
    }

    private void f(int r6, View r7) {
        Rect r0 = this.a;
        r0.set(r7.getLeft(), r7.getTop(), r7.getRight(), r7.getBottom());
        r0.left -= this.b;
        r0.top -= this.c;
        r0.right += this.d;
        r0.bottom += this.f;
        boolean r1 = this.h.getBoolean(this);     // Catch: IllegalAccessException -> L13
        if (r7.isEnabled() == r1) goto L18;
        Field r8 = this.h;     // Catch: IllegalAccessException -> L13
        if (r1 == true) goto L8;
        boolean r2 = true;
    L9:
        r8.set(this, Boolean.valueOf(r2));     // Catch: IllegalAccessException -> L13
        if (r6 == (-1)) goto L19;
        refreshDrawableState();     // Catch: IllegalAccessException -> L13
        return;
    L19:
        return;
    L8:
        r2 = false;
        goto L9
    L18:
        return;
    L13:
        e = move-exception;
        e.printStackTrace();
    }

    private void g(int r5, View r6) {
        Drawable r0 = getSelector();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == false) goto L10;
        r0.setVisible(false, false);
    L10:
        f(r5, r6);
        if (r3 == false) goto L18;
        Rect r7 = this.a;
        float r8 = r7.exactCenterX();
        float r9 = r7.exactCenterY();
        if (getVisibility() == 0) goto L16;
        r1 = false;
    L16:
        r0.setVisible(r1, false);
        androidx.core.graphics.drawable.a.k(r0, r8, r9);
        return;
    L18:
        return;
    L5:
        if (r5 == (-1)) goto L7;
        r3 = true;
        goto L8
    }

    private void h(int r2, View r3, float r4, float r5) {
        g(r2, r3);
        Drawable r6 = getSelector();
        if (r6 != null) goto L5;
        return;
    L5:
        if (r2 == (-1)) goto L9;
        androidx.core.graphics.drawable.a.k(r6, r4, r5);
        return;
    }

    private void i(View r5, int r6, float r7, float r8) {
        this.l = true;
        drawableHotspotChanged(r7, r8);
        if (isPressed() == true) goto L5;
        setPressed(true);
    L5:
        layoutChildren();
        int r1 = this.g;
        if (r1 == (-1)) goto L13;
        View r2 = getChildAt(r1 - getFirstVisiblePosition());
        if (r2 == null) goto L13;
        if (r2 == r5) goto L13;
        if (r2.isPressed() == false) goto L13;
        r2.setPressed(false);
    L13:
        this.g = r6;
        r5.drawableHotspotChanged(r7 - r5.getLeft(), r8 - r5.getTop());
        if (r5.isPressed() == true) goto L16;
        r5.setPressed(true);
    L16:
        h(r6, r5, r7, r8);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    private boolean j() {
        return this.l;
    }

    private void k() {
        Drawable r0 = getSelector();
        if (r0 != null) goto L5;
        return;
    L5:
        if (j() == true) goto L7;
        return;
    L7:
        if (isPressed() == false) goto L12;
        r0.setState(getDrawableState());
        return;
    }

    private void setSelectorEnabled(boolean r2) {
        a r0 = this.i;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    public int d(int r11, int r12, int r13, int r14, int r15) {
        int r16 = getListPaddingTop();
        int r17 = getListPaddingBottom();
        int r0 = getDividerHeight();
        Drawable r1 = getDivider();
        ListAdapter r2 = getAdapter();
        int r18 = r16 + r17;
        if (r2 != null) goto L6;
        return r18;
    L6:
        if (r0 <= 0) goto L9;
        if (r1 == null) goto L9;
    L10:
        int r3 = r2.getCount();
        View r6 = null;
        int r4 = 0;
        int r5 = 0;
        int r7 = 0;
    L11:
        if (r4 >= r3) goto L37;
        int r8 = r2.getItemViewType(r4);
        if (r8 == r5) goto L15;
        r6 = null;
        r5 = r8;
    L15:
        r6 = r2.getView(r4, r6, this);
        ViewGroup.LayoutParams r9 = r6.getLayoutParams();
        if (r9 != null) goto L18;
        r9 = generateDefaultLayoutParams();
        r6.setLayoutParams(r9);
    L18:
        int r10 = r9.height;
        if (r10 <= 0) goto L21;
        int r19 = View.MeasureSpec.makeMeasureSpec(r10, 1073741824);
    L22:
        r6.measure(r11, r19);
        r6.forceLayout();
        if (r4 <= 0) goto L25;
        r18 = r18 + r0;
    L25:
        r18 = r18 + r6.getMeasuredHeight();
        if (r18 >= r14) goto L27;
        if (r15 < 0) goto L36;
        if (r4 < r15) goto L36;
        r7 = r18;
    L36:
        r4 = r4 + 1;
        goto L11
    L27:
        if (r15 < 0) goto L43;
        if (r4 <= r15) goto L44;
        if (r7 <= 0) goto L45;
        if (r18 != r14) goto L32;
        return r14;
    L32:
        return r7;
    L45:
        return r14;
    L44:
        return r14;
    L43:
        return r14;
    L21:
        r19 = View.MeasureSpec.makeMeasureSpec(0, 0);
        goto L22
    L37:
        return r18;
    L9:
        r0 = 0;
        goto L10
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r1) {
        c(r1);
        super.dispatchDraw(r1);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.o == null) goto L5;
        return;
    L5:
        super.drawableStateChanged();
        setSelectorEnabled(true);
        k();
    }

    public boolean e(MotionEvent r8, int r9) {
        int r0 = r8.getActionMasked();
        if (r0 != 1) goto L5;
        boolean r3 = false;
    L12:
        int r10 = r8.findPointerIndex(r9);
        if (r10 < 0) goto L9;
        int r4 = (int) r8.getX(r10);
        int r11 = (int) r8.getY(r10);
        int r5 = pointToPosition(r4, r11);
        if (r5 != (-1)) goto L18;
        boolean r12 = true;
    L21:
        if (r3 == false) goto L23;
        if (r12 == true) goto L23;
    L24:
        if (r3 == true) goto L26;
        androidx.core.widget.l r13 = this.n;
        if (r13 == null) goto L32;
        r13.m(false);
    L32:
        return r3;
    L26:
        if (this.n != null) goto L28;
        this.n = new androidx.core.widget.l(this);
    L28:
        this.n.m(true);
        this.n.onTouch(this, r8);
    L23:
        a();
        goto L24
    L18:
        View r6 = getChildAt(r5 - getFirstVisiblePosition());
        i(r6, r5, r4, r11);
        if (r0 == 1) goto L20;
    L8:
        r12 = false;
        r3 = true;
        goto L21
    L20:
        b(r6, r5);
    L9:
        r12 = false;
        r3 = false;
        goto L21
    L5:
        if (r0 != 2) goto L7;
        r3 = true;
        goto L12
    L7:
        if (r0 == 3) goto L9;
        goto L8
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        if (this.k == false) goto L5;
    L8:
        return true;
    L5:
        if (super.hasFocus() == true) goto L8;
        return false;
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        if (this.k == false) goto L5;
    L8:
        return true;
    L5:
        if (super.hasWindowFocus() == true) goto L8;
        return false;
    }

    @Override // android.view.View
    public boolean isFocused() {
        if (this.k == false) goto L5;
    L8:
        return true;
    L5:
        if (super.isFocused() == true) goto L8;
        return false;
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        if (this.k == false) goto L7;
        if (this.j == false) goto L7;
    L8:
        return true;
    L7:
        if (super.isInTouchMode() == true) goto L8;
        return false;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.o = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent r5) {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        int r0 = r5.getActionMasked();
        if (r0 == 10) goto L9;
    L11:
        boolean r1 = super.onHoverEvent(r5);
        if (r0 != 9) goto L14;
    L17:
        int r6 = pointToPosition((int) r5.getX(), (int) r5.getY());
        if (r6 != (-1)) goto L20;
    L25:
        return r1;
    L20:
        if (r6 == getSelectedItemPosition()) goto L25;
        View r2 = getChildAt(r6 - getFirstVisiblePosition());
        if (r2.isEnabled() == false) goto L24;
        setSelectionFromTop(r6, r2.getTop() - getTop());
    L24:
        k();
        goto L25
    L14:
        if (r0 == 7) goto L17;
        setSelection(-1);
        goto L25
    L9:
        if (this.o != null) goto L11;
        b r3 = new b(this);
        this.o = r3;
        r3.b();
        goto L11
    L5:
        return super.onHoverEvent(r5);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        if (r3.getAction() != 0) goto L6;
        this.g = pointToPosition((int) r3.getX(), (int) r3.getY());
    L6:
        b r0 = this.o;
        if (r0 == null) goto L10;
        r0.a();
    L10:
        return super.onTouchEvent(r3);
    }

    void setListSelectionHidden(boolean r1) {
        this.j = r1;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable r2) {
        if (r2 == null) goto L4;
        a r0 = new a(r2);
    L5:
        this.i = r0;
        super.setSelector(r0);
        Rect r1 = new Rect();
        if (r2 == null) goto L8;
        r2.getPadding(r1);
    L8:
        this.b = r1.left;
        this.c = r1.top;
        this.d = r1.right;
        this.f = r1.bottom;
        return;
    L4:
        r0 = null;
        goto L5
    }
}
