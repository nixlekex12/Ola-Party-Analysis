package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.live.party.R;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Item;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.imagetouch.ImageViewTouch;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.imagetouch.ImageViewTouchBase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class g extends PagerAdapter {
    private ArrayList<Item> h;
    private Context i;

    public g(Context r2) {
        this.h = new ArrayList();
        this.i = r2;
    }

    public static /* synthetic */ void b() {
        i();
    }

    public static /* synthetic */ void c(View r0) {
        h(r0);
    }

    private void f(View r3, Item r4) {
        View r0 = r3.findViewById(R.id.video_play_button);
        if (r4.isVideo() == false) goto L5;
        r0.setVisibility(0);
        r0.setOnClickListener(new e());
    L6:
        ImageViewTouch r5 = (ImageViewTouch) r3.findViewById(R.id.image_view);
        r5.setDisplayType(ImageViewTouchBase.DisplayType.FIT_TO_SCREEN);
        r5.setSingleTapListener(new f());
        if (r4.isGif() == false) goto L9;
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().n.d(this.i, r5, r4.getContentUri());
        return;
    L9:
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().n.a(this.i, r5, r4.getContentUri());
        return;
    L5:
        r0.setVisibility(8);
        goto L6
    }

    private static /* synthetic */ void h(View r0) {
    }

    private static /* synthetic */ void i() {
    }

    public void d(List<Item> r2) {
        this.h.addAll(r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup r1, int r2, Object r3) {
        r1.removeView((View) r3);
    }

    public Item e(int r2) {
        return this.h.get(r2);
    }

    public View g(ViewGroup r4, int r5) {
        View r0 = LayoutInflater.from(this.i).inflate(R.layout.album_preview_item, null);
        r4.addView(r0, -1, -1);
        f(r0, this.h.get(r5));
        return r0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public /* bridge */ /* synthetic */ Object instantiateItem(ViewGroup r1, int r2) {
        return g(r1, r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View r1, Object r2) {
        if (r1 != r2) goto L4;
        return true;
    L4:
        return false;
    }

    public void j(ViewGroup r1, int r2) {
        ((ImageViewTouch) g(r1, r2).findViewById(R.id.image_view)).D();
    }
}
