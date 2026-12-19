package com.yy.hiyo.module.setting.privacy;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public class PrivacyWindow extends DefaultWindow implements View.OnClickListener {
    private final Context a;
    private final com.yy.hiyo.module.setting.privacy.a b;
    private SimpleTitleBar c;
    private PrivacyItemView d;
    private YYLinearLayout f;
    private PrivacyItemView g;
    private PrivacyItemView h;
    private PrivacyItemView i;
    private PrivacyItemView j;
    private PrivacyItemView k;
    private PrivacyItemView l;
    private PrivacyItemView m;
    private PrivacyItemView n;
    private long o;
    private long p;
    private long q;
    private long r;
    private long s;
    private long t;
    private long u;
    private long v;
    private long w;

    class a implements View.OnClickListener {
        final /* synthetic */ PrivacyWindow a;

        a(PrivacyWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            PrivacyWindow.Jc(this.a).onFinish();
        }
    }

    public PrivacyWindow(Context r2, com.yy.hiyo.module.setting.privacy.a r3) {
        super(r2, r3, "Privacy");
        this.a = r2;
        this.b = r3;
        Kc();
    }

    public static /* synthetic */ Unit Ac(PrivacyWindow r0, Boolean r1) {
        return r0.Mc(r1);
    }

    public static /* synthetic */ Unit Bc(PrivacyWindow r0, Boolean r1) {
        return r0.Yc(r1);
    }

    public static /* synthetic */ Unit Cc(PrivacyWindow r0, Boolean r1) {
        return r0.Sc(r1);
    }

    public static /* synthetic */ Unit Ec(PrivacyWindow r0, Boolean r1) {
        return r0.Nc(r1);
    }

    public static /* synthetic */ Unit Fc(PrivacyWindow r0, Boolean r1) {
        return r0.Vc(r1);
    }

    public static /* synthetic */ Unit Ic(PrivacyWindow r0, Boolean r1) {
        return r0.Tc(r1);
    }

    static /* synthetic */ com.yy.hiyo.module.setting.privacy.a Jc(PrivacyWindow r0) {
        return r0.b;
    }

    private void Kc() {
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.window_privacy, null);
        this.c = (SimpleTitleBar) r0.findViewById(R.id.stb_title);
        this.d = (PrivacyItemView) r0.findViewById(R.id.ll_location);
        this.f = (YYLinearLayout) r0.findViewById(R.id.ll_permission);
        this.g = (PrivacyItemView) r0.findViewById(R.id.ll_recommendation);
        this.h = (PrivacyItemView) r0.findViewById(R.id.ll_recommendation_discover);
        this.i = (PrivacyItemView) r0.findViewById(R.id.ll_notify_followed);
        this.j = (PrivacyItemView) r0.findViewById(R.id.ll_alter_window_permission);
        this.k = (PrivacyItemView) r0.findViewById(R.id.ll_personalized_recommend);
        this.l = (PrivacyItemView) r0.findViewById(R.id.ll_hide_my_sex);
        this.m = (PrivacyItemView) r0.findViewById(R.id.ll_hide_my_birthday);
        this.n = (PrivacyItemView) r0.findViewById(R.id.ll_forbid_download_pic);
        getBaseLayer().addView(r0);
        this.c.setLeftTitle(x0.k(R.string.privacy));
        this.c.C3(R.drawable.icon_nav_back, new a(this));
        this.d.setOnClickListener(this);
        this.d.setOnCheckedChanged(new i(this));
        this.f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.g.setOnCheckedChanged(new j(this));
        this.h.setOnClickListener(this);
        this.h.setOnCheckedChanged(new k(this));
        this.i.setOnClickListener(this);
        this.i.setOnCheckedChanged(new l(this));
        this.j.setOnClickListener(this);
        this.j.setOnCheckedChanged(new m(this));
        this.k.setOnClickListener(this);
        this.k.setOnCheckedChanged(new n(this));
        this.l.setOnClickListener(this);
        this.l.setOnCheckedChanged(new o(this));
        this.m.setOnClickListener(this);
        this.m.setOnCheckedChanged(new p(this));
        this.n.setOnClickListener(this);
        this.n.setOnCheckedChanged(new q(this));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("function_id", "show"));
        if (d1.g("key_alter_permission_window", false) == false) goto L5;
        long r1 = 1;
    L6:
        this.s = r1;
        qd(this.s);
        return;
    L5:
        r1 = 0;
        goto L6
    }

    private /* synthetic */ Unit Mc(Boolean r1) {
        gd();
        return Unit.a;
    }

    private /* synthetic */ Unit Nc(Boolean r1) {
        od();
        return Unit.a;
    }

    private /* synthetic */ Unit Oc(Boolean r1) {
        kd();
        return Unit.a;
    }

    private /* synthetic */ Unit Sc(Boolean r1) {
        hd();
        return Unit.a;
    }

    private /* synthetic */ Unit Tc(Boolean r1) {
        bd();
        return Unit.a;
    }

    private /* synthetic */ Unit Uc(Boolean r1) {
        id();
        return Unit.a;
    }

    private /* synthetic */ Unit Vc(Boolean r1) {
        ed();
        return Unit.a;
    }

    private /* synthetic */ Unit Yc(Boolean r1) {
        dd();
        return Unit.a;
    }

    private /* synthetic */ Unit ad(Boolean r1) {
        cd();
        return Unit.a;
    }

    private void bd() {
        if (this.s != 1) goto L5;
        long r0 = 0;
    L6:
        this.s = r0;
        if (r0 != 1) goto L9;
        boolean r1 = true;
    L10:
        d1.u("key_alter_permission_window", r1);
        return;
    L9:
        r1 = false;
        goto L10
    L5:
        r0 = 1;
        goto L6
    }

    private void cd() {
        com.yy.hiyo.module.setting.privacy.a r0 = this.b;
        if (r0 == null) goto L9;
        long r3 = 1;
        if (this.w != 1) goto L7;
        r3 = 0;
    L7:
        r0.YB(r3);
        return;
    }

    private void dd() {
        com.yy.hiyo.module.setting.privacy.a r0 = this.b;
        if (r0 == null) goto L9;
        long r3 = 1;
        if (this.v != 1) goto L7;
        r3 = 0;
    L7:
        r0.Iz(r3);
        return;
    }

    private void ed() {
        com.yy.hiyo.module.setting.privacy.a r0 = this.b;
        if (r0 == null) goto L9;
        long r3 = 1;
        if (this.u != 1) goto L7;
        r3 = 0;
    L7:
        r0.Es(r3);
        return;
    }

    private void gd() {
        com.yy.hiyo.module.setting.privacy.a r0 = this.b;
        if (r0 == null) goto L9;
        long r3 = 1;
        if (this.o != 1) goto L7;
        r3 = 0;
    L7:
        this.o = r3;
        r0.wt(r3);
        return;
    }

    private void hd() {
        com.yy.hiyo.module.setting.privacy.a r0 = this.b;
        if (r0 == null) goto L9;
        long r3 = 1;
        if (this.r != 1) goto L7;
        r3 = 0;
    L7:
        this.r = r3;
        r0.ZN(r3);
        return;
    }

    private void id() {
        com.yy.hiyo.module.setting.privacy.a r0 = this.b;
        if (r0 == null) goto L9;
        long r3 = 1;
        if (this.t != 1) goto L7;
        r3 = 0;
    L7:
        r0.IK(r3);
        return;
    }

    private void kd() {
        com.yy.hiyo.module.setting.privacy.a r0 = this.b;
        if (r0 == null) goto L9;
        long r3 = 1;
        if (this.q != 1) goto L7;
        r3 = 0;
    L7:
        this.q = r3;
        r0.sf(r3);
        return;
    }

    private void od() {
        com.yy.hiyo.module.setting.privacy.a r0 = this.b;
        if (r0 == null) goto L9;
        long r3 = 1;
        if (this.p != 1) goto L7;
        r3 = 0;
    L7:
        this.p = r3;
        r0.VL(r3);
        return;
    }

    private void pd() {
        com.yy.hiyo.module.setting.privacy.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.v2();
        return;
    }

    public static /* synthetic */ Unit uc(PrivacyWindow r0, Boolean r1) {
        return r0.Uc(r1);
    }

    public static /* synthetic */ Unit wc(PrivacyWindow r0, Boolean r1) {
        return r0.Oc(r1);
    }

    public static /* synthetic */ Unit xc(PrivacyWindow r0, Boolean r1) {
        return r0.ad(r1);
    }

    public void Bd(UserInfoKS r4) {
        if (r4 == null) goto L5;
        wd(r4.hideLocation);
        zd(r4.hideRecomm);
        yd(r4.hn);
        Cd(r4.om);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("enter_stranger_state", String.valueOf(r4.hn)));
        return;
    }

    public void Cd(long r5) {
        this.r = r5;
        PrivacyItemView r0 = this.i;
        if (r5 != 1) goto L5;
        boolean r6 = true;
    L6:
        r0.u3(r6);
        return;
    L5:
        r6 = false;
        goto L6
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        int r3 = r2.getId();
        if (r3 != R.id.ll_location) goto L6;
        gd();
        return;
    L6:
        if (r3 != R.id.ll_recommendation) goto L9;
        od();
        return;
    L9:
        if (r3 != R.id.ll_permission) goto L12;
        pd();
        return;
    L12:
        if (r3 != R.id.ll_recommendation_discover) goto L15;
        kd();
        return;
    L15:
        if (r3 != R.id.ll_notify_followed) goto L18;
        hd();
        return;
    L18:
        if (r3 != R.id.ll_alter_window_permission) goto L21;
        bd();
        return;
    L21:
        if (r3 != R.id.ll_personalized_recommend) goto L24;
        id();
        return;
    L24:
        if (r3 != R.id.ll_hide_my_sex) goto L27;
        ed();
        return;
    L27:
        if (r3 != R.id.ll_hide_my_birthday) goto L30;
        dd();
        return;
    L30:
        if (r3 != R.id.ll_forbid_download_pic) goto L42;
        cd();
        return;
    }

    public void qd(long r5) {
        this.s = r5;
        PrivacyItemView r0 = this.j;
        if (r5 != 1) goto L5;
        boolean r6 = true;
    L6:
        r0.u3(r6);
        return;
    L5:
        r6 = false;
        goto L6
    }

    public void rd(long r5) {
        this.w = r5;
        PrivacyItemView r0 = this.n;
        if (r5 != 1) goto L5;
        boolean r6 = true;
    L6:
        r0.u3(r6);
        return;
    L5:
        r6 = false;
        goto L6
    }

    public void sd(long r5) {
        this.v = r5;
        PrivacyItemView r0 = this.m;
        if (r5 != 1) goto L5;
        boolean r6 = true;
    L6:
        r0.u3(r6);
        return;
    L5:
        r6 = false;
        goto L6
    }

    public void setPersonalizedRecommendVisibility(boolean r2) {
        PrivacyItemView r0 = this.k;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public void setRedPointVisible(int r2) {
        this.h.t3(r2);
    }

    public void vd(long r5) {
        this.u = r5;
        PrivacyItemView r0 = this.l;
        if (r5 != 1) goto L5;
        boolean r6 = true;
    L6:
        r0.u3(r6);
        return;
    L5:
        r6 = false;
        goto L6
    }

    public void wd(long r5) {
        this.o = r5;
        PrivacyItemView r0 = this.d;
        if (r5 != 1) goto L5;
        boolean r6 = true;
    L6:
        r0.u3(r6);
        return;
    L5:
        r6 = false;
        goto L6
    }

    public void xd(long r5) {
        this.t = r5;
        PrivacyItemView r0 = this.k;
        if (r5 != 1) goto L5;
        boolean r6 = true;
    L6:
        r0.u3(r6);
        return;
    L5:
        r6 = false;
        goto L6
    }

    public void yd(long r5) {
        this.q = r5;
        PrivacyItemView r0 = this.h;
        if (r5 != 1) goto L5;
        boolean r6 = true;
    L6:
        r0.u3(r6);
        return;
    L5:
        r6 = false;
        goto L6
    }

    public void zd(long r5) {
        this.p = r5;
        PrivacyItemView r0 = this.g;
        if (r5 != 1) goto L5;
        boolean r6 = true;
    L6:
        r0.u3(r6);
        return;
    L5:
        r6 = false;
        goto L6
    }
}
