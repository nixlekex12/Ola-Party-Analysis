package com.yy.hiyo.record.record.frame;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.lifecycle.t;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view.h;
import com.yy.hiyo.record.view.NoSwipeViewPager;
import com.yy.hiyo.record.view.NoViewPagerTabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e extends YYFrameLayout implements com.yy.hiyo.mvp.base.g {

    @NotNull
    public static final a f = null;
    private g a;
    private b b;
    private int c;

    @NotNull
    private final com.yy.hiyo.videorecord.databinding.b d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends PagerAdapter {

        @NotNull
        private final List<Object> h;

        @NotNull
        private final List<ViewGroup> i;

        public b(@NotNull List<? extends Object> r3, @NotNull Context r4) {
            Intrinsics.checkNotNullParameter(r3, "items");
            Intrinsics.checkNotNullParameter(r4, "context");
            this.h = r3;
            this.i = new ArrayList();
            Iterator<T> r5 = r3.iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            r5.next();
            this.i.add(new YYFrameLayout(r4));
            goto L4
        }

        @NotNull
        public final List<ViewGroup> b() {
            return this.i;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
            Intrinsics.checkNotNullParameter(r2, "container");
            Intrinsics.checkNotNullParameter(r4, "target");
            if (r2.getChildAt(r3) == null) goto L6;
            r2.removeViewAt(r3);
            return;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.h.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "container");
            ViewGroup r5 = this.i.get(r4);
            if (r5.getParent() != null) goto L5;
        L13:
            r3.addView(r5, -1, -1);
            return r5;
        L5:
            if ((r5.getParent() instanceof ViewGroup) == false) goto L13;
            ViewParent r0 = r5.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r0).removeView(r5);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L13;
            throw e;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "target");
            return Intrinsics.c(r2, r3);
        }
    }

    public static final class c implements com.yy.weight.tablayout.e {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.e
        public void H7(int r2) {
            e.qc(this.a, r2);
        }

        @Override // com.yy.weight.tablayout.e
        public boolean M0(int r2) {
            g r0 = e.mc(this.a);
            if (r0 != null) goto L6;
            Intrinsics.x("mPresenter");
            r0 = null;
        L6:
            if (r0.M0(r2) == false) goto L9;
            return true;
        L9:
            return false;
        }

        @Override // com.yy.weight.tablayout.e
        public void o4(int r2) {
            e.qc(this.a, r2);
            e.pc(this.a, r2);
        }
    }

    static {
        f = new a(null);
    }

    public e(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        this.c = -1;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.videorecord.databinding.b r6 = com.yy.hiyo.videorecord.databinding.b.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…MainpageBinding::inflate)");
        this.d = r6;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.videorecord.databinding.b.b(r7, this);
        goto L7
    }

    private final void Ac() {
        g r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("mPresenter");
        r0 = null;
    L5:
        Long r1 = ((FrameMainPresenter) r0).ef().f();
        if (r1 == null) goto L21;
        r1.longValue();
        long r2 = r1.longValue();
        String r4 = "send_pic_pop_show";
        if (r2 != 1) goto L11;
    L19:
        com.yy.hiyo.videorecord.utils.a.a.f(r4);
        return;
    L11:
        if (r2 != 2) goto L14;
        r4 = "photo_pg_show";
        goto L19
    L14:
        if (r2 != 4) goto L17;
        r4 = "video_pg_show";
        goto L19
    L17:
        if (r2 != 8) goto L19;
        r4 = "MTV_mode_page_show";
        goto L19
    }

    private final void Bc(int r7) {
        m.l("FrameMainPage", "selectPage  " + r7 + ' ' + this.c, new Object[0]);
        g r0 = this.a;
        g r4 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("mPresenter");
        r0 = null;
    L6:
        if (r7 < r0.b3()) goto L10;
        m.w("FrameMainPage", "invaild index " + r7, new Object[0]);
        return;
    L10:
        if (this.c != r7) goto L12;
        return;
    L12:
        this.c = r7;
        b r1 = this.b;
        if (r1 != null) goto L16;
        Intrinsics.x("mPagerAdapter");
        r1 = null;
    L16:
        if (r7 < (r1.b().size() - 1)) goto L21;
        b r2 = this.b;
        if (r2 != null) goto L20;
        Intrinsics.x("mPagerAdapter");
        r2 = null;
    L20:
        int r3 = r2.b().size() - 1;
    L22:
        this.d.f.setCurrentItem(r3, true);
        b r5 = this.b;
        if (r5 != null) goto L26;
        Intrinsics.x("mPagerAdapter");
        r5 = null;
    L26:
        if (r5.b().get(r3).getChildCount() > 0) goto L31;
        b r6 = this.b;
        if (r6 != null) goto L30;
        Intrinsics.x("mPagerAdapter");
        r6 = null;
    L30:
        uc(r6.b().get(r3), r7);
    L31:
        g r8 = this.a;
        if (r8 != null) goto L34;
        Intrinsics.x("mPresenter");
    L35:
        r4.R3(r7);
        Ac();
        return;
    L34:
        r4 = r8;
        goto L35
    L21:
        r3 = r7;
        goto L22
    }

    private static final void Cc(e r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        boolean r3 = r2.booleanValue();
        NoViewPagerTabLayout r4 = r1.d.c;
        if (r3 == false) goto L5;
        int r5 = 4;
    L6:
        r4.setVisibility(r5);
        return;
    L5:
        r5 = 0;
        goto L6
    }

    private static final void Ec(final e r6, FrameMainPresenter r7, ArrayList r8) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$mainPresenter");
        if (r8.isEmpty() == false) goto L5;
        return;
    L5:
        m.l("FrameMainPage", "modeListLiveData change " + r8.size(), new Object[0]);
        Long r9 = (Long) r8.get(0);
        if (r9 != null) goto L9;
    L11:
        List r10 = r.e("gallery");
    L12:
        Context r2 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        r6.b = new b(r10, r2);
        r6.d.f.setOffscreenPageLimit(r10.size());
        NoSwipeViewPager r11 = r6.d.f;
        b r0 = r6.b;
        b r3 = null;
        if (r0 != null) goto L15;
        Intrinsics.x("mPagerAdapter");
        r0 = null;
    L15:
        r11.setAdapter(r0);
        b r12 = r6.b;
        if (r12 != null) goto L18;
        Intrinsics.x("mPagerAdapter");
    L19:
        r3.notifyDataSetChanged();
        r6.d.c.setSelfTitles((String[]) r7.gf().toArray(new String[0]));
        final int r13 = r7.bf();
        r6.post(new d(r13, r6));
        return;
    L18:
        r3 = r12;
        goto L19
    L9:
        if (r9.longValue() != 1) goto L11;
        r10 = r.p(new String[]{"gallery", "photo"});
        goto L12
    }

    private static final void Fc(int r1, e r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.d.c.setCurrentTab(r1);
        r2.Bc(r1);
    }

    private static final void Ic(FrameMainPresenter r6, e r7, Long r8) {
        Intrinsics.checkNotNullParameter(r6, "$mainPresenter");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        m.l("FrameMainPage", "mCurPageMode change " + r8, new Object[0]);
        int r9 = r6.bf();
        if (r8 != null) goto L6;
    L8:
        r7.d.b.setVisibility(8);
        r7.d.d.setVisibility(0);
    L10:
        if (r7.d.c.getCurrentTab() == r9) goto L13;
        r7.d.c.setCurrentTab(r9);
        r7.Bc(r9);
        return;
    L13:
        return;
    L6:
        if (r8.longValue() != 1) goto L8;
        r7.d.b.setVisibility(0);
        r7.d.d.setVisibility(8);
        goto L10
    }

    public static /* synthetic */ void gc(e r0, FrameMainPresenter r1, ArrayList r2) {
        Ec(r0, r1, r2);
    }

    public static /* synthetic */ void hc(e r0, Boolean r1) {
        Cc(r0, r1);
    }

    private final void initView() {
        this.d.c.setOnTabSelectListener(new c(this));
    }

    public static /* synthetic */ void jc(FrameMainPresenter r0, e r1, Long r2) {
        Ic(r0, r1, r2);
    }

    public static /* synthetic */ void lc(int r0, e r1) {
        Fc(r0, r1);
    }

    public static final /* synthetic */ g mc(e r0) {
        return r0.a;
    }

    public static final /* synthetic */ void pc(e r0, int r1) {
        r0.xc(r1);
    }

    public static final /* synthetic */ void qc(e r0, int r1) {
        r0.Bc(r1);
    }

    private final void uc(ViewGroup r4, int r5) {
        m.l("FrameMainPage", "initPage item %d", new Object[]{Integer.valueOf(r5)});
        g r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("mPresenter");
        r0 = null;
    L5:
        View r6 = r0.o2(r5);
        r4.addView(r6, -1, -1);
        if ((r6 instanceof h) == false) goto L9;
        wc(r6);
        return;
    }

    private final void wc(View r4) {
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView((Activity) r1, r4);
    }

    private final void xc(int r5) {
        g r0 = this.a;
        g r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("mPresenter");
        r0 = null;
    L6:
        if (r5 < r0.b3()) goto L9;
        m.w("FrameMainPage", "invaild index " + r5, new Object[0]);
        return;
    L9:
        g r6 = this.a;
        if (r6 != null) goto L12;
        Intrinsics.x("mPresenter");
    L13:
        Long r7 = ((FrameMainPresenter) r1).ef().f();
        if (r7 != null) goto L17;
        return;
    L17:
        if (r7.longValue() != 8) goto L20;
        com.yy.hiyo.videorecord.utils.a.a.f("MTV_mode_btn_click");
        return;
    L20:
        return;
    L12:
        r1 = r6;
        goto L13
    }

    @NotNull
    public View getPage() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((g) r1);
    }

    public void setPresenter(@NotNull g r6) {
        Intrinsics.checkNotNullParameter(r6, "presenter");
        m.l("FrameMainPage", "setPresenter===", new Object[0]);
        this.a = r6;
        g r0 = null;
        if (r6 != null) goto L5;
        Intrinsics.x("mPresenter");
        g r2 = null;
    L6:
        com.yy.appbase.safelivedata.a<Boolean> r3 = r2.D0();
        g r4 = this.a;
        if (r4 != null) goto L9;
        Intrinsics.x("mPresenter");
        r4 = null;
    L9:
        r3.j(r4.mo770getLifeCycleOwner(), new com.yy.hiyo.record.record.frame.a(this));
        final FrameMainPresenter r7 = (FrameMainPresenter) r6;
        g r5 = this.a;
        if (r5 != null) goto L12;
        Intrinsics.x("mPresenter");
        r5 = null;
    L12:
        t<ArrayList<Long>> r8 = ((FrameMainPresenter) r5).ff();
        g r9 = this.a;
        if (r9 != null) goto L15;
        Intrinsics.x("mPresenter");
        r9 = null;
    L15:
        r8.j(r9.mo770getLifeCycleOwner(), new com.yy.hiyo.record.record.frame.b(this, r7));
        g r10 = this.a;
        if (r10 != null) goto L18;
        Intrinsics.x("mPresenter");
        r10 = null;
    L18:
        com.yy.appbase.safelivedata.a<Long> r11 = ((FrameMainPresenter) r10).ef();
        g r12 = this.a;
        if (r12 != null) goto L21;
        Intrinsics.x("mPresenter");
        r12 = null;
    L21:
        r11.j(r12.mo770getLifeCycleOwner(), new com.yy.hiyo.record.record.frame.c(r7, this));
        initView();
        g r13 = this.a;
        if (r13 != null) goto L24;
        Intrinsics.x("mPresenter");
    L25:
        r0.Rd();
        return;
    L24:
        r0 = r13;
        goto L25
    L5:
        r2 = r6;
        goto L6
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
