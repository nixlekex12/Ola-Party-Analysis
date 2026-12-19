package com.yy.hiyo.gamelist.home.adapter.module.banner;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.inmobi.commons.core.configs.AdConfig;
import com.live.party.R;
import com.yy.appbase.ui.widget.banner.Banner;
import com.yy.base.utils.d1;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.hiyo.gamelist.home.HomeMainControllerNew;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.statistics.h;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.g;

/* JADX INFO: loaded from: classes8.dex */
public class c extends com.yy.hiyo.gamelist.home.adapter.module.b<BannerModuleItemData> {
    private Banner g;
    private int h;
    private d i;
    private g j;
    private boolean k;

    class a extends d {
        final /* synthetic */ c d;

        a(c r1) {
            this.d = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.appbase.ui.widget.banner.b
        public void e(int r1, View r2) {
            if (c.P(this.d) >= 0) goto L5;
            return;
        L5:
            if (((BannerModuleItemData) this.d.w()).itemList.size() <= c.P(this.d)) goto L9;
            AItemData r3 = ((BannerModuleItemData) this.d.w()).itemList.get(c.P(this.d));
            h.f.u(r3);
            return;
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public void g(int r1, View r2) {
            c.O(this.d, r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.appbase.ui.widget.banner.b
        public void i(int r2, View r3) {
            h r4 = h.f;
            if (r4.c(this.a) == false) goto L5;
            r4.J(((BannerModuleItemData) this.d.w()).itemList.get(r2));
        L5:
            c.Q(this.d, r2);
        }
    }

    public c(ModuleContainer r3) {
        super(r3);
        this.h = -1;
        Banner r0 = new Banner(r3.getContext());
        this.g = r0;
        r0.cd(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        this.g.ed(R.drawable.photo_wall_selected_spot);
        this.g.gd(R.drawable.photo_wall_spot);
        this.g.ad(com.scwang.smartrefresh.layout.util.b.b(10.0f));
        this.g.dd(6);
        this.g.bd(1000);
        this.g.Nc(true);
        a r1 = new a(this);
        this.i = r1;
        this.g.Vc(r1);
        r3.setModuleContentView(this.g);
    }

    public static /* synthetic */ void N(c r0) {
        r0.T();
    }

    static /* synthetic */ void O(c r0, int r1) {
        r0.R(r1);
    }

    static /* synthetic */ int P(c r0) {
        return r0.h;
    }

    static /* synthetic */ int Q(c r0, int r1) {
        r0.h = r1;
        return r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void R(int r2) {
        if (w() != 0) goto L5;
        return;
    L5:
        if (((BannerModuleItemData) w()).itemList.size() <= r2) goto L9;
        HomeMainControllerNew.a.c(((BannerModuleItemData) w()).itemList.get(r2));
        return;
    }

    private /* synthetic */ void T() {
        if (this.k == false) goto L6;
        this.g.od();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    protected /* bridge */ /* synthetic */ void A(AItemData r1) {
        U((BannerModuleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        if (com.yy.hiyo.amongus.base.c.a() == true) goto L10;
        g r0 = this.j;
        if (r0 != null) goto L7;
    L9:
        this.g.od();
        return;
    L7:
        if (r0.isShowing() == false) goto L9;
    L10:
        this.k = true;
        this.g.pd();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r1) {
        super.G(r1);
        this.g.pd();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    protected /* bridge */ /* synthetic */ void L(AModuleData r1) {
        U((BannerModuleItemData) r1);
    }

    public int S() {
        return this.h;
    }

    protected void U(BannerModuleItemData r5) {
        super.L(r5);
        Banner r0 = this.g;
        if (r0 == null) goto L11;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        int r2 = r1.width;
        int r3 = r5.width;
        if (r2 == r3) goto L9;
        int r4 = r1.height;
        int r6 = r5.height;
        if (r4 == r6) goto L9;
        r1.width = r3;
        r1.height = r6;
        this.g.setLayoutParams(r1);
    L9:
        this.i.l(r5.itemList);
        this.g.Ec();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void h() {
        super.h();
        if (com.yy.hiyo.amongus.base.c.a() == true) goto L5;
        return;
    L5:
        if (d1.g("among_us_has_show_banner_bubble" + com.yy.appbase.account.b.n(), false) == true) goto L9;
        View r0 = X2CUtils.inflate(J().getContext(), R.layout.layout_among_us_green_bubble, null);
        ((TextView) r0.findViewById(R.id.tips_content)).setText(R.string.among_us_banner_guide_tip);
        BubbleStyle r3 = (BubbleStyle) r0.findViewById(R.id.bfl_root);
        r3.setFillColor(i.e("#59CB31"));
        r3.setCornerRadius(w0.d(3.0f));
        g r4 = new g(r0, r3);
        this.j = r4;
        r4.m(true);
        this.j.l(true);
        this.j.p(w0.d(8.0f));
        this.j.r(this.g, BubbleStyle.ArrowDirection.Down, w0.d(6.0f));
        d1.u("among_us_has_show_banner_bubble" + com.yy.appbase.account.b.n(), true);
        com.yy.hiyo.amongus.base.c.b(false);
        this.j.setOnDismissListener(new b(this));
        return;
    }
}
