package com.yy.appbase.envsetting.uriprovider;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.http.GraceConfigManager;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ha;
import com.yy.appbase.unifyconfig.config.nc;
import com.yy.appbase.unifyconfig.config.x2;
import com.yy.base.logger.m;
import com.yy.base.okhttp.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.hiyo.proto.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class UriProvider {
    public static String A = null;
    public static String A0 = null;
    public static String B = null;
    public static volatile String B0 = null;
    public static String C = null;
    private static volatile String C0 = null;
    public static String D = null;
    public static String D0 = null;
    public static String E = null;
    public static String E0 = null;
    public static String F = null;
    public static String F0 = null;
    public static String G = null;
    public static String G0 = null;
    public static String H = null;
    public static String H0 = null;
    public static String I = null;
    public static String I0 = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static String f876J = null;
    public static String J0 = null;
    public static String K = null;
    public static String K0 = null;
    public static String L = null;
    public static String L0 = null;
    public static String M = null;
    public static String M0 = null;
    public static String N = null;
    public static String N0 = null;
    public static String O = null;
    public static String O0 = null;
    public static String P = null;
    public static String P0 = null;
    public static String Q = null;
    public static String Q0 = null;
    public static String R = null;
    public static String R0 = null;
    public static String S = null;
    public static String S0 = null;
    public static String T = null;
    public static String T0 = null;
    public static String U = null;
    public static String U0 = null;
    public static String V = null;
    public static String V0 = null;
    public static String W = null;
    public static String W0 = null;
    public static String X = null;
    public static String X0 = null;
    public static String Y = null;
    public static String Y0 = null;
    public static String Z = null;
    public static String Z0 = null;
    private static volatile String a = "https://i.olaparty.com/uaas";
    public static String a0 = null;
    public static String a1 = null;
    private static volatile String b = "api.olaparty.com";
    public static String b0;
    public static String b1;
    private static volatile String c;
    public static String c0;
    public static String[] c1;
    private static volatile String d;
    public static String d0;
    private static volatile String d1;
    private static volatile String e;
    public static String e0;
    private static volatile ArrayList<a> e1;
    private static volatile String f;
    public static String f0;
    public static String f1;
    public static volatile String g;
    public static String g0;
    public static String g1;
    private static volatile String h;
    public static String h0;
    public static String h1;
    private static volatile String i;
    public static String i0;
    public static String i1;
    private static volatile boolean j;
    public static String j0;
    private static volatile String k;
    public static String k0;
    private static volatile String l;
    public static String l0;
    private static volatile String m;
    public static String m0;
    private static volatile String n;
    public static String n0;
    private static volatile int o;
    public static String o0;
    private static volatile String p;
    public static String p0;
    private static volatile String q;
    public static String q0;
    private static volatile String r;
    public static String r0;
    private static final b s = null;
    public static String s0;
    public static String t;
    public static String t0;
    public static String u;
    public static String u0;
    public static String v;
    public static String v0;
    public static String w;
    public static String w0;
    public static String x;
    public static String x0;
    public static String y;
    public static String y0;
    public static String z;
    public static String z0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FreezeDialogScene {
    }

    public interface a {
        void a();
    }

    static {
        c = "https://" + b;
        d = "api.olaparty.com";
        e = "https://" + d;
        f = "https://i.olaparty.com";
        g = "https://www.olaparty.com";
        j = true;
        k = null;
        l = null;
        m = null;
        n = null;
        o = -1;
        p = null;
        q = null;
        r = null;
        s = new b();
        t = a + "/anti/report";
        u = a + "/sms/sendCode";
        v = a + "/login/smsAuth";
        w = a + "/login/refreshAuth";
        x = a + "/login/thirdpartyAuth";
        y = a + "/login/tiktokAuth";
        z = a + "/login/authApp";
        A = a + "/bind/thirdpartyBind";
        B = a + "/bind/getThirdpartyInfo";
        C = c + "/uinfo/login";
        D = a + "/login/guestAuth";
        E = a + "/sms/needWhatsapp";
        F = a + "/login/passwordAuth";
        G = a + "/login/setPassowrd";
        H = a + "/login/resetPassowrd";
        I = a + "/account/cleanperiod";
        f876J = "i.olaparty.com";
        K = "http://47.75.242.132/uaas/login/thirdpartyAuth";
        L = "http://47.75.242.132/uaas/login/guestAuth";
        M = "http://47.75.242.132/uaas/sms/sendCode";
        N = "http://47.75.242.132/uaas/login/smsAuth";
        O = "http://47.75.242.132/uaas/login/passwordAuth";
        P = "http://47.52.230.226/uaas/login/passwordAuth";
        Q = "/ualbum/alioss/uploadToken";
        R = e + "/gameInfo/getGameMaster";
        S = e + "/gameInfo/isMaster";
        T = c + "/gameInfo/getUserMostPlayGames";
        U = c + "/gameInfo/getUserGameRecordData";
        V = c + "/uinfo/get_uinfo_byver";
        W = c + "/uinfo/update_uinfo";
        X = c + "/like/get_liked_user?data=";
        Y = c + "/like/get_like_num";
        Z = c + "/like/get_admirers";
        a0 = c + "/like/like_one";
        b0 = c + "/like/get_like_stat";
        c0 = c + "/relation/check_relation";
        d0 = c + "/relation/remove_friend";
        e0 = c + "/relation/add_black_list";
        f0 = c + "/relation/remove_black_list";
        g0 = c + "/uinfo/update_avatar";
        h0 = c + "/ualbum/user_album/update";
        i0 = c + "/ualbum/user_album/get";
        j0 = c + "/relation/get_black_list";
        k0 = "/uinfo/get_uinfo_by_account?data=";
        l0 = c + "/uinfo/hide_location";
        m0 = e + "/activity/hagogame/relatedForInviteCode";
        n0 = e + "/relation/invite";
        o0 = "/addrlist/push?data=";
        p0 = e + "/gameRoom/report";
        q0 = e + "/gameRoom/match";
        r0 = e + "/gameRoom/join";
        s0 = e + "/gameRoom/leave";
        t0 = e + "/gameRoom/forceExit";
        u0 = e + "/gameInfo/middlePageInfo";
        v0 = "/gameInfo/getCooperationRank";
        w0 = e + "/like/glike_one";
        x0 = "/gameInfo/transition/multiModeMiddleInfo";
        y0 = e + "/gameInfo/shareFofriendtmpl";
        z0 = e + "/gameInfo/shareFofriendCard";
        A0 = e + "/collect/log";
        B0 = "https://api.olaparty.com/d/_gen?url=";
        C0 = null;
        D0 = "/a/indonesiasharepage/xxlShare.html?uid=%d&videoId=%s&langCode=%s";
        E0 = e + "/boss/home_guide";
        F0 = "/a/hago-wallet/history.html?";
        G0 = "https://webapi.olaparty.com/app/config";
        H0 = "https://webapi.olaparty.com/app/patchConfig";
        I0 = "https://webapi.olaparty.com/app/prefetchConfig";
        J0 = "https://www.olaparty.com/a/hago-dressup/index.html";
        K0 = "https://test.olaparty.com/a/hago-dressup/index.html";
        L0 = "https://maps.googleapis.com/maps/api/geocode/json";
        U0 = "/appconfig/bullet_screen";
        V0 = "/boss/app_get_results_page";
        W0 = "/gameMeta/v2/roomGameList";
        X0 = "/rmgr/game_rule";
        Y0 = "/gameMeta/go/getIMGameList";
        Z0 = "https://rnapi.olaparty.com/app/config";
        a1 = "https://play.google.com/store/apps/details?id=com.google.android.gms";
        b1 = "https://play.google.com/store/apps/details?id=com.facebook.katana";
        c1 = new String[]{".tenor.com", ".google.com"};
        f1 = "https://www.olaparty.com/a/wealthy-level/index.html";
        g1 = "https://test.olaparty.com/a/wealthy-level/index.html";
        h1 = "https://www.olaparty.com/a/nobility/index.html";
        i1 = "https://test.olaparty.com/a/nobility/index.html";
    }

    public static String A() {
        String r1 = SystemUtils.f();
        if (M1() == false) goto L6;
        return p1.p("https://www.olaparty.com/a/common-content/index.html?id=hago-channel-avtivity&lang=%s", new Object[]{r1});
    L6:
        return p1.p("https://test.olaparty.com/a/common-content/index.html?id=hago-channel-avtivity&lang=%s", new Object[]{r1});
    }

    public static String A0(long r4, long r6) {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/medal-system/index.html?%s#/detail?uid=%s&id=%s";
    L7:
        return p1.p(r1, new Object[]{e(), Long.valueOf(r4), Long.valueOf(r6)});
    L5:
        r1 = "https://test.olaparty.com/a/medal-system/index.html?%s#/detail?uid=%s&id=%s";
        goto L7
    }

    public static String A1() {
        return p;
    }

    public static String B() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = p1.p("https://www.olaparty.com/a/theme-room/new-rule.html ", new Object[0]);
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return p1.p("https://test.olaparty.com/a/theme-room/new-rule.html ", new Object[0]);
    }

    public static String B0(long r3) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = "https://www.olaparty.com/a/medal-wall/index.html?uid=" + r3;
        if (r1 != EnvSettingType.Test) goto L5;
    L6:
        r2 = "https://test.olaparty.com/a/medal-wall/index.html?uid=" + r3;
    L8:
        return p1.p(r2, new Object[]{e()});
    L5:
        if (r1 != EnvSettingType.Dev) goto L8;
        goto L6
    }

    public static String B1() {
        return e + "/activity/emoji/inviteRelation";
    }

    public static String C() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = p1.p("https://www.olaparty.com/a/theme-room/rule.html", new Object[0]);
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return p1.p("https://test.olaparty.com/a/theme-room/rule.html", new Object[0]);
    }

    public static List<String> C0() {
        ArrayList r1 = new ArrayList();
        if (a == null) goto L5;
        r1.add(p0(a.replace("/uaas", "")));
    L5:
        r1.add("www.olaparty.com");
        if (p1.G(h) == false) goto L9;
        r1.add(h);
    L9:
        if (p1.G(i) == false) goto L12;
        r1.add(i);
    L12:
        if (p1.G(l) == false) goto L15;
        r1.add(l);
    L15:
        if (p1.G(m) == false) goto L18;
        r1.add(m);
    L18:
        if (p1.G(n) == false) goto L21;
        r1.add(n);
    L21:
        if (p1.G(q) == false) goto L24;
        r1.add(q);
    L24:
        if (p1.G(r) == false) goto L26;
        r1.add(r);
    L26:
        return r1;
    }

    public static boolean C1() {
        if (b2() == false) goto L5;
    L8:
        return true;
    L5:
        if (N1() == true) goto L8;
        return false;
    }

    public static String D() {
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L5;
        String r1 = "https://test.olaparty.com/a/voice-rank/modal.html";
    L7:
        return p1.p("%s?%s", new Object[]{r1, e()});
    L5:
        r1 = "https://www.olaparty.com/a/voice-rank/modal.html";
        goto L7
    }

    public static String D0(String r4, String r5) {
        if (M1() == false) goto L6;
        return String.format("https://www.olaparty.com/a/new-family-treasury/index.html?fid=%s&source=%s", new Object[]{r4, r5});
    L6:
        return String.format("https://test.olaparty.com/a/new-family-treasury/index.html?fid=%s&source=%s", new Object[]{r4, r5});
    }

    public static boolean D1(String r2) {
        if (p1.k(r2, h) == false) goto L6;
        return true;
    L6:
        if (p1.k(r2, i) == false) goto L9;
        return true;
    L9:
        if (p1.k(r2, l) == false) goto L12;
        return true;
    L12:
        if (p1.k(r2, m) == false) goto L15;
        return true;
    L15:
        if (p1.k(r2, n) == false) goto L18;
        return true;
    L18:
        if (p1.k(r2, p0(a)) == false) goto L21;
        return true;
    L21:
        return t1.h(r2);
    }

    public static String E() {
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L5;
        String r1 = "https://test.olaparty.com/a/voice-rank-half/index.html";
    L7:
        return p1.p("%s?%s", new Object[]{r1, e()});
    L5:
        r1 = "https://www.olaparty.com/a/voice-rank-half/index.html";
        goto L7
    }

    public static String E0() {
        return f + "/report/push/clientReport?";
    }

    public static void E1(EnvSettingType r7) {
        m.l("UriProvider", "init %s", new Object[]{r7});
        EnvSettingType r1 = EnvSettingType.Product;
        if (r7 != r1) goto L7;
        h = d1.p("hago_global_api_host", "api.olaparty.com");
        String r4 = d1.p("hago_global_api_host_backup", "api-proxy.olaparty.com");
    L5:
        i = r4;
        j = d1.g("hago_use_global_api_domain", true);
        k = d1.o("hago_service_local_host");
        l = d1.o("hago_service_register_host");
        m = d1.o("hago_service_register_host_back");
        n = d1.o("hagoservicepreregisterhost");
        o = d1.k("hago_service_idc");
        p = d1.o("hago_webgame_host");
        q = d1.o("hago_turnover_host");
        r = d1.o("hago_turnover_host_backup");
        F1(true, f());
        F1(false, f());
        F1(false, new String[]{q, r});
        m.l("UriProvider", "env:%s", new Object[]{r7});
        if (r7 != EnvSettingType.Dev) goto L14;
        G1();
    L19:
        K1();
        u.r(new c(), 10000);
        Q1();
        return;
    L14:
        if (r7 != r1) goto L17;
        I1();
        goto L19
    L17:
        if (r7 != EnvSettingType.Test) goto L19;
        J1();
        goto L19
    L7:
        if (r7 != EnvSettingType.Test) goto L9;
        String r6 = "api-test.olaparty.com";
    L10:
        h = d1.p("hago_global_api_host", r6);
        r4 = d1.p("hago_global_api_host_backup", r6);
        goto L5
    L9:
        r6 = "i-test-863.olaparty.com";
        goto L10
    }

    public static String F() {
        return e + v0;
    }

    public static String F0() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/paid-live/help.html";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/paid-live/help.html";
    }

    private static void F1(final boolean r1, final String... r2) {
        u.q(new d(r1, r2));
    }

    public static String G() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = p1.p("https://www.olaparty.com/a/show-fans-club/index.html?page=createClub", new Object[0]);
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return p1.p("https://test.olaparty.com/a/show-fans-club/index.html?page=createClub", new Object[0]);
    }

    public static String G0() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = p1.p("https://www.olaparty.com/a/rank-aggregation/index.html?page=space", new Object[0]);
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return p1.p("https://test.olaparty.com/a/rank-aggregation/index.html?page=space", new Object[0]);
    }

    private static void G1() {
        if (N1() == true) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (r1 == false) goto L11;
        int r5 = o;
        String r6 = l;
        b = r6;
        d = r6;
        c = "http://" + b;
        e = "http://" + d;
        B0 = "http://" + r6 + "/d/_gen?url=";
        StringBuilder r7 = new StringBuilder();
        r7.append(c);
        r7.append("/boss_config/get");
        C0 = r7.toString();
        m.l("UriProvider", "updateUrl success,host:" + r6 + " idc:" + r5, new Object[0]);
    L16:
        m.l("UriProvider", "initDevUrl: %s, useRegister: %s", new Object[]{e, Boolean.valueOf(r1)});
        G0 = "https://webapi-test.olaparty.com/app/config";
        H0 = "https://webapi-test.olaparty.com/app/patchConfig";
        I0 = "https://webapi-test.olaparty.com/app/prefetchConfig";
        Z0 = "https://rnapi-test.olaparty.com/app/config";
        f = "https://i-test.olaparty.com";
        g = "https://test.olaparty.com";
        return;
    L11:
        b = "api-test.olaparty.com";
        c = "https://api-test.olaparty.com";
        if (p1.G(h) == false) goto L14;
        d = h;
        String r8 = "https://" + h;
    L15:
        e = r8;
        B0 = "https://api-test.olaparty.com/d/_gen?url=";
        C0 = e + "/boss_config/get";
        goto L16
    L14:
        d = "i-test-863.olaparty.com";
        r8 = "http://i-test-863.olaparty.com";
        goto L15
    L5:
        if (b2() == true) goto L7;
        r1 = true;
        goto L9
    }

    public static String H() {
        String r1 = SystemUtils.f();
        long r2 = com.yy.appbase.account.b.n();
        int r3 = q0();
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L5;
        String r4 = "https://test.olaparty.com/a/hago-crystal/history.html";
    L7:
        return p1.p("%s?h=%s&uid=%s&lang=%s&country=%s", new Object[]{r4, Integer.valueOf(r3), Long.valueOf(r2), r1, com.yy.appbase.account.b.w()});
    L5:
        r4 = "https://www.olaparty.com/a/hago-crystal/history.html";
        goto L7
    }

    public static String H0(String r3) {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/paid-live/help.html";
    L7:
        return p1.p("%s?%s&from=%s", new Object[]{r1, e(), r3});
    L5:
        r1 = "https://test.olaparty.com/a/paid-live/help.html";
        goto L7
    }

    private static void H1() {
        m.l("UriProvider", "initLoginUrls", new Object[0]);
        u = a + "/sms/sendCode";
        v = a + "/login/smsAuth";
        w = a + "/login/refreshAuth";
        t = a + "/anti/report";
        x = a + "/login/thirdpartyAuth";
        y = a + "/login/tiktokAuth";
        A = a + "/bind/thirdpartyBind";
        z = a + "/login/authApp";
        B = a + "/bind/getThirdpartyInfo";
        C = c + "/uinfo/login";
        D = a + "/login/guestAuth";
        E = a + "/sms/needWhatsapp";
        D = a + "/login/guestAuth";
        F = a + "/login/passwordAuth";
        G = a + "/login/setPassowrd";
        H = a + "/login/resetPassowrd";
        I = a + "/account/cleanperiod";
    }

    public static String I() {
        x2 r1 = (x2) UnifyConfig.INSTANCE.getConfigData(BssCode.CUSTOMER_SERVICE_DOMAIN);
        if (r1 == null) goto L5;
        String r2 = r1.a();
        d1.y("key_customer_service_domain", r2);
    L6:
        String r3 = "";
        if (TextUtils.isEmpty(r2) == false) goto L10;
        r2 = d1.p("key_customer_service_domain", "");
    L10:
        if (TextUtils.isEmpty(r2) == false) goto L13;
        r2 = "https://kf.olaparty.com/a/page/im.html?";
    L13:
        if (com.yy.appbase.envsetting.a.j().h() == EnvSettingType.Product) goto L17;
        r3 = "test";
    L17:
        if (p1.E(r2) == true) goto L22;
        if (r2.endsWith("?") == true) goto L22;
        r2 = r2 + ContainerUtils.FIELD_DELIMITER;
    L22:
        return p1.p("%sft=app&appid=%d&client=android&uid=%d&ticket=%s&%s&mid=%s&fid=&lg=%s", new Object[]{r2, 312, Long.valueOf(com.yy.appbase.account.b.n()), CommonHttpHeader.getAuthToken(), e(), r3, SystemUtils.n()});
    L5:
        r2 = null;
        goto L6
    }

    public static String I0() {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/paid-live/rank.html";
    L7:
        return p1.p("%s?%s", new Object[]{r1, e()});
    L5:
        r1 = "https://test.olaparty.com/a/paid-live/rank.html";
        goto L7
    }

    private static void I1() {
        if (N1() == true) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (r1 == false) goto L12;
        String r7 = l;
        b = r7;
        c = "https://" + r7;
        a = "https://i.olaparty.com/uaas";
        d = r7;
        e = "https://" + r7;
        B0 = "https://" + r7 + "/d/_gen?url=";
        StringBuilder r4 = new StringBuilder();
        String r5 = c;
    L11:
        r4.append(r5);
        r4.append("/boss_config/get");
        C0 = r4.toString();
        m.l("UriProvider", "initProductUrl: %s, useRegister: %s", new Object[]{e, Boolean.valueOf(r1)});
        G0 = "https://webapi.olaparty.com/app/config";
        H0 = "https://webapi.olaparty.com/app/patchConfig";
        I0 = "https://webapi.olaparty.com/app/prefetchConfig";
        Z0 = "https://rnapi.olaparty.com/app/config";
        f = "https://i.olaparty.com";
        g = "https://www.olaparty.com";
        return;
    L12:
        c = "https://api.olaparty.com";
        a = "https://i.olaparty.com/uaas";
        if (p1.G(h) == false) goto L15;
        d = h;
        StringBuilder r6 = new StringBuilder();
        r6.append("https://");
        r6.append(h);
    L16:
        e = r6.toString();
        B0 = "https://api.olaparty.com/d/_gen?url=";
        r4 = new StringBuilder();
        r5 = e;
        goto L11
    L15:
        d = "api.olaparty.com";
        r6 = new StringBuilder();
        r6.append("https://");
        r6.append("api.olaparty.com");
        goto L16
    L5:
        if (b2() == true) goto L7;
        r1 = true;
        goto L9
    }

    public static String J() {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/hago-coin/index.html?page=task&entryId=1";
    L7:
        return p1.p("%s&source=myMenu&%s", new Object[]{r1, e()});
    L5:
        r1 = "https://test.olaparty.com/a/hago-coin/index.html?page=task&entryId=1";
        goto L7
    }

    public static String J0() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        String r2 = "https://test.olaparty.com/a/hago-decorator/index.html";
    L10:
        return p1.p("%s?%s", new Object[]{r2, e()});
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        r2 = "https://www.olaparty.com/a/hago-decorator/index.html";
        goto L10
    }

    private static void J1() {
        if (N1() == true) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (r1 == false) goto L12;
        String r6 = l;
        b = r6;
        d = r6;
        c = "https://" + r6;
        e = "https://" + r6;
        a = "https://i-test.olaparty.com/uaas";
        B0 = "https://" + r6 + "/d/_gen?url=";
        StringBuilder r4 = new StringBuilder();
        String r5 = c;
    L11:
        r4.append(r5);
        r4.append("/boss_config/get");
        C0 = r4.toString();
        m.l("UriProvider", "initTestUrl: %s, useRegister: %s", new Object[]{e, Boolean.valueOf(r1)});
        G0 = "https://webapi-test.olaparty.com/app/config";
        H0 = "https://webapi-test.olaparty.com/app/patchConfig";
        I0 = "https://webapi-test.olaparty.com/app/prefetchConfig";
        Z0 = "https://rnapi-test.olaparty.com/app/config";
        f = "https://i-test.olaparty.com";
        g = "https://test.olaparty.com";
        return;
    L12:
        b = "api-test.olaparty.com";
        c = "https://api-test.olaparty.com";
        a = "https://i-test.olaparty.com/uaas";
        if (p1.G(h) == false) goto L15;
        d = h;
        String r7 = "https://" + h;
    L16:
        e = r7;
        B0 = "https://api-test.olaparty.com/d/_gen?url=";
        r4 = new StringBuilder();
        r5 = e;
        goto L11
    L15:
        d = "i-test-863.olaparty.com";
        r7 = "http://i-test-863.olaparty.com";
        goto L16
    L5:
        if (b2() == true) goto L7;
        r1 = true;
        goto L9
    }

    private static String K() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
        return "turnover-test.olaparty.com";
    L5:
        if (r1 == EnvSettingType.Dev) goto L11;
        return "turnover.olaparty.com";
    L11:
        return "turnover-test.olaparty.com";
    }

    public static String K0(long r6, String r8) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = String.format("https://www.olaparty.com/a/video-live-income/index.html?anchorUid=%s&roomId=%s", new Object[]{Long.valueOf(r6), r8});
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return String.format("https://test.olaparty.com/a/video-live-income/index.html?anchorUid=%s&roomId=%s", new Object[]{Long.valueOf(r6), r8});
    }

    private static void K1() {
        m.l("UriProvider", "initUrls", new Object[0]);
        H1();
        R = e + "/gameInfo/getGameMaster";
        T = e + "/gameInfo/getUserMostPlayGames";
        U = e + "/gameInfo/getUserGameRecordData";
        V = c + "/uinfo/get_uinfo_byver";
        W = c + "/uinfo/update_uinfo";
        X = c + "/like/get_liked_user?data=";
        Y = c + "/like/get_like_num";
        Z = c + "/like/get_admirers";
        a0 = c + "/like/like_one";
        b0 = c + "/like/get_like_stat";
        c0 = c + "/relation/check_relation";
        d0 = c + "/relation/remove_friend";
        e0 = c + "/relation/add_black_list";
        f0 = c + "/relation/remove_black_list";
        g0 = c + "/uinfo/update_avatar";
        h0 = c + "/ualbum/user_album/update";
        i0 = c + "/ualbum/user_album/get";
        j0 = c + "/relation/get_black_list";
        S = e + "/gameInfo/isMaster";
        l0 = c + "/uinfo/hide_location";
        p0 = e + "/gameRoom/report";
        r0 = e + "/gameRoom/join";
        q0 = e + "/gameRoom/match";
        s0 = e + "/gameRoom/leave";
        t0 = e + "/gameRoom/forceExit";
        u0 = e + "/gameInfo/middlePageInfo";
        w0 = e + "/like/glike_one";
        M0 = e + "/gameMeta/getGameListA";
        N0 = e + "/gameMeta/go/getGameListB";
        O0 = e + "/gameInfo/getOnlineCount";
        P0 = e + "/gameInfo/getFriendWinInfo";
        Q0 = e + "/gameInfo/getDayWinInfo";
        R0 = e + "/gameInfo/getCurrentPKInfo";
        S0 = e + "/gameMeta/popups";
        T0 = e + "/gameMeta/v2/popups/list";
        m0 = e + "/activity/hagogame/relatedForInviteCode";
        n0 = e + "/relation/invite";
        y0 = e + "/gameInfo/shareFofriendtmpl";
        z0 = e + "/gameInfo/shareFofriendCard";
        E0 = e + "/boss/home_guide";
        A0 = e + "/collect/log";
        r.V(p());
    }

    public static String L() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/delete-account/index.html";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/delete-account/index.html";
    }

    public static String L0() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/video-anchor-qa/index.html";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/video-anchor-qa/index.html";
    }

    public static boolean L1(String r1) {
        return p1.k(r1, o());
    }

    public static String M() {
        String r1 = SystemUtils.f();
        long r2 = com.yy.appbase.account.b.n();
        int r3 = q0();
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L5;
        String r4 = "https://test.olaparty.com/a/exchange-appshare/caption.html";
    L7:
        return p1.p("%s?h=%s&uid=%s&lang=%s&country=%s", new Object[]{r4, Integer.valueOf(r3), Long.valueOf(r2), r1, com.yy.appbase.account.b.w()});
    L5:
        r4 = "https://www.olaparty.com/a/exchange-appshare/caption.html";
        goto L7
    }

    public static String M0(int r3, int r4) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        String r2 = "https://test.olaparty.com/a/gp-grade-pop/index.html?order=%s&source=%s";
    L10:
        return String.format(r2, new Object[]{Integer.valueOf(r3), Integer.valueOf(r4)});
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        r2 = "https://www.olaparty.com/a/gp-grade-pop/index.html?order=%s&source=%s";
        goto L10
    }

    public static boolean M1() {
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L5;
        return true;
    L5:
        return false;
    }

    public static String N(String r3) {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/family-activity-portal";
    L7:
        return p1.p("%s?%s&fid=%s", new Object[]{r1, e(), r3});
    L5:
        r1 = "https://test.olaparty.com/a/family-activity-portal";
        goto L7
    }

    public static String N0() {
        String r1 = SystemUtils.f();
        long r2 = com.yy.appbase.account.b.n();
        int r3 = q0();
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L5;
        String r4 = "https://test.olaparty.com/a/pay-bills/index.html";
    L7:
        return p1.p("%s?h=%s&uid=%s&lang=%s&country=%s", new Object[]{r4, Integer.valueOf(r3), Long.valueOf(r2), r1, com.yy.appbase.account.b.w()});
    L5:
        r4 = "https://www.olaparty.com/a/pay-bills/index.html";
        goto L7
    }

    private static boolean N1() {
        if (TextUtils.isEmpty(k) == false) goto L5;
    L9:
        return false;
    L5:
        if (TextUtils.isEmpty(l) == true) goto L9;
        if (o <= 0) goto L9;
        return true;
    }

    public static String O() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/hago-family/index.html?page=detail&useNativeDetail=true";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/hago-family/index.html?page=detail&useNativeDetail=true";
    }

    public static String O0() {
        return e + Y0;
    }

    private static /* synthetic */ void O1() {
        String r1 = n();
        d(new String[]{r1, a});
        g.l();
        c(new String[]{r1, R0()});
    }

    public static String P(String r5) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = String.format("https://www.olaparty.com/a/family-dismiss/index.html?familyId=%s", new Object[]{r5});
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return String.format("https://test.olaparty.com/a/family-dismiss/index.html?familyId=%s", new Object[]{r5});
    }

    public static String P0() {
        return f + "/report/deeplink/clientReport";
    }

    private static /* synthetic */ void P1(boolean r1, String[] r2) {
        GraceConfigManager.INSTANCE.addHostToDispatchGroup(r1, r2);
    }

    public static String Q() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/hago-family/index.html?useNativeDetail=true";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/hago-family/index.html?useNativeDetail=true";
    }

    public static String Q0() {
        return e + V0;
    }

    private static synchronized void Q1() {
        monitor-enter(UriProvider.class);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (e1 == null) goto L11;
        Iterator<a> r1 = e1.iterator();     // Catch: Throwable -> L13
    L8:
        if (r1.hasNext() == false) goto L11;
        r1.next().a();     // Catch: Throwable -> L13
    L11:
        monitor-exit(UriProvider.class);
    }

    public static String R() {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/privilege-mall/index.html?open=family";
    L7:
        return p1.p("%s&%s", new Object[]{r1, e()});
    L5:
        r1 = "https://test.olaparty.com/a/privilege-mall/index.html?open=family";
        goto L7
    }

    private static String R0() {
        String r1 = q;
        if (TextUtils.isEmpty(r1) == false) goto L13;
        com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.REVENUE_DOMAIN_ROUTE);
        if ((r2 instanceof ha) == false) goto L7;
        String r3 = ((ha) r2).d(com.yy.appbase.account.b.w());
    L9:
        if (TextUtils.isEmpty(r3) == false) goto L12;
        r3 = "yjd";
    L12:
        return r3 + "-" + K();
    L7:
        r3 = "";
        goto L9
    L13:
        return r1;
    }

    public static String R1() {
        return g + "/a/olaparty-security-explanation/index.html";
    }

    public static String S(String r5) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = String.format("https://www.olaparty.com/a/family/index.html?page=label&fid=%s", new Object[]{r5});
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return String.format("https://test.olaparty.com/a/family/index.html?page=label&fid=%s", new Object[]{r5});
    }

    public static String S0() {
        return "https://" + R0();
    }

    public static String S1() {
        return g + "/a/license/update-summary.html";
    }

    public static String T(String r5) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = String.format("https://www.olaparty.com/a/hago-family/index.html?page=members&familyId=%s", new Object[]{r5});
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return String.format("https://test.olaparty.com/a/hago-family/index.html?page=members&familyId=%s", new Object[]{r5});
    }

    public static String T0(String r3) {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/security-explanation/index.html";
    L7:
        return p1.p("%s?source=%s&%s", new Object[]{r1, r3, e()});
    L5:
        r1 = "https://test.olaparty.com/a/security-explanation/index.html";
        goto L7
    }

    public static String T1() {
        return g + "/a/olaparty-license/register-policy-android.html";
    }

    public static String U() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/hago-family/#/rules?type=question&topic=party";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/hago-family/#/rules?type=question&topic=party";
    }

    public static String U0() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/secretcall-1v1/index.html?matchType=0&version=2";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/secretcall-1v1/index.html?matchType=0&version=2";
    }

    public static String U1() {
        return g + "/a/olaparty-license/register-user-android.html";
    }

    public static String V(String r5) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = String.format("https://www.olaparty.com/a/hago-family/index.html?page=rank&familyId=%s", new Object[]{r5});
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return String.format("https://test.olaparty.com/a/hago-family/index.html?page=rank&familyId=%s", new Object[]{r5});
    }

    public static String V0(String r3, String r4, String r5, String r6, long r7, String r9, int r10) {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/ar-game-landing/index.html";
        String r2 = "https://www.olaparty.com";
    L7:
        return p1.p("%s?title=%s&image=%s&desc=%s&extend=%s&uid=%s&gameId=%s&type=%s&%s", new Object[]{t1.q(r1, r2), r4, r3, r5, r6, Long.valueOf(r7), r9, Integer.valueOf(r10), e()});
    L5:
        r1 = "https://test.olaparty.com/a/ar-game-landing/index.html";
        r2 = "https://test.olaparty.com";
        goto L7
    }

    public static synchronized void V1(a r3) {
        monitor-enter(UriProvider.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (e1 != null) goto L8;
        e1 = new ArrayList(3);     // Catch: Throwable -> L12
    L8:
        if (e1.contains(r3) == true) goto L10;
        e1.add(r3);     // Catch: Throwable -> L12
    L10:
        monitor-exit(UriProvider.class);
    }

    public static String W() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/hago-family/index.html?page=rules";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/hago-family/index.html?page=rules";
    }

    public static String W0(String r3, String r4, String r5, String r6, String r7, int r8) {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/ugc-tag-share/index.html";
    L7:
        return p1.p("%s?postId=%s&title=%s&image=%s&desc=%s&%s&uid=%d&channel=%s&titleNo=%s#/detail", new Object[]{r1, r3, r5, r4, r6, e(), Long.valueOf(com.yy.appbase.account.b.n()), r7, Integer.valueOf(r8)});
    L5:
        r1 = "https://test.olaparty.com/a/ugc-tag-share/index.html";
        goto L7
    }

    public static void W1(String r2) {
        d1 = "https://" + r2;
    }

    public static String X(String r5) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = String.format("https://www.olaparty.com/a/family/index.html?page=gradeDetail&tab=PersonalTask&fid=%s", new Object[]{r5});
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return String.format("https://test.olaparty.com/a/family/index.html?page=gradeDetail&tab=PersonalTask&fid=%s", new Object[]{r5});
    }

    public static String X0(String r3, String r4, String r5, String r6, String r7) {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/ugc-tag-share/index.html";
    L7:
        return p1.p("%s?tagId=%s&title=%s&image=%s&desc=%s&%s&uid=%d&channel=%s#/home", new Object[]{r1, r3, r5, r4, r6, e(), Long.valueOf(com.yy.appbase.account.b.n()), r7});
    L5:
        r1 = "https://test.olaparty.com/a/ugc-tag-share/index.html";
        goto L7
    }

    public static void X1(boolean r3, String r4, String r5) {
        m.l("UriProvider", "updateGlobalApi enable: %s, host: %s %s", new Object[]{Boolean.valueOf(r3), r4, r5});
        d1.u("hago_use_global_api_domain", r3);
        if (p1.E(r4) == false) goto L5;
        d1.t("hago_global_api_host");
    L7:
        if (p1.E(r5) == false) goto L9;
        d1.t("hago_global_api_host_backup");
    L10:
        E1(com.yy.appbase.envsetting.a.j().h());
        return;
    L9:
        d1.y("hago_global_api_host_backup", r5);
        goto L10
    L5:
        d1.y("hago_global_api_host", r4);
        goto L7
    }

    public static String Y(String r4, String r5) {
        if (M1() == false) goto L6;
        return String.format("https://www.olaparty.com/a/family-treasury/index.html?fid=%s&source=%s", new Object[]{r4, r5});
    L6:
        return String.format("https://test.olaparty.com/a/family-treasury/index.html?fid=%s&source=%s", new Object[]{r4, r5});
    }

    public static String Y0() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://hazel-test.olaparty.com/a/Shortcut/";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://hazel.olaparty.com/a/Shortcut/";
    }

    public static void Y1(String r3) {
        if (p1.E(r3) == false) goto L5;
        return;
    L5:
        a = "https://" + r3 + "/uaas";
        H1();
        if (com.yy.base.utils.g.e() == false) goto L9;
        ToastUtils.q(com.yy.base.g.b, "登陆使用自定义域名:" + r3, 1);
        return;
    }

    public static String Z() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = p1.p("https://www.olaparty.com/a/show-fans-club/index.html?page=newFans", new Object[0]);
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return p1.p("https://test.olaparty.com/a/show-fans-club/index.html?page=newFans", new Object[0]);
    }

    public static String Z0() {
        return e + "/single/middleBullet";
    }

    public static void Z1(String r2, String r3) {
        if (p1.E(r2) == false) goto L5;
        return;
    L5:
        if (p1.E(r3) == true) goto L10;
        f876J = r2;
        K = "http://" + r3 + "/uaas/login/thirdpartyAuth";
        L = "http://" + r3 + "/uaas/login/guestAuth";
        M = "http://" + r3 + "/uaas/sms/sendCode";
        N = "http://" + r3 + "/uaas/login/smsAuth";
        O = "http://" + r3 + "/uaas/login/passwordAuth";
        return;
    }

    public static /* synthetic */ void a(boolean r1, String[] r2) {
        P1(r1, r2);
    }

    public static String a0(String r3, String r4) {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/friend-relation/index.html";
    L7:
        return p1.p("%s?%s&peerUid=%s&fType=%s", new Object[]{r1, e(), r3, r4});
    L5:
        r1 = "https://test.olaparty.com/a/friend-relation/index.html";
        goto L7
    }

    public static String a1() {
        return e + "/single/excitInfo";
    }

    public static void a2(String r3, String r4, String r5, String r6, int r7, String r8, String r9, String r10) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L8:
        m.d("UriProvider", "parse host error:" + r5 + r7, new Object[0]);
    L9:
        d1.y("hago_webgame_host", r8);
        d1.y("hago_turnover_host", r9);
        d1.y("hago_turnover_host_backup", r10);
        p = r8;
        q = r9;
        m.l("UriProvider", "update web game host:%s, turnoverHost: %s, turnoverHostBackup: %s", new Object[]{r8, r9, r10});
        return;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L8;
        if (r7 <= 0) goto L8;
        d1.y("hagoservicepreregisterhost", r4);
        d1.y("hago_service_register_host", r5);
        d1.y("hago_service_local_host", r3);
        d1.y("hago_service_register_host_back", r6);
        d1.w("hago_service_idc", r7);
        m.l("UriProvider", "registerHost:" + r5 + "\n localHost:" + r3 + "\n idc:" + r7, new Object[0]);
        E1(com.yy.appbase.envsetting.a.j().h());
        goto L9
    }

    public static /* synthetic */ void b() {
        O1();
    }

    public static String b0() {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/friend-relation/rule.html";
    L7:
        return p1.p("%s?%s", new Object[]{r1, e()});
    L5:
        r1 = "https://test.olaparty.com/a/friend-relation/rule.html";
        goto L7
    }

    public static String b1() {
        return e + "/single/middlePageInfo";
    }

    public static boolean b2() {
        return j;
    }

    private static void c(String... r4) {
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        String r3 = r4[r2];
        if (TextUtils.isEmpty(r3) == true) goto L7;
        g.i(r3);
    L7:
        r2 = r2 + 1;
        goto L3
    }

    public static String c0() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/family-task/index.html?isFull=true";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/family-task/index.html?isFull=true";
    }

    public static String c1(String r12, String r13, String r14) {
        int r1 = d1.k("hago_service_idc");
        String r2 = SystemUtils.g();
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Dev) goto L7;
        return p1.p("https://test.olaparty.com/a/indonesiasinglegamerank/index.html?gameid=%s&bannerImgColor=%s&viewColor=%s&h=%d&lang=%s", new Object[]{r12, r13, r14, Integer.valueOf(r1), r2});
    L7:
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L11;
        return p1.p("https://www.olaparty.com/a/indonesiasinglegamerank/index.html?gameid=%s&bannerImgColor=%s&viewColor=%s&h=%d&lang=%s", new Object[]{r12, r13, r14, Integer.valueOf(r1), r2});
    L11:
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L15;
        return p1.p("https://test.olaparty.com/a/indonesiasinglegamerank/index.html?gameid=%s&bannerImgColor=%s&viewColor=%s&h=%d&lang=%s", new Object[]{r12, r13, r14, Integer.valueOf(r1), r2});
    L15:
        return p1.p("https://www.olaparty.com/a/indonesiasinglegamerank/index.html?gameid=%s&bannerImgColor=%s&viewColor=%s&h=%d&lang=%s", new Object[]{r12, r13, r14, Integer.valueOf(r1), r2});
    }

    private static void d(String... r4) {
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        String r3 = r4[r2];
        if (TextUtils.isEmpty(r3) == true) goto L7;
        g.i(r3);
    L7:
        r2 = r2 + 1;
        goto L3
    }

    public static String d0() {
        if (M1() == true) goto L5;
        return "hago://web/url/https%3A%2F%2Ftest.ihago.net%2Fa%2Frecharge-game-coin%2Findex.html%3Fscene%3D7%26gid%3Dgame_page?backgroundColor=00FFFFFF&coverStyle=1&isShowBackBtn=false";
    L5:
        return "hago://web/url/https%3A%2F%2Fwww.ihago.net%2Fa%2Frecharge-game-coin%2Findex.html%3Fscene%3D7%26gid%3Dgame_page?backgroundColor=00FFFFFF&coverStyle=1&isShowBackBtn=false";
    }

    public static String d1() {
        return e + "/single/report";
    }

    public static String e() {
        int r1 = q0();
        return p1.p("h=%d&lang=%s&region=%s&locale=%s&country=%s", new Object[]{Integer.valueOf(r1), SystemUtils.g(), com.yy.appbase.account.b.w(), com.yy.appbase.account.b.v(), com.yy.appbase.account.b.w()});
    }

    public static String e0() {
        if (b2() == true) goto L14;
        if (N1() == true) goto L14;
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L11;
        return "https://api.olaparty.com/appconfig/load_page";
    L11:
        return "https://api-test.olaparty.com/appconfig/load_page";
    L14:
        return c + "/appconfig/load_page";
    }

    public static String e1() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/social-match/index.html";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/social-match/index.html";
    }

    private static String[] f() {
        if (j == true) goto L7;
        return new String[]{l, m};
    L7:
        return new String[]{h, i};
    }

    public static String f0() {
        return e + x0;
    }

    public static String f1(String r3) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = "https://www.olaparty.com/a/portrait-questionnaire/index.html?test_source=" + r3;
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return "https://test.olaparty.com/a/portrait-questionnaire/index.html?test_source=" + r3;
    }

    public static String g(long r3) {
        if (M1() == false) goto L6;
        return String.format("https://www.olaparty.com/a/show-fans-club/join.html?anchor_uid=%s", new Object[]{Long.valueOf(r3)});
    L6:
        return String.format("https://test.olaparty.com/a/show-fans-club/join.html?anchor_uid=%s", new Object[]{Long.valueOf(r3)});
    }

    public static String g0(@NonNull String r2, long r3) {
        if (M1() == false) goto L5;
        StringBuilder r1 = new StringBuilder("https://www.olaparty.com/a/mlbb-biggod-detail/index.html?");
    L6:
        r1.append("gid=");
        r1.append(r2);
        r1.append("&uid=");
        r1.append(r3);
        return r1.toString();
    L5:
        r1 = new StringBuilder("https://test.olaparty.com/a/mlbb-biggod-detail/index.html?");
        goto L6
    }

    public static String g1() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = p1.p("https://www.olaparty.com/a/3d-space-lv-rule/index.html?grade_source=1", new Object[0]);
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return p1.p("https://test.olaparty.com/a/3d-space-lv-rule/index.html?grade_source=1", new Object[0]);
    }

    public static String h() {
        if (M1() == false) goto L5;
        return "https://www.olaparty.com/a/show-fans-club/index.html";
    L5:
        return "https://test.olaparty.com/a/show-fans-club/index.html";
    }

    public static String h0() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        String r2 = "https://test.olaparty.com/a/kaihei-intro/index.html";
    L10:
        return p1.p("%s?%s", new Object[]{r2, e()});
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        r2 = "";
        goto L10
    }

    public static String h1() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = p1.p("https://www.olaparty.com/a/3d-space-lv-rule/index.html?grade_source=2", new Object[0]);
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return p1.p("https://test.olaparty.com/a/3d-space-lv-rule/index.html?grade_source=2", new Object[0]);
    }

    public static String i(long r3) {
        if (M1() == false) goto L6;
        return String.format("https://www.olaparty.com/a/show-fans-club/clubmember.html?anchor_uid=%s", new Object[]{Long.valueOf(r3)});
    L6:
        return String.format("https://test.olaparty.com/a/show-fans-club/clubmember.html?anchor_uid=%s", new Object[]{Long.valueOf(r3)});
    }

    public static String i0(String r4, String r5, boolean r6, String r7, boolean r8) {
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L5;
        String r1 = "https://test.olaparty.com/a/hago-coin/index.html";
    L6:
        String r2 = "";
        if (r6 == false) goto L9;
        String r9 = "&getReward=1";
    L11:
        if (TextUtils.isEmpty(r5) == false) goto L13;
        String r10 = "";
    L15:
        if (TextUtils.isEmpty(r7) == false) goto L17;
        String r11 = "";
    L18:
        if (r8 == false) goto L20;
        r2 = "&taskEntryHighlight=1";
    L20:
        Object[] r12 = new Object[7];
        r12[0] = r1;
        if (TextUtils.isEmpty(r4) == false) goto L23;
        r4 = "sidebar";
    L23:
        r12[1] = r4;
        r12[2] = r9;
        r12[3] = r10;
        r12[4] = r11;
        r12[5] = r2;
        r12[6] = e();
        return p1.p("%s?appEntry=%s%s%s%s%s&%s", r12);
    L17:
        r11 = "&source=" + r7;
        goto L18
    L13:
        r10 = "&itemId=" + r5;
        goto L15
    L9:
        r9 = "";
        goto L11
    L5:
        r1 = "https://www.olaparty.com/a/hago-coin/index.html";
        goto L6
    }

    public static String i1() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = p1.p("https://www.olaparty.com/a/host-level/index.html?%s", new Object[]{e()});
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return p1.p("https://test.olaparty.com/a/host-level/index.html?%s", new Object[]{e()});
    }

    public static String j(String r2) {
        return r0() + r2;
    }

    public static String j0() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://google-conversion-test.hiido.com/conversion/app/2.1";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://google-conversion.hiido.com/conversion/app/2.1";
    }

    public static String j1(int r2) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 == EnvSettingType.Test) goto L9;
        if (r1 == EnvSettingType.Dev) goto L9;
        return "https://www.olaparty.com/a/secretcall-1v1/index.html?matchType=0&startMatch=true&version=2";
    L9:
        return "https://test.olaparty.com/a/secretcall-1v1/index.html?matchType=" + r2 + "&startMatch=true&version=2";
    }

    public static String k(String r2) {
        return r0() + r2;
    }

    public static String k0() {
        return p() + "/ymicro/api";
    }

    public static String k1() {
        SystemUtils.f();
        long r1 = com.yy.appbase.account.b.n();
        q0();
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L5;
        String r2 = "https://test.olaparty.com/a/hago-wallet/index.html?";
    L7:
        return p1.p("%s?uid=%s&%s&%s", new Object[]{r2, Long.valueOf(r1), e(), "currency=silverbean"});
    L5:
        r2 = "https://www.olaparty.com/a/hago-wallet/index.html?";
        goto L7
    }

    public static String l(int r3) {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/silent-alert/index.html?scene={%d}";
    L7:
        return String.format(r1, new Object[]{Integer.valueOf(r3)});
    L5:
        r1 = "https://test.olaparty.com/a/silent-alert/index.html?scene={%d}";
        goto L7
    }

    public static String l0() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/family-task/index.html";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/family-task/index.html";
    }

    public static String l1() {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/hago-coin/index.html?page=task&entryId=5";
    L7:
        return p1.p("%s&source=subsidyModal&%s", new Object[]{r1, e()});
    L5:
        r1 = "https://test.olaparty.com/a/hago-coin/index.html?page=task&entryId=5";
        goto L7
    }

    public static String m(String r3) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = "https://www.olaparty.com/a/kaihei-rule-modal/" + r3;
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return "https://test.olaparty.com/a/kaihei-rule-modal/" + r3;
    }

    public static String m0(String r3) {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com/a/kf-center/index.html";
    L7:
        return p1.p("%s?%s&source=%s&useYyJsInterface=true&fbbtn=1", new Object[]{r1, e(), r3});
    L5:
        r1 = "https://test.olaparty.com/a/kf-center/index.html";
        goto L7
    }

    public static String m1(String r3) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = "https://www.olaparty.com/a/game-rank/index.html?cid=" + r3;
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return "https://test.olaparty.com/a/game-rank/index.html?cid=" + r3;
    }

    public static String n() {
        if (C1() == false) goto L7;
        return d;
    L7:
        return s.a(SystemUtils.e());
    }

    public static String n0() {
        String r1 = SystemUtils.f();
        String r2 = com.yy.appbase.account.b.w();
        String r3 = com.yy.appbase.account.b.v();
        int r4 = q0();
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L5;
        String r5 = com.yy.appbase.envsetting.uriprovider.a.a;
    L7:
        return p1.p("%s?h=%s&region=%s&locale=%s&lang=%s&collection=Payment-and-Purchase", new Object[]{r5, Integer.valueOf(r4), r2, r3, r1});
    L5:
        r5 = "https://www.olaparty.com/b/olaparty-help-center/index.html";
        goto L7
    }

    public static String n1(String r3, Boolean r4, Long r5, boolean r6) {
        if (M1() == false) goto L5;
        String r1 = "https://www.olaparty.com";
    L7:
        return p1.o(r1 + "/a/mlbb-data-card/index.html?gid=%s&isguest=%s&uid=%s&declaration=%s", new Object[]{r3, r4, r5, Boolean.valueOf(r6)});
    L5:
        r1 = "https://test.olaparty.com";
        goto L7
    }

    public static String o() {
        if (j == false) goto L7;
        return i;
    L7:
        return m;
    }

    public static String o0() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/scene-layer/index.html";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/scene-layer/index.html";
    }

    public static String o1() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/mbll-activity/tutorial.html";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/mbll-activity/tutorial.html";
    }

    public static String p() {
        if (C1() == false) goto L7;
        return e;
    L7:
        return s.b(SystemUtils.e());
    }

    private static String p0(String r1) {
        if (p1.G(r1) == true) goto L5;
        return "";
    L5:
        if (r1.startsWith("https://") == false) goto L9;
        int r2 = 8;
    L8:
        return r1.substring(r2);
    L9:
        r2 = 7;
        goto L8
    }

    public static String p1() {
        if (com.yy.base.g.f == false) goto L6;
        return "https://test.olaparty.com/a/gif-compliant/";
    L6:
        return "https://www.olaparty.com/a/gif-compliant/";
    }

    public static String q(String r4, String r5) {
        if (M1() == false) goto L6;
        return String.format("https://www.olaparty.com/a/cross-room-pk-rank/index.html?inner=1&pkid=%s&tf=%s", new Object[]{r4, r5});
    L6:
        return String.format("https://test.olaparty.com/a/cross-room-pk-rank/index.html?inner=1&pkid=%s&tf=%s", new Object[]{r4, r5});
    }

    public static int q0() {
        return d1.k("hago_service_idc");
    }

    public static String q1(long r3) {
        if (r3 == com.yy.appbase.account.b.n()) goto L5;
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.UID_BELONG_SERVICE);
        if ((r1 instanceof nc) == false) goto L11;
        return ((nc) r1).a(r3);
    L11:
        return com.yy.appbase.account.b.w();
    L5:
        return com.yy.appbase.account.b.w();
    }

    public static String r(String r4, String r5) {
        if (M1() == false) goto L6;
        return String.format("https://www.olaparty.com/a/cross-room-pk-rank/index.html?roomid=%s&pkid=%s", new Object[]{r5, r4});
    L6:
        return String.format("https://test.olaparty.com/a/cross-room-pk-rank/index.html?roomid=%s&pkid=%s", new Object[]{r5, r4});
    }

    public static String r0() {
        return e;
    }

    public static String r1() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/user-level/index.html";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/user-level/index.html";
    }

    public static String s() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = p1.p("https://www.olaparty.com/a/cross-room-pk-rank/rule.html", new Object[0]);
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return p1.p("https://test.olaparty.com/a/cross-room-pk-rank/rule.html", new Object[0]);
    }

    public static String s0() {
        return c;
    }

    public static String s1() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/user-level/upgrade.html";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/user-level/upgrade.html";
    }

    public static String t(String r9) {
        String r1 = null;
        if (p1.E(r9) == false) goto L6;
        return null;
    L6:
        if (d1.g("normalhttpproxyback", true) == true) goto L9;
        return null;
    L9:
        if (r9.endsWith("/d/_ping") == false) goto L30;
        return null;
    L30:
        int r5 = 0;
        String[] r3 = {h, l, q, K()};     // Catch: Exception -> L27
        String[] r4 = {i, m, r, t1.j("proxy-turnover.olaparty.com")};     // Catch: Exception -> L27
        String r2 = new URL(r9).getHost();     // Catch: Exception -> L27
    L13:
        if (r5 >= 4) goto L29;
        if (p1.k(r2, r3[r5]) == false) goto L21;
        if (p1.G(r4[r5]) == false) goto L21;
        String r6 = r4[r5];     // Catch: Exception -> L27
    L19:
        r1 = r9.replaceFirst(r2, r6);     // Catch: Exception -> L27
    L26:
        r5 = r5 + 1;
    L21:
        if (p1.k(r2, r4[r5]) == false) goto L26;
        if (p1.G(r3[r5]) == false) goto L26;
        r6 = r3[r5];     // Catch: Exception -> L27
    L29:
        return r1;
    L27:
        e = move-exception;
        e.printStackTrace();
        goto L29
    }

    public static String t0() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = p1.p("https://www.olaparty.com/a/cross-room-pk-rank/rule.html?inner=1", new Object[0]);
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return p1.p("https://test.olaparty.com/a/cross-room-pk-rank/rule.html?inner=1", new Object[0]);
    }

    public static String t1() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/talent-explanation-dialog/index.html";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/talent-explanation-dialog/index.html";
    }

    public static String u() {
        SystemUtils.f();
        long r1 = com.yy.appbase.account.b.n();
        q0();
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L5;
        String r2 = "https://test.olaparty.com/a/hago-wallet/index.html";
    L7:
        return p1.p("%s?uid=%s&%s", new Object[]{r2, Long.valueOf(r1), e()});
    L5:
        r2 = "https://www.olaparty.com/a/hago-wallet/index.html";
        goto L7
    }

    public static String u0(Long r3) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = "https://www.olaparty.com/a/ktv-popularity/index.html?singerUid=" + r3;
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return "https://test.olaparty.com/a/ktv-popularity/index.html?singerUid=" + r3;
    }

    public static String u1(String r4, long r5) {
        if (M1() == false) goto L6;
        return String.format("https://www.olaparty.com/a/show-pk-rank/index.html?anchorUid=%s&pkId=%s", new Object[]{Long.valueOf(r5), r4});
    L6:
        return String.format("https://test.olaparty.com/a/show-pk-rank/index.html?anchorUid=%s&pkId=%s", new Object[]{Long.valueOf(r5), r4});
    }

    public static String v() {
        String r1 = C0;
        if (p1.G(r1) == false) goto L5;
        return r1;
    L5:
        String r2 = p();
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L11;
        if (p1.G(d1) == false) goto L11;
        r2 = d1;
    L11:
        return r2 + "/boss_config/get";
    }

    public static String v0() {
        return a;
    }

    public static String v1() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/pk-rank/index.html?from=1";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/pk-rank/index.html?from=1";
    }

    public static String w(int r5, int r6) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = "hago://web/url/https%3A%2F%2Fwww.ihago.net%2Fa%2Fmatch-package%2Findex.html%3Ftype%3D" + r5 + "%26source%3D" + r6 + "?backgroundColor=00000000&coverStyle=1";
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return "hago://web/url/https%3A%2F%2Ftest.ihago.net%2Fa%2Fmatch-package%2Findex.html%3Ftype%3D" + r5 + "%26source%3D" + r6 + "?backgroundColor=00000000&coverStyle=1";
    }

    public static String w0() {
        return m0("loginPage");
    }

    public static String w1() {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        if (r1 != EnvSettingType.Test) goto L5;
    L8:
        return "https://test.olaparty.com/a/common-content/common.html?post=how-to-unblock&ignoreLoginState=true";
    L5:
        if (r1 == EnvSettingType.Dev) goto L8;
        return "https://www.olaparty.com/a/common-content/common.html?post=how-to-unblock&ignoreLoginState=true";
    }

    public static String x(int r5) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = String.format("https://www.olaparty.com/a/counter-rule/index.html?from=hat&calculatorType=%s", new Object[]{Integer.valueOf(r5)});
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return String.format("https://test.olaparty.com/a/counter-rule/index.html?from=hat&calculatorType=%s", new Object[]{Integer.valueOf(r5)});
    }

    public static String x0(String r3) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = "https://www.olaparty.com/a/masquerade-23/index.html?match=" + r3;
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return "https://test.olaparty.com/a/masquerade-23/index.html?match=" + r3;
    }

    public static String x1() {
        if (M1() == false) goto L5;
        return "hago://web/url/https%3A%2F%2Fwww.ihago.net%2Fa%2Fbig-customer-unlock%2Findex.html%3Ftarget%3Dself?backgroundColor=00000000&coverStyle=1";
    L5:
        return "hago://web/url/https%3A%2F%2Ftest.ihago.net%2Fa%2Fbig-customer-unlock%2Findex.html%3Ftarget%3Dself?backgroundColor=00000000&coverStyle=1";
    }

    public static String y(int r5) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = String.format("https://www.olaparty.com/a/counter-rule/index.html?calculatorType=%s", new Object[]{Integer.valueOf(r5)});
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return String.format("https://test.olaparty.com/a/counter-rule/index.html?calculatorType=%s", new Object[]{Integer.valueOf(r5)});
    }

    public static String y0(int r8, String r9, String r10, long r11, long r13) {
        EnvSettingType r1 = com.yy.appbase.envsetting.a.j().h();
        String r2 = "https://www.olaparty.com/a/secretcall-1v1/index.html?matchType=" + r8 + "&matchId=" + r9 + "&sid=" + r10 + "&otherUid=" + r11 + "&heartBeatInterval=" + r13 + "&version=2";
        if (r1 == EnvSettingType.Test) goto L7;
        if (r1 == EnvSettingType.Dev) goto L7;
        return r2;
    L7:
        return "https://test.olaparty.com/a/secretcall-1v1/index.html?matchType=" + r8 + "&matchId=" + r9 + "&sid=" + r10 + "&otherUid=" + r11 + "&heartBeatInterval=" + r13 + "&version=2";
    }

    public static String y1() {
        return e + W0;
    }

    public static String z(String r4, int r5) {
        if (M1() == false) goto L6;
        return p1.p("https://www.olaparty.com/a/topic-activity/index.html?actId=%s&source=%s", new Object[]{r4, Integer.valueOf(r5)});
    L6:
        return p1.p("https://test.olaparty.com/a/topic-activity/index.html?actId=%s&source=%s", new Object[]{r4, Integer.valueOf(r5)});
    }

    public static String z0() {
        String r1 = f1;
        if (M1() == false) goto L5;
        return r1;
    L5:
        return g1;
    }

    public static String z1() {
        String r1 = SystemUtils.f();
        int r2 = q0();
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L5;
        String r3 = "https://test.olaparty.com/a/exchange-appshare-v2/index.html";
    L7:
        return p1.p("%s?h=%s&lang=%s&country=%s", new Object[]{r3, Integer.valueOf(r2), r1, com.yy.appbase.account.b.w()});
    L5:
        r3 = "https://www.olaparty.com/a/exchange-appshare-v2/index.html";
        goto L7
    }
}
