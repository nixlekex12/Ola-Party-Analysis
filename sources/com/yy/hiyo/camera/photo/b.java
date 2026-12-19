package com.yy.hiyo.camera.photo;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.utils.r;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class b extends PagerAdapter {
    private List<String> h;
    private List<String> i;
    private ZoomImageView.e j;
    private com.yy.hiyo.camera.base.photo.a k;

    public b(List<String> r1, List<String> r2) {
        this.h = r1;
        this.i = r2;
    }

    public void b(int r2) {
        if (r2 > 0) goto L4;
    L8:
        if (r2 > 0) goto L10;
    L14:
        notifyDataSetChanged();
        return;
    L10:
        if (r.f(this.i) == true) goto L14;
        if (r2 >= this.i.size()) goto L14;
        this.i.remove(r2);
        goto L14
    L4:
        if (r.f(this.h) == true) goto L8;
        if (r2 >= this.h.size()) goto L8;
        this.h.remove(r2);
        goto L8
    }

    public void c(com.yy.hiyo.camera.base.photo.a r1) {
        this.k = r1;
    }

    public void d(ZoomImageView.e r1) {
        this.j = r1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NonNull ViewGroup r1, int r2, @NonNull Object r3) {
        r1.removeView((View) r3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<String> r0 = this.h;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object r1) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup r7, int r8) {
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(r7.getWidth(), r7.getHeight());
        ProgressZoomImageView r1 = new ProgressZoomImageView(r7.getContext());
        com.yy.hiyo.camera.base.photo.a r2 = this.k;
        String r3 = null;
        if (r2 != null) goto L14;
        r7.addView(r1, r0);
        if (r1.getImageView() == null) goto L7;
        r1.getImageView().setOnPhotoTapListener(this.j);
    L7:
        List<String> r9 = this.i;
        if (r9 != null) goto L10;
    L12:
        r1.uc(this.h.get(r8), r3);
        return r1;
    L10:
        if (r8 >= r9.size()) goto L12;
        r3 = this.i.get(r8);
        goto L12
    L14:
        ViewGroup r4 = r2.b(r7);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(-1, -1);
        r4.setLayoutParams(r0);
        r4.addView(r1, r5);
        r7.addView(r4, r0);
        if (r1.getImageView() == null) goto L17;
        r1.getImageView().setOnPhotoTapListener(this.j);
    L17:
        List<String> r10 = this.i;
        if (r10 != null) goto L20;
    L22:
        r1.uc(this.h.get(r8), r3);
        return r4;
    L20:
        if (r8 >= r10.size()) goto L22;
        r3 = this.i.get(r8);
        goto L22
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View r1, @NonNull Object r2) {
        if (r1 != r2) goto L4;
        return true;
    L4:
        return false;
    }
}
