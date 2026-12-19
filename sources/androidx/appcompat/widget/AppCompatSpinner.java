package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatSpinner extends Spinner {
    private static final int[] j = null;
    private final androidx.appcompat.widget.d a;
    private final Context b;
    private o1 c;
    private SpinnerAdapter d;
    private final boolean f;
    private f g;
    int h;
    final Rect i;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        boolean mShowDropdown;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r2) {
                return new SavedState(r2);
            }

            public SavedState[] b(int r1) {
                return new SavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        SavedState(Parcel r1) {
            super(r1);
            if (r1.readByte() == 0) goto L5;
            boolean r2 = true;
        L6:
            this.mShowDropdown = r2;
            return;
        L5:
            r2 = false;
            goto L6
        }

        SavedState(Parcelable r1) {
            super(r1);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeByte(this.mShowDropdown ? 1 : 0);
        }
    }

    class a extends o1 {
        final /* synthetic */ e k;
        final /* synthetic */ AppCompatSpinner l;

        a(AppCompatSpinner r1, View r2, e r3) {
            this.l = r1;
            this.k = r3;
            super(r2);
        }

        @Override // androidx.appcompat.widget.o1
        public androidx.appcompat.view.menu.o b() {
            return this.k;
        }

        @Override // androidx.appcompat.widget.o1
        @SuppressLint({"SyntheticAccessor"})
        public boolean c() {
            if (this.l.getInternalPopup().isShowing() == true) goto L7;
            this.l.b();
            return true;
        L7:
            return true;
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ AppCompatSpinner a;

        b(AppCompatSpinner r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.a.getInternalPopup().isShowing() == true) goto L5;
            this.a.b();
        L5:
            ViewTreeObserver r0 = this.a.getViewTreeObserver();
            if (r0 == null) goto L9;
            r0.removeOnGlobalLayoutListener(this);
            return;
        }
    }

    @VisibleForTesting
    class c implements f, DialogInterface.OnClickListener {

        @VisibleForTesting
        androidx.appcompat.app.b a;
        private ListAdapter b;
        private CharSequence c;
        final /* synthetic */ AppCompatSpinner d;

        c(AppCompatSpinner r1) {
            this.d = r1;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public Drawable c() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public void d(int r2) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public void dismiss() {
            androidx.appcompat.app.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.dismiss();
            this.a = null;
            return;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public void e(int r2) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public void f(int r4, int r5) {
            if (this.b != null) goto L5;
            return;
        L5:
            androidx.appcompat.app.b.a r0 = new androidx.appcompat.app.b.a(this.d.getPopupContext());
            CharSequence r1 = this.c;
            if (r1 == null) goto L8;
            r0.setTitle(r1);
        L8:
            androidx.appcompat.app.b r2 = r0.setSingleChoiceItems(this.b, this.d.getSelectedItemPosition(), this).create();
            this.a = r2;
            ListView r3 = r2.b();
            r3.setTextDirection(r4);
            r3.setTextAlignment(r5);
            this.a.show();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public int g() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public int i() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public boolean isShowing() {
            androidx.appcompat.app.b r0 = this.a;
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.isShowing();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public void j(int r2) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public CharSequence k() {
            return this.c;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public void l(CharSequence r1) {
            this.c = r1;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public void m(ListAdapter r1) {
            this.b = r1;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r4, int r5) {
            this.d.setSelection(r5);
            if (this.d.getOnItemClickListener() == null) goto L5;
            this.d.performItemClick(null, r5, this.b.getItemId(r5));
        L5:
            dismiss();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public void setBackgroundDrawable(Drawable r2) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }
    }

    private static class d implements ListAdapter, SpinnerAdapter {
        private SpinnerAdapter a;
        private ListAdapter b;

        public d(@Nullable SpinnerAdapter r3, @Nullable Resources.Theme r4) {
            this.a = r3;
            if ((r3 instanceof ListAdapter) == false) goto L5;
            this.b = (ListAdapter) r3;
        L5:
            if (r4 != null) goto L7;
            return;
        L7:
            if (Build.VERSION.SDK_INT < 23) goto L14;
            if ((r3 instanceof ThemedSpinnerAdapter) == false) goto L14;
            ThemedSpinnerAdapter r5 = (ThemedSpinnerAdapter) r3;
            if (h0.a(r5) == r4) goto L20;
            i0.a(r5, r4);
            return;
        L20:
            return;
        L14:
            if ((r3 instanceof d2) == false) goto L22;
            d2 r6 = (d2) r3;
            if (r6.getDropDownViewTheme() != null) goto L23;
            r6.setDropDownViewTheme(r4);
            return;
        L23:
            return;
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter r0 = this.b;
            if (r0 != null) goto L5;
            return true;
        L5:
            return r0.areAllItemsEnabled();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter r0 = this.a;
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int r2, View r3, ViewGroup r4) {
            SpinnerAdapter r0 = this.a;
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.getDropDownView(r2, r3, r4);
        }

        @Override // android.widget.Adapter
        public Object getItem(int r2) {
            SpinnerAdapter r0 = this.a;
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.getItem(r2);
        }

        @Override // android.widget.Adapter
        public long getItemId(int r3) {
            SpinnerAdapter r0 = this.a;
            if (r0 != null) goto L6;
            return -1;
        L6:
            return r0.getItemId(r3);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int r1) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int r1, View r2, ViewGroup r3) {
            return getDropDownView(r1, r2, r3);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter r0 = this.a;
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.hasStableIds() == false) goto L7;
            return true;
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            if (getCount() != 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int r2) {
            ListAdapter r0 = this.b;
            if (r0 != null) goto L5;
            return true;
        L5:
            return r0.isEnabled(r2);
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver r2) {
            SpinnerAdapter r0 = this.a;
            if (r0 == null) goto L6;
            r0.registerDataSetObserver(r2);
            return;
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver r2) {
            SpinnerAdapter r0 = this.a;
            if (r0 == null) goto L6;
            r0.unregisterDataSetObserver(r2);
            return;
        }
    }

    @VisibleForTesting
    class e extends ListPopupWindow implements f {
        private CharSequence K;
        ListAdapter L;
        private final Rect M;
        private int N;
        final /* synthetic */ AppCompatSpinner O;

        class a implements AdapterView.OnItemClickListener {
            final /* synthetic */ AppCompatSpinner a;
            final /* synthetic */ e b;

            a(e r1, AppCompatSpinner r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> r3, View r4, int r5, long r6) {
                this.b.O.setSelection(r5);
                if (this.b.O.getOnItemClickListener() == null) goto L5;
                e r7 = this.b;
                r7.O.performItemClick(r4, r5, r7.L.getItemId(r5));
            L5:
                this.b.dismiss();
            }
        }

        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            final /* synthetic */ e a;

            b(e r1) {
                this.a = r1;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                e r0 = this.a;
                if (r0.T(r0.O) == true) goto L5;
                this.a.dismiss();
                return;
            L5:
                this.a.R();
                e.Q(this.a);
            }
        }

        class c implements PopupWindow.OnDismissListener {
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener a;
            final /* synthetic */ e b;

            c(e r1, ViewTreeObserver.OnGlobalLayoutListener r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver r0 = this.b.O.getViewTreeObserver();
                if (r0 == null) goto L6;
                r0.removeGlobalOnLayoutListener(this.a);
                return;
            }
        }

        public e(AppCompatSpinner r1, Context r2, AttributeSet r3, int r4) {
            this.O = r1;
            super(r2, r3, r4);
            this.M = new Rect();
            B(r1);
            I(true);
            N(0);
            K(new a(this, r1));
        }

        static /* synthetic */ void Q(e r0) {
            super.show();
        }

        void R() {
            Drawable r0 = c();
            int r1 = 0;
            if (r0 == null) goto L9;
            r0.getPadding(this.O.i);
            if (p2.b(this.O) == false) goto L7;
            int r2 = this.O.i.right;
        L8:
            r1 = r2;
        L10:
            int r3 = this.O.getPaddingLeft();
            int r4 = this.O.getPaddingRight();
            int r5 = this.O.getWidth();
            AppCompatSpinner r6 = this.O;
            int r7 = r6.h;
            if (r7 != (-2)) goto L17;
            int r8 = r6.a((SpinnerAdapter) this.L, c());
            int r9 = this.O.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect r10 = this.O.i;
            int r11 = (r9 - r10.left) - r10.right;
            if (r8 <= r11) goto L15;
            r8 = r11;
        L15:
            int r12 = Math.max(r8, (r5 - r3) - r4);
        L19:
            D(r12);
        L22:
            if (p2.b(this.O) == false) goto L24;
            int r13 = r1 + (((r5 - r4) - x()) - S());
        L25:
            j(r13);
            return;
        L24:
            r13 = r1 + (r3 + S());
            goto L25
        L17:
            if (r7 != (-1)) goto L20;
            r12 = (r5 - r3) - r4;
            goto L19
        L20:
            D(r7);
            goto L22
        L7:
            r2 = -this.O.i.left;
            goto L8
        L9:
            Rect r14 = this.O.i;
            r14.right = 0;
            r14.left = 0;
            goto L10
        }

        public int S() {
            return this.N;
        }

        boolean T(View r2) {
            if (ViewCompat.a0(r2) == true) goto L5;
        L7:
            return false;
        L5:
            if (r2.getGlobalVisibleRect(this.M) == false) goto L7;
            return true;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public void e(int r1) {
            this.N = r1;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public void f(int r4, int r5) {
            boolean r0 = isShowing();
            R();
            H(2);
            super.show();
            ListView r1 = a();
            r1.setChoiceMode(1);
            r1.setTextDirection(r4);
            r1.setTextAlignment(r5);
            O(this.O.getSelectedItemPosition());
            if (r0 == false) goto L5;
            return;
        L5:
            ViewTreeObserver r6 = this.O.getViewTreeObserver();
            if (r6 == null) goto L9;
            b r7 = new b(this);
            r6.addOnGlobalLayoutListener(r7);
            J(new c(this, r7));
            return;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public CharSequence k() {
            return this.K;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.f
        public void l(CharSequence r1) {
            this.K = r1;
        }

        @Override // androidx.appcompat.widget.ListPopupWindow, androidx.appcompat.widget.AppCompatSpinner.f
        public void m(ListAdapter r1) {
            super.m(r1);
            this.L = r1;
        }
    }

    @VisibleForTesting
    interface f {
        Drawable c();

        void d(int r1);

        void dismiss();

        void e(int r1);

        void f(int r1, int r2);

        int g();

        int i();

        boolean isShowing();

        void j(int r1);

        CharSequence k();

        void l(CharSequence r1);

        void m(ListAdapter r1);

        void setBackgroundDrawable(Drawable r1);
    }

    static {
        j = new int[]{R.attr.spinnerMode};
    }

    public AppCompatSpinner(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, com.live.party.R.attr.spinnerStyle);
    }

    public AppCompatSpinner(@NonNull Context r2, @Nullable AttributeSet r3, int r4) {
        this(r2, r3, r4, -1);
    }

    public AppCompatSpinner(@NonNull Context r7, @Nullable AttributeSet r8, int r9, int r10) {
        this(r7, r8, r9, r10, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.view.View, androidx.appcompat.widget.AppCompatSpinner] */
    public AppCompatSpinner(@NonNull Context r8, @Nullable AttributeSet r9, int r10, int r11, Resources.Theme r12) {
        super(r8, r9, r10);
        this.i = new Rect();
        c2.a(this, getContext());
        h2 r1 = h2.v(r8, r9, new int[]{R.attr.entries, R.attr.popupBackground, R.attr.prompt, R.attr.dropDownWidth, com.live.party.R.attr.popupTheme}, r10, 0);
        this.a = new androidx.appcompat.widget.d(this);
        if (r12 == null) goto L6;
        androidx.appcompat.view.d r3 = new androidx.appcompat.view.d(r8, r12);
    L5:
        this.b = r3;
    L10:
        ?? r13 = -1;
        ?? r4 = 0;
        if (r11 != (-1)) goto L32;
        TypedArray r14 = r8.obtainStyledAttributes(r9, j, r10, 0);     // Catch: Throwable -> L19 Exception -> L21
        boolean r5 = r14.hasValue(0);     // Catch: Exception -> L17 Throwable -> L26
        r13 = r14;
        if (r5 == false) goto L16;
        r11 = r14.getInt(0, 0);     // Catch: Exception -> L17 Throwable -> L26
        r13 = r14;
    L16:
        r13.recycle();
    L17:
        e = e;
    L23:
        Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);     // Catch: Throwable -> L26
        r13 = r14;
        if (r14 == null) goto L32;
    L21:
        e = e;
        r14 = null;
    L19:
        th = th;
    L28:
        if (r4 == 0) goto L30;
        r4.recycle();
    L30:
        throw th;
    L32:
        if (r11 == 0) goto L36;
        if (r11 != 1) goto L37;
        e r15 = new e(this, this.b, r9, r10);
        h2 r0 = h2.v(this.b, r9, new int[]{R.attr.entries, R.attr.popupBackground, R.attr.prompt, R.attr.dropDownWidth, com.live.party.R.attr.popupTheme}, r10, 0);
        this.h = r0.m(3, -2);
        r15.setBackgroundDrawable(r0.g(1));
        r15.l(r1.o(2));
        r0.w();
        this.g = r15;
        this.c = new a(this, this, r15);
    L37:
        CharSequence[] r16 = r1.q(0);
        if (r16 == null) goto L40;
        ArrayAdapter r17 = new ArrayAdapter(r8, R.layout.simple_spinner_item, r16);
        r17.setDropDownViewResource(com.live.party.R.layout.support_simple_spinner_dropdown_item);
        setAdapter(r17);
    L40:
        r1.w();
        this.f = true;
        SpinnerAdapter r18 = this.d;
        if (r18 == null) goto L43;
        setAdapter(r18);
        this.d = null;
    L43:
        this.a.e(r9, r10);
        return;
    L36:
        c r19 = new c(this);
        this.g = r19;
        r19.l(r1.o(2));
    L26:
        th = th;
        r4 = r13;
        goto L28
    L6:
        int r110 = r1.n(4, 0);
        if (r110 == 0) goto L9;
        r3 = new androidx.appcompat.view.d(r8, r110);
        goto L5
    L9:
        this.b = r8;
        goto L10
    }

    int a(SpinnerAdapter r11, Drawable r12) {
        int r0 = 0;
        if (r11 != null) goto L5;
        return 0;
    L5:
        int r1 = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int r2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int r3 = Math.max(0, getSelectedItemPosition());
        int r4 = Math.min(r11.getCount(), r3 + 15);
        int r6 = Math.max(0, r3 - (15 - (r4 - r3)));
        View r7 = null;
        int r5 = 0;
    L6:
        if (r6 >= r4) goto L14;
        int r8 = r11.getItemViewType(r6);
        if (r8 == r0) goto L10;
        r7 = null;
        r0 = r8;
    L10:
        r7 = r11.getView(r6, r7, this);
        if (r7.getLayoutParams() != null) goto L13;
        r7.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    L13:
        r7.measure(r1, r2);
        r5 = Math.max(r5, r7.getMeasuredWidth());
        r6 = r6 + 1;
        goto L6
    L14:
        if (r12 == null) goto L20;
        r12.getPadding(this.i);
        Rect r13 = this.i;
        return r5 + (r13.left + r13.right);
    L20:
        return r5;
    }

    void b() {
        this.g.f(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        f r0 = this.g;
        if (r0 == null) goto L7;
        return r0.i();
    L7:
        return super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        f r0 = this.g;
        if (r0 == null) goto L7;
        return r0.g();
    L7:
        return super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.g == null) goto L7;
        return this.h;
    L7:
        return super.getDropDownWidth();
    }

    @VisibleForTesting
    final f getInternalPopup() {
        return this.g;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        f r0 = this.g;
        if (r0 == null) goto L7;
        return r0.c();
    L7:
        return super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        f r0 = this.g;
        if (r0 == null) goto L6;
        return r0.k();
    L6:
        return super.getPrompt();
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.d r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.c();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.d r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.d();
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowing() == false) goto L9;
        this.g.dismiss();
        return;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
        if (this.g != null) goto L5;
        return;
    L5:
        if (View.MeasureSpec.getMode(r3) != Integer.MIN_VALUE) goto L9;
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(r3)), getMeasuredHeight());
        return;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable r2) {
        SavedState r3 = (SavedState) r2;
        super.onRestoreInstanceState(r3.getSuperState());
        if (r3.mShowDropdown == false) goto L8;
        ViewTreeObserver r4 = getViewTreeObserver();
        if (r4 == null) goto L9;
        r4.addOnGlobalLayoutListener(new b(this));
        return;
    L9:
        return;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState r0 = new SavedState(super.onSaveInstanceState());
        f r1 = this.g;
        if (r1 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        r0.mShowDropdown = r2;
        return r0;
    L5:
        if (r1.isShowing() == false) goto L7;
        r2 = true;
        goto L8
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent r2) {
        o1 r0 = this.c;
        if (r0 == null) goto L9;
        if (r0.onTouch(this, r2) == false) goto L9;
        return true;
    L9:
        return super.onTouchEvent(r2);
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        f r0 = this.g;
        if (r0 == null) goto L10;
        if (r0.isShowing() == true) goto L11;
        b();
        return true;
    L11:
        return true;
    L10:
        return super.performClick();
    }

    @Override // android.widget.AdapterView
    public /* bridge */ /* synthetic */ void setAdapter(Adapter r1) {
        setAdapter((SpinnerAdapter) r1);
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner
    public void setAdapter(SpinnerAdapter r4) {
        if (this.f == true) goto L6;
        this.d = r4;
        return;
    L6:
        super.setAdapter(r4);
        if (this.g == null) goto L13;
        Context r0 = this.b;
        if (r0 != null) goto L11;
        r0 = getContext();
    L11:
        this.g.m(new d(r4, r0.getTheme()));
        return;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable r2) {
        super.setBackgroundDrawable(r2);
        androidx.appcompat.widget.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int r2) {
        super.setBackgroundResource(r2);
        androidx.appcompat.widget.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.g(r2);
        return;
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int r2) {
        f r0 = this.g;
        if (r0 == null) goto L5;
        r0.e(r2);
        this.g.j(r2);
        return;
    L5:
        super.setDropDownHorizontalOffset(r2);
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int r2) {
        f r0 = this.g;
        if (r0 == null) goto L5;
        r0.d(r2);
        return;
    L5:
        super.setDropDownVerticalOffset(r2);
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int r2) {
        if (this.g == null) goto L5;
        this.h = r2;
        return;
    L5:
        super.setDropDownWidth(r2);
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable r2) {
        f r0 = this.g;
        if (r0 == null) goto L5;
        r0.setBackgroundDrawable(r2);
        return;
    L5:
        super.setPopupBackgroundDrawable(r2);
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(@DrawableRes int r2) {
        setPopupBackgroundDrawable(androidx.appcompat.content.res.a.b(getPopupContext(), r2));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence r2) {
        f r0 = this.g;
        if (r0 == null) goto L5;
        r0.l(r2);
        return;
    L5:
        super.setPrompt(r2);
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList r2) {
        androidx.appcompat.widget.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.i(r2);
        return;
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode r2) {
        androidx.appcompat.widget.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.j(r2);
        return;
    }
}
