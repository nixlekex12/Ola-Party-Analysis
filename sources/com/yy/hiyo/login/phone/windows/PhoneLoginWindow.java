package com.yy.hiyo.login.phone.windows;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.CommonTitleBar;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.LoginTypeConfigData;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.login.base.utils.NextBtn;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.bean.LoginSmallIconInfo;
import com.yy.hiyo.login.phone.views.NextSplashLightBtn;
import com.yy.hiyo.login.phone.views.PhoneCodeItem;
import com.yy.hiyo.login.phone.views.PhoneNumberItem;
import com.yy.hiyo.login.phone.views.PhonePasswordItem;
import com.yy.hiyo.login.request.LoginRequestManager;
import com.yy.hiyo.login.v0;
import com.yy.hiyo.login.view.LoginSmallBtn;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
public class PhoneLoginWindow extends DefaultWindow implements View.OnClickListener, com.yy.appbase.unifyconfig.e<LoginTypeConfigData>, com.yy.hiyo.login.security.route.b {
    private final com.yy.hiyo.login.phone.h a;
    private final com.yy.hiyo.login.phone.c b;
    private final com.yy.hiyo.login.phone.windows.c.d c;
    private CommonTitleBar d;
    private YYTextView f;
    private PhoneNumberItem g;
    private PhoneCodeItem h;
    private PhonePasswordItem i;
    private PhonePasswordItem j;
    private PhonePasswordItem k;
    private ViewGroup l;
    private LinearLayout m;
    private NextSplashLightBtn n;
    private NextBtn o;
    private YYTextView p;
    private ViewGroup q;
    private YYTextView r;
    private YYTextView s;
    private YYTextView t;
    private final int u;
    private final boolean v;
    private final com.yy.hiyo.login.phone.b w;

    class a implements com.yy.hiyo.login.phone.b {
        final /* synthetic */ PhoneLoginWindow a;

        a(PhoneLoginWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.phone.b
        public void a(boolean r5) {
            int r6 = PhoneLoginWindow.Vc(this.a);
            boolean r0 = false;
            if (r6 == 0) goto L76;
            if (r6 != 1) goto L6;
            NextSplashLightBtn r7 = PhoneLoginWindow.bd(this.a);
            if (PhoneLoginWindow.Yc(this.a).y3() == true) goto L71;
        L75:
            r7.setEnabled(r0);
            return;
        L71:
            if (PhoneLoginWindow.ad(this.a).D3() == false) goto L75;
            if (PhoneLoginWindow.ad(this.a).z3() == false) goto L75;
        L74:
            r0 = true;
            goto L75
        L6:
            if (r6 != 3) goto L8;
            PhoneCodeItem r8 = PhoneLoginWindow.dd(this.a);
            if (PhoneLoginWindow.Yc(this.a).y3() == true) goto L58;
        L60:
            boolean r2 = false;
        L61:
            r8.setCodeBtnEnable(r2);
            r7 = PhoneLoginWindow.bd(this.a);
            if (PhoneLoginWindow.dd(this.a).y3() == false) goto L75;
            if (PhoneLoginWindow.Yc(this.a).y3() == false) goto L75;
            if (PhoneLoginWindow.ad(this.a).D3() == false) goto L75;
        L58:
            if (PhoneLoginWindow.cd(this.a).te() == true) goto L60;
            r2 = true;
            goto L61
        L8:
            if (r6 != 4) goto L10;
            PhoneCodeItem r9 = PhoneLoginWindow.dd(this.a);
            if (PhoneLoginWindow.Yc(this.a).y3() == true) goto L45;
        L47:
            boolean r3 = false;
        L48:
            r9.setCodeBtnEnable(r3);
            r7 = PhoneLoginWindow.bd(this.a);
            if (PhoneLoginWindow.dd(this.a).y3() == false) goto L75;
            if (PhoneLoginWindow.Yc(this.a).y3() == false) goto L75;
            if (PhoneLoginWindow.ad(this.a).D3() == false) goto L75;
        L45:
            if (PhoneLoginWindow.cd(this.a).te() == true) goto L47;
            r3 = true;
            goto L48
        L10:
            if (r6 != 5) goto L12;
            PhoneCodeItem r10 = PhoneLoginWindow.dd(this.a);
            if (PhoneLoginWindow.Yc(this.a).y3() == true) goto L34;
        L36:
            boolean r4 = false;
        L37:
            r10.setCodeBtnEnable(r4);
            r7 = PhoneLoginWindow.bd(this.a);
            if (PhoneLoginWindow.dd(this.a).y3() == false) goto L75;
            if (PhoneLoginWindow.ad(this.a).D3() == false) goto L75;
        L34:
            if (PhoneLoginWindow.cd(this.a).te() == true) goto L36;
            r4 = true;
            goto L37
        L12:
            if (r6 == 6) goto L15;
            return;
        L15:
            if (PhoneLoginWindow.ed(this.a).z3() == true) goto L17;
        L20:
            r7 = PhoneLoginWindow.bd(this.a);
            if (PhoneLoginWindow.gd(this.a).D3() == false) goto L75;
            if (PhoneLoginWindow.gd(this.a).z3() == false) goto L75;
            if (PhoneLoginWindow.ed(this.a).D3() == false) goto L75;
            if (PhoneLoginWindow.ad(this.a).D3() == false) goto L75;
            if (PhoneLoginWindow.ad(this.a).z3() == false) goto L75;
        L17:
            if (p1.k(PhoneLoginWindow.gd(this.a).getPasswordText(), PhoneLoginWindow.ed(this.a).getPasswordText()) == false) goto L20;
            PhoneLoginWindow.ed(this.a).L3(true, x0.k(R.string.login_phone_old_new_same_warning), null);
            PhoneLoginWindow.bd(this.a).setEnabled(false);
            return;
        L76:
            PhoneCodeItem r11 = PhoneLoginWindow.dd(this.a);
            if (PhoneLoginWindow.Yc(this.a).y3() == true) goto L79;
        L81:
            boolean r12 = false;
        L82:
            r11.setCodeBtnEnable(r12);
            r7 = PhoneLoginWindow.bd(this.a);
            if (PhoneLoginWindow.dd(this.a).y3() == false) goto L75;
            if (PhoneLoginWindow.Yc(this.a).y3() == false) goto L75;
        L79:
            if (PhoneLoginWindow.cd(this.a).te() == true) goto L81;
            r12 = true;
            goto L82
        }
    }

