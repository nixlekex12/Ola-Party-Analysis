package com.yy.hiyo.login.growth;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.abtest.localab.LocalAB;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.l;
import com.yy.appbase.growth.m;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.TikTokData;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.e0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.LoginTypeConfigData;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.g0;
import com.yy.hiyo.login.s0;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LoginTypeSelectExperiment extends AbsExperiment {

    @Nullable
    private LoginTypeData l;
    private boolean m;

    @Nullable
    private g0 n;

    @Nullable
    private m o;

    @NotNull
    private final LoginTypeData[] p;

    @NotNull
    private final j q;

    @GrowthExperimentCreator
    public static final class LoginTypeSelectExperimentCreator extends com.yy.appbase.growth.d {
        public LoginTypeSelectExperimentCreator() {
            m("LoginTypeSelectExperiment");
        }

        @NotNull
        protected LoginTypeSelectExperiment A() {
            return new LoginTypeSelectExperiment();
        }

        @Override // com.yy.appbase.growth.d
        public /* bridge */ /* synthetic */ AbsExperiment p() {
            return A();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return false;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public static final class a implements m {
        final /* synthetic */ LoginTypeSelectExperiment a;

        a(LoginTypeSelectExperiment r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.growth.m
        public void u(@Nullable Object r6) {
            if ((r6 instanceof Boolean) == false) goto L29;
            LoginTypeSelectExperiment.W(this.a, ((Boolean) r6).booleanValue());
            com.yy.base.logger.m.l("LoginTypeSelectExperiment", "enterWhatsAppExperiment showWhatsApp: " + LoginTypeSelectExperiment.U(this.a), new Object[0]);
            g0 r7 = LoginTypeSelectExperiment.T(this.a);
            JLoginTypeInfo r1 = null;
            if (r7 == null) goto L9;
            JLoginTypeInfo r8 = r7.zP();
            if (r8 == null) goto L9;
            List<LoginTypeData> r9 = r8.totalTypeList;
        L10:
            if (r9 == null) goto L17;
            Iterator<LoginTypeData> r10 = r9.iterator();
        L13:
            if (r10.hasNext() == false) goto L17;
            LoginTypeData r3 = r10.next();
            if (r3 != LoginTypeData.WHATSAPP) goto L13;
        L18:
            if (r3 != null) goto L20;
            return;
        L20:
            if (r3.isVisible() == LoginTypeSelectExperiment.U(this.a)) goto L31;
            r3.setVisible(LoginTypeSelectExperiment.U(this.a));
            StringBuilder r11 = new StringBuilder();
            r11.append("updateWhatsAppExperiment loginTypeInfo: ");
            g0 r4 = LoginTypeSelectExperiment.T(this.a);
            if (r4 == null) goto L24;
            r1 = r4.zP();
        L24:
            r11.append(r1);
            com.yy.base.logger.m.b("LoginTypeSelectExperiment", r11.toString(), new Object[0]);
            LoginTypeSelectExperiment.V(this.a, r3);
            return;
        L31:
            return;
        L17:
            r3 = null;
        L9:
            r9 = null;
            goto L10
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(e0.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public LoginTypeSelectExperiment() {
        this.p = new LoginTypeData[]{LoginTypeData.FACEBOOK, LoginTypeData.GOOGLE, LoginTypeData.LINE, LoginTypeData.VK, LoginTypeData.ZALO, LoginTypeData.SNAPCHAT};
        this.q = k.b(new LoginTypeSelectExperiment$kvoBinder$2(this));
        m("LoginTypeSelectExperiment");
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a S(LoginTypeSelectExperiment r0) {
        return r0.c0();
    }

    public static final /* synthetic */ g0 T(LoginTypeSelectExperiment r0) {
        return r0.n;
    }

    public static final /* synthetic */ boolean U(LoginTypeSelectExperiment r0) {
        return r0.m;
    }

    public static final /* synthetic */ void V(LoginTypeSelectExperiment r0, LoginTypeData r1) {
        r0.f0(r1);
    }

    public static final /* synthetic */ void W(LoginTypeSelectExperiment r0, boolean r1) {
        r0.m = r1;
    }

    private final boolean X() {
        if (i0() == true) goto L6;
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "tryShowGuestLoginBtn is not login", new Object[0]);
        return false;
    L6:
        boolean r0 = com.yy.appbase.util.c.c();
        DeepLinkService r3 = DeepLinkService.a;
        boolean r4 = !r3.t("Facebook Ads");
        boolean r5 = r3.t("googleadwords_int");
        if (com.yy.base.utils.j.c() == false) goto L19;
        LocalAB r6 = com.yy.appbase.abtest.localab.f.e.c();
        if (r6 == LocalAB.NONE) goto L19;
        LocalAB r7 = LocalAB.A;
        if (r6 != r7) goto L13;
        boolean r8 = true;
    L14:
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20035587").p("function_id", "brgg_guest_login_test");
        if (r6 != r7) goto L17;
        String r10 = "1";
    L18:
        i.O(r9.p("abtest_flag", r10));
    L20:
        if (r8 == false) goto L22;
        if (r5 == false) goto L22;
    L24:
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "checkAddGuestLogin need showGuestLogin by isGoogle: " + r5 + ", isNotFacebook: " + r4 + ", isBrazilMatch: " + r8 + ", isArLocal: " + r0, new Object[0]);
        return true;
    L22:
        if (r0 == false) goto L26;
        if (r4 == true) goto L24;
    L26:
        return false;
    L17:
        r10 = "0";
        goto L18
    L13:
        r8 = false;
    L19:
        r8 = false;
        goto L20
    }

    private final void Y() {
        if (this.o != null) goto L6;
        a r0 = new a(this);
        this.o = r0;
        com.yy.appbase.growth.f r1 = new com.yy.appbase.growth.f(this.n, r0);
        v.r().e(l.d, r1);
        return;
    }

    private final boolean Z() {
        if (com.yy.base.utils.e0.k() == true) goto L5;
        int r7 = d1.l("key_show_guest_login_entrance", -1);
        if (r7 != (-1)) goto L13;
        d1.w("key_show_guest_login_entrance", 0);
        r7 = 0;
    L13:
        if (com.yy.base.g.f == false) goto L15;
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "getDefaultGuestShow randomValue: " + r7, new Object[0]);
    L15:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035587").p("function_id", "us_guest_login_test").p("abtest_flag", "0"));
        return false;
    L5:
        if (com.yy.base.g.f == false) goto L7;
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "getDefaultGuestShow isVietnamese, show guest", new Object[0]);
    L7:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035587").p("function_id", "vietnam_guest_login_test").p("abtest_flag", "1"));
        return true;
    }

    private final LoginTypeData a0() {
        TikTokData r0 = ((e0) ServiceManagerProxy.getService(e0.class)).M();
        if (r0.isFromDeepLink() == false) goto L8;
        if (r0.isDeepLinkBigBtn() == false) goto L8;
        LoginTypeData r1 = LoginTypeData.TIKTOK;
    L22:
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "getDefaultMainType type: " + r1, new Object[0]);
        if (r1.checkValid() == true) goto L27;
        return null;
    L27:
        return r1;
    L8:
        if (h0() == false) goto L11;
        r1 = LoginTypeData.HUAWEI;
        goto L22
    L11:
        if (com.yy.base.utils.e0.j() == false) goto L16;
        if (com.yy.base.g.f == true) goto L16;
        r1 = LoginTypeData.VK;
    L16:
        if (com.yy.base.utils.j.c() == false) goto L18;
    L21:
        r1 = LoginTypeData.GOOGLE;
        goto L22
    L18:
        if (com.yy.base.utils.j.e() == true) goto L21;
        r1 = LoginTypeData.FACEBOOK;
        goto L22
    }

    private final List<LoginTypeData> b0() {
        ArrayList r1 = new ArrayList();
        LoginTypeData r2 = LoginTypeData.GOOGLE;
        if (r2.checkValid() == false) goto L5;
        r1.add(r2);
    L5:
        LoginTypeData r3 = LoginTypeData.FACEBOOK;
        if (r3.checkValid() == false) goto L9;
        r1.add(r3);
    L9:
        if (com.yy.base.utils.e0.j() == false) goto L14;
        LoginTypeData r4 = LoginTypeData.VK;
        if (r4.checkValid() == false) goto L14;
        r1.add(r4);
    L14:
        if (com.yy.base.utils.e0.k() == false) goto L19;
        LoginTypeData r5 = LoginTypeData.ZALO;
        if (r5.checkValid() == false) goto L18;
        r1.add(r5);
    L18:
        boolean r6 = false;
    L20:
        LoginTypeData r7 = LoginTypeData.PHONE;
        if (r7.checkValid() == false) goto L23;
        r1.add(r7);
    L23:
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "getDefaultSecondType tiktok " + ((e0) ServiceManagerProxy.getService(e0.class)).M(), new Object[0]);
        if (com.yy.base.env.a.c() == false) goto L28;
        LoginTypeData r8 = LoginTypeData.TIKTOK;
        if (r8.checkValid() == false) goto L28;
        r1.add(r8);
    L28:
        if (r6 == false) goto L33;
        LoginTypeData r9 = LoginTypeData.WHATSAPP;
        if (r9.checkValid() == false) goto L33;
        r1.add(r9);
    L33:
        if (com.yy.base.utils.j.a() == false) goto L35;
    L38:
        LoginTypeData r10 = LoginTypeData.SNAPCHAT;
        if (r10.checkValid() == false) goto L42;
        r1.add(r10);
    L42:
        if (Z() == false) goto L46;
        LoginTypeData r11 = LoginTypeData.GUEST;
        if (r11.checkValid() == false) goto L46;
        r11.setVisible(true);
        r1.add(r11);
    L46:
        TikTokData r0 = ((e0) ServiceManagerProxy.getService(e0.class)).M();
        if (r0.isFromDeepLink() == true) goto L49;
    L51:
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "getDefaultSecondType countryCode: " + SystemUtils.e() + ", list: " + r1, new Object[0]);
        return r1;
    L49:
        if (r0.isDeepLinkBigBtn() == true) goto L51;
        LoginTypeData r12 = LoginTypeData.TIKTOK;
        r1.remove(r12);
        r1.add(0, r12);
        goto L51
    L35:
        if (com.yy.base.utils.j.b() == true) goto L38;
        if (com.yy.base.utils.e0.b() == false) goto L42;
    L19:
        r6 = true;
        goto L20
    }

    private final com.yy.base.event.kvo.helper.a c0() {
        return (com.yy.base.event.kvo.helper.a) this.q.getValue();
    }

    private final LoginTypeData d0(LoginTypeConfigData r9) {
        String r1 = com.yy.base.utils.a.d(com.yy.base.g.b);
        StringBuilder r2 = new StringBuilder();
        r2.append("channelId ");
        r2.append(r1);
        r2.append(", config channelList=");
        List<LoginTypeConfigData.LoginTypeChannelData> r3 = r9.channelList;
        if (r3 == null) goto L5;
        Integer r4 = Integer.valueOf(r3.size());
    L6:
        r2.append(r4);
        com.yy.base.logger.m.b("LoginTypeSelectExperiment", r2.toString(), new Object[0]);
        LoginTypeData r5 = r9.getLoginMainType();
        List<LoginTypeConfigData.LoginTypeChannelData> r6 = r9.channelList;
        if (r6 != null) goto L9;
    L11:
        boolean r7 = false;
    L12:
        if (r7 == false) goto L32;
        List<LoginTypeConfigData.LoginTypeChannelData> r10 = r9.channelList;
        Intrinsics.checkNotNullExpressionValue(r10, "configData.channelList");
        Iterator<T> r11 = r10.iterator();
    L15:
        if (r11.hasNext() == false) goto L32;
        LoginTypeConfigData.LoginTypeChannelData r8 = (LoginTypeConfigData.LoginTypeChannelData) r11.next();
        String r12 = r8.mainType;
        if (r12 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue(r12, "mainType");
        if (r12.length() <= 0) goto L21;
        boolean r13 = true;
    L22:
        if (r13 != true) goto L24;
        boolean r14 = true;
    L25:
        if (r14 == false) goto L15;
        if (Intrinsics.c(r8.channelId, r1) == false) goto L15;
        LoginTypeData r15 = LoginTypeData.of(r8.mainType);
        Intrinsics.checkNotNullExpressionValue(r15, "of(it.mainType)");
        if (r15.checkValid() == false) goto L15;
        r5 = r15;
        goto L15
    L21:
        r13 = false;
    L24:
        r14 = false;
    L32:
        if (((e0) ServiceManagerProxy.getService(e0.class)).M().isFromDeepLink() == true) goto L34;
        return r5;
    L34:
        if (((e0) ServiceManagerProxy.getService(e0.class)).M().isDeepLinkBigBtn() == true) goto L36;
        return r5;
    L36:
        return LoginTypeData.TIKTOK;
    L9:
        if ((!r6.isEmpty()) != true) goto L11;
        r7 = true;
        goto L12
    L5:
        r4 = null;
        goto L6
    }

    private final List<LoginTypeData> e0(LoginTypeConfigData r6) {
        String r0 = com.yy.base.utils.a.d(com.yy.base.g.b);
        List<LoginTypeData> r1 = r6.getLoginTypeDataList();
        Intrinsics.checkNotNullExpressionValue(r1, "configData.loginTypeDataList");
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        Object r4 = r3.next();
        if (((LoginTypeData) r4).checkValid() == false) goto L4;
        r2.add(r4);
        goto L4
    L8:
        List<LoginTypeData> r5 = r.X0(r2);
        List<LoginTypeConfigData.LoginTypeChannelData> r7 = r6.channelList;
        if (r7 != null) goto L11;
        r7 = r.m();
    L11:
        Iterator<T> r8 = r7.iterator();
    L13:
        if (r8.hasNext() == false) goto L17;
        Object r9 = r8.next();
        if (Intrinsics.c(((LoginTypeConfigData.LoginTypeChannelData) r9).channelId, r0) == false) goto L13;
    L18:
        LoginTypeConfigData.LoginTypeChannelData r10 = (LoginTypeConfigData.LoginTypeChannelData) r9;
        if (r10 == null) goto L29;
        ArrayList r11 = new ArrayList();
        List<String> r12 = r10.typeList;
        if (r12 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue(r12, "typeList");
        Iterator<T> r13 = r12.iterator();
    L24:
        if (r13.hasNext() == false) goto L28;
        LoginTypeData r14 = LoginTypeData.of((String) r13.next());
        Intrinsics.checkNotNullExpressionValue(r14, "of(name)");
        if (r14.checkValid() == false) goto L24;
        r11.add(r14);
    L28:
        r5 = r.X0(r11);
    L29:
        TikTokData r15 = ((e0) ServiceManagerProxy.getService(e0.class)).M();
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "getTotalTypeList tiktok " + r15, new Object[0]);
        if (r15.isFromDeepLink() == false) goto L32;
        LoginTypeData r16 = LoginTypeData.TIKTOK;
        r5.remove(r16);
        r5.add(0, r16);
    L32:
        return r5;
    L17:
        r9 = null;
        goto L18
    }

    private final void f0(LoginTypeData r5) {
        g0 r0 = this.n;
        if (r0 == null) goto L31;
        JLoginTypeInfo r1 = r0.zP();
        if (r1 != null) goto L7;
        return;
    L7:
        if (r5.isVisible() == false) goto L12;
        if (r5 != this.l) goto L23;
    L10:
        r1.setMainType(r5);
        return;
    L23:
        r1.setUpdateTypeList(r.e(r5));
        return;
    L12:
        if (r5 != this.l) goto L23;
        r5 = null;
        Iterator<LoginTypeData> r2 = r1.totalTypeList.iterator();
    L15:
        if (r2.hasNext() == false) goto L21;
        LoginTypeData r3 = r2.next();
        if (r3 == null) goto L15;
        if (r3.isVisible() == false) goto L15;
        r5 = r3;
    L21:
        if (r5 != null) goto L10;
        return;
    }

    private final void g0(com.yy.appbase.unifyconfig.config.a r14) {
        g0 r0 = this.n;
        List<LoginTypeData> r1 = null;
        if (r0 == null) goto L5;
        JLoginTypeInfo r2 = r0.zP();
    L6:
        ArrayList r3 = new ArrayList();
        List<Integer> r4 = r.m();
        if ((r14 instanceof LoginTypeConfigData) == false) goto L9;
        LoginTypeConfigData r15 = (LoginTypeConfigData) r14;
        r4 = r15.getLoginExceptionList();
        Intrinsics.checkNotNullExpressionValue(r4, "configData.loginExceptionList");
        LoginTypeData r5 = d0(r15);
        r3.addAll(e0(r15));
    L10:
        if (r5 != null) goto L12;
        r5 = a0();
    L12:
        this.l = r5;
        if (r3.isEmpty() == false) goto L15;
        r3.addAll(b0());
    L15:
        LoginTypeData r16 = LoginTypeData.GUEST;
        if (r16.checkValid() == true) goto L18;
    L21:
        int r17 = com.yy.hiyo.login.account.m.w();
        LoginTypeData[] r6 = this.p;
        int r8 = r6.length;
        int r9 = 0;
    L23:
        if (r9 >= r8) goto L30;
        LoginTypeData r11 = r6[r9];
        if (r3.contains(r11) == true) goto L29;
        if (r17 != r11.getType()) goto L29;
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "getFinalSecondType has login: " + r11 + " before", new Object[0]);
        r3.add(0, r11);
    L29:
        r9 = r9 + 1;
    L30:
        if (r5 != null) goto L32;
    L39:
        if (r2 == null) goto L42;
        r1 = r2.totalTypeList;
    L42:
        if (Intrinsics.c(r1, r3) == true) goto L44;
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "updateLoginTypes need notify totalTypeList: " + r3, new Object[0]);
        boolean r18 = true;
    L45:
        ArrayList r7 = new ArrayList();
        Iterator r10 = r3.iterator();
        boolean r12 = false;
    L47:
        if (r10.hasNext() == false) goto L74;
        LoginTypeData r13 = (LoginTypeData) r10.next();
        if (r13.isVisible() == false) goto L51;
    L59:
        boolean r19 = false;
    L60:
        if (r5 != null) goto L65;
        if (r13.isVisible() == false) goto L65;
        r5 = r13;
    L65:
        if (r13 == LoginTypeData.GUEST) goto L67;
    L71:
        if (r18 == true) goto L47;
        if (r19 == false) goto L47;
        Intrinsics.checkNotNullExpressionValue(r13, "recent");
        r7.add(r13);
        goto L47
    L67:
        if (r13.isVisible() == false) goto L71;
        g0 r110 = this.n;
        if (r110 == null) goto L71;
        r110.tQ(1);
        goto L71
    L51:
        if (r13 == LoginTypeData.GUEST) goto L57;
        if (r13 != LoginTypeData.WHATSAPP) goto L58;
        r12 = true;
    L58:
        r13.setVisible(true);
        r19 = true;
        goto L60
    L57:
        if (X() == false) goto L59;
    L74:
        if (r2 == null) goto L76;
        r2.setMainType(r5);
    L76:
        if (r2 == null) goto L79;
        r2.setTotalTypeList(r3);
    L79:
        if ((!r7.isEmpty()) == false) goto L83;
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "updateLoginTypes notify updateList: " + r7, new Object[0]);
        if (r2 == null) goto L83;
        r2.setUpdateTypeList(r7);
    L83:
        if (r12 == false) goto L85;
        Y();
    L85:
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "updateLoginTypes notify: " + r2, new Object[0]);
        return;
    L44:
        r18 = false;
        goto L45
    L32:
        if (r3.contains(r5) == true) goto L35;
        r3.add(0, r5);
    L35:
        if (r5.isVisible() == true) goto L37;
    L38:
        r5 = null;
        goto L39
    L37:
        if (r4.contains(Integer.valueOf(r5.getType())) == false) goto L39;
    L18:
        if (r3.contains(r16) == true) goto L20;
        r16.setVisible(false);
        r3.add(r16);
        goto L21
    L20:
        r16.setVisible(true);
        goto L21
    L9:
        r5 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    private final boolean h0() {
        return Intrinsics.c("huawei", com.yy.base.utils.a.d(com.yy.base.g.b));
    }

    @KvoMethodAnnotation(name = "isFromDeepLink", sourceClass = TikTokData.class, thread = 1)
    private final void onTiktokDeepLinkChanged(com.yy.base.event.kvo.b r3) {
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "onTiktokDeepLinkChanged " + r3.o(), new Object[0]);
        g0(c(BssCode.LOGIN_TYPE_CONFIG));
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (r3.what != s0.q) goto L18;
        Object r4 = r3.obj;
        if ((r4 instanceof g0) == false) goto L7;
        g0 r5 = (g0) r4;
    L8:
        if (r5 != null) goto L12;
        com.yy.base.logger.m.d("LoginTypeSelectExperiment", "MSG_LOGIN_TYPE_INIT error, LoginTypeInfo is null", new Object[0]);
        return;
    L12:
        if (com.yy.base.env.a.c() == false) goto L15;
        ServiceManagerProxy.b(new b(new LoginTypeSelectExperiment$onMessage$1(this)));
    L15:
        if (Intrinsics.c(this.n, r5) == true) goto L19;
        this.n = r5;
        g0(c(BssCode.LOGIN_TYPE_CONFIG));
        return;
    L19:
        return;
    L7:
        r5 = null;
        goto L8
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        if (r4.what != s0.s) goto L24;
        g0 r5 = this.n;
        if (r5 == null) goto L7;
        JLoginTypeInfo r6 = r5.zP();
    L8:
        if (r6 == null) goto L24;
        LoginTypeData r0 = r6.mainType;
        if (r0 != null) goto L12;
    L15:
        List<LoginTypeData> r7 = r6.totalTypeList;
        if (r7 != null) goto L18;
        r7 = r.m();
    L18:
        Iterator<LoginTypeData> r8 = r7.iterator();
    L20:
        if (r8.hasNext() == false) goto L24;
        r0 = r8.next();
        if (r0.isVisible() == false) goto L20;
    L14:
        return Integer.valueOf(r0.getType());
    L12:
        if (r0.isVisible() == false) goto L15;
    L7:
        r6 = null;
    L24:
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.NOTIFICATION);
        if (r4.a != a0.y) goto L24;
        g0 r5 = this.n;
        if (r5 == null) goto L25;
        JLoginTypeInfo r6 = r5.zP();
        if (r6 != null) goto L9;
        return;
    L9:
        if (X() == false) goto L27;
        List<LoginTypeData> r0 = r6.totalTypeList;
        if (r0 == null) goto L28;
        Iterator<LoginTypeData> r1 = r0.iterator();
    L14:
        if (r1.hasNext() == false) goto L30;
        LoginTypeData r2 = r1.next();
        if (r2 != LoginTypeData.GUEST) goto L14;
        if (r2.isVisible() == true) goto L29;
        r2.setVisible(true);
        Intrinsics.checkNotNullExpressionValue(r2, "u");
        r6.setUpdateTypeList(r.e(r2));
        return;
    L29:
        return;
    L30:
        return;
    L28:
        return;
    L27:
        return;
    L25:
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
    }

    public final boolean i0() {
        AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        int r1 = com.yy.hiyo.login.account.m.w();
        Object[] r2 = new Object[2];
        if (r0 != null) goto L5;
    L8:
        boolean r7 = true;
    L9:
        r2[0] = Boolean.valueOf(r7);
        r2[1] = Integer.valueOf(r1);
        com.yy.base.logger.m.l("LoginTypeSelectExperiment", "isNotLogin account: %s  mode: %s", r2);
        if (r1 != (-1)) goto L15;
        if (r0 != null) goto L13;
        return true;
    L13:
        if (r0.uuid >= 0) goto L15;
        return true;
    L15:
        return false;
    L5:
        if (r0.uuid < 0) goto L8;
        r7 = false;
        goto L9
    }

    @Override // com.yy.appbase.growth.e
    public void l(@NotNull com.yy.appbase.unifyconfig.config.a r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
        g0(r2);
    }
}
