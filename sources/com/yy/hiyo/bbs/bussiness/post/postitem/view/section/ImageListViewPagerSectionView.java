package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ImageListViewPagerSectionView extends BaseSectionView {

    @NotNull
    public static final a j = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.r b;
    private int c;
    private int d;

    @Nullable
    private com.yy.hiyo.bbs.base.bean.sectioninfo.b f;
    private int g;
    private int h;

    @Nullable
    private Runnable i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements ImageListViewPager.b {
        final /* synthetic */ ImageListViewPagerSectionView a;
        final /* synthetic */ com.yy.hiyo.bbs.base.bean.sectioninfo.m b;

        b(ImageListViewPagerSectionView r1, com.yy.hiyo.bbs.base.bean.sectioninfo.m r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ImageListViewPager.b
        public void a(int r4) {
            com.yy.hiyo.bbs.bussiness.post.postitem.view.a r0 = ImageListViewPagerSectionView.z(this.a);
            if (r0 == null) goto L6;
            ArrayList<PostImage> r1 = this.b.a();
            Intrinsics.e(r1);
            PostImage r2 = r1.get(r4);
            Intrinsics.checkNotNullExpressionValue(r2, "data.imageList!![position]");
            r0.q6(r4, r2);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ImageListViewPager.b
        public void b(int r1) {
        }
    }

    public static final class c implements ViewPager.OnPageChangeListener {
        final /* synthetic */ ImageListViewPagerSectionView a;
        final /* synthetic */ com.yy.hiyo.bbs.base.bean.sectioninfo.m b;

        c(ImageListViewPagerSectionView r1, com.yy.hiyo.bbs.base.bean.sectioninfo.m r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            YYTextView r0 = ImageListViewPagerSectionView.u(this.a).c;
            StringBuilder r1 = new StringBuilder();
            r1.append(r3 + 1);
            r1.append('/');
            ArrayList<PostImage> r4 = this.b.a();
            if (r4 == null) goto L5;
            Integer r5 = Integer.valueOf(r4.size());
        L6:
            r1.append(r5);
            r0.setText(r1.toString());
            return;
        L5:
            r5 = null;
            goto L6
        }
    }

    static {
        j = new a(null);
    }

    public ImageListViewPagerSectionView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.bbs.databinding.r r7 = com.yy.hiyo.bbs.databinding.r.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Ima…iewpagerBinding::inflate)");
        this.b = r7;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.bbs.databinding.r.c(r8, this, true);
        goto L7
    }

    public ImageListViewPagerSectionView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.bbs.databinding.r r9 = com.yy.hiyo.bbs.databinding.r.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Ima…iewpagerBinding::inflate)");
        this.b = r9;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.bbs.databinding.r.c(r10, this, true);
        goto L7
    }

    private final void B(com.yy.hiyo.bbs.base.bean.sectioninfo.m r5) {
        this.b.b.setMOnItemSelectListen(new b(this, r5));
        this.b.b.setMWidth(this.c);
        this.b.b.setMHigh(this.d);
        this.b.b.setData(r5);
        ArrayList<PostImage> r0 = r5.a();
        Integer r1 = null;
        if (r0 == null) goto L5;
        Integer r2 = Integer.valueOf(r0.size());
    L6:
        Intrinsics.e(r2);
        if (r2.intValue() > 1) goto L9;
        this.b.c.setVisibility(8);
    L13:
        this.b.b.addOnPageChangeListener(new c(this, r5));
        return;
    L9:
        this.b.c.setVisibility(0);
        YYTextView r3 = this.b.c;
        StringBuilder r4 = new StringBuilder();
        r4.append("1/");
        ArrayList<PostImage> r6 = r5.a();
        if (r6 == null) goto L12;
        r1 = Integer.valueOf(r6.size());
    L12:
        r4.append(r1);
        r3.setText(r4.toString());
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    private static final void C(ImageListViewPagerSectionView r8, com.yy.hiyo.bbs.base.bean.sectioninfo.b r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$data");
        if (r8.isAttachToWindow() == true) goto L6;
        com.yy.base.logger.m.l("ImageListViewPagerSectionView", "isAttachToWindow not", new Object[0]);
        return;
    L6:
        Integer r0 = null;
        r8.f = null;
        int r3 = a1.f().m() - com.yy.appbase.ui.widget.tagview.a.a(r8.getContext(), 30.0f);
        ViewGroup.LayoutParams r4 = r8.getLayoutParams();
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r10 = (com.yy.hiyo.bbs.base.bean.sectioninfo.m) r9;
        ArrayList<PostImage> r5 = r10.a();
        if (r5 == null) goto L11;
        PostImage r6 = r5.get(0);
        if (r6 == null) goto L11;
        Integer r7 = r6.getMHeight();
    L12:
        ArrayList<PostImage> r11 = r10.a();
        if (r11 == null) goto L17;
        PostImage r12 = r11.get(0);
        if (r12 == null) goto L17;
        r0 = r12.getMWidth();
    L17:
        com.yy.base.logger.m.l("ImageListViewPagerSectionView", "width: " + r0 + ",   height: " + r7, new Object[0]);
        if (r7 != null) goto L21;
    L22:
        if (r0 != null) goto L25;
    L27:
        if (r7 == null) goto L31;
        if (r0 == null) goto L31;
        r4.height = kotlin.math.a.b(((r7.intValue() * 1.0f) / r0.intValue()) * r3);
    L31:
        r4.width = r3;
        r8.setLayoutParams(r4);
        r8.c = r3;
        r8.d = r4.height;
        r8.B(r10);
        return;
    L25:
        if (r0.intValue() != 0) goto L27;
    L30:
        r4.height = r3;
        goto L31
    L21:
        if (r7.intValue() == 0) goto L30;
    L11:
        r7 = null;
        goto L12
    }

    private final void initView() {
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        setOrientation(0);
    }

    public static /* synthetic */ void s(ImageListViewPagerSectionView r0, com.yy.hiyo.bbs.base.bean.sectioninfo.b r1) {
        C(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.databinding.r u(ImageListViewPagerSectionView r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postitem.view.a z(ImageListViewPagerSectionView r0) {
        return r0.getMViewEventListener();
    }

    public final void A() {
    }

    public final int getMDefaultIndex() {
        return this.h;
    }

    public final int getMHigh() {
        return this.d;
    }

    public final int getMImageSize() {
        return this.g;
    }

    @Nullable
    public final com.yy.hiyo.bbs.base.bean.sectioninfo.b getMPerformData() {
        return this.f;
    }

    public final int getMWidth() {
        return this.c;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.base.logger.m.l("ImageListViewPagerSectionView", "onAttachedToWindow", new Object[0]);
        com.yy.hiyo.bbs.base.bean.sectioninfo.b r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        setData(r0);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.logger.m.l("ImageListViewPagerSectionView", "onDetachedFromWindow", new Object[0]);
        Runnable r0 = this.i;
        if (r0 == null) goto L6;
        removeCallbacks(r0);
        this.i = null;
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.base.view.b
    public void setData(@NotNull final com.yy.hiyo.bbs.base.bean.sectioninfo.b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        if ((r4 instanceof com.yy.hiyo.bbs.base.bean.sectioninfo.m) == true) goto L5;
        return;
    L5:
        Runnable r0 = this.i;
        if (r0 == null) goto L8;
        removeCallbacks(r0);
    L8:
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r1 = (com.yy.hiyo.bbs.base.bean.sectioninfo.m) r4;
        ArrayList<PostImage> r2 = r1.a();
        int r3 = 0;
        if (r2 != null) goto L11;
    L14:
        boolean r5 = true;
    L15:
        if (r5 == false) goto L18;
        com.yy.weight.extensions.k.E(this);
        return;
    L18:
        this.f = r4;
        ArrayList<PostImage> r6 = r1.a();
        if (r6 == null) goto L21;
        r3 = r6.size();
    L21:
        this.g = r3;
        Runnable r7 = new h(this, r4);
        this.i = r7;
        postDelayed(r7, 0);
        return;
    L11:
        if (r2.isEmpty() == true) goto L14;
        r5 = false;
        goto L15
    }

    public final void setMDefaultIndex(int r1) {
        this.h = r1;
    }

    public final void setMHigh(int r1) {
        this.d = r1;
    }

    public final void setMImageSize(int r1) {
        this.g = r1;
    }

    public final void setMPerformData(@Nullable com.yy.hiyo.bbs.base.bean.sectioninfo.b r1) {
        this.f = r1;
    }

    public final void setMWidth(int r1) {
        this.c = r1;
    }
}