    class b implements com.yy.hiyo.login.bean.f {
        final /* synthetic */ PhoneLoginWindow a;

        b(PhoneLoginWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.bean.f
        public boolean a(@Nullable CharSequence r2) {
            PhoneLoginWindow.dd(this.a).D3(r2);
            this.a.ie();
            return true;
        }

        @Override // com.yy.hiyo.login.bean.f
        public boolean b(@Nullable String r4, @Nullable CharSequence r5, String r6) {
            PhoneLoginWindow.hd(this.a).a(PhoneLoginWindow.Yc(this.a).y3());
            PhoneLoginWindow.Yc(this.a).H3(true, r5, null);
            if ("30004".equals(r4) == true) goto L5;
        L10:
            return true;
        L5:
            if (com.yy.base.utils.r.e(r6) == true) goto L10;
            String r7 = p1.a(com.yy.base.utils.b.a(new JSONObject(r6).optString("challenge_extension", ""), 0));     // Catch: Exception -> L8
            PhoneLoginWindow.id(this.a, r7);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            com.yy.base.logger.m.e("PhoneLoginWindow", e);
            goto L10
        }
    }

    class c implements com.yy.hiyo.login.bean.f {
        final /* synthetic */ PhoneLoginWindow a;

        c(PhoneLoginWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.bean.f
        public boolean a(@Nullable CharSequence r1) {
            return false;
        }

        @Override // com.yy.hiyo.login.bean.f
        public boolean b(@Nullable String r3, @Nullable CharSequence r4, String r5) {
            if (p1.k(r3, "200") == false) goto L5;
        L33:
            PhoneLoginWindow.Yc(this.a).H3(true, r4, null);
            return true;
        L5:
            if (p1.k(r3, "20004") == true) goto L33;
            if (p1.m(r3, "119") == false) goto L10;
        L32:
            PhoneLoginWindow.dd(this.a).H3(true, r4, null);
            return true;
        L10:
            if (p1.m(r3, "120") == true) goto L32;
            if (p1.k("20105", r3) == true) goto L25;
            if (p1.k("20104", r3) == true) goto L25;
            if (p1.k("20106", r3) == true) goto L25;
            if (p1.k("20107", r3) == true) goto L22;
        L31:
            return false;
        L22:
            if (PhoneLoginWindow.Vc(this.a) != 1) goto L31;
        L26:
            PhonePasswordItem r6 = PhoneLoginWindow.ad(this.a);
        L27:
            r6.L3(true, r4, null);
            return true;
        L25:
            if (PhoneLoginWindow.Vc(this.a) == 1) goto L26;
            if (PhoneLoginWindow.Vc(this.a) != 6) goto L31;
            r6 = PhoneLoginWindow.gd(this.a);
            goto L27
        }
    }

    public PhoneLoginWindow(Context r1, com.yy.hiyo.login.phone.h r2, com.yy.hiyo.login.phone.c r3, com.yy.hiyo.login.phone.windows.c.d r4, int r5, String r6, boolean r7) {
        super(r1, r3, r6);
        this.w = new a(this);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.u = r5;
        this.v = r7;
        Fd();
    }

    public static /* synthetic */ void Ac(PhoneLoginWindow r0, View r1) {
        r0.Od(r1);
    }

    public static /* synthetic */ void Bc(PhoneLoginWindow r0, View r1) {
        r0.Ld(r1);
    }

