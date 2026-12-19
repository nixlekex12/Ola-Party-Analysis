package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.l2;
import androidx.appcompat.widget.o1;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ActionMenuItemView extends AppCompatTextView implements m.a, View.OnClickListener, ActionMenuView.a {
    h a;
    private CharSequence b;
    private Drawable c;
    f.b d;
    private o1 f;
    b g;
    private boolean h;
    private boolean i;
    private int j;
    private int k;
    private int l;

    private class a extends o1 {
        final /* synthetic */ ActionMenuItemView k;

        public a(ActionMenuItemView r1) {
            this.k = r1;
            super(r1);
        }

        @Override // androidx.appcompat.widget.o1
        public o b() {
            b r0 = this.k.g;
            if (r0 != null) goto L5;
            return null;
        L5:
            return r0.a();
        }

        @Override // androidx.appcompat.widget.o1
        protected boolean c() {
            ActionMenuItemView r0 = this.k;
            f.b r1 = r0.d;
            if (r1 != null) goto L5;
            return false;
        L5:
            if (r1.a(r0.a) == false) goto L13;
            o r2 = b();
            if (r2 != null) goto L9;
            return false;
        L9:
            if (r2.isShowing() == false) goto L15;
            return true;
        L15:
            return false;
        L13:
            return false;
        }
    }

    public static abstract class b {
        public b() {
        }

        public abstract o a();
    }

    public ActionMenuItemView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ActionMenuItemView(Context r5, AttributeSet r6, int r7) {
        super(r5, r6, r7);
        Resources r0 = r5.getResources();
        this.h = d();
        TypedArray r8 = r5.obtainStyledAttributes(r6, new int[]{R.attr.minWidth}, r7, 0);
        this.j = r8.getDimensionPixelSize(0, 0);
        r8.recycle();
        this.l = (int) ((r0.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.k = -1;
        setSaveEnabled(false);
    }

    private boolean d() {
        Configuration r0 = getContext().getResources().getConfiguration();
        int r1 = r0.screenWidthDp;
        int r2 = r0.screenHeightDp;
        if (r1 < 480) goto L5;
    L11:
        return true;
    L5:
        if (r1 < 640) goto L8;
        if (r2 >= 480) goto L11;
    L8:
        if (r0.orientation == 2) goto L11;
        return false;
    }

    private void e() {
        boolean r1 = true;
        boolean r0 = !TextUtils.isEmpty(this.b);
        if (this.c != null) goto L5;
    L12:
        boolean r2 = r0 & r1;
        CharSequence r3 = null;
        if (r2 == false) goto L15;
        CharSequence r4 = this.b;
    L16:
        setText(r4);
        CharSequence r5 = this.a.getContentDescription();
        if (TextUtils.isEmpty(r5) == false) goto L21;
        if (r2 == false) goto L20;
        r5 = null;
        goto L21
    L20:
        r5 = this.a.getTitle();
    L21:
        setContentDescription(r5);
        CharSequence r6 = this.a.getTooltipText();
        if (TextUtils.isEmpty(r6) == false) goto L27;
        if (r2 == true) goto L26;
        r3 = this.a.getTitle();
    L26:
        l2.a(this, r3);
        return;
    L27:
        l2.a(this, r6);
        return;
    L15:
        r4 = null;
        goto L16
    L5:
        if (this.a.B() == true) goto L7;
    L11:
        r1 = false;
        goto L12
    L7:
        if (this.h == true) goto L12;
        if (this.i == false) goto L11;
        goto L11
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean a() {
        return b();
    }

    public boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean c() {
        if (b() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.a.getIcon() != null) goto L7;
        return true;
    }

    @Override // androidx.appcompat.view.menu.m.a
    public h getItemData() {
        return this.a;
    }

    @Override // androidx.appcompat.view.menu.m.a
    public void initialize(h r1, int r2) {
        this.a = r1;
        setIcon(r1.getIcon());
        setTitle(r1.i(this));
        setId(r1.getItemId());
        if (r1.isVisible() == false) goto L5;
        int r3 = 0;
    L6:
        setVisibility(r3);
        setEnabled(r1.isEnabled());
        if (r1.hasSubMenu() == true) goto L9;
        return;
    L9:
        if (this.f != null) goto L13;
        this.f = new a(this);
        return;
    L13:
        return;
    L5:
        r3 = 8;
        goto L6
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        f.b r3 = this.d;
        if (r3 == null) goto L6;
        r3.a(this.a);
        return;
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration r1) {
        super.onConfigurationChanged(r1);
        this.h = d();
        e();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int r6, int r7) {
        boolean r0 = b();
        if (r0 == false) goto L7;
        int r1 = this.k;
        if (r1 < 0) goto L7;
        super.setPadding(r1, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    L7:
        super.onMeasure(r6, r7);
        int r2 = View.MeasureSpec.getMode(r6);
        int r8 = View.MeasureSpec.getSize(r6);
        int r3 = getMeasuredWidth();
        if (r2 != Integer.MIN_VALUE) goto L10;
        int r9 = Math.min(r8, this.j);
    L12:
        if (r2 != 1073741824) goto L14;
    L17:
        if (r0 == false) goto L19;
        return;
    L19:
        if (this.c == null) goto L23;
        super.setPadding((getMeasuredWidth() - this.c.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        return;
    L23:
        return;
    L14:
        if (this.j <= 0) goto L17;
        if (r3 >= r9) goto L17;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r9, 1073741824), r7);
        goto L17
    L10:
        r9 = this.j;
        goto L12
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable r1) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent r2) {
        if (this.a.hasSubMenu() == false) goto L11;
        o1 r0 = this.f;
        if (r0 == null) goto L11;
        if (r0.onTouch(this, r2) == false) goto L11;
        return true;
    L11:
        return super.onTouchEvent(r2);
    }

    @Override // androidx.appcompat.view.menu.m.a
    public boolean prefersCondensedTitle() {
        return true;
    }

    public void setCheckable(boolean r1) {
    }

    public void setChecked(boolean r1) {
    }

    public void setExpandedFormat(boolean r2) {
        if (this.i == r2) goto L8;
        this.i = r2;
        h r3 = this.a;
        if (r3 == null) goto L9;
        r3.c();
        return;
    L9:
        return;
    }

    public void setIcon(Drawable r5) {
        this.c = r5;
        if (r5 == null) goto L11;
        int r0 = r5.getIntrinsicWidth();
        int r1 = r5.getIntrinsicHeight();
        int r2 = this.l;
        if (r0 <= r2) goto L7;
        r1 = (int) (r1 * (r2 / r0));
        r0 = r2;
    L7:
        if (r1 <= r2) goto L9;
        r0 = (int) (r0 * (r2 / r1));
    L10:
        r5.setBounds(0, 0, r0, r2);
        goto L11
    L9:
        r2 = r1;
    L11:
        setCompoundDrawables(r5, null, null, null);
        e();
    }

    public void setItemInvoker(f.b r1) {
        this.d = r1;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int r1, int r2, int r3, int r4) {
        this.k = r1;
        super.setPadding(r1, r2, r3, r4);
    }

    public void setPopupCallback(b r1) {
        this.g = r1;
    }

    public void setTitle(CharSequence r1) {
        this.b = r1;
        e();
    }
}
