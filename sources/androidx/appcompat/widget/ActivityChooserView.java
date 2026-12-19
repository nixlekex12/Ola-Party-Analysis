package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ActivityChooserView extends ViewGroup {
    final f a;
    private final g b;
    private final View c;
    private final Drawable d;
    final FrameLayout f;
    private final ImageView g;
    final FrameLayout h;
    private final ImageView i;
    private final int j;
    androidx.core.view.b k;
    final DataSetObserver l;
    private final ViewTreeObserver.OnGlobalLayoutListener m;
    private ListPopupWindow n;
    PopupWindow.OnDismissListener o;
    boolean p;
    int q;
    private boolean r;
    private int s;

    @RestrictTo
    public static class InnerLayout extends LinearLayout {
        private static final int[] a = null;

        static {
            a = new int[]{R.attr.background};
        }

        public InnerLayout(Context r2, AttributeSet r3) {
            super(r2, r3);
            h2 r4 = h2.u(r2, r3, a);
            setBackgroundDrawable(r4.g(0));
            r4.w();
        }
    }

    class a extends DataSetObserver {
        final /* synthetic */ ActivityChooserView a;

        a(ActivityChooserView r1) {
            this.a = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            this.a.a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            this.a.a.notifyDataSetInvalidated();
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ ActivityChooserView a;

        b(ActivityChooserView r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.a.b() == true) goto L5;
            return;
        L5:
            if (this.a.isShown() == true) goto L7;
            this.a.getListPopupWindow().dismiss();
            return;
        L7:
            this.a.getListPopupWindow().show();
            androidx.core.view.b r0 = this.a.k;
            if (r0 == null) goto L13;
            r0.k(true);
            return;
        }
    }

    class c extends View.AccessibilityDelegate {
        final /* synthetic */ ActivityChooserView a;

        c(ActivityChooserView r1) {
            this.a = r1;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View r1, AccessibilityNodeInfo r2) {
            super.onInitializeAccessibilityNodeInfo(r1, r2);
            androidx.core.view.accessibility.j.J0(r2).a0(true);
        }
    }

    class d extends o1 {
        final /* synthetic */ ActivityChooserView k;

        d(ActivityChooserView r1, View r2) {
            this.k = r1;
            super(r2);
        }

        @Override // androidx.appcompat.widget.o1
        public androidx.appcompat.view.menu.o b() {
            return this.k.getListPopupWindow();
        }

        @Override // androidx.appcompat.widget.o1
        protected boolean c() {
            this.k.c();
            return true;
        }

        @Override // androidx.appcompat.widget.o1
        protected boolean d() {
            this.k.a();
            return true;
        }
    }

    class e extends DataSetObserver {
        final /* synthetic */ ActivityChooserView a;

        e(ActivityChooserView r1) {
            this.a = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            this.a.e();
        }
    }

    private class f extends BaseAdapter {
        private int a;
        private boolean b;
        private boolean c;
        private boolean d;
        final /* synthetic */ ActivityChooserView f;

        f(ActivityChooserView r1) {
            this.f = r1;
            this.a = 4;
        }

        public int a() {
            throw null;
        }

        public androidx.appcompat.widget.c b() {
            return null;
        }

        public ResolveInfo c() {
            throw null;
        }

        public int d() {
            throw null;
        }

        public boolean e() {
            return this.b;
        }

        public void f(androidx.appcompat.widget.c r1) {
            this.f.a.b();
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            throw null;
        }

        @Override // android.widget.Adapter
        public Object getItem(int r3) {
            int r4 = getItemViewType(r3);
            if (r4 != 0) goto L5;
            boolean r5 = this.b;
            throw null;
        L5:
            if (r4 != 1) goto L8;
            return null;
        L8:
            throw new IllegalArgumentException();
        }

        @Override // android.widget.Adapter
        public long getItemId(int r3) {
            return r3;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int r3) {
            if (this.d == true) goto L5;
            return 0;
        L5:
            if (r3 != (getCount() - 1)) goto L9;
            return 1;
        L9:
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int r7, View r8, ViewGroup r9) {
            int r0 = getItemViewType(r7);
            if (r0 == 0) goto L12;
            if (r0 != 1) goto L11;
            if (r8 != null) goto L7;
        L8:
            View r10 = LayoutInflater.from(this.f.getContext()).inflate(com.live.party.R.layout.abc_activity_chooser_view_list_item, r9, false);
            r10.setId(1);
            ((TextView) r10.findViewById(com.live.party.R.id.title)).setText(this.f.getContext().getString(com.live.party.R.string.abc_activity_chooser_view_see_all));
            return r10;
        L7:
            if (r8.getId() != 1) goto L8;
            return r8;
        L11:
            throw new IllegalArgumentException();
        L12:
            if (r8 != null) goto L14;
        L15:
            r8 = LayoutInflater.from(this.f.getContext()).inflate(com.live.party.R.layout.abc_activity_chooser_view_list_item, r9, false);
        L16:
            PackageManager r11 = this.f.getContext().getPackageManager();
            ImageView r1 = (ImageView) r8.findViewById(com.live.party.R.id.icon);
            ResolveInfo r2 = (ResolveInfo) getItem(r7);
            r1.setImageDrawable(r2.loadIcon(r11));
            ((TextView) r8.findViewById(com.live.party.R.id.title)).setText(r2.loadLabel(r11));
            if (this.b == false) goto L22;
            if (r7 != 0) goto L22;
            if (this.c == false) goto L22;
            r8.setActivated(true);
        L23:
            return r8;
        L22:
            r8.setActivated(false);
            goto L23
        L14:
            if (r8.getId() == com.live.party.R.id.list_item) goto L16;
            goto L15
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }
    }

    private class g implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        final /* synthetic */ ActivityChooserView a;

        g(ActivityChooserView r1) {
            this.a = r1;
        }

        private void a() {
            PopupWindow.OnDismissListener r0 = this.a.o;
            if (r0 == null) goto L6;
            r0.onDismiss();
            return;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            ActivityChooserView r0 = this.a;
            if (r3 != r0.h) goto L5;
            r0.a();
            this.a.a.c();
            this.a.a.b();
            throw null;
        L5:
            if (r3 != r0.f) goto L9;
            r0.p = false;
            r0.d(r0.q);
            return;
        L9:
            throw new IllegalArgumentException();
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            a();
            androidx.core.view.b r0 = this.a.k;
            if (r0 == null) goto L6;
            r0.k(false);
            return;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> r1, View r2, int r3, long r4) {
            int r5 = ((f) r1.getAdapter()).getItemViewType(r3);
            if (r5 != 0) goto L5;
            this.a.a();
            ActivityChooserView r6 = this.a;
            if (r6.p == false) goto L15;
            if (r3 <= 0) goto L17;
            r6.a.b();
            throw null;
        L17:
            return;
        L15:
            r6.a.e();
            this.a.a.b();
            throw null;
        L5:
            if (r5 != 1) goto L8;
            this.a.d(Integer.MAX_VALUE);
            return;
        L8:
            throw new IllegalArgumentException();
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View r3) {
            ActivityChooserView r0 = this.a;
            if (r3 != r0.h) goto L9;
            if (r0.a.getCount() <= 0) goto L7;
            ActivityChooserView r4 = this.a;
            r4.p = true;
            r4.d(r4.q);
        L7:
            return true;
        L9:
            throw new IllegalArgumentException();
        }
    }

    public ActivityChooserView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ActivityChooserView(@NonNull Context r12, @Nullable AttributeSet r13, int r14) {
        super(r12, r13, r14);
        this.l = new a(this);
        this.m = new b(this);
        this.q = 4;
        TypedArray r2 = r12.obtainStyledAttributes(r13, new int[]{com.live.party.R.attr.expandActivityOverflowButtonDrawable, com.live.party.R.attr.initialActivityCount}, r14, 0);
        ViewCompat.v0(this, r12, new int[]{com.live.party.R.attr.expandActivityOverflowButtonDrawable, com.live.party.R.attr.initialActivityCount}, r13, r2, r14, 0);
        this.q = r2.getInt(1, 4);
        Drawable r15 = r2.getDrawable(0);
        r2.recycle();
        LayoutInflater.from(getContext()).inflate(com.live.party.R.layout.abc_activity_chooser_view, this, true);
        g r16 = new g(this);
        this.b = r16;
        View r0 = findViewById(com.live.party.R.id.activity_chooser_view_content);
        this.c = r0;
        this.d = r0.getBackground();
        FrameLayout r1 = (FrameLayout) findViewById(com.live.party.R.id.default_activity_button);
        this.h = r1;
        r1.setOnClickListener(r16);
        r1.setOnLongClickListener(r16);
        this.i = (ImageView) r1.findViewById(com.live.party.R.id.image);
        FrameLayout r3 = (FrameLayout) findViewById(com.live.party.R.id.expand_activities_button);
        r3.setOnClickListener(r16);
        r3.setAccessibilityDelegate(new c(this));
        r3.setOnTouchListener(new d(this, r3));
        this.f = r3;
        ImageView r17 = (ImageView) r3.findViewById(com.live.party.R.id.image);
        this.g = r17;
        r17.setImageDrawable(r15);
        f r18 = new f(this);
        this.a = r18;
        r18.registerDataSetObserver(new e(this));
        Resources r19 = r12.getResources();
        this.j = Math.max(r19.getDisplayMetrics().widthPixels / 2, r19.getDimensionPixelSize(com.live.party.R.dimen.abc_config_prefDialogWidth));
    }

    public boolean a() {
        if (b() == false) goto L9;
        getListPopupWindow().dismiss();
        ViewTreeObserver r0 = getViewTreeObserver();
        if (r0.isAlive() == false) goto L10;
        r0.removeGlobalOnLayoutListener(this.m);
        return true;
    L10:
        return true;
    L9:
        return true;
    }

    public boolean b() {
        return getListPopupWindow().isShowing();
    }

    public boolean c() {
        if (b() == false) goto L5;
    L9:
        return false;
    L5:
        if (this.r == false) goto L9;
        this.p = false;
        d(this.q);
        return true;
    }

    void d(int r2) {
        this.a.b();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    void e() {
        if (this.a.getCount() <= 0) goto L5;
        this.f.setEnabled(true);
    L6:
        int r0 = this.a.a();
        int r3 = this.a.d();
        if (r0 == 1) goto L12;
        if (r0 <= 1) goto L11;
        if (r3 > 0) goto L12;
    L11:
        this.h.setVisibility(8);
    L16:
        if (this.h.getVisibility() != 0) goto L18;
        View r1 = this.c;
        Drawable r2 = this.d;
    L19:
        r1.setBackgroundDrawable(r2);
        return;
    L18:
        r1 = this.c;
        r2 = null;
    L12:
        this.h.setVisibility(0);
        ResolveInfo r4 = this.a.c();
        PackageManager r5 = getContext().getPackageManager();
        this.i.setImageDrawable(r4.loadIcon(r5));
        if (this.s == 0) goto L16;
        CharSequence r6 = r4.loadLabel(r5);
        this.h.setContentDescription(getContext().getString(this.s, new Object[]{r6}));
        goto L16
    L5:
        this.f.setEnabled(false);
        goto L6
    }

    @RestrictTo
    public androidx.appcompat.widget.c getDataModel() {
        this.a.b();
        return null;
    }

    ListPopupWindow getListPopupWindow() {
        if (this.n != null) goto L6;
        ListPopupWindow r0 = new ListPopupWindow(getContext());
        this.n = r0;
        r0.m(this.a);
        this.n.B(this);
        this.n.I(true);
        this.n.K(this.b);
        this.n.J(this.b);
    L6:
        return this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.b();
        this.r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
        ViewTreeObserver r0 = getViewTreeObserver();
        if (r0.isAlive() == false) goto L6;
        r0.removeGlobalOnLayoutListener(this.m);
    L6:
        if (b() == false) goto L8;
        a();
    L8:
        this.r = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        this.c.layout(0, 0, r4 - r2, r5 - r3);
        if (b() == true) goto L6;
        a();
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        View r0 = this.c;
        if (this.h.getVisibility() == 0) goto L5;
        r4 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(r4), 1073741824);
    L5:
        measureChild(r0, r3, r4);
        setMeasuredDimension(r0.getMeasuredWidth(), r0.getMeasuredHeight());
    }

    @RestrictTo
    public void setActivityChooserModel(androidx.appcompat.widget.c r2) {
        this.a.f(r2);
        if (b() == false) goto L6;
        a();
        c();
        return;
    }

    public void setDefaultActionButtonContentDescription(int r1) {
        this.s = r1;
    }

    public void setExpandActivityOverflowButtonContentDescription(int r2) {
        String r3 = getContext().getString(r2);
        this.g.setContentDescription(r3);
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable r2) {
        this.g.setImageDrawable(r2);
    }

    public void setInitialActivityCount(int r1) {
        this.q = r1;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener r1) {
        this.o = r1;
    }

    @RestrictTo
    public void setProvider(androidx.core.view.b r1) {
        this.k = r1;
    }
}