    private void Bd() {
        boolean r0 = ((com.yy.hiyo.login.service.a) ServiceManagerProxy.getService(com.yy.hiyo.login.service.a.class)).M().getCommon().getChangeBindAccount().getEnable();
        ABConfig<com.yy.appbase.abtest.i> r1 = com.yy.appbase.abtest.newab.d.t0;
        boolean r2 = r1.matchB();
        com.yy.base.logger.m.l("PhoneLoginWindow", "initPhoneDefaultOtherEntrance bossEnableChangeBind %s, abEnableChangeBind %s, test %s", new Object[]{Boolean.valueOf(r0), Boolean.valueOf(r2), r1.getTest()});
        this.p.setVisibility(0);
        if (r0 == false) goto L6;
        if (r2 == false) goto L6;
        this.p.getPaint().setUnderlineText(true);
        this.p.getLayoutParams().width = -2;
        YYTextView r3 = this.p;
        r3.setLayoutParams(r3.getLayoutParams());
        this.p.setTextColor(x0.b(R.color.color_ffc102));
        this.p.setText(R.string.login_phone_not_use_any_more);
        YYTextView r4 = this.p;
        View.OnClickListener r5 = new m();
    L10:
        r4.setOnClickListener(r5);
        return;
    L6:
        this.p.getPaint().setUnderlineText(false);
        this.p.getLayoutParams().width = -1;
        YYTextView r6 = this.p;
        r6.setLayoutParams(r6.getLayoutParams());
        this.p.setTextColor(x0.b(R.color.login_phone_des));
        String r7 = x0.k(R.string.login_try_another_way_span);
        String r8 = x0.l(R.string.login_try_another_way_place_holder, new Object[]{r7});
        SpannableString r9 = new SpannableString(r8);
        if (r8.contains(r7) == false) goto L9;
        r9.setSpan(new ForegroundColorSpan(x0.b(R.color.color_ffc102)), r8.indexOf(r7), r8.indexOf(r7) + r7.length(), 17);
    L9:
        this.p.setText(r9);
        r4 = this.p;
        r5 = new n(this);
        goto L10
    }

    public static /* synthetic */ void Cc(View r0) {
        Wd(r0);
    }

    private void Cd() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOGIN_TYPE_CONFIG, this);
        if ((r0 instanceof LoginTypeConfigData) == false) goto L5;
        LoginTypeConfigData r1 = (LoginTypeConfigData) r0;
    L6:
        ue(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private void Dd() {
        if (this.a.zO() != LoginTypeData.WHATSAPP.getType()) goto L5;
        wd();
        return;
    L5:
        vd();
        int r0 = this.u;
        if (r0 != 0) goto L8;
    L9:
        he();
        return;
    L8:
        if (r0 == 1) goto L9;
    }

    public static /* synthetic */ void Ec(PhoneLoginWindow r0, View r1) {
        r0.Zd(r1);
    }

    public static /* synthetic */ void Fc(PhoneLoginWindow r0, View r1) {
        r0.Md(r1);
    }

    private void Fd() {
        setBackgroundColor(x0.b(R.color.common_window_white_bg));
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.layout_phone_login_page, null);
        this.d = (CommonTitleBar) r0.findViewById(R.id.titleBar);
        this.f = (YYTextView) r0.findViewById(R.id.secondTitle);
        this.t = (YYTextView) r0.findViewById(R.id.phoneNoticeTv);
        PhoneNumberItem r1 = (PhoneNumberItem) r0.findViewById(R.id.phoneNumItem);
        this.g = r1;
        r1.v3();
        PhoneCodeItem r2 = (PhoneCodeItem) r0.findViewById(R.id.phoneCodeItem);
        this.h = r2;
        r2.u3();
        this.i = (PhonePasswordItem) r0.findViewById(R.id.oldPwdItem);
        this.j = (PhonePasswordItem) r0.findViewById(R.id.newPwdItem);
        PhonePasswordItem r3 = (PhonePasswordItem) r0.findViewById(R.id.confirmPwdItem);
        this.k = r3;
        r3.B3();
        NextSplashLightBtn r4 = (NextSplashLightBtn) r0.findViewById(R.id.phoneActionBtn);
        this.n = r4;
        r4.setNextBtnAnimDuration(800);
        this.o = this.n.getNextBtn();
        this.p = (YYTextView) r0.findViewById(R.id.extraEntranceTv);
        ViewGroup r5 = (ViewGroup) r0.findViewById(R.id.extraEntranceLl);
        this.q = r5;
        this.r = (YYTextView) r5.findViewById(R.id.leftEntranceTv);
        this.s = (YYTextView) this.q.findViewById(R.id.rightEntranceTv);
        this.r.getPaint().setFlags(8);
        this.r.getPaint().setAntiAlias(true);
        this.s.getPaint().setFlags(8);
        this.s.getPaint().setAntiAlias(true);
        ViewGroup r6 = (ViewGroup) r0.findViewById(R.id.phoneBottomLayout);
        this.l = r6;
        this.m = (LinearLayout) r6.findViewById(R.id.ll_login_other_way_container);
        getBaseLayer().addView(r0, new ViewGroup.LayoutParams(-1, -1));
        this.d.pc(R.drawable.icon_nav_back, "", -1, "");
        yd();
        Dd();
        xd();
        setOnClickListener(new l(this));
    }

    private /* synthetic */ void Gd() {
        this.t.requestFocus();
    }

