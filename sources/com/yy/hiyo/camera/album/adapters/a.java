package com.yy.hiyo.camera.album.adapters;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q;
import com.yy.hiyo.camera.album.ViewPagerActivity;
import com.yy.hiyo.camera.album.fragments.PhotoFragment;
import com.yy.hiyo.camera.album.fragments.m;
import com.yy.hiyo.camera.album.fragments.n;
import com.yy.hiyo.camera.base.ablum.models.Medium;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends q {

    @NotNull
    private final ViewPagerActivity o;

    @NotNull
    private final List<Medium> p;

    @NotNull
    private final HashMap<Integer, n> q;
    private boolean r;

    public a(@NotNull ViewPagerActivity r2, @NotNull FragmentManager r3, @NotNull List<Medium> r4) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "fm");
        Intrinsics.checkNotNullParameter(r4, "media");
        super(r3);
        this.o = r2;
        this.p = r4;
        this.q = new HashMap();
        this.r = true;
    }

    @Override // androidx.fragment.app.q
    @NotNull
    public Fragment b(int r4) {
        Medium r5 = this.p.get(r4);
        Bundle r0 = new Bundle();
        r0.putSerializable("medium", r5);
        r0.putBoolean("should_init_fragment", this.r);
        if (r5.isVideo() == false) goto L5;
        n r6 = new m();
    L6:
        r6.setArguments(r0);
        r6.g(this.o);
        return r6;
    L5:
        r6 = new PhotoFragment();
        goto L6
    }

    @Nullable
    public final n c(int r2) {
        return this.q.get(Integer.valueOf(r2));
    }

    public final void d(boolean r1) {
        this.r = r1;
    }

    @Override // androidx.fragment.app.q, androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r3, int r4, @NotNull Object r5) {
        Intrinsics.checkNotNullParameter(r3, "container");
        Intrinsics.checkNotNullParameter(r5, "any");
        this.q.remove(Integer.valueOf(r4));
        super.destroyItem(r3, r4, r5);
    }

    public final void e(boolean r4) {
        Iterator<Map.Entry<Integer, n>> r0 = this.q.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<Integer, n> r1 = r0.next();
        r1.getKey().intValue();
        r1.getValue().a(r4);
        goto L4
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.p.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        return -2;
    }

    @Override // androidx.fragment.app.q, androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Object r4 = super.instantiateItem(r2, r3);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.camera.album.fragments.ViewPagerFragment");
        n r5 = (n) r4;
        Integer r6 = Integer.valueOf(r3);
        this.q.put(r6, r5);
        return r5;
    }

    @Override // androidx.fragment.app.q, androidx.viewpager.widget.PagerAdapter
    @Nullable
    public Parcelable saveState() {
        Bundle r0 = (Bundle) super.saveState();
        if (r0 == null) goto L5;
        r0.putParcelableArray("states", null);
    L5:
        return r0;
    }
}
