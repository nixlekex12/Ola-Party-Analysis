package androidx.viewpager2.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Px;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class b extends ViewPager2.i {

    @NonNull
    private final List<ViewPager2.i> a;

    b(int r2) {
        this.a = new ArrayList(r2);
    }

    private void c(ConcurrentModificationException r3) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", r3);
    }

    void a(ViewPager2.i r2) {
        this.a.add(r2);
    }

    void b(ViewPager2.i r2) {
        this.a.remove(r2);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void onPageScrollStateChanged(int r3) {
        Iterator<ViewPager2.i> r0 = this.a.iterator();     // Catch: ConcurrentModificationException -> L7
    L4:
        if (r0.hasNext() == false) goto L14;
        r0.next().onPageScrollStateChanged(r3);     // Catch: ConcurrentModificationException -> L7
        goto L4
    L14:
        return;
    L7:
        e = move-exception;
        c(e);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void onPageScrolled(int r3, float r4, @Px int r5) {
        Iterator<ViewPager2.i> r0 = this.a.iterator();     // Catch: ConcurrentModificationException -> L7
    L4:
        if (r0.hasNext() == false) goto L14;
        r0.next().onPageScrolled(r3, r4, r5);     // Catch: ConcurrentModificationException -> L7
        goto L4
    L14:
        return;
    L7:
        e = move-exception;
        c(e);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void onPageSelected(int r3) {
        Iterator<ViewPager2.i> r0 = this.a.iterator();     // Catch: ConcurrentModificationException -> L7
    L4:
        if (r0.hasNext() == false) goto L14;
        r0.next().onPageSelected(r3);     // Catch: ConcurrentModificationException -> L7
        goto L4
    L14:
        return;
    L7:
        e = move-exception;
        c(e);
    }
}