    public static /* synthetic */ void Ic(PhoneLoginWindow r0, com.yy.hiyo.login.phone.a r1) {
        r0.ee(r1);
    }

    public static /* synthetic */ void Jc(PhoneLoginWindow r0, View r1) {
        r0.Qd(r1);
    }

    public static /* synthetic */ void Kc(PhoneLoginWindow r0) {
        r0.Gd();
    }

    private static /* synthetic */ void Kd(View r0) {
        ((com.yy.hiyo.login.security.route.a) ServiceManagerProxy.getService(com.yy.hiyo.login.security.route.a.class)).Qb();
    }

    private /* synthetic */ void Ld(View r1) {
        com.yy.hiyo.login.phone.c r2 = this.b;
        if (r2 == null) goto L6;
        r2.pL(this);
        return;
    }

    public static /* synthetic */ void Mc(PhoneLoginWindow r0, View r1) {
        r0.Sd(r1);
    }

    private /* synthetic */ void Md(View r2) {
        com.yy.hiyo.login.phone.c r3 = this.b;
        if (r3 == null) goto L5;
        r3.wH(3);
    L5:
        com.yy.hiyo.login.phone.h r4 = this.a;
        if (r4 == null) goto L9;
        v0.G(r4.kP());
        return;
    }

    public static /* synthetic */ void Nc(PhoneLoginWindow r0, View r1) {
        r0.Xd(r1);
    }

    public static /* synthetic */ void Oc(PhoneLoginWindow r0, View r1) {
        r0.Pd(r1);
    }

    private /* synthetic */ void Od(View r1) {
        rd();
    }

    private /* synthetic */ void Pd(View r4) {
        com.yy.hiyo.login.phone.c r5 = this.b;
        if (r5 == null) goto L16;
        int r0 = this.u;
        if (r0 != 1) goto L7;
        r5.wH(4);
        com.yy.hiyo.login.phone.h r6 = this.a;
        if (r6 == null) goto L19;
        v0.o(r6.kP());
        return;
    L19:
        return;
    L7:
        if (r0 != 3) goto L20;
        r5.wH(1);
        com.yy.hiyo.login.phone.h r7 = this.a;
        if (r7 == null) goto L17;
        v0.F(r7.kP());
        return;
    L17:
        return;
    L20:
        return;
    }

    private /* synthetic */ void Qd(View r2) {
        com.yy.hiyo.login.phone.c r3 = this.b;
        if (r3 == null) goto L5;
        r3.wH(0);
    L5:
        com.yy.hiyo.login.phone.h r4 = this.a;
        if (r4 == null) goto L9;
        v0.I(r4.kP());
        return;
    }

    public static /* synthetic */ void Sc(PhoneLoginWindow r0, View r1) {
        r0.Ud(r1);
    }

    private /* synthetic */ void Sd(View r1) {
        com.yy.hiyo.login.phone.c r2 = this.b;
        if (r2 == null) goto L6;
        r2.me();
        return;
    }

    public static /* synthetic */ void Tc(PhoneLoginWindow r0, View r1) {
        r0.Vd(r1);
    }

    public static /* synthetic */ Unit Uc(PhoneLoginWindow r0, String r1) {
        return r0.be(r1);
    }

    private /* synthetic */ void Ud(View r1) {
        sd("");
    }

    static /* synthetic */ int Vc(PhoneLoginWindow r0) {
        return r0.u;
    }

    private /* synthetic */ void Vd(View r2) {
        this.b.wH(1);
    }

    private static /* synthetic */ void Wd(View r2) {
        ((com.yy.hiyo.login.changebind.x) ServiceManagerProxy.getService(com.yy.hiyo.login.changebind.x.class)).LE();
        com.yy.hiyo.login.changebind.t.a.a("change_entrance_click", Collections.emptyMap());
    }

    private /* synthetic */ void Xd(View r1) {
        this.b.ap();
    }

    static /* synthetic */ PhoneNumberItem Yc(PhoneLoginWindow r0) {
        return r0.g;
    }

    private /* synthetic */ void Zd(View r1) {
        a0.b(getContext(), this);
    }

    static /* synthetic */ PhonePasswordItem ad(PhoneLoginWindow r0) {
        return r0.k;
    }

    static /* synthetic */ NextSplashLightBtn bd(PhoneLoginWindow r0) {
        return r0.n;
    }

    private /* synthetic */ Unit be(String r4) {
        com.yy.base.logger.m.l("PhoneLoginWindow", "openRiskWindow verifySuccess, %s", new Object[]{r4});
        sd(r4);
        return null;
    }

    static /* synthetic */ com.yy.hiyo.login.phone.c cd(PhoneLoginWindow r0) {
        return r0.b;
    }

    private static /* synthetic */ Unit ce(String r2, Integer r3) {
        com.yy.base.logger.m.d("PhoneLoginWindow", "openRiskWindow verify fail %s, code %s", new Object[]{r2, r3});
        return null;
    }

    static /* synthetic */ PhoneCodeItem dd(PhoneLoginWindow r0) {
        return r0.h;
    }

