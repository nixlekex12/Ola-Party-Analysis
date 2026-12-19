package com.yy.hiyo.login;

import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.r;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.zalo.ZaloLoginController;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class v0 extends c {

    @NotNull
    public static final v0 a = null;

    static {
        a = new v0();
    }

    private v0() {
    }

    @JvmStatic
    public static final void A(@Nullable String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "phone_login").p("AB_test", r3));
    }

    @JvmStatic
    public static final void B(boolean r3, @Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "phone_login");
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("phone_password_result", r5).p("AB_test", r4));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    @JvmStatic
    public static final void C(boolean r3, @Nullable String r4) {
        String r2 = "1";
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "phone_done").p("phone_set_password_type", "1");
        if (r3 == true) goto L6;
        r2 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("phone_set_password_result", r2).p("result_fail_reason", r4));
    }

    @JvmStatic
    public static final void D(boolean r3, @Nullable String r4) {
        String r2 = "0";
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "phone_done").p("phone_set_password_type", "0");
        if (r3 == false) goto L5;
        r2 = "1";
    L5:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("phone_set_password_result", r2).p("result_fail_reason", r4));
    }

    @JvmStatic
    public static final void E() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "phone_show");
        if (com.yy.hiyo.login.account.m.q().t() == false) goto L5;
        String r1 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("first_password_type", r1));
        return;
    L5:
        r1 = "1";
        goto L6
    }

    @JvmStatic
    public static final void F(@Nullable String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "phone_login_switch_click").p("AB_test", r3));
    }

    @JvmStatic
    public static final void G(@Nullable String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "phone_sign_switch_click").p("AB_test", r3));
    }

    @JvmStatic
    public static final void H(int r3) {
        if (r3 != 4) goto L5;
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20023769");
        String r0 = "phone_reset_send";
    L11:
        com.yy.yylite.commonbase.hiido.i.O(r4.p("function_id", r0));
        return;
    L5:
        if (r3 != 5) goto L7;
    L9:
        r4 = com.yy.yylite.commonbase.hiido.a.o().d("20023769");
        r0 = "phone_send";
        goto L11
    L7:
        if (r3 == 6) goto L9;
    }

    @JvmStatic
    public static final void I(@Nullable String r3) {
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "phone_code_click").p("AB_test", r3);
        if (com.yy.hiyo.login.account.m.q().t() == false) goto L5;
        String r0 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r4.p("first_password_type", r0));
        return;
    L5:
        r0 = "1";
        goto L6
    }

    @JvmStatic
    public static final void J() {
        com.yy.yylite.commonbase.hiido.i.O(c.a("60087583").p("function_id", "top_red_toast_show"));
    }

    @JvmStatic
    public static final void K(int r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "user_login_type").p("user_login_type_value", r3 + ""));
    }

    @JvmStatic
    public static final void L() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "wsp_login"));
    }

    public static /* synthetic */ void b(AccountInfo r0) {
        g(r0);
    }

    @JvmStatic
    public static final void c(@Nullable String r2) {
        com.yy.yylite.commonbase.hiido.i.O(c.a("20023769").p("click_source", r2).p("function_id", "in_lang_click"));
    }

    @JvmStatic
    public static final void d(@Nullable String r2) {
        com.yy.yylite.commonbase.hiido.i.O(c.a("20023769").p("lang", r2).p("function_id", "in_lang_switch"));
    }

    @JvmStatic
    public static final void e() {
        com.yy.yylite.commonbase.hiido.i.O(c.a("20023769").p("function_id", "in_lang_show"));
    }

    @JvmStatic
    public static final void f(@Nullable final AccountInfo r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r0 = r.s(r3.registerCountry);
        int r1 = r.s(r3.realCountry);
        if (r0 > 0) goto L7;
    L10:
        com.yy.base.logger.m.d("LoginTrack", "checkReportAbnormalAccount %s, %s", new Object[]{r3.registerCountry, r3.realCountry});
        com.yy.base.taskexecutor.u.q(new u0(r3));
        return;
    L7:
        if (r0 > 3) goto L10;
        if (r1 <= 0) goto L10;
        if (r1 > 3) goto L10;
    }

    private static final void g(AccountInfo r3) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "login_country");
        r0.h("sfield", r3.registerCountry);
        r0.h("sfieldtwo", r3.realCountry);
        com.yy.yylite.commonbase.hiido.i.M(r0);
        if (com.yy.base.utils.g.e() == true) goto L6;
        return;
    L6:
        throw new RuntimeException("后台下发非法国家码 " + r3.registerCountry + ", " + r3.realCountry);
    }

    @JvmStatic
    public static final void h() {
        com.yy.yylite.commonbase.hiido.i.O(c.a("20023769").p("function_id", "google_api_call"));
    }

    @JvmStatic
    public static final void i(@Nullable String r3) {
        com.yy.yylite.commonbase.hiido.i.O(c.a("20023769").p("function_id", "google_api_success").p("phone_number", r3));
    }

    @JvmStatic
    public static final void j() {
        com.yy.yylite.commonbase.hiido.i.O(c.a("20023769").p("function_id", "google_sms_call"));
    }

    @JvmStatic
    public static final void k() {
        com.yy.yylite.commonbase.hiido.i.O(c.a("20023769").p("function_id", "google_sms_success"));
    }

    @JvmStatic
    public static final void l(@NotNull String r2, @NotNull Map<String, String> r3) {
        Intrinsics.checkNotNullParameter(r2, "functionId");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", r2).q(r3));
    }

    public static /* synthetic */ void m(String r0, Map r1, int r2, Object r3) {
        if ((r2 & 2) == 0) goto L5;
        r1 = kotlin.collections.j0.h();
    L5:
        l(r0, r1);
    }

    @JvmStatic
    public static final void n() {
        com.yy.yylite.commonbase.hiido.i.O(c.a("60087583").p("function_id", "register_fill_birthday_box_click"));
    }

    @JvmStatic
    public static final void o(@Nullable String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "phone_forget_password_click").p("AB_test", r3));
    }

    @JvmStatic
    public static final void p(boolean r3) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "phone_reset_login");
        if (r3 == false) goto L5;
        String r4 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("phone_set_password_result", r4));
        return;
    L5:
        r4 = "0";
        goto L6
    }

    @JvmStatic
    public static final void q() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "phone_reset_password_show"));
    }

    @JvmStatic
    public static final void r(int r3, @Nullable String r4, int r5) {
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "history_click").p("history_id", String.valueOf(r3)).p("history_uid", r4);
        if (com.yy.base.env.l.v0() == false) goto L5;
        String r7 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.P(r6.p("mode_key", r7).p("click_source", String.valueOf(r5)));
        return;
    L5:
        r7 = "2";
        goto L6
    }

    @JvmStatic
    public static final void s(int r3, int r4, int r5) {
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "history_close").p("history_id", String.valueOf(r3)).p("click_source", String.valueOf(r4)).p("position", String.valueOf(r5)));
    }

    @JvmStatic
    public static final void t(int r3, @Nullable String r4, int r5) {
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "history_delete").p("history_id", String.valueOf(r3)).p("history_uid", r4).p("click_source", String.valueOf(r5)));
    }

    @JvmStatic
    public static final void u(int r3, @Nullable String r4, int r5) {
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "history_show").p("history_id", String.valueOf(r3)).p("history_uid", r4).p("click_source", String.valueOf(r5)));
    }

    @JvmStatic
    public static final void v(int r3, long r4, @Nullable Map<String, String> r6, @Nullable com.yy.hiyo.login.bean.e r7) {
        switch(r3) {
            case 1: goto L15;
            case 2: goto L3;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L11;
            case 7: goto L10;
            case 8: goto L9;
            case 9: goto L8;
            case 10: goto L7;
            case 11: goto L6;
            case 12: goto L5;
            case 13: goto L4;
            default: goto L3;
        };
    L3:
        String r5 = "phone_login_fail";
    L16:
        com.yy.hiyo.coins.base.g r0 = (com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class);
        if (r0 == null) goto L19;
        String r1 = String.valueOf(r0.Gx());
    L20:
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", r5).p("login_time", String.valueOf(r4)).p("reward_coins", r1).q(r6);
        if (r7 == null) goto L23;
        r8 = r7.a(r8);
    L23:
        com.yy.yylite.commonbase.hiido.i.P(r8);
        return;
    L19:
        r1 = "";
        goto L20
    L4:
        r5 = "tiktok_login_fail";
        goto L16
    L5:
        r5 = "huawei_login_fail";
        goto L16
    L6:
        r5 = "token_login_slient_fail";
        goto L16
    L7:
        r5 = "guest_login_fail";
        goto L16
    L8:
        r5 = "snapchat_login_fail";
        goto L16
    L9:
        r5 = "wsp_login_fail";
        goto L16
    L10:
        r5 = "zalo_login_fail";
        goto L16
    L11:
        r5 = "token_login_fail";
        goto L16
    L12:
        r5 = "vk_login_fail";
        goto L16
    L13:
        r5 = "line_login_fail";
        goto L16
    L14:
        r5 = "google_login_fail";
        goto L16
    L15:
        r5 = "facebook_login_fail";
        goto L16
    }

    private final void w(int r3, int r4) {
        if (r3 != UserInfoKS.FEMALE) goto L6;
        int r5 = 2;
    L9:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("page_id", String.valueOf(r4)).p("enter_gender", String.valueOf(r5)));
        return;
    L6:
        if (r3 != UserInfoKS.MALE) goto L8;
        r5 = 1;
        goto L9
    L8:
        r5 = 0;
        goto L9
    }

    @JvmStatic
    public static final void x(@NotNull b r2, @Nullable UserInfo.Builder r3) {
        Intrinsics.checkNotNullParameter(r2, "loginer");
        if ((r2 instanceof com.yy.hiyo.login.phone.h) == false) goto L6;
        int r4 = 1;
    L18:
        if (r4 == 0) goto L24;
        int r0 = -1;
        if (r3 == null) goto L22;
        r0 = (int) r3.sex;
    L22:
        a.w(r0, r4);
        return;
    L24:
        return;
    L6:
        if ((r2 instanceof com.yy.hiyo.login.google.a) == false) goto L9;
        r4 = 2;
        goto L18
    L9:
        if ((r2 instanceof com.yy.hiyo.login.line.a) == false) goto L12;
        r4 = 3;
        goto L18
    L12:
        if ((r2 instanceof com.yy.hiyo.login.facebook.a) == false) goto L15;
        r4 = 4;
        goto L18
    L15:
        if ((r2 instanceof ZaloLoginController) == false) goto L17;
        r4 = 5;
        goto L18
    L17:
        r4 = 0;
        goto L18
    }

    @JvmStatic
    public static final void y(int r3, long r4, @Nullable Map<String, String> r6, @Nullable com.yy.hiyo.login.bean.e r7) {
        switch(r3) {
            case 1: goto L15;
            case 2: goto L3;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L11;
            case 7: goto L10;
            case 8: goto L9;
            case 9: goto L8;
            case 10: goto L7;
            case 11: goto L6;
            case 12: goto L5;
            case 13: goto L4;
            default: goto L3;
        };
    L3:
        String r5 = "phone_login_success";
    L16:
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a(ThirdTrackEvent.v));
        com.yy.hiyo.coins.base.g r0 = (com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class);
        if (r0 == null) goto L19;
        String r1 = String.valueOf(r0.Gx());
    L20:
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", r5).p("login_time", String.valueOf(r4)).p("reward_coins", r1).q(r6);
        if (r7 == null) goto L23;
        r8 = r7.a(r8);
    L23:
        com.yy.yylite.commonbase.hiido.i.P(r8);
        return;
    L19:
        r1 = "";
        goto L20
    L4:
        r5 = "tiktok_login_success";
        goto L16
    L5:
        r5 = "huawei_login_success";
        goto L16
    L6:
        r5 = "token_login_slient_success";
        goto L16
    L7:
        r4 = 0;
        r5 = "guest_login_success";
        goto L16
    L8:
        r5 = "snapchat_login_success";
        goto L16
    L9:
        r5 = "wsp_login_success";
        goto L16
    L10:
        r5 = "zalo_login_success";
        goto L16
    L11:
        r5 = "token_login_success";
        goto L16
    L12:
        r5 = "vk_login_success";
        goto L16
    L13:
        r5 = "line_login_success";
        goto L16
    L14:
        r5 = "google_login_success";
        goto L16
    L15:
        r5 = "facebook_login_success";
        goto L16
    }

    @JvmStatic
    public static final void z(int r8, @Nullable Map<String, String> r9, @Nullable com.yy.hiyo.login.bean.e r10) {
        String r2 = "";
        switch(r8) {
            case 1: goto L16;
            case 2: goto L15;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L4;
            case 7: goto L11;
            case 8: goto L10;
            case 9: goto L9;
            case 10: goto L8;
            case 11: goto L4;
            case 12: goto L7;
            case 13: goto L6;
            default: goto L4;
        };
    L4:
        String r3 = "";
    L5:
        boolean r4 = false;
    L17:
        com.yy.base.logger.m.l("LoginTrack", "start login:%d", new Object[]{Integer.valueOf(r8)});
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        if (r1.b(com.yy.hiyo.coins.base.g.class) == false) goto L22;
        com.yy.hiyo.coins.base.g r0 = (com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class);
        if (r0 == null) goto L22;
        r2 = String.valueOf(r0.Gx());
    L22:
        long r5 = 0;
        Object r6 = com.yy.framework.core.v.r().i(com.yy.appbase.growth.l.z);
        if ((r6 instanceof Long) == false) goto L25;
        r5 = ((Number) r6).longValue();
    L25:
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", r3).p("reward_coins", r2).p("login_time", String.valueOf(r5)).q(r9);
        if (r8 != 4) goto L31;
        if (r4 == false) goto L29;
        String r12 = "1";
    L30:
        r11.p("installed_line", r12);
        goto L31
    L29:
        r12 = "0";
    L31:
        if (r10 == null) goto L33;
        r11 = r10.a(r11);
    L33:
        com.yy.yylite.commonbase.hiido.i.P(r11);
        return;
    L6:
        r3 = "tiktok_click";
        goto L5
    L7:
        r3 = "huawei_click";
        goto L5
    L8:
        r3 = "guest_click";
        goto L5
    L9:
        r3 = "snapchat_click";
        goto L5
    L10:
        r3 = "wa_click";
        goto L5
    L11:
        r3 = "zalo_click";
        goto L5
    L12:
        r3 = "vk_click";
        goto L5
    L13:
        r4 = SystemUtils.s("jp.naver.line.android");
        r3 = "line_click";
        goto L17
    L14:
        r3 = "google_click";
        goto L5
    L15:
        r3 = "phone_click";
        goto L5
    L16:
        r3 = "facebook_click";
        goto L5
    }
}
