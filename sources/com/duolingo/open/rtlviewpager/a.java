package com.duolingo.open.rtlviewpager;

import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public class a extends PagerAdapter {

    @NonNull
    private final PagerAdapter h;

    /* JADX INFO: renamed from: com.duolingo.open.rtlviewpager.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0261a {
    }

    private static class b extends DataSetObserver {
        final a a;

        private b(a r1) {
            this.a = r1;
        }

        /* synthetic */ b(a r1, C0261a r2) {
            this(r1);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a r0 = this.a;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            onChanged();
        }
    }

    public a(@NonNull PagerAdapter r3) {
        this.h = r3;
        r3.registerDataSetObserver(new b(this, null));
    }

    @NonNull
    public PagerAdapter b() {
        return this.h;
    }

    void c() {
        super.notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public void destroyItem(View r2, int r3, Object r4) {
        this.h.destroyItem(r2, r3, r4);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup r2, int r3, Object r4) {
        this.h.destroyItem(r2, r3, r4);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public void finishUpdate(View r2) {
        this.h.finishUpdate(r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void finishUpdate(ViewGroup r2) {
        this.h.finishUpdate(r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.getCount();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object r2) {
        return this.h.getItemPosition(r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int r2) {
        return this.h.getPageTitle(r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public float getPageWidth(int r2) {
        return this.h.getPageWidth(r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public Object instantiateItem(View r2, int r3) {
        return this.h.instantiateItem(r2, r3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup r2, int r3) {
        return this.h.instantiateItem(r2, r3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View r2, Object r3) {
        return this.h.isViewFromObject(r2, r3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void notifyDataSetChanged() {
        this.h.notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void registerDataSetObserver(DataSetObserver r2) {
        this.h.registerDataSetObserver(r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void restoreState(Parcelable r2, ClassLoader r3) {
        this.h.restoreState(r2, r3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Parcelable saveState() {
        return this.h.saveState();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public void setPrimaryItem(View r2, int r3, Object r4) {
        this.h.setPrimaryItem(r2, r3, r4);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup r2, int r3, Object r4) {
        this.h.setPrimaryItem(r2, r3, r4);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public void startUpdate(View r2) {
        this.h.startUpdate(r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void startUpdate(ViewGroup r2) {
        this.h.startUpdate(r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void unregisterDataSetObserver(DataSetObserver r2) {
        this.h.unregisterDataSetObserver(r2);
    }
}
