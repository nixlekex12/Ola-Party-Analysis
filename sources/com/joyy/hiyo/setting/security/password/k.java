package com.joyy.hiyo.setting.security.password;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.joyy.hiyo.setting.security.internal.BaseSecurityRpcService;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.hiyo.http.HttpRpcService;
import com.yy.hiyo.http.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends BaseSecurityRpcService {
    private final String a;

    public k() {
        this.a = UriProvider.v0();
    }

    @NotNull
    public final com.yy.hiyo.http.d<c, d> f(@NotNull c r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/security/resetPassword", r11, d.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<e, f> g(@NotNull e r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/security/resetIssues", r11, f.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<g, MyQuestionListRes> h(@NotNull g r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/security/settings", r11, MyQuestionListRes.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<i, QuestionListRes> i(@NotNull i r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/security/issues", r11, QuestionListRes.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<m, n> j(@NotNull m r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/security/setPassword", r11, n.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<o, p> k(@NotNull o r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/security/verifyPassword", r11, p.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<q, r> l(@NotNull q r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/security/setPassword/sendCode", r11, r.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<s, VerifyQuestionsRes> m(@NotNull s r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/security/verifyIssues", r11, VerifyQuestionsRes.class, null, null, 48, null);
    }
}
