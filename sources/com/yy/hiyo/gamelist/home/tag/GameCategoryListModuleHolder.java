package com.yy.hiyo.gamelist.home.tag;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameCategoryListModuleHolder extends com.yy.hiyo.gamelist.home.adapter.module.b<GameCategoryListModuleData> implements com.yy.framework.core.t {

    @NotNull
    public static final b p = null;

    @NotNull
    private final SlidingTabLayout g;

    @NotNull
    private final View h;

    @NotNull
    private final RecycleImageView i;

    @NotNull
    private final ViewPager j;

    @Nullable
    private Integer k;
    private SlidingTabLayout l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final d o;

    public static final class a extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ GameCategoryListModuleHolder a;

        a(GameCategoryListModuleHolder r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            GameCategoryListModuleHolder.T(this.a, Integer.valueOf(r3));
            GameCategoryListModuleHolder.U(this.a, r3);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c extends PagerAdapter {
        final /* synthetic */ List<PageInfo> h;
        final /* synthetic */ GameCategoryListModuleHolder i;

        c(List<PageInfo> r1, GameCategoryListModuleHolder r2) {
            this.h = r1;
            this.i = r2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
            Intrinsics.checkNotNullParameter(r2, "container");
            Intrinsics.checkNotNullParameter(r4, "object");
            List<PageInfo> r5 = this.h;
            if (r5 == null) goto L9;
            PageInfo r6 = r5.get(r3);
            if (r6 == null) goto L9;
            r6.e(r2);
            return;
        L9:
            throw new Exception("categoryList is null");
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            List<PageInfo> r0 = this.h;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int r2) {
            List<PageInfo> r0 = this.h;
            if (r0 == null) goto L9;
            PageInfo r3 = r0.get(r2);
            if (r3 == null) goto L9;
            m r4 = r3.c();
            if (r4 == null) goto L9;
            return r4.b();
        L9:
            return null;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "container");
            List<PageInfo> r0 = this.h;
            if (r0 == null) goto L11;
            PageInfo r1 = r0.get(r4);
            if (r1 == null) goto L11;
            View r5 = r1.d(r3, null, null);
            if (GameCategoryListModuleHolder.R(this.i).getCurrentItem() != r4) goto L9;
            r1.g();
        L9:
            return r5;
        L11:
            throw new Exception("categoryList is null");
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "object");
            if (r2 != r3) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public static final class d implements l {
        final /* synthetic */ GameCategoryListModuleHolder a;

        d(GameCategoryListModuleHolder r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.gamelist.home.tag.l
        public void a(@Nullable m r2) {
            if (r2 == null) goto L17;
            GameCategoryListModuleData r0 = (GameCategoryListModuleData) this.a.w();
            if (r0 == null) goto L6;
            TagPresenter r1 = r0.getPresenter();
        L7:
            if (r1 == null) goto L13;
            LiveData<List<m>> r3 = r1.gb();
            if (r3 == null) goto L13;
            List<m> r4 = r3.f();
            if (r4 == null) goto L13;
            int r5 = r4.indexOf(r2);
        L14:
            if (r5 < 0) goto L18;
            GameCategoryListModuleHolder.U(this.a, r5);
            return;
        L18:
            return;
        L13:
            r5 = -1;
            goto L14
        L6:
            r1 = null;
            goto L7
        }

        @Override // com.yy.hiyo.gamelist.home.tag.l
        @Nullable
        public com.yy.hiyo.gamelist.base.bean.f x() {
            return null;
        }
    }

    static {
        p = new b(null);
    }

    public GameCategoryListModuleHolder(@NotNull ModuleContainer r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4);
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.NONE;
        this.m = kotlin.k.a(r0, GameCategoryListModuleHolder$mTabRect$2.INSTANCE);
        this.n = kotlin.k.a(r0, GameCategoryListModuleHolder$mItemRect$2.INSTANCE);
        this.o = new d(this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.k, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.p, this);
        View r1 = View.inflate(r4.getContext(), R.layout.module_game_category_list, null);
        r4.setModuleContentView(r1);
        View r5 = r1.findViewById(R.id.tabLayout);
        Intrinsics.checkNotNullExpressionValue(r5, "contentView.findViewById(R.id.tabLayout)");
        this.g = (SlidingTabLayout) r5;
        View r6 = r1.findViewById(R.id.contentLayout);
        Intrinsics.checkNotNullExpressionValue(r6, "contentView.findViewById(R.id.contentLayout)");
        this.h = r6;
        View r7 = r1.findViewById(R.id.moreTagBtn);
        Intrinsics.checkNotNullExpressionValue(r7, "contentView.findViewById(R.id.moreTagBtn)");
        RecycleImageView r8 = (RecycleImageView) r7;
        this.i = r8;
        View r2 = r1.findViewById(R.id.viewPager);
        Intrinsics.checkNotNullExpressionValue(r2, "contentView.findViewById(R.id.viewPager)");
        ViewPager r3 = (ViewPager) r2;
        this.j = r3;
        r3.addOnPageChangeListener(new a(this));
        r8.setOnClickListener(new g(this));
    }

    public static /* synthetic */ void N(GameCategoryListModuleHolder r0, View r1) {
        Q(r0, r1);
    }

    public static /* synthetic */ void O(GameCategoryListModuleHolder r0, com.yy.framework.service.d r1) {
        Y(r0, r1);
    }

    public static /* synthetic */ void P(GameCategoryListModuleHolder r0, com.yy.framework.service.d r1) {
        W(r0, r1);
    }

    private static final void Q(GameCategoryListModuleHolder r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.framework.core.v.r().e(com.yy.appbase.a.m.b, r1.o);
    }

    public static final /* synthetic */ ViewPager R(GameCategoryListModuleHolder r0) {
        return r0.j;
    }

    public static final /* synthetic */ PagerAdapter S(GameCategoryListModuleHolder r0, List r1) {
        return r0.V(r1);
    }

    public static final /* synthetic */ void T(GameCategoryListModuleHolder r0, Integer r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void U(GameCategoryListModuleHolder r0, int r1) {
        r0.a0(r1);
    }

    private final PagerAdapter V(List<PageInfo> r3) {
        c r0 = new c(r3, this);
        this.j.setAdapter(r0);
        this.j.setOffscreenPageLimit(2);
        this.g.setViewPager(this.j);
        SlidingTabLayout r4 = this.l;
        if (r4 == null) goto L7;
        if (r4 != null) goto L6;
        Intrinsics.x("mFloatTabLayout");
        r4 = null;
    L6:
        r4.setViewPager(this.j);
    L7:
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void W(GameCategoryListModuleHolder r1, com.yy.framework.service.d r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.base.g.r == false) goto L8;
        GameCategoryListModuleData r3 = (GameCategoryListModuleData) r1.w();
        if (r3 == null) goto L9;
        r3.initPresenter(new GameCategoryListModuleHolder$notify$1$1(r1));
        return;
    L9:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Y(GameCategoryListModuleHolder r1, com.yy.framework.service.d r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.base.g.r == false) goto L8;
        GameCategoryListModuleData r3 = (GameCategoryListModuleData) r1.w();
        if (r3 == null) goto L9;
        r3.initPresenter(new GameCategoryListModuleHolder$onBindView$1$1(r1));
        return;
    L9:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a0(int r7) {
        GameCategoryListModuleData r0 = (GameCategoryListModuleData) w();
        if (r0 != null) goto L5;
        return;
    L5:
        TagPresenter r1 = r0.getPresenter();
        if (r1 == null) goto L28;
        List<PageInfo> r2 = r1.gf(r0.getShowLimit(), null).f();
        if (r2 == null) goto L22;
        Intrinsics.checkNotNullExpressionValue(r2, "value");
        int r3 = 0;
        Iterator<T> r4 = r2.iterator();
    L11:
        if (r4.hasNext() == false) goto L22;
        Object r5 = r4.next();
        int r6 = r3 + 1;
        if (r3 >= 0) goto L15;
        kotlin.collections.r.v();
    L15:
        PageInfo r8 = (PageInfo) r5;
        if (r3 != r7) goto L20;
        r1.b9(r8);
        r8.g();
        x r9 = r8.b();
        if (r9 == null) goto L21;
        r9.wc(r0);
    L21:
        r3 = r6;
        goto L11
    L20:
        r8.f();
    L22:
        this.g.setCurrentTab(r7);
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        X((GameCategoryListModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void D(AItemData r1) {
        Z((GameCategoryListModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void L(AModuleData r1) {
        X((GameCategoryListModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void M(AModuleData r1) {
        Z((GameCategoryListModuleData) r1);
    }

    protected void X(@NotNull GameCategoryListModuleData r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.L(r7);
        TagPresenter r0 = r7.getPresenter();
        StringBuilder r1 = new StringBuilder();
        r1.append("onBindView presenter has init: ");
        boolean r2 = true;
        int r3 = 0;
        if (r0 == null) goto L5;
        boolean r4 = true;
    L6:
        r1.append(r4);
        com.yy.base.logger.m.b("GameCategoryListModuleParser", r1.toString(), new Object[0]);
        if (r0 != null) goto L11;
        com.yy.appbase.service.c0 r8 = ServiceManagerProxy.d();
        if (r8 == null) goto L28;
        r8.d(com.yy.framework.service.d.class, new f(this));
        return;
    L28:
        return;
    L11:
        List<PageInfo> r9 = r0.gf(r7.getShowLimit(), null).f();
        if (r9 != null) goto L14;
    L17:
        View r10 = this.h;
        if (r2 == false) goto L20;
        com.yy.weight.extensions.k.E(r10);
    L21:
        Integer r11 = this.k;
        if (r11 != null) goto L24;
        r3 = r0.Sa();
    L26:
        this.k = Integer.valueOf(r3);
        a0(r3);
        return;
    L24:
        if (r11 == null) goto L26;
        r3 = r11.intValue();
        goto L26
    L20:
        com.yy.weight.extensions.k.Y(r10);
        goto L21
    L14:
        if (r9.isEmpty() == true) goto L17;
        r2 = false;
        goto L17
    L5:
        r4 = false;
        goto L6
    }

    protected void Z(@NotNull GameCategoryListModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        X(r2);
        super.M(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r5) {
        boolean r1 = false;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L12;
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L25;
        r6.d(com.yy.framework.service.d.class, new h(this));
        return;
    L25:
        return;
    L12:
        if (r5 != null) goto L14;
    L16:
        if (r1 == true) goto L18;
        return;
    L18:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L28;
        GameCategoryListModuleData r7 = (GameCategoryListModuleData) w();
        if (r7 != null) goto L22;
        return;
    L22:
        if (r7.getCategoryList().size() > 1) goto L30;
        GameTagModel.a.t();
        return;
    L30:
        return;
    L28:
        return;
    L14:
        if (r5.a != com.yy.framework.core.e.p) goto L16;
        r1 = true;
        goto L16
    L5:
        if (r5.a != com.yy.framework.core.e.k) goto L7;
        r2 = true;
        goto L8
    }
}