    private /* synthetic */ boolean de(TextView r1, int r2, KeyEvent r3) {
        if (r2 == 6) goto L7;
        if (r2 == 2) goto L7;
        return false;
    L7:
        if (this.o.isEnabled() == false) goto L12;
        this.o.performClick();
        return true;
    L12:
        return false;
    }

    static /* synthetic */ PhonePasswordItem ed(PhoneLoginWindow r0) {
        return r0.j;
    }

    private /* synthetic */ void ee(com.yy.hiyo.login.phone.a r2) {
        r2.O(getContext());
    }

    static /* synthetic */ PhonePasswordItem gd(PhoneLoginWindow r0) {
        return r0.i;
    }

    private void ge(String r4) {
        com.yy.base.logger.m.l("PhoneLoginWindow", "openRiskWindow", new Object[0]);
        ((com.yy.hiyo.login.security.route.a) ServiceManagerProxy.getService(com.yy.hiyo.login.security.route.a.class)).qE(r4, new i(this), new j());
    }

    @androidx.annotation.Nullable
    private com.yy.hiyo.login.bean.g getGoActionParam() {
        com.yy.hiyo.login.bean.g r0 = new com.yy.hiyo.login.bean.g(this.u);
        int r1 = r0.f();
        if (r1 != 0) goto L5;
        r0.l(this.h.getCodeFormat());
    L39:
        r0.n(this.g.getCountry());
        r0.o(this.g.getCountryCode());
        r0.r(this.g.getPhoneNumFormat());
        return r0;
    L5:
        if (r1 != 1) goto L7;
        r0.m(this.k.getPasswordText());
        goto L39
    L7:
        if (r1 != 3) goto L9;
        r0.l(this.h.getCodeFormat());
        r0.m(this.k.getPasswordText());
        if (this.k.D3() == true) goto L39;
        return null;
    L9:
        if (r1 != 4) goto L11;
        r0.l(this.h.getCodeFormat());
        r0.m(this.k.getPasswordText());
        if (this.k.D3() == true) goto L39;
        return null;
    L11:
        if (r1 != 5) goto L13;
        r0.l(this.h.getCodeFormat());
        r0.m(this.k.getPasswordText());
        if (this.k.D3() == true) goto L39;
        v0.D(false, "1");
        return null;
    L13:
        if (r1 != 6) goto L39;
        r0.q(this.i.getPasswordText());
        r0.p(this.j.getPasswordText());
        r0.m(this.k.getPasswordText());
        if (p1.k(r0.h(), r0.g()) == false) goto L21;
        this.j.L3(true, x0.k(R.string.login_phone_old_new_same_warning), null);
        String r2 = "2";
    L18:
        v0.C(false, r2);
        return null;
    L21:
        if (p1.k(r0.g(), r0.c()) == true) goto L24;
        this.k.L3(true, x0.k(R.string.login_phone_new_confrim_not_same_warning), null);
        r2 = "3";
        goto L18
    L24:
        if (this.k.D3() == true) goto L39;
        v0.C(false, "1");
        return null;
    }

    private com.yy.hiyo.login.bean.g getSendActionParam() {
        com.yy.hiyo.login.bean.g r0 = new com.yy.hiyo.login.bean.g(this.u);
        r0.n(this.g.getCountry());
        r0.o(this.g.getCountryCode());
        r0.r(this.g.getPhoneNumFormat());
        return r0;
    }

    static /* synthetic */ com.yy.hiyo.login.phone.b hd(PhoneLoginWindow r0) {
        return r0.w;
    }

    private void he() {
        TextView.OnEditorActionListener r0 = new g(this);
        int r1 = this.u;
        if (r1 != 0) goto L6;
        this.h.setOnEditorActionListener(r0);
        return;
    L6:
        if (r1 != 1) goto L10;
        this.k.setOnEditorActionListener(r0);
        return;
    }

    static /* synthetic */ void id(PhoneLoginWindow r0, String r1) {
        r0.ge(r1);
    }

    private void kd() {
        com.yy.hiyo.login.phone.h r0 = this.a;
        if (r0 == null) goto L6;
        JLoginTypeInfo r1 = r0.yO();
        com.yy.base.event.kvo.a.h(r1, this, "receiveLoginSecondUpdate");
        com.yy.base.event.kvo.a.a(r1, this, "receiveLoginSecondUpdate");
        com.yy.base.event.kvo.a.h(r1, this, "receiveLoginUpdateUpdate");
        com.yy.base.event.kvo.a.a(r1, this, "receiveLoginUpdateUpdate");
        return;
    }

    private void oe(final com.yy.hiyo.login.phone.a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        post(new d(this, r2));
    }

    private void pe() {
        com.yy.hiyo.login.phone.h r0 = this.a;
        if (r0 == null) goto L6;
        JLoginTypeInfo r1 = r0.yO();
        com.yy.base.event.kvo.a.h(r1, this, "receiveLoginSecondUpdate");
        com.yy.base.event.kvo.a.h(r1, this, "receiveLoginUpdateUpdate");
        return;
    }

