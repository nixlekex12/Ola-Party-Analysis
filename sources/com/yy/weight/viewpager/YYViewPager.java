package com.yy.weight.viewpager;

import android.content.Context;
import android.database.DataSetObserver;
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
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class YYViewPager extends ViewPagerFixed {
    private int i;
    private HashMap<ViewPager.OnPageChangeListener, b> j;

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        private final int mLayoutDirection;
        private final Parcelable mViewPagerSavedState;

        class a implements n<SavedState> {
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

        /* synthetic */ SavedState(Parcel r1, ClassLoader r2, c r3) {
            this(r1, r2);
        }

        private SavedState(Parcelable r1, int r2) {
            this.mViewPagerSavedState = r1;
            this.mLayoutDirection = r2;
        }

        /* synthetic */ SavedState(Parcelable r1, int r2, c r3) {
            this(r1, r2);
        }

        static /* bridge */ /* synthetic */ int a(SavedState r0) {
            return r0.mLayoutDirection;
        }

        static /* bridge */ /* synthetic */ Parcelable b(SavedState r0) {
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

    public class a extends com.yy.weight.viewpager.b {
        private int i;
        private Object j;
        final /* synthetic */ YYViewPager k;

        public a(@NonNull YYViewPager r1, PagerAdapter r2) {
            this.k = r1;
            super(r2);
            this.i = -1;
        }

        @Override // com.yy.weight.viewpager.b
        @NonNull
        public /* bridge */ /* synthetic */ PagerAdapter b() {
            return super.b();
        }

        public Object d() {
            return this.j;
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(View r2, int r3, Object r4) {
            if (YYViewPager.m(this.k) == false) goto L5;
            r3 = (getCount() - r3) - 1;
        L5:
            super.destroyItem(r2, r3, r4);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup r2, int r3, Object r4) {
            if (YYViewPager.m(this.k) == false) goto L5;
            r3 = (getCount() - r3) - 1;
        L5:
            super.destroyItem(r2, r3, r4);
        }

        public int e() {
            return this.i;
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        @Deprecated
        public /* bridge */ /* synthetic */ void finishUpdate(View r1) {
            super.finishUpdate(r1);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public /* bridge */ /* synthetic */ void finishUpdate(ViewGroup r1) {
            super.finishUpdate(r1);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public /* bridge */ /* synthetic */ int getCount() {
            return super.getCount();
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object r3) {
            int r4 = super.getItemPosition(r3);
            if (YYViewPager.m(this.k) == true) goto L5;
            return r4;
        L5:
            if (r4 == (-1)) goto L9;
            if (r4 == (-2)) goto L9;
            return (getCount() - r4) - 1;
        L9:
            return -2;
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int r2) {
            if (YYViewPager.m(this.k) == false) goto L6;
            r2 = (getCount() - r2) - 1;
        L6:
            return super.getPageTitle(r2);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public float getPageWidth(int r2) {
            if (YYViewPager.m(this.k) == false) goto L6;
            r2 = (getCount() - r2) - 1;
        L6:
            return super.getPageWidth(r2);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(View r2, int r3) {
            if (YYViewPager.m(this.k) == false) goto L6;
            r3 = (getCount() - r3) - 1;
        L6:
            return super.instantiateItem(r2, r3);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup r2, int r3) {
            if (YYViewPager.m(this.k) == false) goto L6;
            r3 = (getCount() - r3) - 1;
        L6:
            return super.instantiateItem(r2, r3);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public /* bridge */ /* synthetic */ boolean isViewFromObject(View r1, Object r2) {
            return super.isViewFromObject(r1, r2);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public void notifyDataSetChanged() {
            super.notifyDataSetChanged();
            if (g.f == true) goto L5;
            return;
        L5:
            if (u.O() == false) goto L8;
            return;
        L8:
            throw new IllegalThreadStateException("请检查为什么在子线程更新数据");
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public /* bridge */ /* synthetic */ void registerDataSetObserver(DataSetObserver r1) {
            super.registerDataSetObserver(r1);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public /* bridge */ /* synthetic */ void restoreState(Parcelable r1, ClassLoader r2) {
            super.restoreState(r1, r2);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public /* bridge */ /* synthetic */ Parcelable saveState() {
            return super.saveState();
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(View r2, int r3, Object r4) {
            if (YYViewPager.m(this.k) == false) goto L5;
            r3 = (getCount() - r3) - 1;
        L5:
            super.setPrimaryItem(r2, r3, r4);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(ViewGroup r5, int r6, Object r7) {
            if (YYViewPager.m(this.k) == false) goto L5;
            r6 = (getCount() - r6) - 1;
        L5:
            this.j = r7;
            this.i = r6;
            if (SystemUtils.w() == false) goto L8;
            com.yy.base.logger.m.l("ViewPagerFixed", "setPrimaryItem pos:%d, object:%s", new Object[]{Integer.valueOf(this.i), r7});
        L8:
            super.setPrimaryItem(r5, r6, r7);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        @Deprecated
        public /* bridge */ /* synthetic */ void startUpdate(View r1) {
            super.startUpdate(r1);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public /* bridge */ /* synthetic */ void startUpdate(ViewGroup r1) {
            super.startUpdate(r1);
        }

        @Override // com.yy.weight.viewpager.b, androidx.viewpager.widget.PagerAdapter
        public /* bridge */ /* synthetic */ void unregisterDataSetObserver(DataSetObserver r1) {
            super.unregisterDataSetObserver(r1);
        }
    }

    private class b implements ViewPager.OnPageChangeListener {
        private final ViewPager.OnPageChangeListener a;
        final /* synthetic */ YYViewPager b;

        public b(YYViewPager r1, ViewPager.OnPageChangeListener r2) {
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
            PagerAdapter r1 = YYViewPager.n(this.b);
            if (YYViewPager.m(this.b) == false) goto L10;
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
            PagerAdapter r0 = YYViewPager.o(this.b);
            if (YYViewPager.m(this.b) == false) goto L6;
            if (r0 == null) goto L6;
            r3 = (r0.getCount() - r3) - 1;
        L6:
            this.a.onPageSelected(r3);
        }
    }

    public YYViewPager(Context r1) {
        super(r1);
        this.j = new HashMap();
    }

    public YYViewPager(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.j = new HashMap();
    }

    static /* bridge */ /* synthetic */ boolean m(YYViewPager r0) {
        return r0.p();
    }

    static /* synthetic */ PagerAdapter n(YYViewPager r0) {
        return super.getAdapter();
    }

    static /* synthetic */ PagerAdapter o(YYViewPager r0) {
        return super.getAdapter();
    }

    private boolean p() {
        if (this.i == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void addOnPageChangeListener(ViewPager.OnPageChangeListener r3) {
        b r0 = new b(this, r3);
        this.j.put(r3, r0);
        super.addOnPageChangeListener(r0);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void clearOnPageChangeListeners() {
        super.clearOnPageChangeListeners();
        this.j.clear();
    }

    @Override // androidx.viewpager.widget.ViewPager
    public PagerAdapter getAdapter() {
        a r0 = (a) super.getAdapter();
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
        if (p() == true) goto L7;
        return r0;
    L7:
        return (r1.getCount() - r0) - 1;
    }

    @Override // com.yy.weight.viewpager.ViewPagerFixed, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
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
        this.i = SavedState.a(r3);
        super.onRestoreInstanceState(SavedState.b(r3));
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int r3) {
        super.onRtlPropertiesChanged(r3);
        int r0 = 0;
        int r1 = 1;
        if (r3 == 1) goto L7;
        r1 = 0;
    L7:
        if (r1 == this.i) goto L15;
        PagerAdapter r4 = super.getAdapter();
        if (r4 == null) goto L11;
        r0 = getCurrentItem();
    L11:
        this.i = r1;
        if (r4 == null) goto L16;
        r4.notifyDataSetChanged();
        setCurrentItem(r0);
        return;
    L16:
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.i, null);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void removeOnPageChangeListener(ViewPager.OnPageChangeListener r2) {
        b r3 = this.j.remove(r2);
        if (r3 == null) goto L6;
        super.removeOnPageChangeListener(r3);
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(PagerAdapter r2) {
        if (r2 != null) goto L4;
        super.setAdapter(null);
    L7:
        setCurrentItem(0);
        return;
    L4:
        if (isInEditMode() == true) goto L7;
        super.setAdapter(new a(this, r2));
        goto L7
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int r3) {
        PagerAdapter r0 = super.getAdapter();
        if (r0 != null) goto L5;
    L7:
        super.setCurrentItem(r3);
        return;
    L5:
        if (p() == false) goto L7;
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
        if (p() == false) goto L7;
        r3 = (r0.getCount() - r3) - 1;
        goto L7
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener r2) {
        super.setOnPageChangeListener(new b(this, r2));
    }
}
