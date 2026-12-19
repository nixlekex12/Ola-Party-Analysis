package com.yy.hiyo.module.setting.main;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.app.ServiceManager;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.user.interest.InterestLabelSP;
import com.yy.weight.YYPlaceHolderView;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class e extends YYFrameLayout {
    private Context a;
    private com.yy.hiyo.module.setting.main.a b;
    private YYLinearLayout c;
    private YYLinearLayout d;
    private YYLinearLayout f;
    private YYLinearLayout g;
    private YYLinearLayout h;
    private YYLinearLayout i;
    private YYLinearLayout j;
    private YYLinearLayout k;
    private YYLinearLayout l;
    private YYLinearLayout m;
    private YYLinearLayout n;
    private YYLinearLayout o;
    private SimpleTitleBar p;
    private YYTextView q;
    private YYTextView r;
    private View s;
    private View t;
    private View u;
    private View v;
    private YYLinearLayout w;

    class a implements View.OnClickListener {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            e.jc(this.a).dJ();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            e.jc(this.a).Qy();
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            e.jc(this.a).ki();
            e.lc(this.a).setVisibility(8);
            InterestLabelSP.a.g(true);
            com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "settings_game_prefer_but_click");
            if (e.mc(this.a) == false) goto L5;
            String r0 = "1";
        L6:
            com.yy.yylite.commonbase.hiido.i.O(r4.p("red_status", r0));
            return;
        L5:
            r0 = "0";
            goto L6
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ e a;

        d(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            e.jc(this.a).qq();
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "password_manager_click"));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.setting.main.e$e, reason: collision with other inner class name */
    class ViewOnClickListenerC2154e implements View.OnClickListener {
        final /* synthetic */ e a;

        ViewOnClickListenerC2154e(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            e.pc(this.a).setVisibility(8);
            InterestLabelSP.a.h(true);
            e.jc(this.a).yf();
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "set_space_expose"));
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ e a;

        f(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            e.jc(this.a).onBack();
        }
    }

    class g implements View.OnClickListener {
        final /* synthetic */ e a;

        g(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            e.jc(this.a).W6();
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("click_source", "14").p("function_id", "set_switch_click"));
        }
    }

    class h implements View.OnClickListener {
        final /* synthetic */ e a;

        h(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            e.jc(this.a).Vf();
        }
    }

    class i implements View.OnClickListener {
        final /* synthetic */ e a;

        i(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            e.jc(this.a).v9();
        }
    }

    class j implements View.OnClickListener {
        final /* synthetic */ e a;

        j(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            e.jc(this.a).gC();
        }
    }

    class k implements View.OnClickListener {
        final /* synthetic */ e a;

        k(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            e.jc(this.a).G1();
        }
    }

    class l implements View.OnClickListener {
        final /* synthetic */ e a;

        l(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            e.jc(this.a).CE();
        }
    }

    class m implements View.OnClickListener {
        final /* synthetic */ e a;

        m(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            e.jc(this.a).s8();
        }
    }

    class n implements View.OnClickListener {
        final /* synthetic */ e a;

        n(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            e.jc(this.a).Og();
        }
    }

    public e(Context r1, com.yy.hiyo.module.setting.main.a r2) {
        super(r1);
        this.a = r1;
        this.b = r2;
        qc();
    }

    private void Ac() {
        SimpleTitleBar r0 = (SimpleTitleBar) findViewById(R.id.stb_title_bar);
        this.p = r0;
        r0.setLeftTitle(x0.k(R.string.setting));
        this.p.C3(R.drawable.icon_nav_back, new f(this));
    }

    private boolean Bc() {
        if (this.t.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    private /* synthetic */ void Cc(View r1) {
        this.b.R9();
    }

    private /* synthetic */ void Ec(View r3) {
        this.b.ui();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("click_source", "11").p("function_id", "in_lang_click"));
    }

    public static /* synthetic */ void gc(e r0, View r1) {
        r0.Cc(r1);
    }

    public static /* synthetic */ void hc(e r0, View r1) {
        r0.Ec(r1);
    }

    static /* synthetic */ com.yy.hiyo.module.setting.main.a jc(e r0) {
        return r0.b;
    }

    static /* synthetic */ View lc(e r0) {
        return r0.t;
    }

    static /* synthetic */ boolean mc(e r0) {
        return r0.Bc();
    }

    static /* synthetic */ View pc(e r0) {
        return r0.u;
    }

    private void qc() {
        LayoutInflater.from(this.a).inflate(R.layout.layout_setting_pager, this);
        Ac();
        uc();
        if (com.yy.hiyo.login.base.language.a.a(getContext()) == false) goto L6;
        wc();
        return;
    }

    private void uc() {
        this.g = (YYLinearLayout) findViewById(R.id.ll_match_gender);
        this.r = (YYTextView) findViewById(R.id.tv_match_gender);
        this.f = (YYLinearLayout) findViewById(R.id.ll_about);
        this.c = (YYLinearLayout) findViewById(R.id.ll_logout);
        this.h = (YYLinearLayout) findViewById(R.id.ll_privacy);
        this.i = (YYLinearLayout) findViewById(R.id.ll_black_list);
        this.j = (YYLinearLayout) findViewById(R.id.ll_clear_cache);
        this.k = (YYLinearLayout) findViewById(R.id.ll_game_source);
        this.m = (YYLinearLayout) findViewById(R.id.ll_notification);
        this.l = (YYLinearLayout) findViewById(R.id.ll_follows_us);
        this.n = (YYLinearLayout) findViewById(R.id.ll_game_prefer_setting);
        this.t = findViewById(R.id.game_prefer_setting_red_point);
        this.u = findViewById(R.id.solo_show_setting_red_point);
        this.q = (YYTextView) findViewById(R.id.tv_cache_size);
        this.s = findViewById(R.id.setting_privacy_red_point);
        this.d = (YYLinearLayout) findViewById(R.id.ll_switch_account);
        this.w = (YYLinearLayout) findViewById(R.id.ll_pwd_manage);
        this.o = (YYLinearLayout) findViewById(R.id.ll_solo_show_setting);
        this.d.setOnClickListener(new g(this));
        this.g.setOnClickListener(new h(this));
        this.c.setOnClickListener(new i(this));
        this.f.setOnClickListener(new j(this));
        this.i.setOnClickListener(new k(this));
        this.h.setOnClickListener(new l(this));
        this.m.setOnClickListener(new m(this));
        this.j.setOnClickListener(new n(this));
        if (com.yy.base.env.a.e() == true) goto L5;
        this.k.setVisibility(0);
    L5:
        this.k.setOnClickListener(new a(this));
        this.l.setOnClickListener(new b(this));
        this.n.setOnClickListener(new c(this));
        this.w.setOnClickListener(new d(this));
        View r0 = findViewById(R.id.llCodeRate);
        this.v = r0;
        r0.setOnClickListener(new com.yy.hiyo.module.setting.main.c(this));
        if (((com.yy.hiyo.user.interest.a) ServiceManagerProxy.getService(com.yy.hiyo.user.interest.a.class)).Ek() == false) goto L11;
        this.n.setVisibility(0);
        if (InterestLabelSP.a.c() == false) goto L10;
        this.t.setVisibility(8);
    L12:
        this.o.setOnClickListener(new ViewOnClickListenerC2154e(this));
        if (InterestLabelSP.a.e() == false) goto L15;
        this.u.setVisibility(8);
    L16:
        xc();
        return;
    L15:
        this.u.setVisibility(0);
        goto L16
    L10:
        this.t.setVisibility(0);
        goto L12
    L11:
        this.n.setVisibility(8);
        goto L12
    }

    private void wc() {
        View r0 = findViewById(R.id.ll_set_language);
        r0.setVisibility(0);
        r0.setOnClickListener(new com.yy.hiyo.module.setting.main.d(this));
        ((TextView) findViewById(R.id.current_language)).setText(Locale.getDefault().getDisplayLanguage());
    }

    private void xc() {
        ((YYPlaceHolderView) findViewById(R.id.security_row)).c(((com.yy.hiyo.login.security.setting.g) ServiceManager.v().U(com.yy.hiyo.login.security.setting.g.class)).wy());
    }

    public void Fc(boolean r2) {
        YYLinearLayout r0 = this.l;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    public void Ic(String r2) {
        this.q.setText(r2);
    }

    public void Jc() {
        if (com.yy.appbase.account.b.r() == false) goto L5;
        this.c.setVisibility(8);
        this.d.setVisibility(8);
    L6:
        AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        if (r0 != null) goto L9;
    L11:
        this.w.setVisibility(8);
        return;
    L9:
        if (r0.showPwdManage() == false) goto L11;
        this.w.setVisibility(0);
        return;
    L5:
        this.c.setVisibility(0);
        this.d.setVisibility(0);
        goto L6
    }

    public void Kc(int r3) {
        YYTextView r0 = this.r;
        if (r0 == null) goto L6;
        r0.setText(getResources().getText(r3));
        return;
    }

    public View getOffsetView() {
        return this.p;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setMatchGenderVisible(int r2) {
        YYLinearLayout r0 = this.g;
        if (r0 == null) goto L6;
        r0.setVisibility(r2);
        return;
    }

    public void setPrivacyRedPoint(int r2) {
        View r0 = this.s;
        if (r0 == null) goto L6;
        r0.setVisibility(r2);
        return;
    }
}