    private void rd() {
        this.g.w3();
        this.h.v3();
        a0.a((Activity) getContext());
        if (this.b == null) goto L9;
        com.yy.hiyo.login.bean.g r0 = getGoActionParam();
        if (r0 == null) goto L7;
        r0.k(new c(this));
    L7:
        this.b.lw(r0);
        return;
    }

    private void sd(@androidx.annotation.Nullable String r3) {
        this.g.w3();
        this.h.setCodeBtnEnable(false);
        if (this.b == null) goto L5;
        com.yy.hiyo.login.bean.g r0 = getSendActionParam();
        r0.k(new b(this));
        r0.s(p1.I(r3));
        this.b.kc(r0);
    L5:
        v0.H(this.u);
    }

    private void se(List<LoginTypeData> r5) {
        if (r5 == null) goto L26;
        LinearLayout r0 = this.m;
        r0.removeAllViews();
        if (r5.size() <= 0) goto L15;
        this.l.setVisibility(0);
        Iterator<LoginTypeData> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L27;
        LoginTypeData r1 = r6.next();
        if (r1 == null) goto L7;
        if (r1.getType() == this.a.zO()) goto L7;
        if (r1 == LoginTypeData.GUEST) goto L7;
        LoginSmallBtn r2 = LoginSmallBtn.e(getContext(), r1);
        r2.setLayoutParams(new LinearLayout.LayoutParams(LoginSmallBtn.f()));
        r2.setOnClickListener(this);
        r0.addView(r2);
        goto L7
    L27:
        return;
    L15:
        this.l.setVisibility(8);
        return;
    }

    public static /* synthetic */ Unit uc(String r0, Integer r1) {
        return ce(r0, r1);
    }

    private void ue(LoginTypeConfigData r4) {
        String r0 = x0.k(R.string.login_phone_password_rule_notice);
        String r1 = "(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}";
        if (r4 != null) goto L5;
    L10:
        int r5 = this.u;
        if (r5 != 3) goto L13;
    L20:
        PhonePasswordItem r6 = this.k;
    L21:
        r6.K3(r1, r0);
        return;
    L13:
        if (r5 == 4) goto L20;
        if (r5 == 5) goto L20;
        if (r5 != 6) goto L23;
        r6 = this.j;
        goto L21
    L23:
        return;
    L5:
        if (p1.G(r4.passwordRule) == false) goto L8;
        r1 = r4.passwordRule;
    L8:
        if (p1.G(r4.passwrodRuleDesc) == false) goto L10;
        r0 = r4.passwrodRuleDesc;
        goto L10
    }

    private void vd() {
        Cd();
        int r1 = this.u;
        if (r1 != 1) goto L5;
        this.d.qc(R.drawable.icon_nav_back, "", -1, "", 8388611);
        we(this.v, x0.k(R.string.login_phone_window_title_password));
        this.d.setRightTextSize(16.0f);
        this.o.setText(x0.k(R.string.login_login));
        this.o.setContentDescription("LOGIN");
        this.g.setVisibility(0);
        this.k.setVisibility(0);
        this.q.setVisibility(0);
        this.r.setText(x0.k(R.string.login_phone_window_forget_entrance));
        this.k.setRuleEnable(false);
        v0.q();
    L25:
        if (r1 == 5) goto L32;
        if (r1 == 6) goto L33;
        com.yy.hiyo.login.phone.h r2 = this.a;
        if (r2 == null) goto L30;
        se(r2.yO().totalTypeList);
    L30:
        kd();
        return;
    L33:
        return;
    L32:
        return;
    L5:
        if (r1 != 3) goto L7;
        this.d.qc(R.drawable.icon_nav_back, "", -1, "", 8388611);
        we(this.v, x0.k(R.string.login_phone_window_title_signup));
        this.o.setText(x0.k(R.string.login_login));
        this.o.setContentDescription("LOGIN");
        this.g.setVisibility(0);
        this.h.setVisibility(0);
        this.k.setVisibility(0);
        this.t.setVisibility(0);
        this.q.setVisibility(0);
        this.r.setText(x0.k(R.string.login_phone_window_pwd_entrance));
        post(new o(this));
        goto L25
    L7:
        if (r1 == 4) goto L21;
        this.d.qc(R.drawable.icon_nav_back, "", -1, "", 8388611);
        if (r1 == 5) goto L20;
        if (r1 == 6) goto L19;
        we(this.v, x0.k(R.string.login_phone_window_title_sms));
        this.o.setText(x0.k(R.string.login_login));
        this.o.setContentDescription("LOGIN");
        this.g.setVisibility(0);
        this.h.setVisibility(0);
        if (this.v == true) goto L14;
    L18:
        Bd();
        goto L25
    L14:
        if (com.yy.hiyo.login.account.m.q().t() == false) goto L16;
    L17:
        zd();
        goto L18
    L16:
        if (((com.yy.hiyo.login.security.route.a) ServiceManagerProxy.getService(com.yy.hiyo.login.security.route.a.class)).Gh() == false) goto L18;
    L19:
        we(this.v, x0.k(R.string.login_phone_window_title_reset));
        this.o.setText(x0.k(R.string.login_phone_pwd_done_title));
        this.o.setContentDescription("DONE");
        this.g.setVisibility(8);
        this.i.setVisibility(0);
        this.i.setPasswordIcon(0);
        this.i.setHint(x0.k(R.string.login_phone_old_pwd_input_hint));
        this.i.setRuleEnable(false);
        this.j.setVisibility(0);
        this.j.setPasswordIcon(0);
        this.j.setHint(x0.k(R.string.login_phone_new_pwd_input_hint));
        this.k.setRuleEnable(false);
        this.k.setVisibility(0);
        this.k.setPasswordIcon(0);
        this.k.setHint(x0.k(R.string.login_phone_confirm_pwd_input_hint));
        goto L25
    L20:
        we(this.v, x0.k(R.string.login_phone_window_title_setpwd));
        this.o.setText(x0.k(R.string.login_phone_pwd_done_title));
        this.o.setContentDescription("DONE");
        this.g.setVisibility(8);
    L22:
        this.h.setVisibility(0);
        this.k.setVisibility(0);
        goto L25
    L21:
        this.d.qc(R.drawable.icon_nav_back, "", -1, "", 8388611);
        we(this.v, x0.k(R.string.login_phone_window_title_setpwd));
        this.o.setText(x0.k(R.string.login_login));
        this.o.setContentDescription("LOGIN");
        this.g.setVisibility(0);
        goto L22
    }

