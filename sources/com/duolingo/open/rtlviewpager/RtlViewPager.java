package com.duolingo.open.rtlviewpager;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.os.m;
import androidx.core.os.n;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class RtlViewPager extends ViewPager {
    private int a;
    private HashMap<ViewPager.OnPageChangeListener, c> b;

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        private final int mLayoutDirection;
        private final Parcelable mViewPagerSavedState;

        static class a implements n<SavedState> {
            a() {
            }

            public SavedState a(Parcel r3, ClassLoader r4) {
                return new SavedState(r3, r4, null);
            }

            public SavedState[] b(int r1) {
                return new SavedState[r1];
            }

            @Override // androidx.core.os.n
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1, ClassLoader r2) {
                return a(r1, r2);
            }

            @Override // androidx.core.os.n
            public /* bridge */ /* synthetic */ SavedState[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = m.a(new a());
        }

        private SavedState(Parcel r1, ClassLoader r2) {
            if (r2 != null) goto L5;
            r2 = getClass().getClassLoader();
        L5:
            this.mViewPagerSavedState = r1.readParcelable(r2);
            this.mLayoutDirection = r1.readInt();
        }

        /* synthetic */ SavedState(Parcel r1, ClassLoader r2, a r3) {
            this(r1, r2);
        }

        private SavedState(Parcelable r1, int r2) {
            this.mViewPagerSavedState = r1;
            this.mLayoutDirection = r2;
        }

        /* synthetic */ SavedState(Parcelable r1, int r2, a r3) {
            this(r1, r2);
        }

        static /* synthetic */ int access$200(SavedState r0) {
            return r0.mLayoutDirection;
        }

        static /* synthetic */ Parcelable access$300(SavedState r0) {
            return r0.mViewPagerSavedState;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r2, int r3) {
            r2.writeParcelable(this.mViewPagerSavedState, r3);
            r2.writeInt(this.mLayoutDirection);
        }
    }

    static /* synthetic */ class a {
    }

    private class b extends com.duolingo.open.rtlviewpager.a {
        final /* synthetic */ RtlViewPager i;

        public b(@NonNull RtlViewPager r1, PagerAdapter r2) {
            this.i = r1;
            super(r2);
        }

        @Override // com.duolingo.open.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(View r2, int r3, Object r4) {
            if (RtlViewPager.c(this.i) == false) goto L5;
            r3 = (getCount() - r3) - 1;
        L5:
            super.destroyItem(r2, r3, r4);
        }

        @Override // com.duolingo.open.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup r2, int r3, Object r4) {
            if (RtlViewPager.c(this.i) == false) goto L5;
            r3 = (getCount() - r3) - 1;
        L5:
            super.destroyItem(r2, r3, r4);
        }

        @Override // com.duolingo.open.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object r3) {
            int r4 = super.getItemPosition(r3);
            if (RtlViewPager.c(this.i) == true) goto L5;
            return r4;
        L5:
            if (r4 == (-1)) goto L9;
            if (r4 == (-2)) goto L9;
            return (getCount() - r4) - 1;
        L9:
            return -2;
        }

        @Override // com.duolingo.open.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int r2) {
            if (RtlViewPager.c(this.i) == false) goto L6;
            r2 = (getCount() - r2) - 1;
        L6:
            return super.getPageTitle(r2);
        }

        @Override // com.duolingo.open.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public float getPageWidth(int r2) {
            if (RtlViewPager.c(this.i) == false) goto L6;
            r2 = (getCount() - r2) - 1;
        L6:
            return super.getPageWidth(r2);
        }

        @Override // com.duolingo.open.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(View r2, int r3) {
            if (RtlViewPager.c(this.i) == false) goto L6;
            r3 = (getCount() - r3) - 1;
        L6:
            return super.instantiateItem(r2, r3);
        }

        @Override // com.duolingo.open.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup r2, int r3) {
            if (RtlViewPager.c(this.i) == false) goto L6;
            r3 = (getCount() - r3) - 1;
        L6:
            return super.instantiateItem(r2, r3);
        }

        @Override // com.duolingo.open.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(View r2, int r3, Object r4) {
            if (RtlViewPager.c(this.i) == false) goto L5;
            r3 = (getCount() - r3) - 1;
        L5:
            super.setPrimaryItem(r2, r3, r4);
        }

        @Override // com.duolingo.open.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(ViewGroup r2, int r3, Object r4) {
            if (RtlViewPager.c(this.i) == false) goto L5;
            r3 = (getCount() - r3) - 1;
        L5:
            super.setPrimaryItem(r2, r3, r4);
        }
    }

    private class c implements ViewPager.OnPageChangeListener {
        private final ViewPager.OnPageChangeListener a;
        final /* synthetic */ RtlViewPager b;

        public c(RtlViewPager r1, ViewPager.OnPageChangeListener r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r2) {
            this.a.onPageScrollStateChanged(r2);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r5, float r6, int r7) {
            int r0 = this.b.getWidth();
            PagerAdapter r1 = RtlViewPager.b(this.b);
            if (RtlViewPager.c(this.b) == false) goto L10;
            if (r1 == null) goto L10;
            int r8 = r1.getCount();
            float r2 = r0;
            int r3 = ((int) ((1.0f - r1.getPageWidth(r5)) * r2)) + r7;
        L6:
            if (r5 >= r8) goto L9;
            if (r3 <= 0) goto L9;
            r5 = r5 + 1;
            r3 = r3 - ((int) (r1.getPageWidth(r5) * r2));
        L9:
            r5 = (r8 - r5) - 1;
            r7 = -r3;
            r6 = r7 / (r2 * r1.getPageWidth(r5));
        L10:
            this.a.onPageScrolled(r5, r6, r7);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            PagerAdapter r0 = RtlViewPager.d(this.b);
            if (RtlViewPager.c(this.b) == false) goto L6;
            if (r0 == null) goto L6;
            r3 = (r0.getCount() - r3) - 1;
        L6:
            this.a.onPageSelected(r3);
        }
    }

    public RtlViewPager(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.b = new HashMap();
    }

    static /* synthetic */ PagerAdapter b(RtlViewPager r0) {
        return super.getAdapter();
    }

    static /* synthetic */ boolean c(RtlViewPager r0) {
        return r0.e();
    }

    static /* synthetic */ PagerAdapter d(RtlViewPager r0) {
        return super.getAdapter();
    }

    private boolean e() {
        if (this.a == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void addOnPageChangeListener(ViewPager.OnPageChangeListener r3) {
        c r0 = new c(this, r3);
        this.b.put(r3, r0);
        super.addOnPageChangeListener(r0);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void clearOnPageChangeListeners() {
        super.clearOnPageChangeListeners();
        this.b.clear();
    }

    @Override // androidx.viewpager.widget.ViewPager
    public PagerAdapter getAdapter() {
        b r0 = (b) super.getAdapter();
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.b();
    }

    @Override // androidx.viewpager.widget.ViewPager
    public int getCurrentItem() {
        int r0 = super.getCurrentItem();
        PagerAdapter r1 = super.getAdapter();
        if (r1 != null) goto L5;
        return r0;
    L5:
        if (e() == true) goto L7;
        return r0;
    L7:
        return (r1.getCount() - r0) - 1;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    protected void onMeasure(int r5, int r6) {
        if (View.MeasureSpec.getMode(r6) != 0) goto L12;
        int r0 = 0;
        int r1 = 0;
    L6:
        if (r0 >= getChildCount()) goto L11;
        View r2 = getChildAt(r0);
        r2.measure(r5, View.MeasureSpec.makeMeasureSpec(0, 0));
        int r3 = r2.getMeasuredHeight();
        if (r3 <= r1) goto L10;
        r1 = r3;
    L10:
        r0 = r0 + 1;
        goto L6
    L11:
        r6 = View.MeasureSpec.makeMeasureSpec(r1, 1073741824);
    L12:
        super.onMeasure(r5, r6);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r2);
        return;
    L6:
        SavedState r3 = (SavedState) r2;
        this.a = SavedState.access$200(r3);
        super.onRestoreInstanceState(SavedState.access$300(r3));
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int r3) {
        super.onRtlPropertiesChanged(r3);
        int r0 = 0;
        int r1 = 1;
        if (r3 == 1) goto L7;
        r1 = 0;
    L7:
        if (r1 == this.a) goto L15;
        PagerAdapter r4 = super.getAdapter();
        if (r4 == null) goto L11;
        r0 = getCurrentItem();
    L11:
        this.a = r1;
        if (r4 == null) goto L16;
        r4.notifyDataSetChanged();
        setCurrentItem(r0);
        return;
    L16:
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.a, null);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void removeOnPageChangeListener(ViewPager.OnPageChangeListener r2) {
        c r3 = this.b.remove(r2);
        if (r3 == null) goto L6;
        super.removeOnPageChangeListener(r3);
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(PagerAdapter r2) {
        if (r2 == null) goto L4;
        r2 = new b(this, r2);
    L4:
        super.setAdapter(r2);
        setCurrentItem(0);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int r3) {
        PagerAdapter r0 = super.getAdapter();
        if (r0 != null) goto L5;
    L7:
        super.setCurrentItem(r3);
        return;
    L5:
        if (e() == false) goto L7;
        r3 = (r0.getCount() - r3) - 1;
        goto L7
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int r3, boolean r4) {
        PagerAdapter r0 = super.getAdapter();
        if (r0 != null) goto L5;
    L7:
        super.setCurrentItem(r3, r4);
        return;
    L5:
        if (e() == false) goto L7;
        r3 = (r0.getCount() - r3) - 1;
        goto L7
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener r2) {
        super.setOnPageChangeListener(new c(this, r2));
    }
}
