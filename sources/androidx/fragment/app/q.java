package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class q extends PagerAdapter {
    private final FragmentManager h;
    private final int i;
    private s j;
    private ArrayList<Fragment.SavedState> k;
    private ArrayList<Fragment> l;
    private Fragment m;
    private boolean n;

    @Deprecated
    public q(@NonNull FragmentManager r2) {
        this(r2, 0);
    }

    public q(@NonNull FragmentManager r2, int r3) {
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = null;
        this.h = r2;
        this.i = r3;
    }

    @NonNull
    public abstract Fragment b(int r1);

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NonNull ViewGroup r3, int r4, @NonNull Object r5) {
        Fragment r6 = (Fragment) r5;
        if (this.j != null) goto L6;
        this.j = this.h.beginTransaction();
    L6:
        if (this.k.size() > r4) goto L8;
        this.k.add(null);
        goto L6
    L8:
        ArrayList<Fragment.SavedState> r7 = this.k;
        if (r6.isAdded() == false) goto L11;
        Fragment.SavedState r1 = this.h.saveFragmentInstanceState(r6);
    L12:
        r7.set(r4, r1);
        this.l.set(r4, null);
        this.j.o(r6);
        if (r6.equals(this.m) == false) goto L18;
        this.m = null;
        return;
    L18:
        return;
    L11:
        r1 = null;
        goto L12
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void finishUpdate(@NonNull ViewGroup r3) {
        s r4 = this.j;
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.n == false) goto L14;
    L12:
        this.j = null;
        return;
    L14:
        this.n = true;     // Catch: Throwable -> L9
        r4.k();     // Catch: Throwable -> L9
        this.n = false;
    L9:
        th = move-exception;
        this.n = false;
        throw th;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup r4, int r5) {
        if (this.l.size() <= r5) goto L8;
        Fragment r0 = this.l.get(r5);
        if (r0 == null) goto L8;
        return r0;
    L8:
        if (this.j != null) goto L10;
        this.j = this.h.beginTransaction();
    L10:
        Fragment r1 = b(r5);
        if (this.k.size() <= r5) goto L16;
        Fragment.SavedState r2 = this.k.get(r5);
        if (r2 == null) goto L16;
        r1.setInitialSavedState(r2);
    L16:
        if (this.l.size() > r5) goto L18;
        this.l.add(null);
        goto L16
    L18:
        r1.setMenuVisibility(false);
        if (this.i != 0) goto L21;
        r1.setUserVisibleHint(false);
    L21:
        this.l.set(r5, r1);
        this.j.b(r4.getId(), r1);
        if (this.i != 1) goto L24;
        this.j.r(r1, Lifecycle.State.STARTED);
    L24:
        return r1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View r1, @NonNull Object r2) {
        if (((Fragment) r2).getView() != r1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void restoreState(@Nullable Parcelable r6, @Nullable ClassLoader r7) {
        if (r6 == null) goto L21;
        Bundle r8 = (Bundle) r6;
        r8.setClassLoader(r7);
        Parcelable[] r9 = r8.getParcelableArray("states");
        this.k.clear();
        this.l.clear();
        if (r9 == null) goto L9;
        int r1 = 0;
    L7:
        if (r1 >= r9.length) goto L9;
        this.k.add((Fragment.SavedState) r9[r1]);
        r1 = r1 + 1;
    L9:
        Iterator<T> r10 = r8.keySet().iterator();
    L11:
        if (r10.hasNext() == false) goto L32;
        String r2 = (String) r10.next();
        if (r2.startsWith("f") == false) goto L11;
        int r3 = Integer.parseInt(r2.substring(1));
        Fragment r4 = this.h.getFragment(r8, r2);
        if (r4 != null) goto L17;
        Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + r2);
    L17:
        if (this.l.size() > r3) goto L19;
        this.l.add(null);
        goto L17
    L19:
        r4.setMenuVisibility(false);
        this.l.set(r3, r4);
        goto L11
    L32:
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public Parcelable saveState() {
        if (this.k.size() <= 0) goto L5;
        Bundle r0 = new Bundle();
        Fragment.SavedState[] r1 = new Fragment.SavedState[this.k.size()];
        this.k.toArray(r1);
        r0.putParcelableArray("states", r1);
    L6:
        int r2 = 0;
    L8:
        if (r2 >= this.l.size()) goto L17;
        Fragment r3 = this.l.get(r2);
        if (r3 == null) goto L16;
        if (r3.isAdded() == false) goto L16;
        if (r0 != null) goto L15;
        r0 = new Bundle();
    L15:
        this.h.putFragment(r0, "f" + r2, r3);
    L16:
        r2 = r2 + 1;
        goto L8
    L17:
        return r0;
    L5:
        r0 = null;
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(@NonNull ViewGroup r3, int r4, @NonNull Object r5) {
        Fragment r6 = (Fragment) r5;
        Fragment r7 = this.m;
        if (r6 != r7) goto L5;
        return;
    L5:
        if (r7 == null) goto L13;
        r7.setMenuVisibility(false);
        if (this.i == 1) goto L9;
        this.m.setUserVisibleHint(false);
        goto L13
    L9:
        if (this.j != null) goto L11;
        this.j = this.h.beginTransaction();
    L11:
        this.j.r(this.m, Lifecycle.State.STARTED);
    L13:
        r6.setMenuVisibility(true);
        if (this.i == 1) goto L16;
        r6.setUserVisibleHint(true);
    L20:
        this.m = r6;
        return;
    L16:
        if (this.j != null) goto L18;
        this.j = this.h.beginTransaction();
    L18:
        this.j.r(r6, Lifecycle.State.RESUMED);
        goto L20
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void startUpdate(@NonNull ViewGroup r3) {
        if (r3.getId() == (-1)) goto L6;
        return;
    L6:
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}
