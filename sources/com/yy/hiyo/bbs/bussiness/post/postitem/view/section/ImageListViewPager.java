package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.widget.BbsViewPager;
import com.yy.weight.image.RoundImageViewEx;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ImageListViewPager extends BbsViewPager {
    private int k;
    private int l;

    @NotNull
    private final kotlin.j m;
    private com.yy.hiyo.bbs.base.bean.sectioninfo.b n;
    public b o;

    public static final class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ ImageListViewPager a;

        a(ImageListViewPager r1) {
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
        private boolean j;
        public List<PostImage> k;
        public Context l;
        public b m;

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
            Context r0 = this.l;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("mContext");
            return null;
        }

        @NotNull
        public final b d() {
            b r0 = this.m;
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
            List<PostImage> r0 = this.k;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("mPicList");
            return null;
        }

        public final void g(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.l = r2;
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
            this.m = r2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r10, final int r11) {
            Intrinsics.checkNotNullParameter(r10, "container");
            View r0 = LayoutInflater.from(c()).inflate(R.layout.item_img, null);
            r0.setOnClickListener(new f(this, r11));
            r10.addView(r0);
            PostImage r12 = e().get(r11);
            RoundImageViewEx r1 = (RoundImageViewEx) r0.findViewById(R.id.img);
            ViewGroup.LayoutParams r2 = r1.getLayoutParams();
            int r3 = 1;
            int r4 = 0;
            if (r11 != 0) goto L17;
            Integer r5 = r12.getMHeight();
            if (r5 != null) goto L8;
        L9:
            Integer r13 = r12.getMWidth();
            if (r13 != null) goto L13;
        L15:
            r1.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.j = true;
        L52:
            PostImage r14 = e().get(r11);
            String r15 = r14.getMUrl();
            if (r15 != null) goto L55;
            r15 = "";
        L55:
            com.yy.base.imageloader.g.s0(r1, r15).H(r14.getThumbnailUrl()).p(R.drawable.bg_viewpager);
            Intrinsics.checkNotNullExpressionValue(r0, "rootView");
            return r0;
        L13:
            if (r13.intValue() != 0) goto L15;
        L16:
            r1.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.j = false;
            goto L52
        L8:
            if (r5.intValue() == 0) goto L16;
        L17:
            Integer r6 = r12.getMHeight();
            if (r6 != null) goto L21;
        L22:
            Integer r7 = r12.getMWidth();
            if (r7 != null) goto L26;
        L28:
            r1.setScaleType(ImageView.ScaleType.FIT_CENTER);
            Integer r8 = r12.getMWidth();
            if (r8 == null) goto L52;
            int r9 = r8.intValue();
            float r16 = this.i / this.h;
            Integer r17 = r12.getMHeight();
            if (r17 == null) goto L33;
            float r18 = r17.intValue() / (r9 * 1.0f);
        L35:
            if (r16 < r18) goto L43;
            float r19 = this.h;
            Integer r20 = r12.getMWidth();
            if (r20 == null) goto L39;
            r3 = r20.intValue();
        L39:
            float r21 = r19 / r3;
            Integer r110 = r12.getMHeight();
            if (r110 == null) goto L42;
            r4 = r110.intValue();
        L42:
            float r22 = r21 * r4;
        L50:
            r2.width = kotlin.math.a.b(r19);
            r2.height = kotlin.math.a.b(r22);
            r1.setLayoutParams(r2);
            goto L52
        L43:
            float r23 = this.i;
            Integer r24 = r12.getMHeight();
            if (r24 == null) goto L46;
            r3 = r24.intValue();
        L46:
            float r25 = r23 / r3;
            Integer r111 = r12.getMWidth();
            if (r111 == null) goto L49;
            r4 = r111.intValue();
        L49:
            float r112 = r4 * r25;
            r22 = r23;
            r19 = r112;
            goto L50
        L33:
            r18 = 0.0f;
            goto L35
        L26:
            if (r7.intValue() != 0) goto L28;
        L51:
            r1.setScaleType(ImageView.ScaleType.CENTER_CROP);
            goto L52
        L21:
            if (r6.intValue() == 0) goto L51;
            goto L22
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "test");
            return Intrinsics.c(r2, r3);
        }

        public final void j(@NotNull List<PostImage> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.k = r2;
        }

        public final void k(float r1) {
            this.h = r1;
        }
    }

    @JvmOverloads
    public ImageListViewPager(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2, r3);
        this.m = kotlin.k.b(new ImageListViewPager$mAdapter$2(this));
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
