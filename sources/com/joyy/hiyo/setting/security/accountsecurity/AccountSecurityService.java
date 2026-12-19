package com.joyy.hiyo.setting.security.accountsecurity;

import androidx.annotation.Keep;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hiyo.setting.security.LoginTyeConfigListener;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.service.ModuleCtx;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.login.security.setting.AccountSecurityData;
import com.yy.hiyo.login.security.setting.BindItem;
import com.yy.hiyo.login.security.setting.BossConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.api.thirdpartyuserprofile.BatchGetTPInfoReq;
import net.ihago.base.api.thirdpartyuserprofile.BatchGetTPInfoResp;
import net.ihago.base.api.thirdpartyuserprofile.OpenIDPair;
import net.ihago.base.api.thirdpartyuserprofile.ThirdpartyUserInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class AccountSecurityService implements com.yy.hiyo.login.security.setting.c, com.yy.framework.core.t {

    @NotNull
    private final ModuleCtx a;

    @NotNull
    private final Map<Long, AccountSecurityData> b;

    @NotNull
    private final kotlin.j c;

    @Keep
    @NotNull
    private final LoginTyeConfigListener loginTypeListener;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.accountsecurity.AccountSecurityService$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0572a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C0572a(Function1 r1) {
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

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.login.security.setting.e.class, new C0572a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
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
            r4.d(ISecurityPasswordService.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ AccountSecurityService a;

        public c(AccountSecurityService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.utils.w r0 = AccountSecurityService.d(this.a).e();
            int r4 = 0;
            com.yy.hiyo.dyres.inner.d[] r2 = {com.joyy.hido.setting.a.a, com.joyy.hido.setting.a.c, com.joyy.hido.setting.a.b, com.joyy.hido.setting.a.d};
        L3:
            if (r4 >= 4) goto L8;
            com.yy.hiyo.dyres.inner.d r3 = r2[r4];
            String r6 = "preload_" + r3.d();
            if (r0.contains(r6) == true) goto L7;
            r0.putBoolean(r6, true).apply();
            DyResLoader r7 = DyResLoader.a;
            Intrinsics.checkNotNullExpressionValue(r3, "it");
            r7.d(r3);
        L7:
            r4 = r4 + 1;
            goto L3
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ BindItem b;

        public d(Function1 r1, BindItem r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b.getUserName());
        }
    }

    public AccountSecurityService(@NotNull ModuleCtx r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = new LinkedHashMap();
        this.loginTypeListener = new LoginTyeConfigListener();
        this.c = kotlin.k.b(AccountSecurityService$rpcService$2.INSTANCE);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this);
    }

    public static /* synthetic */ void b(AccountSecurityService r0, com.yy.hiyo.login.security.setting.a r1) {
        p(r0, r1);
    }

    public static final /* synthetic */ void c(AccountSecurityService r0, List r1) {
        r0.h(r1);
    }

    public static final /* synthetic */ ModuleCtx d(AccountSecurityService r0) {
        return r0.a;
    }

    public static final /* synthetic */ LoginTyeConfigListener e(AccountSecurityService r0) {
        return r0.loginTypeListener;
    }

    public static final /* synthetic */ void f(AccountSecurityService r0, BindItem r1, com.yy.socialplatformbase.data.b r2, String r3, Function2 r4) {
        r0.n(r1, r2, r3, r4);
    }

    @WorkerThread
    private final void h(List<BindItem> r8) {
        com.yy.base.taskexecutor.u.O();
        com.yy.hiyo.login.security.setting.h r0 = (com.yy.hiyo.login.security.setting.h) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.h.class);
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator<T> r3 = r8.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        BindItem r4 = (BindItem) r3.next();
        r1.add(new OpenIDPair(r4.getOpenId(), Integer.valueOf(r4.getOpenSource())));
        goto L4
    L6:
        BatchGetTPInfoResp r2 = (BatchGetTPInfoResp) r0.i5(new BatchGetTPInfoReq(r1)).e().getRes();
        if (r2 != null) goto L9;
        return;
    L9:
        StringBuilder r5 = new StringBuilder();
        r5.append("addThirdPartyInfoSync res: ");
        List<ThirdpartyUserInfo> r6 = r2.infos;
        Intrinsics.checkNotNullExpressionValue(r6, "res.infos");
        r5.append(AccountSecurityServiceKt.c(r6));
        com.yy.base.logger.m.l("AccountSecurityService", r5.toString(), new Object[0]);
        List<ThirdpartyUserInfo> r7 = r2.infos;
        Intrinsics.checkNotNullExpressionValue(r7, "res.infos");
        LinkedHashMap r9 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(kotlin.collections.r.w(r7, 10)), 16));
        Iterator<T> r10 = r7.iterator();
    L11:
        if (r10.hasNext() == false) goto L13;
        Object r11 = r10.next();
        r9.put(((ThirdpartyUserInfo) r11).open_id, r11);
        goto L11
    L13:
        Iterator<T> r12 = r8.iterator();
    L15:
        if (r12.hasNext() == false) goto L30;
        BindItem r13 = (BindItem) r12.next();
        ThirdpartyUserInfo r14 = (ThirdpartyUserInfo) r9.get(r13.getOpenId());
        if (r14 == null) goto L15;
        String r15 = r14.nickname;
        Intrinsics.checkNotNullExpressionValue(r15, "info.nickname");
        boolean r16 = true;
        if (r15.length() <= 0) goto L21;
        boolean r17 = true;
    L22:
        if (r17 == false) goto L24;
        String r18 = r14.nickname;
        Intrinsics.checkNotNullExpressionValue(r18, "info.nickname");
        r13.setUserName(r18);
    L24:
        String r19 = r14.avatar_url;
        Intrinsics.checkNotNullExpressionValue(r19, "info.avatar_url");
        if (r19.length() > 0) goto L28;
        r16 = false;
    L28:
        if (r16 == false) goto L15;
        String r20 = r14.avatar_url;
        Intrinsics.checkNotNullExpressionValue(r20, "info.avatar_url");
        r13.setAvatar(r20);
        goto L15
    L21:
        r17 = false;
        goto L22
    }

    private final com.joyy.hiyo.setting.security.accountsecurity.c l() {
        return (com.joyy.hiyo.setting.security.accountsecurity.c) this.c.getValue();
    }

    private final void n(final BindItem r10, final com.yy.socialplatformbase.data.b r11, final String r12, final Function2<? super Boolean, ? super Integer, Unit> r13) {
        String r0 = r11.b;
        if (r0 != null) goto L6;
        r0 = "";
    L6:
        if (r0.length() != 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L13;
        r0 = r11.f;
        if (r0 != null) goto L13;
        r0 = "";
    L13:
        String r3 = r0;
        String r1 = r11.a;
        if (r1 != null) goto L16;
        String r4 = "";
    L17:
        String r5 = r11.c;
        if (r5 != null) goto L20;
        String r6 = "";
    L21:
        int r7 = r10.getOpenSource();
        String r8 = r11.e;
        if (r8 != null) goto L24;
        String r9 = "";
    L25:
        u r14 = new u(r3, r4, r6, r7, r12, r9);
        l().k(r14).a().a(new AccountSecurityService$requestBind$1(r10, r12, r11, r13)).a(new AccountSecurityService$requestBind$2(r10, r13));
        return;
    L24:
        r9 = r8;
        goto L25
    L20:
        r6 = r5;
        goto L21
    L16:
        r4 = r1;
        goto L17
    L8:
        r2 = false;
        goto L9
    }

    private static final void p(AccountSecurityService r3, com.yy.hiyo.login.security.setting.a r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        StringBuilder r0 = new StringBuilder();
        r0.append("requestBoss json: ");
        if (r4 == null) goto L5;
        String r1 = r4.a();
    L6:
        r0.append(r1);
        com.yy.base.logger.m.l("AccountSecurityService", r0.toString(), new Object[0]);
        if (r4 == null) goto L16;
        String r5 = r4.a();
        if (r5 == null) goto L17;
        AccountSecurityData r6 = r3.i();
        BossConfig r7 = (BossConfig) com.yy.base.utils.json.a.j(r5, BossConfig.class);
        if (r7 != null) goto L13;
        r7 = new BossConfig();
    L14:
        r6.setBossConfig(r7);
        return;
    L13:
        Intrinsics.checkNotNullExpressionValue(r7, "JsonParser.parseJsonObje…ass.java) ?: BossConfig()");
        goto L14
    L17:
        return;
    L16:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.login.security.setting.c
    public void Bf(@NotNull final LoginTypeData r8, @NotNull String r9, @NotNull String r10, int r11, @NotNull String r12, @NotNull String r13, @NotNull final Function0<Unit> r14, @NotNull final Function1<? super Integer, Unit> r15) {
        Intrinsics.checkNotNullParameter(r8, "type");
        Intrinsics.checkNotNullParameter(r9, "openId");
        Intrinsics.checkNotNullParameter(r10, "openKey");
        Intrinsics.checkNotNullParameter(r12, "verifyCode");
        Intrinsics.checkNotNullParameter(r13, "mobile");
        Intrinsics.checkNotNullParameter(r14, "onSuccess");
        Intrinsics.checkNotNullParameter(r15, "onError");
        w r0 = new w(r9, r10, r11, r12, r13);
        l().l(r0).a().a(new AccountSecurityService$unbindOther$1(r14, r8)).a(new AccountSecurityService$unbindOther$2(r15));
    }

    @Override // com.yy.hiyo.login.security.setting.c
    public void Db(@NotNull String r3, @NotNull String r4, @NotNull final Function2<? super Boolean, ? super Long, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "countryCode");
        Intrinsics.checkNotNullParameter(r4, "phoneNumber");
        Intrinsics.checkNotNullParameter(r5, "callback");
        l().j(new s(r3 + r4, r3, 1)).a().a(new AccountSecurityService$checkChangeBindPhone$1(r5)).a(new AccountSecurityService$checkChangeBindPhone$2(r5));
    }

    @Override // com.yy.hiyo.login.security.setting.c
    public void Go(@NotNull String r8, @NotNull String r9, @NotNull final Function0<Unit> r10, @NotNull final Function1<? super Integer, Unit> r11) {
        Intrinsics.checkNotNullParameter(r8, "countryCode");
        Intrinsics.checkNotNullParameter(r9, "phoneNumber");
        Intrinsics.checkNotNullParameter(r10, "onSuccess");
        Intrinsics.checkNotNullParameter(r11, "onError");
        l().j(new s(r8 + r9, r8, 0, 4, null)).a().a(new AccountSecurityService$changeSendCode$1(r10)).a(new AccountSecurityService$changeSendCode$2(r11));
    }

    @Override // com.yy.hiyo.login.security.setting.c
    public void I7(@NotNull final Function1<? super List<BindItem>, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.base.logger.m.l("AccountSecurityService", "requestBindListForVerifyAccount", new Object[0]);
        n r0 = new n();
        l().f(r0).a().a(new AccountSecurityService$requestBindListForVerifyAccount$1(this, r4)).a(new AccountSecurityService$requestBindListForVerifyAccount$2(r4));
    }

    @Override // com.yy.hiyo.login.security.setting.c
    public void Kz(@NotNull String r4, @NotNull final String r5, @NotNull final String r6, @NotNull String r7, @NotNull final Function0<Unit> r8, @NotNull final Function1<? super Integer, Unit> r9) {
        Intrinsics.checkNotNullParameter(r4, "session");
        Intrinsics.checkNotNullParameter(r5, "countryCode");
        Intrinsics.checkNotNullParameter(r6, "phoneNum");
        Intrinsics.checkNotNullParameter(r7, "verifyCode");
        Intrinsics.checkNotNullParameter(r8, "onSuccess");
        Intrinsics.checkNotNullParameter(r9, "onError");
        l().g(new j(r7, r5 + r6, r5, r4)).a().a(new AccountSecurityService$bindPhone$1(this, r5, r6, r8)).a(new AccountSecurityService$bindPhone$2(r9));
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return i();
    }

    @Override // com.yy.hiyo.login.security.setting.c
    public void Mg(@NotNull BindItem r2, @NotNull Function1<? super String, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.base.taskexecutor.u.X(new d(r3, r2), 0);
    }

    @Override // com.yy.hiyo.login.security.setting.c
    public void Q8(@NotNull final Function0<Unit> r3, @NotNull final Function1<? super Integer, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "onSuccess");
        Intrinsics.checkNotNullParameter(r4, "onError");
        l().m(new y()).a().a(new AccountSecurityService$unBindOtherSendCode$1(r3)).a(new AccountSecurityService$unBindOtherSendCode$2(r4));
    }

    @Override // com.yy.hiyo.login.security.setting.c
    public void TB(@NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull final Function1<? super String, Unit> r6, @NotNull final Function1<? super Integer, Unit> r7) {
        Intrinsics.checkNotNullParameter(r3, "countryCode");
        Intrinsics.checkNotNullParameter(r4, "phoneNum");
        Intrinsics.checkNotNullParameter(r5, "verifyCode");
        Intrinsics.checkNotNullParameter(r6, "onSuccess");
        Intrinsics.checkNotNullParameter(r7, "onError");
        l().i(new q(r5, r3 + r4, r3)).a().a(new AccountSecurityService$changePhone$1(r6, r7)).a(new AccountSecurityService$changePhone$2(r7));
    }

    @NotNull
    public AccountSecurityData i() {
        Map<Long, AccountSecurityData> r0 = this.b;
        Long r1 = Long.valueOf(com.yy.appbase.account.b.n());
        AccountSecurityData r2 = r0.get(r1);
        if (r2 != null) goto L6;
        r2 = new AccountSecurityData();
        r0.put(r1, r2);
    L6:
        return r2;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != com.yy.framework.core.e.q) goto L6;
        vt();
        rk(AnonymousClass1.INSTANCE);
        ServiceManagerProxy.b(new a(AnonymousClass2.INSTANCE));
        ServiceManagerProxy.b(new b(AnonymousClass3.INSTANCE));
        return;
    }

    @Override // com.yy.hiyo.login.security.setting.c
    public void rk(@NotNull final Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        n r0 = new n();
        l().f(r0).a().a(new AccountSecurityService$requestBindList$1(this, r3)).a(new AccountSecurityService$requestBindList$2(r3));
    }

    @Override // com.yy.hiyo.login.security.setting.c
    public void s9() {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new c(this), 5000, r0.a());
    }

    @Override // com.yy.hiyo.login.security.setting.c
    public void ub(@NotNull final BindItem r2, @NotNull final Function2<? super Boolean, ? super Integer, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.joyy.hiyo.setting.security.internal.a.a(3, new AccountSecurityService$bindOther$1(r2, this, r3));
    }

    @Override // com.yy.hiyo.login.security.setting.c
    public void vm(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull final Function0<Unit> r7, @NotNull final Function1<? super Integer, Unit> r8) {
        Intrinsics.checkNotNullParameter(r4, "session");
        Intrinsics.checkNotNullParameter(r5, "countryCode");
        Intrinsics.checkNotNullParameter(r6, "phoneNumber");
        Intrinsics.checkNotNullParameter(r7, "onSuccess");
        Intrinsics.checkNotNullParameter(r8, "onError");
        l().h(new l(r4, r5 + r6, r5)).a().a(new AccountSecurityService$bindSendCode$1(r7)).a(new AccountSecurityService$bindSendCode$2(r8));
    }

    @Override // com.yy.hiyo.login.security.setting.c
    public void vt() {
        com.yy.base.logger.m.l("AccountSecurityService", "requestBoss", new Object[0]);
        UnifyConfig.INSTANCE.fetchConfigData(BssCode.ACCOUNT_SECURITY, new e(this));
    }
}
