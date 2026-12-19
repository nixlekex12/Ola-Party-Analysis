package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.app.ActionBar;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class a2 extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {
    private static final Interpolator k = null;
    Runnable a;
    private c b;
    LinearLayoutCompat c;
    private Spinner d;
    private boolean f;
    int g;
    int h;
    private int i;
    private int j;

    class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ a2 b;

        a(a2 r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = this.a.getLeft() - ((this.b.getWidth() - this.a.getWidth()) / 2);
            this.b.smoothScrollTo(r0, 0);
            this.b.a = null;
        }
    }

    private class b extends BaseAdapter {
        final /* synthetic */ a2 a;

        b(a2 r1) {
            this.a = r1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.a.c.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int r2) {
            return ((d) this.a.c.getChildAt(r2)).b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int r3) {
            return r3;
        }

        @Override // android.widget.Adapter
        public View getView(int r1, View r2, ViewGroup r3) {
            if (r2 == null) goto L6;
            ((d) r2).a((ActionBar.b) getItem(r1));
            return r2;
        L6:
            return this.a.c((ActionBar.b) getItem(r1), true);
        }
    }

    private class c implements View.OnClickListener {
        final /* synthetic */ a2 a;

        c(a2 r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r6) {
            ((d) r6).b().e();
            int r0 = this.a.c.getChildCount();
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L9;
            View r3 = this.a.c.getChildAt(r2);
            if (r3 != r6) goto L7;
            boolean r4 = true;
        L8:
            r3.setSelected(r4);
            r2 = r2 + 1;
            goto L3
        L7:
            r4 = false;
            goto L8
        }
    }

    private class d extends LinearLayout {
        private final int[] a;
        private ActionBar.b b;
        private TextView c;
        private ImageView d;
        private View f;
        final /* synthetic */ a2 g;

        public d(a2 r5, Context r6, ActionBar.b r7, boolean r8) {
            this.g = r5;
            super(r6, null, R.attr.actionBarTabStyle);
            int[] r1 = {android.R.attr.background};
            this.a = r1;
            this.b = r7;
            h2 r9 = h2.v(r6, null, r1, R.attr.actionBarTabStyle, 0);
            if (r9.s(0) == false) goto L5;
            setBackgroundDrawable(r9.g(0));
        L5:
            r9.w();
            if (r8 == false) goto L8;
            setGravity(8388627);
        L8:
            c();
        }

        public void a(ActionBar.b r1) {
            this.b = r1;
            c();
        }

        public ActionBar.b b() {
            return this.b;
        }

        public void c() {
            ActionBar.b r0 = this.b;
            View r1 = r0.b();
            CharSequence r3 = null;
            if (r1 == null) goto L15;
            ViewParent r2 = r1.getParent();
            if (r2 == this) goto L9;
            if (r2 == null) goto L8;
            ((ViewGroup) r2).removeView(r1);
        L8:
            addView(r1);
        L9:
            this.f = r1;
            TextView r4 = this.c;
            if (r4 == null) goto L12;
            r4.setVisibility(8);
        L12:
            ImageView r5 = this.d;
            if (r5 == null) goto L44;
            r5.setVisibility(8);
            this.d.setImageDrawable(null);
            return;
        L44:
            return;
        L15:
            View r6 = this.f;
            if (r6 == null) goto L18;
            removeView(r6);
            this.f = null;
        L18:
            Drawable r7 = r0.c();
            CharSequence r8 = r0.d();
            if (r7 != null) goto L21;
            ImageView r9 = this.d;
            if (r9 == null) goto L27;
            r9.setVisibility(8);
            this.d.setImageDrawable(null);
        L27:
            boolean r10 = !TextUtils.isEmpty(r8);
            if (r10 == true) goto L30;
            TextView r11 = this.c;
            if (r11 == null) goto L36;
            r11.setVisibility(8);
            this.c.setText(null);
        L36:
            ImageView r12 = this.d;
            if (r12 == null) goto L39;
            r12.setContentDescription(r0.a());
        L39:
            if (r10 == true) goto L42;
            r3 = r0.a();
        L42:
            l2.a(this, r3);
            return;
        L30:
            if (this.c != null) goto L32;
            AppCompatTextView r13 = new AppCompatTextView(getContext(), null, R.attr.actionBarTabTextStyle);
            r13.setEllipsize(TextUtils.TruncateAt.END);
            LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-2, -2);
            r14.gravity = 16;
            r13.setLayoutParams(r14);
            addView(r13);
            this.c = r13;
        L32:
            this.c.setText(r8);
            this.c.setVisibility(0);
            goto L36
        L21:
            if (this.d != null) goto L23;
            AppCompatImageView r15 = new AppCompatImageView(getContext());
            LinearLayout.LayoutParams r16 = new LinearLayout.LayoutParams(-2, -2);
            r16.gravity = 16;
            r15.setLayoutParams(r16);
            addView(r15, 0);
            this.d = r15;
        L23:
            this.d.setImageDrawable(r7);
            this.d.setVisibility(0);
            goto L27
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent r2) {
            super.onInitializeAccessibilityEvent(r2);
            r2.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r2) {
            super.onInitializeAccessibilityNodeInfo(r2);
            r2.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int r2, int r3) {
            super.onMeasure(r2, r3);
            if (this.g.g <= 0) goto L8;
            int r4 = getMeasuredWidth();
            int r0 = this.g.g;
            if (r4 <= r0) goto L9;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(r0, 1073741824), r3);
            return;
        L9:
            return;
        }

        @Override // android.view.View
        public void setSelected(boolean r2) {
            if (isSelected() == r2) goto L5;
            boolean r0 = true;
        L6:
            super.setSelected(r2);
            if (r0 == false) goto L11;
            if (r2 == false) goto L12;
            sendAccessibilityEvent(4);
            return;
        L12:
            return;
        L11:
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    static {
        k = new DecelerateInterpolator();
    }

    private Spinner b() {
        AppCompatSpinner r0 = new AppCompatSpinner(getContext(), null, R.attr.actionDropDownStyle);
        r0.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        r0.setOnItemSelectedListener(this);
        return r0;
    }

    private boolean d() {
        Spinner r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getParent() != this) goto L7;
        return true;
    }

    private void e() {
        if (d() == false) goto L6;
        return;
    L6:
        if (this.d != null) goto L8;
        this.d = b();
    L8:
        removeView(this.c);
        addView(this.d, new ViewGroup.LayoutParams(-2, -1));
        if (this.d.getAdapter() != null) goto L11;
        this.d.setAdapter(new b(this));
    L11:
        Runnable r0 = this.a;
        if (r0 == null) goto L14;
        removeCallbacks(r0);
        this.a = null;
    L14:
        this.d.setSelection(this.j);
    }

    private boolean f() {
        if (d() == true) goto L5;
        return false;
    L5:
        removeView(this.d);
        addView(this.c, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.d.getSelectedItemPosition());
        return false;
    }

    public void a(int r2) {
        View r3 = this.c.getChildAt(r2);
        Runnable r0 = this.a;
        if (r0 == null) goto L5;
        removeCallbacks(r0);
    L5:
        a r1 = new a(this, r3);
        this.a = r1;
        post(r1);
    }

    d c(ActionBar.b r3, boolean r4) {
        d r0 = new d(this, getContext(), r3, r4);
        if (r4 == false) goto L5;
        r0.setBackgroundDrawable(null);
        r0.setLayoutParams(new AbsListView.LayoutParams(-1, this.i));
    L9:
        return r0;
    L5:
        r0.setFocusable(true);
        if (this.b != null) goto L8;
        this.b = new c(this);
    L8:
        r0.setOnClickListener(this.b);
        goto L9
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable r0 = this.a;
        if (r0 == null) goto L6;
        post(r0);
        return;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration r2) {
        super.onConfigurationChanged(r2);
        androidx.appcompat.view.a r3 = androidx.appcompat.view.a.b(getContext());
        setContentHeight(r3.f());
        this.h = r3.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable r0 = this.a;
        if (r0 == null) goto L6;
        removeCallbacks(r0);
        return;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> r1, View r2, int r3, long r4) {
        ((d) r2).b().e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int r7, int r8) {
        int r9 = View.MeasureSpec.getMode(r7);
        boolean r0 = true;
        if (r9 != 1073741824) goto L5;
        boolean r3 = true;
    L6:
        setFillViewport(r3);
        int r4 = this.c.getChildCount();
        if (r4 <= 1) goto L16;
        if (r9 == 1073741824) goto L12;
        if (r9 != Integer.MIN_VALUE) goto L16;
    L12:
        if (r4 <= 2) goto L14;
        this.g = (int) (View.MeasureSpec.getSize(r7) * 0.4f);
    L15:
        int r10 = Math.min(this.g, this.h);
    L17:
        this.g = r10;
        int r11 = View.MeasureSpec.makeMeasureSpec(this.i, 1073741824);
        if (r3 == false) goto L20;
    L22:
        r0 = false;
    L23:
        if (r0 == false) goto L27;
        this.c.measure(0, r11);
        if (this.c.getMeasuredWidth() <= View.MeasureSpec.getSize(r7)) goto L27;
        e();
    L28:
        int r1 = getMeasuredWidth();
        super.onMeasure(r7, r11);
        int r12 = getMeasuredWidth();
        if (r3 == false) goto L33;
        if (r1 == r12) goto L34;
        setTabSelected(this.j);
        return;
    L34:
        return;
    L33:
        return;
    L27:
        f();
        goto L28
    L20:
        if (this.f == false) goto L22;
    L14:
        this.g = View.MeasureSpec.getSize(r7) / 2;
    L16:
        r10 = -1;
        goto L17
    L5:
        r3 = false;
        goto L6
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> r1) {
    }

    public void setAllowCollapse(boolean r1) {
        this.f = r1;
    }

    public void setContentHeight(int r1) {
        this.i = r1;
        requestLayout();
    }

    public void setTabSelected(int r6) {
        this.j = r6;
        int r0 = this.c.getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L12;
        View r3 = this.c.getChildAt(r2);
        if (r2 != r6) goto L7;
        boolean r4 = true;
    L8:
        r3.setSelected(r4);
        if (r4 == false) goto L11;
        a(r6);
    L11:
        r2 = r2 + 1;
        goto L3
    L7:
        r4 = false;
        goto L8
    L12:
        Spinner r1 = this.d;
        if (r1 == null) goto L20;
        if (r6 < 0) goto L21;
        r1.setSelection(r6);
        return;
    L21:
        return;
    }
}
