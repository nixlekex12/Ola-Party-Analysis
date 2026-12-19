package androidx.viewpager2.widget;

import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class d extends ViewPager2.i {
    private final LinearLayoutManager a;
    private ViewPager2.k b;

    d(LinearLayoutManager r1) {
        this.a = r1;
    }

    ViewPager2.k a() {
        return this.b;
    }

    void b(@Nullable ViewPager2.k r1) {
        this.b = r1;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void onPageScrollStateChanged(int r1) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void onPageScrolled(int r5, float r6, int r7) {
        if (this.b != null) goto L5;
        return;
    L5:
        float r8 = -r6;
        int r0 = 0;
    L7:
        if (r0 >= this.a.getChildCount()) goto L13;
        View r1 = this.a.getChildAt(r0);
        if (r1 == null) goto L12;
        this.b.transformPage(r1, (this.a.getPosition(r1) - r5) + r8);
        r0 = r0 + 1;
        goto L7
    L12:
        throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", new Object[]{Integer.valueOf(r0), Integer.valueOf(this.a.getChildCount())}));
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void onPageSelected(int r1) {
    }
}