    public static /* synthetic */ boolean wc(PhoneLoginWindow r0, TextView r1, int r2, KeyEvent r3) {
        return r0.de(r1, r2, r3);
    }

    private void wd() {
        com.yy.hiyo.login.e r0 = getCurrentLoginController().uO();
        if (r0 == null) goto L5;
        LoginRequestManager r1 = r0.IL();
    L6:
        com.yy.framework.core.v.r().e(com.yy.appbase.growth.l.f, r1);
        this.d.qc(R.drawable.icon_nav_back, "", -1, "", 8388611);
        we(this.v, x0.k(R.string.login_phone_window_title_whatsapp));
        this.g.setHint(x0.k(R.string.login_whatsapp_num_tips));
        this.g.setVisibility(0);
        this.h.setVisibility(0);
        this.i.setVisibility(8);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.q.setVisibility(8);
        Bd();
        com.yy.hiyo.login.phone.h r2 = this.a;
        if (r2 == null) goto L10;
        se(r2.yO().totalTypeList);
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private void we(boolean r5, String r6) {
        if (r5 == false) goto L4;
        String r7 = getResources().getString(R.string.hago_app_name);
        this.f.setText(getResources().getString(R.string.login_title_welcome, new Object[]{r7}));
        return;
    L4:
        this.f.setText(r6);
    }

    public static /* synthetic */ void xc(View r0) {
        Kd(r0);
    }

    private void xd() {
        RecycleImageView r0 = (RecycleImageView) findViewById(R.id.iconHelp);
        r0.setVisibility(0);
        r0.setOnClickListener(new h());
    }

    private void yd() {
        this.d.lc(new p(this), null, new q(this));
        this.o.setOnClickListener(new r(this));
        this.r.setOnClickListener(new s(this));
        this.s.setOnClickListener(new t(this));
        this.g.z3(this.w);
        this.g.setCountryClick(new e(this));
        this.h.z3(this.w);
        this.h.setCodeBtnClick(new f(this));
        this.i.J3(this.w);
        this.j.J3(this.w);
        this.k.J3(this.w);
    }

    private void zd() {
        this.p.setVisibility(8);
        this.q.setVisibility(0);
        this.r.setVisibility(0);
        this.s.setVisibility(8);
        this.q.findViewById(R.id.entranceDivider).setVisibility(8);
        this.r.setText(R.string.login_phone_login_via_pwd);
        this.r.setOnClickListener(new k(this));
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View
    public void draw(Canvas r2) {
        super.draw(r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("PhoneLoginWindow", e);
    }

    public void fe(@androidx.annotation.Nullable LoginTypeConfigData r1) {
        ue(r1);
    }

    public String getCodeFormat() {
        return this.h.getCodeFormat();
    }

    public YYTextView getCodeNoticeView() {
        return this.h.getNoticeView();
    }

    public String getCodeViewText() {
        return this.h.getCode();
    }

    public String getCountryViewText() {
        return this.g.getCountryCode();
    }

    public com.yy.hiyo.login.b getCurrentLoginController() {
        return this.a;
    }

    protected int getLoginFrom() {
        return 3;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @androidx.annotation.Nullable
    public View getNeedOffsetView() {
        return this.d;
    }

    public String getPhoneNumFormat() {
        return this.g.getPhoneNumFormat();
    }

    public String getPhoneNumFull() {
        return this.g.getPhoneNumFull();
    }

    public String getPhoneViewText() {
        return this.g.getPhoneNum();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    protected /* bridge */ /* synthetic */ g0 getUICallbacks() {
        return getUICallbacks();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    protected com.yy.hiyo.login.phone.c getUICallbacks() {
        return (com.yy.hiyo.login.phone.c) super.getUICallbacks();
    }

    public void ie() {
        int r0 = this.u;
        if (r0 == 0) goto L51;
        if (r0 == 1) goto L43;
        if (r0 == 3) goto L34;
        if (r0 == 4) goto L34;
        if (r0 == 5) goto L28;
        if (r0 == 6) goto L16;
    L56:
        com.yy.hiyo.login.phone.a r1 = null;
    L57:
        oe(r1);
        return;
    L16:
        if (this.i.D3() == true) goto L18;
    L26:
        r1 = this.i;
        goto L57
    L18:
        if (p1.E(this.i.getPasswordText()) == true) goto L26;
        if (this.j.D3() == true) goto L24;
        r1 = this.j;
        goto L57
    L24:
        if (this.k.D3() == true) goto L56;
    L49:
        r1 = this.k;
        goto L57
    L28:
        if (this.h.y3() == true) goto L31;
    L29:
        r1 = this.h;
        goto L57
    L31:
        if (this.k.D3() == true) goto L56;
    L34:
        if (this.g.y3() == true) goto L37;
    L52:
        r1 = this.g;
        goto L57
    L37:
        if (this.h.y3() == false) goto L29;
        if (this.k.D3() == true) goto L56;
    L43:
        if (this.g.y3() == false) goto L52;
        if (this.k.D3() == false) goto L49;
        if (this.k.z3() == true) goto L56;
    L51:
        if (this.g.y3() == false) goto L52;
        if (this.h.y3() == true) goto L56;
        goto L56
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.appbase.unifyconfig.e
    public /* bridge */ /* synthetic */ void le(@androidx.annotation.Nullable com.yy.appbase.unifyconfig.config.a r1) {
        fe((LoginTypeConfigData) r1);
    }

    public void od(String r1, String r2, boolean r3, boolean r4) {
        if (r3 == true) goto L4;
        this.g.C3(r1, r2);
    L5:
        if (r4 == false) goto L15;
        int r5 = this.u;
        if (r5 != 0) goto L9;
    L12:
        this.w.a(this.g.y3());
        if (this.h.w3() == false) goto L15;
        this.h.C3();
        goto L15
    L9:
        if (r5 == 3) goto L12;
        if (r5 == 4) goto L12;
    L15:
        ie();
        return;
    L4:
        this.g.B3(r1, r2);
        goto L5
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if ((r3 instanceof LoginSmallBtn) == false) goto L10;
        LoginSmallIconInfo r4 = ((LoginSmallBtn) r3).getData();
        if (r4 == null) goto L11;
        com.yy.hiyo.login.phone.windows.c.d r0 = this.c;
        if (r0 == null) goto L12;
        r0.cN(r4.b, getLoginFrom());
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        int r0 = this.u;
        if (r0 != 5) goto L5;
    L7:
        UnifyConfig.INSTANCE.unregisterListener(BssCode.LOGIN_TYPE_CONFIG, this);
        return;
    L5:
        if (r0 == 6) goto L7;
        pe();
        goto L7
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.w.a(false);
        setSoftInputMode(48);
        ie();
    }

    public void pd(String r4, boolean r5, boolean r6) {
        com.yy.base.logger.m.l("PhoneLoginWindow", "fillPhoneNumber phoneNum: %s, autoSendCode: %b", new Object[]{r4, Boolean.valueOf(r6)});
        if (r5 == true) goto L5;
        this.g.setPhoneNumIfNeed(r4);
    L6:
        if (r6 == false) goto L16;
        int r7 = this.u;
        if (r7 != 0) goto L10;
    L13:
        this.w.a(this.g.y3());
        if (this.h.w3() == false) goto L16;
        this.h.C3();
        goto L16
    L10:
        if (r7 == 3) goto L13;
        if (r7 == 4) goto L13;
    L16:
        ie();
        return;
    L5:
        this.g.setPhoneNumber(r4);
        goto L6
    }

    public void qd(String r1, boolean r2, boolean r3) {
        if (r2 == true) goto L4;
        this.h.setCodeIfNeed(r1);
    L5:
        if (r3 == false) goto L9;
        this.w.a(this.h.y3());
        if (this.o.isEnabled() == false) goto L9;
        this.o.performClick();
    L9:
        ie();
        return;
    L4:
        this.h.setCode(r1);
        goto L5
    }

    public void re(CharSequence r2) {
        this.h.setButtonContent(r2);
        this.w.a(this.h.y3());
    }

    @KvoMethodAnnotation(name = "totalTypeList", sourceClass = JLoginTypeInfo.class)
    public void receiveLoginSecondUpdate(com.yy.base.event.kvo.b r1) {
        se((List) r1.o());
    }

    @KvoMethodAnnotation(name = "updateTypeList", sourceClass = JLoginTypeInfo.class)
    public void receiveLoginUpdateUpdate(com.yy.base.event.kvo.b r3) {
        List r4 = (List) r3.o();
        if (com.yy.base.utils.r.f(r4) == true) goto L8;
        Iterator r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        LoginTypeData r0 = (LoginTypeData) r5.next();
        com.yy.hiyo.login.utils.a.c(this.m, r0);
        goto L6
    L10:
        return;
    }
}
