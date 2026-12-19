package androidx.fragment.app;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentContainerView extends FrameLayout {
    private ArrayList<View> a;
    private ArrayList<View> b;
    private View.OnApplyWindowInsetsListener c;
    private boolean d;

    public FragmentContainerView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public FragmentContainerView(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.d = true;
        if (r4 == null) goto L15;
        String r6 = r4.getClassAttribute();
        TypedArray r7 = r3.obtainStyledAttributes(r4, new int[]{R.attr.name, R.attr.tag});
        if (r6 != null) goto L7;
        r6 = r7.getString(0);
        String r8 = "android:name";
    L8:
        r7.recycle();
        if (r6 != null) goto L11;
        return;
    L11:
        if (isInEditMode() == false) goto L14;
        return;
    L14:
        throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + r8 + "=\"" + r6 + "\"");
    L7:
        r8 = "class";
        goto L8
    }

    FragmentContainerView(@NonNull Context r6, @NonNull AttributeSet r7, @NonNull FragmentManager r8) {
        super(r6, r7);
        this.d = true;
        String r1 = r7.getClassAttribute();
        TypedArray r2 = r6.obtainStyledAttributes(r7, new int[]{R.attr.name, R.attr.tag});
        if (r1 != null) goto L5;
        r1 = r2.getString(0);
    L5:
        String r3 = r2.getString(1);
        r2.recycle();
        int r4 = getId();
        Fragment r5 = r8.findFragmentById(r4);
        if (r1 == null) goto L15;
        if (r5 != null) goto L15;
        if (r4 > 0) goto L14;
        if (r3 == null) goto L11;
        String r9 = " with tag " + r3;
    L13:
        throw new IllegalStateException("FragmentContainerView must have an android:id to add Fragment " + r1 + r9);
    L11:
        r9 = "";
        goto L13
    L14:
        Fragment r10 = r8.getFragmentFactory().instantiate(r6.getClassLoader(), r1);
        r10.onInflate(r6, r7, null);
        r8.beginTransaction().s(true).d(this, r10, r3).k();
    L15:
        r8.onContainerAvailable(this);
    }

    private void a(@NonNull View r2) {
        ArrayList<View> r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.contains(r2) == true) goto L7;
        return;
    L7:
        if (this.a != null) goto L9;
        this.a = new ArrayList();
    L9:
        this.a.add(r2);
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View r2, int r3, @Nullable ViewGroup.LayoutParams r4) {
        if (FragmentManager.getViewFragment(r2) == null) goto L7;
        super.addView(r2, r3, r4);
        return;
    L7:
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + r2 + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(@NonNull View r2, int r3, @Nullable ViewGroup.LayoutParams r4, boolean r5) {
        if (FragmentManager.getViewFragment(r2) == null) goto L7;
        return super.addViewInLayout(r2, r3, r4, r5);
    L7:
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + r2 + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup, android.view.View
    @NonNull
    @RequiresApi
    public WindowInsets dispatchApplyWindowInsets(@NonNull WindowInsets r5) {
        WindowInsetsCompat r0 = WindowInsetsCompat.w(r5);
        View.OnApplyWindowInsetsListener r1 = this.c;
        if (r1 == null) goto L5;
        WindowInsetsCompat r2 = WindowInsetsCompat.w(r1.onApplyWindowInsets(this, r5));
    L7:
        if (r2.p() == true) goto L11;
        int r3 = getChildCount();
        int r4 = 0;
    L9:
        if (r4 >= r3) goto L11;
        ViewCompat.j(getChildAt(r4), r2);
        r4 = r4 + 1;
    L11:
        return r5;
    L5:
        r2 = ViewCompat.j0(this, r0);
        goto L7
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NonNull Canvas r5) {
        if (this.d == true) goto L5;
    L10:
        super.dispatchDraw(r5);
        return;
    L5:
        if (this.a == null) goto L10;
        int r0 = 0;
    L8:
        if (r0 >= this.a.size()) goto L10;
        super.drawChild(r5, this.a.get(r0), getDrawingTime());
        r0 = r0 + 1;
        goto L8
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(@NonNull Canvas r2, @NonNull View r3, long r4) {
        if (this.d == false) goto L13;
        ArrayList<View> r0 = this.a;
        if (r0 == null) goto L13;
        if (r0.size() <= 0) goto L13;
        if (this.a.contains(r3) == false) goto L13;
        return false;
    L13:
        return super.drawChild(r2, r3, r4);
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(@NonNull View r2) {
        ArrayList<View> r0 = this.b;
        if (r0 == null) goto L9;
        r0.remove(r2);
        ArrayList<View> r1 = this.a;
        if (r1 == null) goto L9;
        if (r1.remove(r2) == false) goto L9;
        this.d = true;
    L9:
        super.endViewTransition(r2);
    }

    @Override // android.view.View
    @NonNull
    @RequiresApi
    public WindowInsets onApplyWindowInsets(@NonNull WindowInsets r1) {
        return r1;
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int r0 = getChildCount() - 1;
    L3:
        if (r0 < 0) goto L5;
        a(getChildAt(r0));
        r0 = r0 - 1;
        goto L3
    L5:
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(@NonNull View r1, boolean r2) {
        if (r2 == false) goto L4;
        a(r1);
    L4:
        super.removeDetachedView(r1, r2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(@NonNull View r1) {
        a(r1);
        super.removeView(r1);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int r2) {
        a(getChildAt(r2));
        super.removeViewAt(r2);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(@NonNull View r1) {
        a(r1);
        super.removeViewInLayout(r1);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int r3, int r4) {
        int r0 = r3;
    L4:
        if (r0 >= (r3 + r4)) goto L6;
        a(getChildAt(r0));
        r0 = r0 + 1;
        goto L4
    L6:
        super.removeViews(r3, r4);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int r3, int r4) {
        int r0 = r3;
    L4:
        if (r0 >= (r3 + r4)) goto L6;
        a(getChildAt(r0));
        r0 = r0 + 1;
        goto L4
    L6:
        super.removeViewsInLayout(r3, r4);
    }

    void setDrawDisappearingViewsLast(boolean r1) {
        this.d = r1;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(@Nullable LayoutTransition r2) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(@NonNull View.OnApplyWindowInsetsListener r1) {
        this.c = r1;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(@NonNull View r2) {
        if (r2.getParent() == this) goto L5;
    L8:
        super.startViewTransition(r2);
        return;
    L5:
        if (this.b != null) goto L7;
        this.b = new ArrayList();
    L7:
        this.b.add(r2);
        goto L8
    }
}
