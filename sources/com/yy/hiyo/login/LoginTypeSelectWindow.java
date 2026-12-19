package com.yy.hiyo.login;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import com.huawei.hms.framework.common.ContainerUtils;
import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.apppolicy.AppPolicyModuleData;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYImageButton;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.privacy.AppPolicyExtendKt;
import com.yy.hiyo.login.security.service.LoginService;
import com.yy.hiyo.login.service.LoginModuleData;
import com.yy.hiyo.login.view.LoginBigButton;
import com.yy.hiyo.login.view.LoginSmallBtn;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
public class LoginTypeSelectWindow extends DefaultWindow implements View.OnClickListener {

    @NonNull
    private final f a;
    private LoginBigButton b;
    private LinearLayout c;
    protected YYTextView d;
    private YYTextView f;
    protected YYImageView g;
    private YYImageButton h;
    private long i;
    private YYTextView j;
    protected ConstraintLayout k;
    protected JLoginTypeInfo l;

    @NonNull
    private final AppPolicyModuleData m;
    private final com.yy.base.event.kvo.helper.a n;

    public static final enum PolicyType extends Enum<PolicyType> {
        private static final /* synthetic */ PolicyType[] $VALUES = null;
        public static final PolicyType PLATFORM_RULE = null;
        public static final PolicyType PRIVACY_POLICY = null;
        public static final PolicyType PRIVACY_POLICY_UPGRADE = null;
        public static final PolicyType TERMS_OF_SERVICE = null;

        static {
            PolicyType r0 = new PolicyType("TERMS_OF_SERVICE", 0);
            TERMS_OF_SERVICE = r0;
            PolicyType r1 = new PolicyType("PRIVACY_POLICY", 1);
            PRIVACY_POLICY = r1;
            PolicyType r3 = new PolicyType("PLATFORM_RULE", 2);
            PLATFORM_RULE = r3;
            PolicyType r5 = new PolicyType("PRIVACY_POLICY_UPGRADE", 3);
            PRIVACY_POLICY_UPGRADE = r5;
            $VALUES = new PolicyType[]{r0, r1, r3, r5};
        }

        private PolicyType(String r1, int r2) {
            super(r1, r2);
        }

        public static PolicyType valueOf(String r1) {
            return (PolicyType) Enum.valueOf(PolicyType.class, r1);
        }

