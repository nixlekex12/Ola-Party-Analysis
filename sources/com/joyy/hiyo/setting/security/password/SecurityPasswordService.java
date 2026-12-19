package com.joyy.hiyo.setting.security.password;

import com.yy.base.taskexecutor.u;
import com.yy.base.utils.z0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class SecurityPasswordService implements ISecurityPasswordService {

    @NotNull
    private final Map<Long, SecurityPasswordData> a;

    @NotNull
    private final kotlin.j b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ SecurityPasswordService b;

        public a(Function1 r1, SecurityPasswordService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b.b().getQuestionList());
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ SecurityPasswordService a;

        public b(SecurityPasswordService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.Qc();
        }
    }

    public SecurityPasswordService() {
        this.a = new LinkedHashMap();
        this.b = kotlin.k.b(SecurityPasswordService$rpcService$2.INSTANCE);
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(this), 0, r0.a());
    }

    private final k c() {
        return (k) this.b.getValue();
    }

    private final void d(m r2, final Function0<Unit> r3, final Function1<? super Integer, Unit> r4) {
        c().j(r2).a().a(new SecurityPasswordService$setPassword$1(this, r3)).a(new SecurityPasswordService$setPassword$2(r4));
    }

    @Override // com.joyy.hiyo.setting.security.password.ISecurityPasswordService
    public void AI(@NotNull final Function1<? super List<Question>, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (b().getQuestionList().isEmpty() == false) goto L5;
        c().i(new i()).a().a(new SecurityPasswordService$requestQuestionList$1(this, r4)).a(new SecurityPasswordService$requestQuestionList$2(r4));
        return;
    L5:
        u.X(new a(r4, this), 0);
    }

    @Override // com.joyy.hiyo.setting.security.password.ISecurityPasswordService
    public void Kx(@NotNull String r23, @NotNull String r24, @NotNull String r25, @NotNull List<Question> r26, @NotNull Function0<Unit> r27, @NotNull Function1<? super Integer, Unit> r28) {
        Intrinsics.checkNotNullParameter(r23, "phoneNum");
        Intrinsics.checkNotNullParameter(r24, "verifyCode");
        Intrinsics.checkNotNullParameter(r25, "password");
        Intrinsics.checkNotNullParameter(r26, "questions");
        Intrinsics.checkNotNullParameter(r27, "onSuccess");
        Intrinsics.checkNotNullParameter(r28, "onError");
        String r1 = z0.g(r25);
        Intrinsics.checkNotNullExpressionValue(r1, "getSHA256(password)");
        m r9 = new m(r1, l.a(r26), r23, r24, 0, null, null, null, null, null, null, 2032, null);
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordService", "setPasswordByPhoneCode " + r24 + ", " + r23 + ", " + r25 + ", " + r26 + ", ,req: " + r9, new Object[0]);
        d(r9, r27, r28);
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return b();
    }

    @Override // com.joyy.hiyo.setting.security.password.ISecurityPasswordService
    public void Me(@NotNull String r20, @NotNull List<Question> r21, int r22, @NotNull String r23, @NotNull String r24, @NotNull String r25, @NotNull String r26, @NotNull Function0<Unit> r27, @NotNull Function1<? super Integer, Unit> r28) {
        Intrinsics.checkNotNullParameter(r20, "password");
        Intrinsics.checkNotNullParameter(r21, "questions");
        Intrinsics.checkNotNullParameter(r23, "openKey");
        Intrinsics.checkNotNullParameter(r24, "openId");
        Intrinsics.checkNotNullParameter(r25, "accessToken");
        Intrinsics.checkNotNullParameter(r26, "idToken");
        Intrinsics.checkNotNullParameter(r27, "onSuccess");
        Intrinsics.checkNotNullParameter(r28, "onError");
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordService", "setPasswordByThirdParty " + r20 + ", " + r21 + ", " + r22 + ", " + r23 + ", " + r24 + ", " + r25 + ", " + r26, new Object[0]);
        String r2 = z0.g(r20);
        Intrinsics.checkNotNullExpressionValue(r2, "getSHA256(password)");
        d(new m(r2, l.a(r21), null, null, r22, r23, r24, r25, r26, null, null, 1548, null), r27, r28);
    }

    @Override // com.joyy.hiyo.setting.security.password.ISecurityPasswordService
    public void Qc() {
        ISecurityPasswordService.DefaultImpls.a(this);
    }

    @NotNull
    public SecurityPasswordData b() {
        Map<Long, SecurityPasswordData> r0 = this.a;
        Long r1 = Long.valueOf(com.yy.appbase.account.b.n());
        SecurityPasswordData r2 = r0.get(r1);
        if (r2 != null) goto L6;
        r2 = new SecurityPasswordData();
        r0.put(r1, r2);
    L6:
        return r2;
    }

    @Override // com.joyy.hiyo.setting.security.password.ISecurityPasswordService
    public void j7(@NotNull String r9, @NotNull String r10, @NotNull final Function0<Unit> r11, @NotNull final Function2<? super Integer, ? super Integer, Unit> r12) {
        Intrinsics.checkNotNullParameter(r9, "securityToken");
        Intrinsics.checkNotNullParameter(r10, "newPassword");
        Intrinsics.checkNotNullParameter(r11, "onSuccess");
        Intrinsics.checkNotNullParameter(r12, "onFail");
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordService", "modifyPassword " + r9 + ", " + r10, new Object[0]);
        k r0 = c();
        String r2 = z0.g(r10);
        Intrinsics.checkNotNullExpressionValue(r2, "getSHA256(newPassword)");
        r0.f(new c(r2, null, r9, 2, null)).a().a(new SecurityPasswordService$modifyPassword$1(this, r11)).a(new SecurityPasswordService$modifyPassword$2(r12));
    }

    @Override // com.joyy.hiyo.setting.security.password.ISecurityPasswordService
    public void jN(@NotNull final List<Question> r6, @NotNull final Function0<Unit> r7, @NotNull final kotlin.jvm.functions.n<? super List<VerifyQuestionsRes.a>, ? super Integer, ? super Integer, Unit> r8) {
        Intrinsics.checkNotNullParameter(r6, "questions");
        Intrinsics.checkNotNullParameter(r7, "onSuccess");
        Intrinsics.checkNotNullParameter(r8, "onFail");
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordService", "verifyQuestions " + r6, new Object[0]);
        c().m(new s(l.a(r6), null, 2, null)).a().a(new SecurityPasswordService$verifyQuestions$1(this, r7)).a(new SecurityPasswordService$verifyQuestions$2(r6, r8));
    }

    @Override // com.joyy.hiyo.setting.security.password.ISecurityPasswordService
    public void lr(@NotNull String r9, @NotNull final List<Question> r10, @NotNull final Function0<Unit> r11, @NotNull final Function0<Unit> r12) {
        Intrinsics.checkNotNullParameter(r9, "securityToken");
        Intrinsics.checkNotNullParameter(r10, "question");
        Intrinsics.checkNotNullParameter(r11, "onSuccess");
        Intrinsics.checkNotNullParameter(r12, "onFail");
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordService", "modifyQuestions " + r9 + ", " + r10, new Object[0]);
        c().g(new e(l.a(r10), null, r9, 2, null)).a().a(new SecurityPasswordService$modifyQuestions$1(this, r10, r11)).a(new SecurityPasswordService$modifyQuestions$2(r12));
    }

    @Override // com.joyy.hiyo.setting.security.password.ISecurityPasswordService
    public void u7(@NotNull final Function1<? super List<Question>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        c().h(new g()).a().a(new SecurityPasswordService$requestMyQuestionList$1(this, r3)).a(new SecurityPasswordService$requestMyQuestionList$2(r3));
    }

    @Override // com.joyy.hiyo.setting.security.password.ISecurityPasswordService
    public void wr(@NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull final Function0<Unit> r6, @NotNull final Function1<? super Integer, Unit> r7) {
        Intrinsics.checkNotNullParameter(r3, "session");
        Intrinsics.checkNotNullParameter(r4, "countryCode");
        Intrinsics.checkNotNullParameter(r5, "phoneNum");
        Intrinsics.checkNotNullParameter(r6, "onSuccess");
        Intrinsics.checkNotNullParameter(r7, "onError");
        c().l(new q(r3, r4, r5)).a().a(new SecurityPasswordService$verifyPhoneSendCode$1(r6)).a(new SecurityPasswordService$verifyPhoneSendCode$2(r7));
    }

    @Override // com.joyy.hiyo.setting.security.password.ISecurityPasswordService
    public void z9(@NotNull String r4, @NotNull final Function0<Unit> r5, @NotNull final Function2<? super Integer, ? super Integer, Unit> r6) {
        Intrinsics.checkNotNullParameter(r4, "password");
        Intrinsics.checkNotNullParameter(r5, "onSuccess");
        Intrinsics.checkNotNullParameter(r6, "onFail");
        k r0 = c();
        String r7 = z0.g(r4);
        Intrinsics.checkNotNullExpressionValue(r7, "getSHA256(password)");
        r0.k(new o(r7)).a().a(new SecurityPasswordService$verifyPassword$1(this, r5)).a(new SecurityPasswordService$verifyPassword$2(r6));
    }
}
