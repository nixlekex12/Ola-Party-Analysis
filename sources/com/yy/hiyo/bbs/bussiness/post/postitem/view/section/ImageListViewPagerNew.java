package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.hiyo.hgimage.api.ImageData;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.widget.BbsViewPager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ImageListViewPagerNew extends BbsViewPager {
    private int k;
    private int l;

    @NotNull
    private final kotlin.j m;
    private com.yy.hiyo.bbs.base.bean.sectioninfo.b n;
    public b o;

    public static final class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ ImageListViewPagerNew a;

        a(ImageListViewPagerNew r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            this.a.getMOnItemSelectListen().b(r2);
        }
    }

    public interface b {
        void a(int r1);

        void b(int r1);
    }

    public static final class c extends PagerAdapter {
        private float h;
        private float i;
        public List<PostImage> j;
        public Context k;
        public b l;

        public c() {
        }

        public static /* synthetic */ void b(c r0, int r1, View r2) {
            f(r0, r1, r2);
        }

        private static final void f(c r2, int r3, View r4) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            com.yy.hiyo.camera.base.b r0 = com.yy.hiyo.camera.base.b.a;
            Intrinsics.checkNotNullExpressionValue(r4, "it");
            r0.c(r4);
            r2.d().a(r3);
        }

        @NotNull
        public final Context c() {
            Context r0 = this.k;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("mContext");
            return null;
        }

        @NotNull
        public final b d() {
            b r0 = this.l;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("mOnItemSelectListen");
            return null;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r1, "container");
            Intrinsics.checkNotNullParameter(r3, "object");
            r1.removeView((View) r3);
        }

        @NotNull
        public final List<PostImage> e() {
            List<PostImage> r0 = this.j;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("mPicList");
            return null;
        }

        public final void g(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.k = r2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return e().size();
        }

        public final void h(float r1) {
            this.i = r1;
        }

        public final void i(@NotNull b r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.l = r2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r4, final int r5) {
            Intrinsics.checkNotNullParameter(r4, "container");
            View r0 = LayoutInflater.from(c()).inflate(R.layout.item_img_no_radius, null);
            r0.setOnClickListener(new g(this, r5));
            r4.addView(r0);
            PostImage r6 = e().get(r5);
            RecycleImageView r7 = (RecycleImageView) r0.findViewById(R.id.imgself);
            r7.getLayoutParams();
            PostImage r8 = e().get(r5);
            String r1 = r8.getMUrl();
            String r2 = "";
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            ImageData.c r9 = com.yy.base.imageloader.g.s0(r7, r1);
            String r10 = r8.getMThumbnail();
            if (r10 == null) goto L9;
            r2 = r10;
        L9:
            r9.H(r2).p(R.drawable.bg_viewpager).m();
            Intrinsics.checkNotNullExpressionValue(r0, "rootView");
            return r0;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "test");
            return Intrinsics.c(r2, r3);
        }

        public final void j(@NotNull List<PostImage> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.j = r2;
        }

        public final void k(float r1) {
            this.h = r1;
        }
    }

    @JvmOverloads
    public ImageListViewPagerNew(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2, r3);
        this.m = kotlin.k.b(new ImageListViewPagerNew$mAdapter$2(this));
        addOnPageChangeListener(new a(this));
    }

    @NotNull
    public final c getMAdapter() {
        return (c) this.m.getValue();
    }

    public final int getMHigh() {
        return this.l;
    }

    @NotNull
    public final b getMOnItemSelectListen() {
        b r0 = this.o;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mOnItemSelectListen");
        return null;
    }

    public final int getMWidth() {
        return this.k;
    }

    @Override // com.yy.hiyo.bbs.widget.BbsViewPager, com.yy.weight.viewpager.YYViewPager, com.yy.weight.viewpager.ViewPagerFixed, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "baseSectionInfo");
        this.n = r3;
        com.yy.hiyo.bbs.base.bean.sectioninfo.b r0 = null;
        if (r3 != null) goto L6;
        Intrinsics.x("mBaseSectionInfo");
        r3 = null;
    L6:
        if ((r3 instanceof com.yy.hiyo.bbs.base.bean.sectioninfo.m) == false) goto L15;
        com.yy.hiyo.bbs.base.bean.sectioninfo.b r4 = this.n;
        if (r4 != null) goto L10;
        Intrinsics.x("mBaseSectionInfo");
    L11:
        ArrayList<PostImage> r5 = ((com.yy.hiyo.bbs.base.bean.sectioninfo.m) r0).a();
        if (r5 == null) goto L16;
        getMAdapter().j(r5);
        getMAdapter().k(this.k);
        getMAdapter().h(this.l);
        setAdapter(getMAdapter());
        getMAdapter().i(getMOnItemSelectListen());
        return;
    L16:
        return;
    L10:
        r0 = r4;
        goto L11
    }

    public final void setMHigh(int r1) {
        this.l = r1;
    }

    public final void setMOnItemSelectListen(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.o = r2;
    }

    public final void setMWidth(int r1) {
        this.k = r1;
    }
}