        public static PolicyType[] values() {
            return (PolicyType[]) $VALUES.clone();
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LoginTypeData.values().length];
            a = r0;
            r0[LoginTypeData.PHONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L24:
            a[LoginTypeData.FACEBOOK.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L28:
            a[LoginTypeData.GOOGLE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L38:
            a[LoginTypeData.ZALO.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L26:
            a[LoginTypeData.VK.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
        L30:
            a[LoginTypeData.LINE.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
        L32:
            a[LoginTypeData.SNAPCHAT.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
        L34:
            a[LoginTypeData.HUAWEI.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
        L22:
            a[LoginTypeData.TIKTOK.ordinal()] = 9;     // Catch: NoSuchFieldError -> L21
            return;
        }
    }

    public static class b implements Runnable {
        private final WeakReference<LoginTypeSelectWindow> a;
        private final PolicyType b;

        public b(LoginTypeSelectWindow r2, PolicyType r3) {
            this.a = new WeakReference(r2);
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.get() != null) goto L5;
            return;
        L5:
            if (LoginTypeSelectWindow.Mc(this.a.get()) == null) goto L20;
            PolicyType r0 = this.b;
            if (r0 != PolicyType.TERMS_OF_SERVICE) goto L10;
            LoginTypeSelectWindow.Mc(this.a.get()).d3();
            return;
        L10:
            if (r0 != PolicyType.PRIVACY_POLICY) goto L13;
            LoginTypeSelectWindow.Mc(this.a.get()).L4();
            return;
        L13:
            if (r0 != PolicyType.PLATFORM_RULE) goto L16;
            LoginTypeSelectWindow.Mc(this.a.get()).n2();
            return;
        L16:
            if (r0 != PolicyType.PRIVACY_POLICY_UPGRADE) goto L24;
            LoginTypeSelectWindow.Mc(this.a.get()).ux();
            return;
        L24:
            return;
        }
    }

    public LoginTypeSelectWindow(Context r2, JLoginTypeInfo r3, @NonNull AppPolicyModuleData r4, @NonNull f r5) {
        super(r2, r5, "LoginTypeSelect");
        this.n = new com.yy.base.event.kvo.helper.a(this);
        this.l = r3;
        this.m = r4;
        this.a = r5;
        setWindowType(111);
        gd();
        setCanPopByBackKey(false);
        setBackgroundColor(com.yy.base.utils.x0.b(R.color.common_window_white_bg));
        setEnableSwipeGesture(false);
        cd();
        com.yy.base.taskexecutor.u.W(new e1(this));
    }

    public static /* synthetic */ void Ac(LoginTypeSelectWindow r0, View r1) {
        r0.od(r1);
    }

    public static /* synthetic */ void Bc(LoginTypeSelectWindow r0) {
        r0.pd();
    }

    @SuppressLint({"SetTextI18n"})
    private void Bd() {
        YYTextView r0 = (YYTextView) findViewById(R.id.current_language);
        TextViewCompat.h(r0, 8, 13, 1, 2);
        if (com.yy.base.utils.e0.d() == false) goto L5;
        r0.setText("En");
    L6:
        r0.setVisibility(0);
        r0.setOnClickListener(new x0());
        v0.e();
        return;
    L5:
        r0.setText(R.string.short_tips_language_type_hindi);
        goto L6
    }

    public static /* synthetic */ void Cc(View r0) {
        wd(r0);
    }

    private void Cd(LoginTypeData r1) {
        if (r1 == null) goto L14;
        Tc(r1);
        if (com.yy.base.utils.j.c() == false) goto L6;
    L11:
        boolean r2 = true;
    L12:
        Gd(r2);
        return;
    L6:
        if (com.yy.base.utils.j.e() == true) goto L11;
        if (com.yy.base.utils.j.h() == true) goto L11;
        r2 = false;
        goto L12
    }

    private void Dd(List<LoginTypeData> r4) {
        if (r4 == null) goto L14;
        this.c.removeAllViews();
        Iterator<LoginTypeData> r5 = r4.iterator();
    L5:
        if (r5.hasNext() == false) goto L22;
        LoginTypeData r0 = r5.next();
        if (r0 == null) goto L5;
        if (r0.equals(this.l.mainType) == true) goto L5;
        LoginSmallBtn r1 = Uc(r0);
        if (r0 != LoginTypeData.PHONE) goto L13;
        r1.setBackgroundResource(R.drawable.login_phone);
    L13:
        this.c.addView(r1);
        yd(r0);
        goto L5
    L22:
        return;
    }

    public static /* synthetic */ void Ec(LoginTypeSelectWindow r0, View r1) {
        r0.id(r1);
    }

    public static /* synthetic */ void Fc(LoginTypeSelectWindow r0) {
        r0.sd();
    }

    private void Fd() {
        this.n.a();
    }

    private void Gd(boolean r9) {
        if (r9 == false) goto L4;
        this.j.setVisibility(0);
        String r10 = "[image] 4000";
        String r0 = getResources().getString(R.string.login_tip_extra, new Object[]{r10});
        int r1 = r0.indexOf(r10);
        ChainSpan.L().append(r0).t(new ForegroundColorSpan(com.yy.base.utils.i.e("#FFA944")), r1, r10.length() + r1, 17).b("[image]", null, 0, 0, R.drawable.icon_coin_award, null).y(new w0(this)).build();
        return;
    L4:
        this.j.setVisibility(8);
    }

    public static /* synthetic */ void Ic(LoginTypeSelectWindow r0) {
        r0.ed();
    }

    public static /* synthetic */ void Jc(LoginTypeSelectWindow r0, Canvas r1) {
        r0.kd(r1);
    }

    public static /* synthetic */ void Kc(LoginTypeSelectWindow r0, View r1) {
        r0.vd(r1);
    }

    static /* synthetic */ f Mc(LoginTypeSelectWindow r0) {
        return r0.a;
    }

    static /* synthetic */ void Nc(LoginTypeSelectWindow r0, Canvas r1) {
        super.dispatchDraw(r1);
    }

    @SuppressLint({"SetTextI18n"})
    private void Oc(ViewGroup r3) {
        YYButton r4 = (YYButton) ((ViewStub) r3.findViewById(R.id.vsDebugBtn)).inflate();
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L7;
        String r0 = "点击切换环境（当前为正式环境";
    L5:
        r4.setText(r0);
    L12:
        r4.setOnClickListener(new g1(this));
        return;
    L7:
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L10;
        r0 = "点击切换环境（当前为测试环境";
        goto L5
    L10:
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Dev) goto L12;
        r0 = "点击切换环境（当前为Dev环境";
        goto L5
    }

    private void Sc() {
        this.n.d(this.l);
        this.n.d(this.m);
        this.n.d(LoginService.b.a());
    }

    private void Tc(LoginTypeData r3) {
        com.yy.hiyo.login.bean.d r0 = com.yy.hiyo.login.view.f.a(r3);
        this.b.setData(r0);
        yd(r3);
    }

    private LoginSmallBtn Uc(LoginTypeData r3) {
        LoginSmallBtn r4 = LoginSmallBtn.e(getContext(), r3);
        r4.setOnClickListener(this);
        r4.setLayoutParams(new LinearLayout.LayoutParams(LoginSmallBtn.f()));
        return r4;
    }

    private void Yc() {
    }

    private void ad(ViewGroup r4) {
        YYImageButton r5 = (YYImageButton) r4.findViewById(R.id.check_privacy_btn);
        this.h = r5;
        r5.setOnClickListener(new c1(this));
        this.h.postDelayed(new d1(this), 10);
    }

    private void bd(ViewGroup r12, final boolean r13) {
        com.yy.base.logger.m.l("FTLogin LoginTypeSelectWindow", "initBottomPolicyView: isPolicyUpgrade " + r13, new Object[0]);
        String r0 = com.yy.base.utils.x0.k(R.string.login_user_check_pivacy_hint);
        YYTextView r2 = (YYTextView) r12.findViewById(R.id.privacy);
        this.f = r2;
        r2.setMovementMethod(LinkMovementMethod.getInstance());
        String r3 = com.yy.base.utils.x0.k(R.string.short_tips_terms_of_service);
        String r4 = com.yy.base.utils.x0.k(R.string.short_tips_privacy_policy);
        ChainSpan.L().append(r0).d().e().w(r3, new Object[]{com.yy.weight.span.f.d().e(12).c(com.yy.base.utils.x0.b(R.color.login_text_policy)).b()}).f(true, com.yy.base.utils.x0.b(R.color.login_text_policy), new b(this, PolicyType.TERMS_OF_SERVICE)).g().d().append(ContainerUtils.FIELD_DELIMITER).d().e().w(r4, new Object[]{com.yy.weight.span.f.d().e(12).c(com.yy.base.utils.x0.b(R.color.login_text_policy)).b()}).f(true, com.yy.base.utils.x0.b(R.color.login_text_policy), new b(this, PolicyType.PRIVACY_POLICY)).g().d().append(ContainerUtils.FIELD_DELIMITER).d().e().w(com.yy.base.utils.x0.k(R.string.short_tips_platform_rule), new Object[]{com.yy.weight.span.f.d().e(12).c(com.yy.base.utils.x0.b(R.color.login_text_policy)).b()}).f(true, com.yy.base.utils.x0.b(R.color.login_text_policy), new b(this, PolicyType.PLATFORM_RULE)).g().j(new z0(this, r13)).y(new a1(this)).build();
        this.f.postDelayed(new b1(this), 10);
        ad(r12);
    }

    private void dd() {
        if (com.yy.base.utils.g.e() == false) goto L5;
    L10:
        Oc(this.k);
        return;
    L5:
        if (com.yy.base.env.l.F() == true) goto L10;
        if (com.yy.base.env.m.e == true) goto L10;
        if (com.yy.base.utils.g.d() == true) goto L10;
    }

    private void ed() {
        Sc();
        JLoginTypeInfo r0 = this.l;
        if (r0 == null) goto L6;
        Cd(r0.mainType);
        Dd(this.l.totalTypeList);
        return;
    }

    private void gd() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_login_select_page, getBaseLayer());
        this.k = (ConstraintLayout) findViewById(R.id.loginRootLayout);
        YYTextView r0 = (YYTextView) findViewById(R.id.login_type_tips);
        this.d = r0;
        r0.setCompoundDrawablesWithIntrinsicBounds(R.drawable.login_login_with_tips_line, 0, R.drawable.login_login_with_tips_line, 0);
        this.j = (YYTextView) findViewById(R.id.login_type_extra);
        LoginBigButton r1 = (LoginBigButton) findViewById(R.id.login_big_btn);
        this.b = r1;
        r1.setOnClickListener(this);
        this.c = (LinearLayout) findViewById(R.id.login_types_container);
        Yc();
        bd(this.k, false);
        YYImageView r2 = (YYImageView) findViewById(R.id.close);
        this.g = r2;
        r2.setOnClickListener(new f1(this));
        if (com.yy.hiyo.login.base.language.a.a(getContext()) == false) goto L5;
        Bd();
    L5:
        dd();
        this.n.d(((com.yy.appbase.service.apppolicy.a) ServiceManagerProxy.getService(com.yy.appbase.service.apppolicy.a.class)).M());
    }

    private /* synthetic */ void id(View r1) {
        f r2 = this.a;
        if (r2 == null) goto L6;
        r2.fs();
        return;
    }

    private /* synthetic */ void kd(Canvas r1) {
        Nc(this, r1);
    }

    private /* synthetic */ void od(View r2) {
        boolean r3 = this.h.isSelected();
        f r0 = this.a;
        if (r0 == null) goto L6;
        r0.Wz(!r3);
        return;
    }

    @KvoMethodAnnotation(name = "mainBgUrl", sourceClass = LoginModuleData.class, thread = 1)
    private void onBGUrlUpdate(com.yy.base.event.kvo.b r5) {
        String r6 = (String) r5.o();
        com.yy.base.logger.m.l("FTLogin LoginTypeSelectWindow", "onBGUrlUpdate: " + r6, new Object[0]);
        ImageView r0 = (ImageView) findViewById(R.id.bgImageView);
        if (TextUtils.isEmpty(r6) == true) goto L6;
        findViewById(R.id.slogan).setVisibility(8);
        int r1 = com.yy.base.utils.w0.i();
        com.bumptech.glide.c.x(getContext()).w(r6).h(com.bumptech.glide.load.engine.h.a).Z(r1, (int) ((r1 * 812.0f) / 750.0f)).S0(com.bumptech.glide.load.resource.drawable.c.j()).D0(r0);
        return;
    }

    @KvoMethodAnnotation(name = "policy_version_upgraded", sourceClass = AppPolicyModuleData.class, thread = 1)
    private void onPolicyUpgrade(com.yy.base.event.kvo.b r4) {
        com.yy.base.logger.m.l("FTLogin LoginTypeSelectWindow", "onPolicyUpgrade: " + r4.o(), new Object[0]);
        if (((Boolean) r4.n(Boolean.FALSE)).booleanValue() == false) goto L8;
        bd(this.k, true);
        if (this.h.isSelected() == false) goto L9;
        this.h.performClick();
        return;
    L9:
        return;
    }

    private /* synthetic */ void pd() {
        YYTextView r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getLineCount() <= 1) goto L10;
        int r1 = com.yy.base.utils.w0.d(16.0f);
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) this.h.getLayoutParams();
        r2.setMarginStart(r1);
        this.h.setLayoutParams(r2);
        return;
    }

