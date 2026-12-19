package com.yy.hiyo.bbs.bussiness.tag.topcontribution;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.TabId;
import com.yy.hiyo.bbs.databinding.s3;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.viewpager.YYViewPager;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class e extends YYFrameLayout {

    @NotNull
    private final String a;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.topcontribution.a b;

    @NotNull
    private final s3 c;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.e> d;
    private com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.a f;
    private f g;

    @NotNull
    private List<Object> h;

    public static final class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_detail_list_pg_differ_tab_click").p("tag_id", e.mc(this.a)));
            e.lc(this.a).onPageSelected(r4);
        }
    }

    public static final class b implements t {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfos");
            if (r4.isEmpty() == false) goto L5;
            return;
        L5:
            UserInfoKS r5 = r4.get(0);
            g.R(e.jc(this.a).d, r5.avatar + x1.r(), R.drawable.icon_avatar_default_female);
            CircleImageView r0 = e.jc(this.a).d;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.bottomAvatar");
            k.Y(r0);
            e.jc(this.a).h.setText(r5.nick);
            YYTextView r6 = e.jc(this.a).h;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.bottomNick");
            k.Y(r6);
        }
    }

    public e(@NotNull Context r4, @NotNull String r5, @NotNull com.yy.hiyo.bbs.bussiness.tag.topcontribution.a r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "tagId");
        Intrinsics.checkNotNullParameter(r6, "callBack");
        super(r4);
        this.a = r5;
        this.b = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        s3 r9 = s3.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Win…ributionBinding::inflate)");
        this.c = r9;
        this.d = new ArrayList();
        this.h = new ArrayList();
        pc();
        xc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = s3.c(r10, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(e r0, View r1) {
        qc(r0, r1);
    }

    public static /* synthetic */ void hc(e r0, View r1) {
        uc(r0, r1);
    }

    public static final /* synthetic */ s3 jc(e r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.topcontribution.a lc(e r0) {
        return r0.b;
    }

    public static final /* synthetic */ String mc(e r0) {
        return r0.a;
    }

    private final void pc() {
        this.c.r.setNavigationOnClickListener(new c(this));
        this.c.m.setOnClickListener(new d(this));
        this.c.o.L(false);
        this.c.o.K(false);
        this.c.n.setLayoutManager(new LinearLayoutManager(getContext()));
        f r0 = new f();
        this.g = r0;
        r0.y(this.h);
        f r1 = this.g;
        f r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mAdapter");
        r1 = null;
    L5:
        r1.w(String.class, com.yy.hiyo.bbs.bussiness.tag.topcontribution.vh.d.d.a());
        f r3 = this.g;
        if (r3 != null) goto L8;
        Intrinsics.x("mAdapter");
        r3 = null;
    L8:
        r3.w(com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a.class, com.yy.hiyo.bbs.bussiness.tag.topcontribution.vh.c.g.a(null));
        YYRecyclerView r4 = this.c.n;
        f r5 = this.g;
        if (r5 != null) goto L11;
        Intrinsics.x("mAdapter");
    L12:
        r4.setAdapter(r2);
        return;
    L11:
        r2 = r5;
        goto L12
    }

    private static final void qc(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Context r2 = r0.getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) r2).onBackPressed();
    }

    private static final void uc(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.d0();
    }

    private final void xc() {
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.a r0 = this.b;
        TabId r1 = TabId.INFLUENCE;
        Object r2 = r0.pa(r1.ordinal());
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.View");
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.a r3 = this.b;
        TabId r4 = TabId.ACTIVE;
        Object r5 = r3.pa(r4.ordinal());
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.View");
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.a r6 = this.b;
        TabId r7 = TabId.NEW;
        Object r8 = r6.pa(r7.ordinal());
        Intrinsics.f(r8, "null cannot be cast to non-null type android.view.View");
        List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.e> r9 = this.d;
        String r10 = x0.k(R.string.title_tab_influence);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.title_tab_influence)");
        r9.add(new com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.e((View) r2, r10, r1));
        List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.e> r11 = this.d;
        String r12 = x0.k(R.string.title_tab_active);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.title_tab_active)");
        r11.add(new com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.e((View) r5, r12, r4));
        List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.e> r13 = this.d;
        String r14 = x0.k(R.string.title_tab_new);
        Intrinsics.checkNotNullExpressionValue(r14, "getString(R.string.title_tab_new)");
        r13.add(new com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.e((View) r8, r14, r7));
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.a r15 = new com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.a();
        this.f = r15;
        r15.b(this.d);
        YYViewPager r16 = this.c.s;
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.a r17 = this.f;
        if (r17 != null) goto L5;
        Intrinsics.x("mBoardTabAdapter");
        r17 = null;
    L5:
        r16.setAdapter(r17);
        s3 r18 = this.c;
        r18.q.setViewPager(r18.s);
        this.c.s.addOnPageChangeListener(new a(this));
    }

    public final void Ac(@NotNull com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "bean");
        YYView r0 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.bottomBg");
        k.Y(r0);
        YYTextView r1 = this.c.j;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.bottomRankTv");
        k.E(r1);
        RecycleImageView r2 = this.c.i;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.bottomRankIv");
        k.E(r2);
        int r3 = r7.b();
        if (r3 == 1) goto L17;
        if (r3 != 2) goto L6;
        RecycleImageView r4 = this.c.i;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.bottomRankIv");
        k.Y(r4);
        RecycleImageView r5 = this.c.i;
        int r6 = R.drawable.icon_rank_second;
    L18:
        r5.setImageResource(r6);
    L20:
        if (r8 != 1) goto L28;
        int r9 = r7.b();
        if (2 > r9) goto L25;
        if (r9 >= 101) goto L25;
        boolean r10 = true;
    L26:
        if (r10 == false) goto L36;
        YYTextView r11 = this.c.g;
        String r12 = x0.l(R.string.title_get_like_gap, new Object[]{Integer.valueOf(r7.a())});
    L35:
        r11.setText(r12);
        YYTextView r13 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.bottomContent");
        k.Y(r13);
    L37:
        ((g0) ServiceManagerProxy.c().U(g0.class)).EB(com.yy.appbase.account.b.n(), new b(this));
        return;
    L36:
        YYTextView r14 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.bottomContent");
        k.E(r14);
    L25:
        r10 = false;
        goto L26
    L28:
        int r15 = r7.b();
        if (2 > r15) goto L32;
        if (r15 >= 101) goto L32;
        boolean r16 = true;
    L33:
        if (r16 == false) goto L36;
        r11 = this.c.g;
        r12 = x0.l(R.string.title_active_rate_gap, new Object[]{Integer.valueOf(r7.a())});
    L32:
        r16 = false;
        goto L33
    L6:
        if (r3 == 3) goto L15;
        YYTextView r17 = this.c.j;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.bottomRankTv");
        k.Y(r17);
        if (r7.b() != 0) goto L10;
    L13:
        YYTextView r18 = this.c.j;
        String r19 = "100+";
    L14:
        r18.setText(r19);
        goto L20
    L10:
        if (r7.b() > 100) goto L13;
        r18 = this.c.j;
        r19 = String.valueOf(r7.b());
        goto L14
    L15:
        RecycleImageView r20 = this.c.i;
        Intrinsics.checkNotNullExpressionValue(r20, "binding.bottomRankIv");
        k.Y(r20);
        r5 = this.c.i;
        r6 = R.drawable.icon_rank_third;
        goto L18
    L17:
        RecycleImageView r21 = this.c.i;
        Intrinsics.checkNotNullExpressionValue(r21, "binding.bottomRankIv");
        k.Y(r21);
        r5 = this.c.i;
        r6 = R.drawable.icon_rank_first;
        goto L18
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull List<? extends Object> r4) {
        Intrinsics.checkNotNullParameter(r4, "datas");
        if ((!r4.isEmpty()) == false) goto L8;
        YYLinearLayout r0 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.adminLayout");
        k.Y(r0);
        this.h.clear();
        List<Object> r1 = this.h;
        String r2 = x0.k(R.string.title_admins);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.title_admins)");
        r1.add(r2);
        this.h.addAll(r4);
        f r5 = this.g;
        if (r5 != null) goto L7;
        Intrinsics.x("mAdapter");
        r5 = null;
    L7:
        r5.notifyDataSetChanged();
        return;
    L8:
        YYLinearLayout r6 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.adminLayout");
        k.E(r6);
    }

    public final void setJumpUrl(boolean r2) {
        YYImageView r0 = this.c.m;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 4;
        goto L6
    }

    public final void wc() {
        YYView r0 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.bottomBg");
        k.E(r0);
        RecycleImageView r1 = this.c.i;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.bottomRankIv");
        k.E(r1);
        YYTextView r2 = this.c.j;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.bottomRankTv");
        k.E(r2);
        YYTextView r3 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.bottomContent");
        k.E(r3);
        CircleImageView r4 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.bottomAvatar");
        k.E(r4);
        YYTextView r5 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.bottomNick");
        k.E(r5);
    }
}
