package com.yy.hiyo.channel.plugins.general.party.panel;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.plugins.general.databinding.p;
import com.yy.hiyo.channel.plugins.general.party.panel.room.PartyRoomPage;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.GameLobbyPresenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c extends l {

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> a;

    @Nullable
    private DefaultWindow b;

    @NotNull
    private final p c;

    @NotNull
    private final a d;

    @NotNull
    private final List<d> f;
    private int g;

    @SourceDebugExtension
    private static final class a extends PagerAdapter {

        @NotNull
        private final List<d> h;

        public a() {
            this.h = new ArrayList();
        }

        public final void b(@NotNull List<d> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            this.h.clear();
            this.h.addAll(r2);
            notifyDataSetChanged();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r1, "container");
            Intrinsics.checkNotNullParameter(r3, "object");
            if ((r3 instanceof View) == false) goto L6;
            r1.removeView((View) r3);
            return;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.h.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int r2) {
            return this.h.get(r2).a();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "container");
            m.l(com.yy.appbase.extensions.b.a(this), "instantiateItem pos = " + r5, new Object[0]);
            View r6 = this.h.get(r5).b();
            if (r6.getParent() != null) goto L5;
        L13:
            r4.addView(r6);
            return r6;
        L5:
            if ((r6.getParent() instanceof ViewGroup) == false) goto L13;
            ViewParent r0 = r6.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r0).removeView(r6);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (g.f == false) goto L13;
            throw e;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "object");
            return Intrinsics.c(r2, r3);
        }
    }

    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r2, float r3, int r4) {
            m.l(com.yy.appbase.extensions.b.a(this), "onPageScrolled pos = " + r2, new Object[0]);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            m.l(com.yy.appbase.extensions.b.a(this), "onPageSelected pos = " + r4, new Object[0]);
            c.X(this.a, r4);
            c r5 = this.a;
            c.W(r5, c.V(r5));
        }
    }

    public c(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r5) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super(r5.getContext());
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        p r7 = p.c(r2, this, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, fal…rtyPanelBinding::inflate)");
        this.c = r7;
        this.d = new a();
        this.f = new ArrayList();
        dimBackground(true);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = p.c(r8, this, false);
        goto L7
    }

    public static /* synthetic */ void U(View r0) {
        d0(r0);
    }

    public static final /* synthetic */ int V(c r0) {
        return r0.g;
    }

    public static final /* synthetic */ void W(c r0, int r1) {
        r0.b0(r1);
    }

    public static final /* synthetic */ void X(c r0, int r1) {
        r0.g = r1;
    }

    private final void Y() {
        List<d> r1 = this.f;
        PartyRoomPage r3 = new PartyRoomPage(this.a, null, 2, null);
        if (this.a.getChannel().t().baseInfo.isFamily() == false) goto L5;
        int r4 = R.string.tips_family_party_tab_party;
    L6:
        String r5 = x0.k(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "if (mvpContext.channel.c…_party)\n                }");
        r1.add(new d(r3, r5));
        View r2 = ((GameLobbyPresenter) this.a.getPresenter(GameLobbyPresenter.class)).Mf();
        if (r2.getParent() != null) goto L9;
    L17:
        List<d> r6 = this.f;
        String r7 = x0.k(R.string.tips_general_party_tab_teamup);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.tips_general_party_tab_teamup)");
        r6.add(new d(r2, r7));
        ((GameLobbyPresenter) this.a.getPresenter(GameLobbyPresenter.class)).fg();
        return;
    L9:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L17;
        ViewParent r8 = r2.getParent();     // Catch: Exception -> L12
        Intrinsics.f(r8, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L12
        ((ViewGroup) r8).removeView(r2);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L17;
        throw e;
    L5:
        r4 = R.string.tips_general_party_tab_party;
        goto L6
    }

    private final void Z() {
        this.d.b(this.f);
        this.c.d.setAdapter(this.d);
        p r0 = this.c;
        r0.c.setViewPager(r0.d);
        this.c.d.addOnPageChangeListener(new b(this));
        this.c.d.setCurrentItem(this.g);
    }

    private final void b0(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == false) goto L15;
        KeyEvent.Callback r4 = this.f.get(r3).b();
        if ((r4 instanceof com.yy.hiyo.channel.plugins.general.party.panel.a) == false) goto L11;
        com.yy.hiyo.channel.plugins.general.party.panel.a r5 = (com.yy.hiyo.channel.plugins.general.party.panel.a) r4;
    L12:
        if (r5 == null) goto L16;
        r5.onShow();
        return;
    L16:
        return;
    L11:
        r5 = null;
        goto L12
    L15:
        return;
    L5:
        if (r3 >= this.c.c.getTabCount()) goto L7;
        r0 = true;
        goto L7
    }

    private static final void d0(View r0) {
    }

    private final void initView() {
        Y();
        Z();
    }

    public final void c0() {
        AbstractWindow r0 = ((h) ServiceManagerProxy.getService(h.class)).mN().k2().f();
        if ((r0 instanceof DefaultWindow) == false) goto L5;
        DefaultWindow r1 = (DefaultWindow) r0;
    L6:
        if (r1 == null) goto L11;
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, CommonExtensionsKt.d(450).intValue());
        r2.addRule(12);
        this.c.b().setOnClickListener(new com.yy.hiyo.channel.plugins.general.party.panel.b());
        setContent(this.c.b(), r2);
        this.b = r1;
        e0 r3 = r1.getPanelLayer();
        if (r3 == null) goto L12;
        r3.xc(this, false);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        this.b = null;
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShown() {
        super.onShown();
        b0(this.g);
    }
}