    private /* synthetic */ Unit qd(boolean r2, IChainSpan r3) {
        if (r2 == false) goto L6;
        r3.append(".").d().append(AppPolicyExtendKt.a(new b(this, PolicyType.PRIVACY_POLICY_UPGRADE)));
        return null;
    L6:
        return null;
    }

    private /* synthetic */ void rd(Spannable r2) {
        YYTextView r0 = this.f;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    private /* synthetic */ void sd() {
        if (this.f.getLineCount() > 1) goto L5;
        return;
    L5:
        int r0 = com.yy.base.utils.w0.d(16.0f);
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) this.f.getLayoutParams();
        r1.setMarginEnd(r0);
        this.f.setLayoutParams(r1);
    }

    public static /* synthetic */ Unit uc(LoginTypeSelectWindow r0, boolean r1, IChainSpan r2) {
        return r0.qd(r1, r2);
    }

    private /* synthetic */ void vd(View r1) {
        f r2 = this.a;
        if (r2 == null) goto L6;
        r2.u1();
        return;
    }

    public static /* synthetic */ void wc(LoginTypeSelectWindow r0, Spannable r1) {
        r0.rd(r1);
    }

    private static /* synthetic */ void wd(View r1) {
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.SHOW_CHANGED_LANGUAGE_DIALOG);
        v0.c("1");
    }

