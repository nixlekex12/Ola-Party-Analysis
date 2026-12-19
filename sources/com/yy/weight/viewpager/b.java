package com.yy.weight.viewpager;

import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.g;
import com.yy.base.logger.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class b extends PagerAdapter {

    @NonNull
    private final PagerAdapter h;

    private static class a extends DataSetObserver {
        final b a;

        private a(b r1) {
            this.a = r1;
        }

        /* synthetic */ a(b r1, com.yy.weight.viewpager.a r2) {
            this(r1);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            b r0 = this.a;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            onChanged();
        }
    }

    public b(@NonNull PagerAdapter r3) {
        this.h = r3;
        r3.registerDataSetObserver(new a(this, null));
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
    public void destroyItem(View r5, int r6, Object r7) {
        this.h.destroyItem(r5, r6, r7);     // Catch: UnsupportedOperationException -> L4
        return;
    L4:
        e = move-exception;
        if (g.f == true) goto L19;
        m.c("DelegatingPagerAdapter", "destroyItem", e, new Object[0]);
        if ((r7 instanceof View) == true) goto L10;
        return;
    L10:
        if ((r5 instanceof ViewGroup) == false) goto L24;
        ((ViewGroup) r5).removeView((View) r7);     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        if (g.f == true) goto L17;
        m.c("DelegatingPagerAdapter", "destroyItem remove view", e, new Object[0]);
        return;
    L17:
        throw e;
    L24:
        return;
    L19:
        throw e;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup r5, int r6, Object r7) {
        this.h.destroyItem(r5, r6, r7);     // Catch: UnsupportedOperationException -> L4
        return;
    L4:
        e = move-exception;
        if (g.f == true) goto L18;
        m.c("DelegatingPagerAdapter", "ViewGroup destroyItem", e, new Object[0]);
        if ((r7 instanceof View) == false) goto L17;
        if (r5 == null) goto L23;
        r5.removeView((View) r7);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        if (g.f == true) goto L16;
        m.c("DelegatingPagerAdapter", "ViewGroup destroyItem remove view", e, new Object[0]);
        return;
    L16:
        throw e;
    L23:
        return;
    L17:
        return;
    L18:
        throw e;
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
    @NotNull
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
