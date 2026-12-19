package com.inmobi.media;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.PagerAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class v8 extends PagerAdapter implements k9 {

    @NotNull
    public final u8 a;

    @NotNull
    public final a9 b;
    public final String c;
    public final int d;

    @NotNull
    public final Handler e;
    public boolean f;

    @NotNull
    public final SparseArray<Runnable> g;

    public v8(@NotNull u8 r2, @NotNull a9 r3) {
        Intrinsics.checkNotNullParameter(r2, "mNativeDataModel");
        Intrinsics.checkNotNullParameter(r3, "mNativeLayoutInflater");
        this.a = r2;
        this.b = r3;
        this.c = v8.class.getSimpleName();
        this.d = 50;
        this.e = new Handler(Looper.getMainLooper());
        this.g = new SparseArray();
    }

    public static final void a(v8 r1, int r2, ViewGroup r3, ViewGroup r4, r8 r5) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$it");
        Intrinsics.checkNotNullParameter(r4, "$parent");
        Intrinsics.checkNotNullParameter(r5, "$pageContainerAsset");
        if (r1.f == false) goto L5;
        return;
    L5:
        r1.g.remove(r2);
        r1.b.a(r3, r4, r5);
    }

    public static final void a(Object r1, v8 r2) {
        Intrinsics.checkNotNullParameter(r1, "$item");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if ((r1 instanceof View) == false) goto L6;
        a9 r3 = r2.b;
        View r4 = (View) r1;
        r3.getClass();
        Intrinsics.checkNotNullParameter(r4, "view");
        r3.m.a(r4);
        return;
    }

    @Nullable
    public ViewGroup a(final int r10, @NotNull final ViewGroup r11, @NotNull final r8 r12) {
        Intrinsics.checkNotNullParameter(r11, "parent");
        Intrinsics.checkNotNullParameter(r12, "pageContainerAsset");
        final ViewGroup r0 = this.b.a(r11, r12);
        if (r0 == null) goto L6;
        int r7 = Math.abs(this.b.k - r10);
        Runnable r8 = new pl(this, r10, r0, r11, r12);
        this.g.put(r10, r8);
        this.e.postDelayed(r8, r7 * this.d);
    L6:
        return r0;
    }

    @Override // com.inmobi.media.k9
    public void destroy() {
        this.f = true;
        int r0 = this.g.size();
        if (r0 <= 0) goto L9;
        int r1 = 0;
    L5:
        int r2 = r1 + 1;
        int r3 = this.g.keyAt(r1);
        this.e.removeCallbacks(this.g.get(r3));
        if (r2 >= r0) goto L9;
        r1 = r2;
    L9:
        this.g.clear();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull final Object r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r4, "item");
        if ((r4 instanceof View) == false) goto L5;
        r2.removeView((View) r4);
    L5:
        Runnable r5 = this.g.get(r3);
        if (r5 == null) goto L9;
        this.e.removeCallbacks(r5);
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("Cleared pending task at position: ", Integer.valueOf(r3));
    L9:
        this.e.post(new ql(r4, this));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.a.b();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        Object r1 = null;
        if ((r3 instanceof View) == false) goto L5;
        View r4 = (View) r3;
    L6:
        if (r4 == null) goto L10;
        r1 = r4.getTag();
    L10:
        if ((r1 instanceof Integer) == true) goto L14;
        return -2;
    L14:
        return ((Number) r1).intValue();
    L5:
        r4 = null;
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @TargetApi(21)
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "container");
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("Inflating card at index: ", Integer.valueOf(r4));
        r8 r0 = this.a.c(r4);
        if (r0 != null) goto L5;
        ViewGroup r1 = null;
    L6:
        if (r1 != null) goto L8;
        r1 = new RelativeLayout(r3.getContext());
    L8:
        r1.setTag(Integer.valueOf(r4));
        r3.addView(r1);
        return r1;
    L5:
        r1 = a(r4, r3, r0);
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "obj");
        return Intrinsics.c(r2, r3);
    }
}
