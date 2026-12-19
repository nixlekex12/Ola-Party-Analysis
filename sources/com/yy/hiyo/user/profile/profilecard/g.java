package com.yy.hiyo.user.profile.profilecard;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.base.imageloader.k;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class g extends PagerAdapter {
    private final SparseArray<com.yy.hiyo.user.profile.profilecard.a> h;
    private final List<String> i;
    private com.yy.hiyo.user.profile.profilecard.b j;
    private int k;
    private int l;
    private boolean m;

    class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ com.yy.hiyo.user.profile.profilecard.a a;
        final /* synthetic */ Drawable b;
        final /* synthetic */ g c;

        a(g r1, com.yy.hiyo.user.profile.profilecard.a r2, Drawable r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r3) {
            if (this.a.getBackground() != null) goto L5;
        L6:
            this.a.setImageDrawable(new BitmapDrawable(r3));
            m.l("ProfilePhotosVPAdapter", "第一张图片缩略图生效！", new Object[0]);
            return;
        L5:
            if (this.a.getBackground() == this.b) goto L6;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (g.b(this.a) != null) goto L5;
            return;
        L5:
            if ((r3.getTag() instanceof Integer) == false) goto L7;
            int r0 = ((Integer) r3.getTag()).intValue();
        L8:
            g.b(this.a).a(r3, r0);
            return;
        L7:
            r0 = 0;
            goto L8
        }
    }

    public g(List<String> r2) {
        this.h = new SparseArray();
        this.i = new ArrayList();
        this.m = true;
        if (r.f(r2) == true) goto L6;
        c(r2);
        return;
    }

    static /* synthetic */ com.yy.hiyo.user.profile.profilecard.b b(g r0) {
        return r0.j;
    }

    private String f(String r2) {
        return r2 + x1.s(75);
    }

    public void c(List<String> r9) {
        if (r.f(r9) == false) goto L5;
        return;
    L5:
        int r0 = r9.size();
        int r1 = this.i.size();
        int r2 = 0;
        boolean r4 = false;
    L7:
        if (this.i.size() <= r0) goto L14;
        int r5 = this.i.size() - 1;
        this.i.remove(r5);
        if (this.h.size() <= r5) goto L13;
        if (this.h.get(r5) == null) goto L13;
        this.h.remove(r5);
    L13:
        r4 = true;
    L14:
        if (r2 >= r0) goto L29;
        String r6 = r9.get(r2);
        if (r2 >= r1) goto L26;
        String r7 = this.i.get(r2);
        if (TextUtils.isEmpty(r7) == false) goto L20;
    L21:
        this.i.set(r2, r6);
        if (this.h.size() > r2) goto L24;
    L27:
        r4 = true;
    L28:
        r2 = r2 + 1;
        goto L14
    L24:
        if (this.h.get(r2) == null) goto L27;
        this.h.get(r2).setTag(null);
        goto L27
    L20:
        if (r7.equals(r6) == true) goto L28;
    L26:
        this.i.add(r6);
        goto L27
    L29:
        if (r4 == false) goto L39;
        notifyDataSetChanged();
        return;
    }

    public void d(com.yy.hiyo.user.profile.profilecard.b r1) {
        this.j = r1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup r3, int r4, Object r5) {
        if ((r5 instanceof View) == false) goto L6;
        m.l("ProfilePhotosVPAdapter", "destroyItem", new Object[0]);
        View r6 = (View) r5;
        ((ViewPager) r3).removeView(r6);
        r6.setTag(null);
        return;
    }

    public void e(int r1, int r2) {
        this.k = r1;
        this.l = r2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.i.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object r1) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup r7, int r8) {
        if (this.h.get(r8) != null) goto L5;
        com.yy.hiyo.user.profile.profilecard.a r0 = new com.yy.hiyo.user.profile.profilecard.a(r7.getContext(), this.i.get(r8));
        r0.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r0.r(w0.d(3.0f), w0.d(3.0f), 0.0f, 0.0f);
        this.h.put(r8, r0);
        String r1 = null;
    L6:
        com.yy.hiyo.user.profile.profilecard.a r2 = this.h.get(r8);
        if ((r2.getTag() instanceof Integer) == false) goto L13;
        if (((Integer) r2.getTag()).intValue() != r8) goto L13;
        r7.addView(r2);
        return r2;
    L13:
        if (this.m == false) goto L21;
        if (r8 != 0) goto L22;
        r2.setTag(Integer.valueOf(r8));
        if (p1.k(r1, this.i.get(r8)) == true) goto L22;
        if (p1.G(r1) == false) goto L20;
        m.l("ProfilePhotosVPAdapter", "加载第一张图片，出现多次加载 %s new %s", new Object[]{r1, this.i.get(r8)});
    L20:
        r2.B = this.i.get(r8);
        Drawable r3 = x0.e(R.drawable.icon_default_photo);
        com.yy.base.imageloader.g.s0(r2, this.i.get(r8)).p(R.drawable.icon_default_photo).w(false).y(this.k, this.l).m();
        com.yy.base.imageloader.g.H(r2.getContext(), f(this.i.get(r8)), new a(this, r2, r3));
    L22:
        ((ViewPager) r7).addView(r2);
        r2.setOnClickListener(new b(this));
        return r2;
    L21:
        com.yy.base.imageloader.g.s0(r2, this.i.get(r8)).p(R.drawable.icon_default_photo).w(false).y(this.k, this.l).m();
        goto L22
    L5:
        r1 = this.h.get(r8).B;
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View r1, Object r2) {
        if (r1 != r2) goto L4;
        return true;
    L4:
        return false;
    }

    public void onPageScrolled(int r1, float r2, int r3) {
        if (r2 <= 0.0f) goto L6;
        this.m = false;
        return;
    }

    public void onPageSelected(int r5) {
        this.m = false;
        if (r.r(this.h) <= r5) goto L10;
        com.yy.hiyo.user.profile.profilecard.a r1 = this.h.get(r5);
        if (r1.getTag() == null) goto L7;
        return;
    L7:
        if (r.t(this.i) <= r5) goto L12;
        com.yy.base.imageloader.g.s0(r1, this.i.get(r5)).p(R.drawable.icon_default_photo).w(false).y(this.k, this.l).m();
        r1.setTag(Integer.valueOf(r5));
        return;
    L12:
        return;
    }
}