    public static /* synthetic */ void xc(LoginTypeSelectWindow r0, Spannable r1) {
        r0.xd(r1);
    }

    private /* synthetic */ void xd(Spannable r2) {
        this.j.setText(r2);
    }

    private void yd(LoginTypeData r3) {
        switch(a.a[r3.ordinal()]) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L6;
            case 9: goto L5;
            default: goto L4;
        };
    L4:
        String r4 = "";
    L15:
        if (TextUtils.isEmpty(r4) == true) goto L18;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", r4));
        return;
    L18:
        return;
    L5:
        r4 = "tiktok_show";
        goto L15
    L6:
        r4 = "huawei_show";
        goto L15
    L7:
        r4 = "snapchat_show";
        goto L15
    L8:
        r4 = "line_show";
        goto L15
    L9:
        r4 = "vk_show";
        goto L15
    L10:
        r4 = "zalo_show";
        goto L15
    L11:
        r4 = "google_show";
        goto L15
    L12:
        r4 = "facebook_show";
        goto L15
    L13:
        r4 = "phone_entrance_show";
        goto L15
    }

    public void Vc() {
        com.yy.framework.core.v.r().e(com.yy.appbase.growth.l.A, Boolean.TRUE);
    }

    protected void cd() {
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(final Canvas r2) {
        com.yy.base.crash.b.e(this, "com.yy.hiyo.login.LoginTypeSelectWindow#dispatchDraw", new y0(this, r2));
    }

    public boolean hd() {
        long r0 = System.currentTimeMillis();
        if ((r0 - this.i) < 500) goto L5;
        boolean r2 = false;
    L6:
        this.i = r0;
        return r2;
    L5:
        r2 = true;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (hd() == false) goto L6;
        return;
    L6:
        if (this.a != null) goto L8;
        return;
    L8:
        if ((r2 instanceof com.yy.hiyo.login.view.a) == false) goto L14;
        com.yy.hiyo.login.bean.a r3 = ((com.yy.hiyo.login.view.a) r2).getData();
        if (r3 == null) goto L15;
        LoginTypeData r4 = r3.b;
        this.a.Rv(r4.getType());
        return;
    L15:
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        Fd();
        com.yy.framework.core.v.r().a(s0.m);
    }

    @KvoMethodAnnotation(name = "policy_check_status", sourceClass = AppPolicyModuleData.class, thread = 1)
    public void onPrivacyCheckStatusChanged(com.yy.base.event.kvo.b r2) {
        boolean r3 = ((Boolean) r2.n(Boolean.FALSE)).booleanValue();
        YYImageButton r0 = this.h;
        if (r0 == null) goto L6;
        r0.setSelected(r3);
        return;
    }

    @KvoMethodAnnotation(name = "mainType", sourceClass = JLoginTypeInfo.class)
    public void receiveLoginMainUpdate(com.yy.base.event.kvo.b r1) {
        Cd((LoginTypeData) r1.o());
        Dd(this.l.totalTypeList);
    }

    @KvoMethodAnnotation(name = "totalTypeList", sourceClass = JLoginTypeInfo.class)
    public void receiveLoginSecondUpdate(com.yy.base.event.kvo.b r1) {
        Dd((List) r1.o());
    }

    @KvoMethodAnnotation(name = "updateTypeList", sourceClass = JLoginTypeInfo.class)
    public void receiveLoginUpdateUpdate(com.yy.base.event.kvo.b r3) {
        List r4 = (List) r3.o();
        if (r.f(r4) == true) goto L8;
        Iterator r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        LoginTypeData r0 = (LoginTypeData) r5.next();
        com.yy.hiyo.login.utils.a.c(this.c, r0);
        goto L6
    L10:
        return;
    }

    public void setCanPopByBackKey(boolean r2) {
        this.mWindowInfo.E(r2);
        if (r2 == false) goto L5;
        YYImageView r3 = this.g;
        int r0 = 0;
    L6:
        r3.setVisibility(r0);
        return;
    L5:
        r3 = this.g;
        r0 = 8;
        goto L6
    }

    public void zd() {
        com.yy.framework.core.v.r().e(com.yy.appbase.growth.l.B, Boolean.FALSE);
    }
}
