package com.yy.hiyo.login.changebind;

import androidx.annotation.WorkerThread;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.base.image.compress.Luban;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiyo.login.request.LoginRequestManager;
import common.Result;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.oss.api.upload.AliTokenInfo;
import net.ihago.ymicro.srv.uaasadmin.AccountBindInfo;
import net.ihago.ymicro.srv.uaasadmin.AccountStatus;
import net.ihago.ymicro.srv.uaasadmin.CheckAccountReq;
import net.ihago.ymicro.srv.uaasadmin.CheckAccountResp;
import net.ihago.ymicro.srv.uaasadmin.ClaimType;
import net.ihago.ymicro.srv.uaasadmin.ClientEvidence;
import net.ihago.ymicro.srv.uaasadmin.CreateAccountClaimReq;
import net.ihago.ymicro.srv.uaasadmin.CreateAccountClaimResp;
import net.ihago.ymicro.srv.uaasadmin.Customer;
import net.ihago.ymicro.srv.uaasadmin.ErrCode;
import net.ihago.ymicro.srv.uaasadmin.QueryAccountClaimReq;
import net.ihago.ymicro.srv.uaasadmin.QueryAccountClaimResp;
import net.ihago.ymicro.srv.uaasadmin.Receipt;
import net.ihago.ymicro.srv.uaasadmin.SendCodeReq;
import net.ihago.ymicro.srv.uaasadmin.SendCodeResp;
import net.ihago.ymicro.srv.uaasadmin.UploadParam;
import net.ihago.ymicro.srv.uaasadmin.WorkOrder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ChangeBindService implements w {

    @NotNull
    private final net.ihago.ymicro.srv.uaasadmin.a a;
    private final LoginRequestManager b;

    @NotNull
    private final ChangeBindData c;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;
        final /* synthetic */ ChangeBindService c;
        final /* synthetic */ Function1 d;

        public a(String r1, boolean r2, ChangeBindService r3, Function1 r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("ChangeBindService", "checkAccount " + this.a + ", isPhone " + this.b, new Object[0]);
            long r0 = p1.X(this.a);
            if (r0 > 0) goto L5;
            AccountStatus r1 = AccountStatus.UNRECOGNIZED;
        L9:
            com.yy.base.taskexecutor.u.X(new b(this.d, r1), 0);
            return;
        L5:
            CheckAccountResp r2 = (CheckAccountResp) com.yy.hiyo.proto.j0.a.a(ChangeBindService.c(this.c).a(new CheckAccountReq(Long.valueOf(r0))), false, com.yy.hiyo.proto.d.b.a, 0, 4, null).e().getRes();
            if (r2 == null) goto L8;
            r1 = r2.status;
            goto L9
        L8:
            r1 = null;
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ AccountStatus b;

        public b(Function1 r1, AccountStatus r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1 r0 = this.a;
            AccountStatus r1 = this.b;
            if (r1 != null) goto L6;
            r1 = AccountStatus.UNRECOGNIZED;
        L6:
            r0.invoke(r1);
        }
    }

    public static final class c implements com.yy.base.image.compress.h {
        final /* synthetic */ Ref$ObjectRef<String> a;
        final /* synthetic */ CountDownLatch b;

        c(Ref$ObjectRef<String> r1, CountDownLatch r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v3, types: [T] */
        /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v9 */
        @Override // com.yy.base.image.compress.h
        public void a(@Nullable File r4) {
            com.yy.base.logger.m.l("ChangeBindService", "compressImageSync onSuccess " + r4, new Object[0]);
            Ref$ObjectRef<String> r0 = this.a;
            if (r4 == null) goto L5;
            String r5 = r4.getAbsolutePath();
        L6:
            if (r5 != 0) goto L8;
            r5 = this.a.element;
        L8:
            r0.element = r5;
            this.b.countDown();
            return;
        L5:
            r5 = 0;
            goto L6
        }

        @Override // com.yy.base.image.compress.h
        public void b(@Nullable CopyOnWriteArrayList<com.yy.base.image.compress.a> r1) {
        }

        @Override // com.yy.base.image.compress.h
        public void onError(@Nullable Throwable r4) {
            com.yy.base.logger.m.c("ChangeBindService", "compressImageSync onError", r4, new Object[0]);
            this.b.countDown();
        }

        @Override // com.yy.base.image.compress.h
        public void onStart() {
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ z0 a;
        final /* synthetic */ ChangeBindService b;
        final /* synthetic */ Function1 c;
        final /* synthetic */ Function1 d;

        public d(z0 r1, ChangeBindService r2, Function1 r3, Function1 r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            char r2 = 0;
            com.yy.base.logger.m.l("ChangeBindService", "createAccountClaim " + this.a, new Object[0]);
            com.yy.base.logger.m.l("ChangeBindService", "createAccountClaim compress start", new Object[0]);
            Iterator<T> r1 = this.a.c().a().iterator();
        L3:
            char r5 = 1;
            if (r1.hasNext() == false) goto L18;
            y r3 = (y) r1.next();
            if (r3.c().length() <= 0) goto L8;
            boolean r6 = true;
        L9:
            if (r6 == false) goto L12;
            r3.g(ChangeBindService.b(this.b, r3.c()));
        L12:
            if (r3.d().length() > 0) goto L15;
            r5 = 0;
        L15:
            if (r5 == 0) goto L17;
            r3.h(ChangeBindService.b(this.b, r3.d()));
        L17:
            com.yy.base.logger.m.l("ChangeBindService", "createAccountClaim compress order end: " + r3, new Object[0]);
            goto L3
        L8:
            r6 = false;
            goto L9
        L18:
            com.yy.base.logger.m.l("ChangeBindService", "createAccountClaim compress end", new Object[0]);
            StringBuilder r4 = new StringBuilder();
            String r7 = "";
            r4.append("");
            r4.append(System.currentTimeMillis());
            String r8 = r4.toString();
            String r9 = com.yy.hiyo.http.b.d("nonstr=" + r8 + "&timestamp=" + r8 + "&mobile=" + this.a.b().b() + "&oper_type=10&country_code=" + this.a.b().a(), this.a.b().c());
            net.ihago.ymicro.srv.uaasadmin.a r10 = ChangeBindService.c(this.b);
            CreateAccountClaimReq.Builder r11 = new CreateAccountClaimReq.Builder();
            WorkOrder.Builder r12 = new WorkOrder.Builder().order_no("").customer(new Customer.Builder().vid(Long.valueOf(Long.parseLong(this.a.a().a()))).appname("olaparty").email(this.a.a().c()).build());
            AccountBindInfo.Builder r13 = new AccountBindInfo.Builder();
            StringBuilder r14 = new StringBuilder();
            r14.append(this.a.b().a());
            r14.append(this.a.b().b());
            WorkOrder.Builder r15 = r12.bind_info(r13.mobile(r14.toString()).country_code(this.a.b().a()).build());
            if (this.a.a().g() == false) goto L21;
            ClaimType r16 = ClaimType.kCTMobileChangebound;
        L22:
            CreateAccountClaimReq.Builder r17 = r11.order(r15.type(r16).create_timestamp(Long.valueOf(System.currentTimeMillis())).build());
            ClientEvidence.Builder r18 = new ClientEvidence.Builder();
            List<y> r19 = this.a.c().a();
            ArrayList r110 = new ArrayList(kotlin.collections.r.w(r19, 10));
            Iterator r111 = r19.iterator();
            int r112 = 0;
        L24:
            if (r111.hasNext() == false) goto L46;
            Object r113 = r111.next();
            int r114 = r112 + 1;
            if (r112 >= 0) goto L28;
            kotlin.collections.r.v();
        L28:
            y r115 = (y) r113;
            String[] r116 = new String[2];
            r116[r2] = r115.c();
            r116[r5] = r115.d();
            List r117 = kotlin.collections.r.p(r116);
            ArrayList r20 = new ArrayList();
            Iterator r118 = r117.iterator();
        L30:
            if (r118.hasNext() == false) goto L38;
            Object r21 = r118.next();
            if (((String) r21).length() <= 0) goto L34;
            boolean r119 = true;
        L35:
            if (r119 == false) goto L30;
            r20.add(r21);
            goto L30
        L34:
            r119 = false;
            goto L35
        L38:
            Receipt.Builder r22 = new Receipt.Builder().platform_type(r115.f().getType()).receipt_no(r115.e());
            int r120 = r20.size();
            ArrayList r121 = new ArrayList(r120);
            String r122 = r7;
            Iterator r123 = r111;
            int r23 = 0;
        L39:
            int r24 = r114;
            if (r23 >= r120) goto L42;
            r121.add("order_" + r112 + "_pic_" + r23);
            r23 = r23 + 1;
            r114 = r24;
            r120 = r120;
            goto L39
        L42:
            Receipt.Builder r25 = r22.pic_ids(r121);
            int r26 = r20.size();
            ArrayList r27 = new ArrayList(r26);
            int r124 = 0;
        L43:
            if (r124 >= r26) goto L45;
            r27.add("order_" + r112 + "_pic_" + r124 + ".png");
            r124 = r124 + 1;
            r26 = r26;
            goto L43
        L45:
            r110.add(r25.receipt_urls(r27).build());
            r7 = r122;
            r111 = r123;
            r112 = r24;
            r2 = 0;
            r5 = 1;
            goto L24
        L46:
            String r125 = r7;
            CreateAccountClaimReq r28 = r17.evidence(r18.receipts(r110).old_mobile(this.a.a().b() + this.a.a().f()).old_country_code(this.a.a().b()).old_login_city(this.a.a().d()).old_mobile_type(this.a.a().e()).build()).sms_code(this.a.b().c()).nonce(r8).ts(r9).build();
            Intrinsics.checkNotNullExpressionValue(r28, "Builder()\n              …                 .build()");
            com.yy.hiyo.proto.i0 r29 = r10.b(r28).b(false, com.yy.hiyo.proto.d.b.a, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL).e();
            if ((r29 instanceof com.yy.hiyo.proto.g) == false) goto L50;
            com.yy.base.logger.m.d("ChangeBindService", "createAccountClaim createAccountClaim error, " + r29, new Object[0]);
            Runnable r30 = new e(this.c, r29);
        L49:
            com.yy.base.taskexecutor.u.X(r30, 0);
            return;
        L50:
            Object r31 = r29.getRes();
            Intrinsics.e(r31);
            CreateAccountClaimResp r32 = (CreateAccountClaimResp) r31;
            com.yy.base.logger.m.l("ChangeBindService", "createAccountClaim claim_no: " + r32.claim_no, new Object[0]);
            List<y> r33 = this.a.c().a();
            ArrayList r34 = new ArrayList();
            Iterator<T> r35 = r33.iterator();
        L52:
            if (r35.hasNext() == false) goto L54;
            y r36 = (y) r35.next();
            kotlin.collections.r.A(r34, kotlin.collections.r.p(new String[]{r36.c(), r36.d()}));
            goto L52
        L54:
            ArrayList r37 = new ArrayList();
            Iterator r38 = r34.iterator();
        L56:
            if (r38.hasNext() == false) goto L63;
            Object r39 = r38.next();
            if (((String) r39).length() <= 0) goto L60;
            boolean r40 = true;
        L61:
            if (r40 == false) goto L56;
            r37.add(r39);
            goto L56
        L60:
            r40 = false;
            goto L61
        L63:
            Iterator r41 = r37.iterator();
            int r42 = 0;
        L65:
            if (r41.hasNext() == false) goto L86;
            Object r43 = r41.next();
            int r44 = r42 + 1;
            if (r42 >= 0) goto L69;
            kotlin.collections.r.v();
        L69:
            String r45 = (String) r43;
            List<UploadParam> r126 = r32.upload_params;
            Intrinsics.checkNotNullExpressionValue(r126, "claimRes.upload_params");
            UploadParam r127 = (UploadParam) kotlin.collections.r.k0(r126, r42);
            if (r127 == null) goto L78;
            String r128 = ChangeBindService.d(this.b, r45, r127);
            if (r128.length() != 0) goto L74;
            boolean r129 = true;
        L75:
            if (r129 == false) goto L77;
            com.yy.base.logger.m.d("ChangeBindService", "createAccountClaim upload retry, index " + r42 + ", path: " + r45, new Object[0]);
            r128 = ChangeBindService.d(this.b, r45, r127);
        L77:
            if (r128 == null) goto L78;
        L80:
            if (r128.length() != 0) goto L82;
            boolean r130 = true;
        L83:
            if (r130 == true) goto L84;
            r42 = r44;
            goto L65
        L84:
            com.yy.base.logger.m.d("ChangeBindService", "createAccountClaim upload fail, index " + r42 + ", path: " + r45, new Object[0]);
            com.yy.base.taskexecutor.u.X(new g(this.c), 0);
            return;
        L82:
            r130 = false;
            goto L83
        L74:
            r129 = false;
        L78:
            r128 = r125;
            goto L80
        L86:
            r30 = new f(this.d, r32);
            goto L49
        L21:
            r16 = ClaimType.kCTThirdpartyChangebound;
            goto L22
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ com.yy.hiyo.proto.i0 b;

        public e(Function1 r1, com.yy.hiyo.proto.i0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1 r0 = this.a;
            ErrCode r1 = ErrCode.fromValue((int) ((com.yy.hiyo.proto.g) this.b).a());
            Intrinsics.checkNotNullExpressionValue(r1, "fromValue(result.code.toInt())");
            r0.invoke(r1);
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ CreateAccountClaimResp b;

        public f(Function1 r1, CreateAccountClaimResp r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1 r0 = this.a;
            String r1 = this.b.claim_no;
            Intrinsics.checkNotNullExpressionValue(r1, "claimRes.claim_no");
            r0.invoke(r1);
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ Function1 a;

        public g(Function1 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(ErrCode.kOssGetUploadParamsFail);
        }
    }

    @SourceDebugExtension
    public static final class h implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ ChangeBindService b;
        final /* synthetic */ Function2 c;
        final /* synthetic */ Function1 d;

        public h(String r1, ChangeBindService r2, Function2 r3, Function1 r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("ChangeBindService", "searchSendCode " + this.a, new Object[0]);
            String r7 = "";
            com.yy.hiyo.proto.i0 r0 = com.yy.hiyo.proto.j0.a.a(ChangeBindService.c(this.b).d(new SendCodeReq(this.a, "", Boolean.valueOf(com.yy.hiyo.login.phone.j.c()))), false, null, 0, 6, null).e();
            SendCodeResp r3 = (SendCodeResp) r0.getRes();
            if (r3 == null) goto L5;
            String r4 = r3.anti_cheat_resp;
        L6:
            if (r4 == null) goto L9;
            r7 = r4;
        L9:
            com.yy.base.logger.m.l("ChangeBindService", "searchSendCode " + this.a + ", risk " + r7, new Object[0]);
            if ((r0 instanceof com.yy.hiyo.proto.r0) == false) goto L14;
            Runnable r1 = new i(this.c, r0);
        L12:
            com.yy.base.taskexecutor.u.X(r1, 0);
            return;
        L14:
            if (r7.length() <= 0) goto L16;
            boolean r2 = true;
        L17:
            if (r2 == false) goto L19;
            com.yy.base.logger.m.l("ChangeBindService", "searchSendCode openRiskVerifyByEncodedJson", new Object[0]);
            com.yy.hiyo.login.security.route.a r5 = (com.yy.hiyo.login.security.route.a) ServiceManagerProxy.getService(com.yy.hiyo.login.security.route.a.class);
            final ChangeBindService r6 = this.b;
            final String r8 = this.a;
            final Function2 r9 = this.c;
            final Function1 r10 = this.d;
            Function1<String, Unit> r11 = new ChangeBindService$searchSendCode$1$2(r6, r8, r9, r10);
            final Function1 r12 = this.d;
            r5.qs(r7, r11, new ChangeBindService$searchSendCode$1$3(r12));
            return;
        L19:
            r1 = new j(this.d, r0);
            goto L12
        L16:
            r2 = false;
            goto L17
        L5:
            r4 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class i implements Runnable {
        final /* synthetic */ Function2 a;
        final /* synthetic */ com.yy.hiyo.proto.i0 b;

        public i(Function2 r1, com.yy.hiyo.proto.i0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function2 r0 = this.a;
            Object r1 = ((com.yy.hiyo.proto.r0) this.b).f();
            Intrinsics.e(r1);
            String r2 = ((SendCodeResp) r1).country_code;
            Intrinsics.checkNotNullExpressionValue(r2, "result.res!!.country_code");
            Object r3 = ((com.yy.hiyo.proto.r0) this.b).f();
            Intrinsics.e(r3);
            String r4 = ((SendCodeResp) r3).mobile;
            Intrinsics.checkNotNullExpressionValue(r4, "result.res!!.mobile");
            Object r5 = ((com.yy.hiyo.proto.r0) this.b).f();
            Intrinsics.e(r5);
            String r6 = ((SendCodeResp) r5).country_code;
            Intrinsics.checkNotNullExpressionValue(r6, "result.res!!.country_code");
            r0.invoke(r2, kotlin.text.h.y0(r4, r6));
        }
    }

    @SourceDebugExtension
    public static final class j implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ com.yy.hiyo.proto.i0 b;

        public j(Function1 r1, com.yy.hiyo.proto.i0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1 r0 = this.a;
            SendCodeResp r1 = (SendCodeResp) this.b.getRes();
            if (r1 == null) goto L7;
            Result r2 = r1.result;
            if (r2 == null) goto L7;
            Long r3 = r2.errcode;
        L8:
            if (r3 != null) goto L10;
            long r4 = -1;
        L11:
            r0.invoke(String.valueOf(r4));
            return;
        L10:
            Intrinsics.checkNotNullExpressionValue(r3, "result.res?.result?.errcode ?: -1");
            r4 = r3.longValue();
        L7:
            r3 = null;
            goto L8
        }
    }

    @SourceDebugExtension
    public static final class k implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ ChangeBindService c;
        final /* synthetic */ Function1 d;
        final /* synthetic */ Function1 f;

        public k(String r1, String r2, ChangeBindService r3, Function1 r4, Function1 r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r0 = "" + System.currentTimeMillis();
            String r1 = com.yy.hiyo.http.b.d("nonstr=" + r0 + "&timestamp=" + r0 + "&oper_type=11", this.a);
            com.yy.base.logger.m.l("ChangeBindService", "searchWorkOrder workId " + this.b + ", smsCode " + this.a + ", ts " + r1, new Object[0]);
            net.ihago.ymicro.srv.uaasadmin.a r2 = ChangeBindService.c(this.c);
            QueryAccountClaimReq r3 = new QueryAccountClaimReq.Builder().claim_no(this.b).lang(SystemUtils.f()).sms_code(this.a).ts(r1).nonce(r0).build();
            Intrinsics.checkNotNullExpressionValue(r3, "Builder()\n              …\n                .build()");
            com.yy.hiyo.proto.i0 r4 = com.yy.hiyo.proto.j0.a.a(r2.c(r3), false, null, 0, 6, null).e();
            if ((r4 instanceof com.yy.hiyo.proto.r0) == false) goto L7;
            Runnable r5 = new l(this.d, r4);
        L5:
            com.yy.base.taskexecutor.u.X(r5, 0);
            return;
        L7:
            if ((r4 instanceof com.yy.hiyo.proto.g) == false) goto L10;
            r5 = new m(this.f, r4);
            goto L5
        }
    }

    @SourceDebugExtension
    public static final class l implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ com.yy.hiyo.proto.i0 b;

        public l(Function1 r1, com.yy.hiyo.proto.i0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1 r0 = this.a;
            Object r1 = ((com.yy.hiyo.proto.r0) this.b).f();
            Intrinsics.e(r1);
            r0.invoke(r1);
        }
    }

    @SourceDebugExtension
    public static final class m implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ com.yy.hiyo.proto.i0 b;

        public m(Function1 r1, com.yy.hiyo.proto.i0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1 r0 = this.a;
            ErrCode r1 = ErrCode.fromValue((int) ((com.yy.hiyo.proto.g) this.b).a());
            Intrinsics.checkNotNullExpressionValue(r1, "fromValue(result.code.toInt())");
            r0.invoke(r1);
        }
    }

    public static final class n implements com.yy.appbase.service.oos.b {
        final /* synthetic */ String a;
        final /* synthetic */ Ref$ObjectRef<String> b;
        final /* synthetic */ CountDownLatch c;
        final /* synthetic */ UploadParam d;

        n(String r1, Ref$ObjectRef<String> r2, CountDownLatch r3, UploadParam r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            com.yy.base.logger.m.c("ChangeBindService", "uploadFileSync onFailure, " + this.a + ", code " + r3 + ", " + com.yy.hiyo.login.changebind.m.a(this.d), r4, new Object[0]);
            this.c.countDown();
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5, types: [T] */
        /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v8 */
        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r5) {
            StringBuilder r0 = new StringBuilder();
            r0.append("uploadFileSync onSuccess, ");
            r0.append(this.a);
            r0.append(", url ");
            ?? r1 = 0;
            if (r5 == null) goto L5;
            String r2 = r5.mUrl;
        L6:
            r0.append(r2);
            com.yy.base.logger.m.l("ChangeBindService", r0.toString(), new Object[0]);
            Ref$ObjectRef<String> r3 = this.b;
            if (r5 == null) goto L9;
            r1 = r5.mUrl;
        L9:
            if (r1 != 0) goto L11;
            r1 = "";
        L11:
            r3.element = r1;
            this.c.countDown();
            return;
        L5:
            r2 = null;
            goto L6
        }
    }

    public ChangeBindService() {
        com.yy.hiyo.proto.p0.a r0 = com.yy.hiyo.proto.p0.a;
        Object r1 = net.ihago.ymicro.srv.uaasadmin.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.a = (net.ihago.ymicro.srv.uaasadmin.a) ((com.yy.hiyo.proto.l) r1);
        this.b = LoginRequestManager.P();
        this.c = new ChangeBindData();
    }

    public static final /* synthetic */ String b(ChangeBindService r0, String r1) {
        return r0.e(r1);
    }

    public static final /* synthetic */ net.ihago.ymicro.srv.uaasadmin.a c(ChangeBindService r0) {
        return r0.a;
    }

    public static final /* synthetic */ String d(ChangeBindService r0, String r1, UploadParam r2) {
        return r0.h(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    private final String e(String r10) {
        com.yy.base.logger.m.l("ChangeBindService", "compressImageSync path: " + r10, new Object[0]);
        if (r10.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return r10;
    L8:
        long r4 = System.currentTimeMillis();
        Ref$ObjectRef r1 = new Ref$ObjectRef();
        r1.element = r10;
        CountDownLatch r6 = new CountDownLatch(1);
        Luban.q(com.yy.base.g.b).p(r10).l(50).s(w1.b0(com.yy.base.g.b, "").getPath()).r(new c(r1, r6)).m();
        r6.await(5, TimeUnit.SECONDS);
        com.yy.base.logger.m.l("ChangeBindService", "compressImageSync end: " + (System.currentTimeMillis() - r4) + " ms, from: " + r10 + ", to: " + ((String) r1.element), new Object[0]);
        return (String) r1.element;
    L5:
        r0 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    private final String h(String r7, UploadParam r8) {
        boolean r1 = false;
        com.yy.base.logger.m.l("ChangeBindService", "uploadFileSync " + r7 + ", " + com.yy.hiyo.login.changebind.m.a(r8), new Object[0]);
        if (r7.length() != 0) goto L6;
        r1 = true;
    L6:
        if (r1 == false) goto L8;
        return "";
    L8:
        Ref$ObjectRef r2 = new Ref$ObjectRef();
        r2.element = "";
        CountDownLatch r0 = new CountDownLatch(1);
        ((com.yy.appbase.service.y) ServiceManagerProxy.getService(com.yy.appbase.service.y.class)).S5(r8.file_path, r7, new AliTokenInfo.Builder().access_key_id(r8.access_key_id).access_key_secret(r8.access_key_secret).security_token(r8.security_token).endpoint(r8.endpoint).blob_prefix(r8.blob_prefix).bucket(r8.bucket).cdn_access_domain(r8.cdn_access_domain).build(), new n(r7, r2, r0, r8));
        r0.await(15, TimeUnit.SECONDS);
        return (String) r2.element;
    }

    @Override // com.yy.hiyo.login.changebind.w
    public void JL(@NotNull String r3, @NotNull Function2<? super String, ? super String, Unit> r4, @NotNull Function1<? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "workId");
        Intrinsics.checkNotNullParameter(r4, "onSuccess");
        Intrinsics.checkNotNullParameter(r5, "onError");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new h(r3, this, r4, r5), 0, r0.a());
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return f();
    }

    @Override // com.yy.hiyo.login.changebind.w
    public void SH(@NotNull String r9, @NotNull String r10, @NotNull Function1<? super QueryAccountClaimResp, Unit> r11, @NotNull Function1<? super ErrCode, Unit> r12) {
        Intrinsics.checkNotNullParameter(r9, "workId");
        Intrinsics.checkNotNullParameter(r10, "smsCode");
        Intrinsics.checkNotNullParameter(r11, "onSuccess");
        Intrinsics.checkNotNullParameter(r12, "onError");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new k(r10, r9, this, r11, r12), 0, r0.a());
    }

    @Override // com.yy.hiyo.login.changebind.w
    public void bN(@NotNull final String r15, @NotNull final String r16, @NotNull final String r17, @NotNull String r18, @NotNull final Function0<Unit> r19, @NotNull final Function1<? super String, Unit> r20) {
        Intrinsics.checkNotNullParameter(r15, "opType");
        Intrinsics.checkNotNullParameter(r16, "phone");
        Intrinsics.checkNotNullParameter(r17, "countryCode");
        Intrinsics.checkNotNullParameter(r18, "riskToken");
        Intrinsics.checkNotNullParameter(r19, "onSuccess");
        Intrinsics.checkNotNullParameter(r20, "onError");
        com.yy.base.logger.m.l("ChangeBindService", "sendSmsCode phone " + r16 + ", country " + r17 + ", riskToken " + r18, new Object[0]);
        com.yy.hiyo.login.phone.j.e();
        this.b.d0(r16, r17, "", r18, r15, new ChangeBindService$sendSmsCode$1(r19, r20, this, r15, r16, r17));
    }

    @Override // com.yy.hiyo.login.changebind.w
    public void dp(@NotNull z0 r3, @NotNull Function1<? super String, Unit> r4, @NotNull Function1<? super ErrCode, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.checkNotNullParameter(r4, "onSuccess");
        Intrinsics.checkNotNullParameter(r5, "onError");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new d(r3, this, r5, r4), 0, r0.a());
    }

    @NotNull
    public ChangeBindData f() {
        return this.c;
    }

    @Override // com.yy.hiyo.login.changebind.w
    public void gp(boolean r3, @NotNull String r4, @NotNull Function1<? super AccountStatus, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "vid");
        Intrinsics.checkNotNullParameter(r5, "next");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new a(r4, r3, this, r5), 0, r0.a());
    }
}
