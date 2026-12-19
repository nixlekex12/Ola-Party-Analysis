package com.yy.report.controller;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.ui.dialog.x;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ca;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.util.c0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.proto.GlobalBanInterface;
import com.yy.report.ui.dialog.f0;
import com.yy.report.ui.dialog.p0;
import com.yy.report.ui.dialog.t0;
import com.yy.webservice.WebEnvSettings;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class BannedService implements com.yy.hiyo.report.base.a, t {

    @NotNull
    public static final a h = null;

    @NotNull
    private final kotlin.j a;
    private long b;

    @Nullable
    private GlobalBanInterface.b c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final Function0<Unit> f;

    @NotNull
    private final kotlin.j g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ BannedService a;
        final /* synthetic */ List<com.yy.hiyo.report.base.f> b;

        b(BannedService r1, List<com.yy.hiyo.report.base.f> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (r3 != null) goto L5;
        L8:
            boolean r0 = true;
        L9:
            if (r0 == false) goto L12;
            com.yy.base.logger.m.l("BannedService", "showNextPunishDialog return onSuccess text is null", new Object[0]);
            return;
        L12:
            BannedService r5 = this.a;
            com.yy.hiyo.report.base.f r1 = (com.yy.hiyo.report.base.f) r.j0(this.b);
            Integer r2 = null;
            if (r1 == null) goto L15;
            Integer r6 = Integer.valueOf(r1.d());
        L16:
            BannedService.x(r5, r3, String.valueOf(r6));
            com.yy.report.hiido.a r7 = com.yy.report.hiido.a.a;
            com.yy.hiyo.report.base.f r8 = (com.yy.hiyo.report.base.f) r.j0(this.b);
            if (r8 == null) goto L19;
            r2 = Integer.valueOf(r8.d());
        L19:
            r7.f(String.valueOf(r2));
            return;
        L15:
            r6 = null;
            goto L16
        L5:
            if (r3.length() == 0) goto L8;
            r0 = false;
            goto L9
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ Function0<Unit> a;
        final /* synthetic */ String b;
        final /* synthetic */ BannedService c;

        c(Function0<Unit> r1, String r2, BannedService r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            b(r1.booleanValue(), r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            a();
        }

        public final void a() {
            Function0<Unit> r0 = this.a;
            if (r0 == null) goto L5;
            r0.invoke();
            return;
        L5:
            ToastUtils.r(this.b);
        }

        public void b(boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == false) goto L5;
            BannedService.C(this.c, this.b);
            return;
        L5:
            a();
        }
    }

    public static final class d implements com.yy.report.ui.callback.b {
        final /* synthetic */ BannedService a;

        d(BannedService r1) {
            this.a = r1;
        }

        @Override // com.yy.report.ui.callback.b
        public void a() {
            BannedService.h(this.a).a();
            this.a.Y();
            com.yy.report.hiido.a.a.k();
        }

        @Override // com.yy.report.ui.callback.b
        public void c() {
            BannedService.h(this.a).a();
        }
    }

    public static final class e implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ BannedService a;

        e(BannedService r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            BannedService.h(this.a).a();
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            BannedService.h(this.a).a();
            BannedService.y(this.a);
        }
    }

    public static final class f implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ BannedService a;

        f(BannedService r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            BannedService.h(this.a).a();
            if (BannedService.i(this.a) == null) goto L6;
            BannedService r4 = this.a;
            GlobalBanInterface.b r5 = BannedService.i(r4);
            Intrinsics.e(r5);
            BannedService.z(r4, r5.b);
            return;
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            BannedService.h(this.a).a();
            BannedService.A(this.a);
        }
    }

    public static final class g implements com.yy.report.ui.callback.a {
        final /* synthetic */ BannedService a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ int d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;

        g(BannedService r1, String r2, long r3, int r5, String r6, String r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // com.yy.report.ui.callback.a
        public void a() {
            BannedService.h(this.a).a();
            d1.x("key_sit_down_last_show_time", System.currentTimeMillis());
            com.yy.report.hiido.a.a.c(this.b, this.e, String.valueOf(this.c), this.f);
        }

        @Override // com.yy.report.ui.callback.a
        public void b() {
            BannedService.h(this.a).a();
            UnBannedDataModel.d(BannedService.n(this.a), this.b, this.c, this.d, null, 8, null);
            com.yy.report.hiido.a.a.a(this.b, this.e, String.valueOf(this.c), this.f);
        }

        @Override // com.yy.report.ui.callback.a
        public void c() {
            BannedService.h(this.a).a();
            com.yy.report.hiido.a.a.d(this.b, this.e, String.valueOf(this.c), this.f);
        }
    }

    public static final class h implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ BannedService a;
        final /* synthetic */ com.yy.hiyo.report.base.g b;

        h(BannedService r1, com.yy.hiyo.report.base.g r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 != null) goto L5;
        L8:
            boolean r0 = true;
        L9:
            if (r0 == false) goto L12;
            com.yy.base.logger.m.l("BannedService", "showBanRuleDialog return onSuccess text is null", new Object[0]);
            return;
        L12:
            BannedService.v(this.a, r2);
            com.yy.report.hiido.a r4 = com.yy.report.hiido.a.a;
            com.yy.hiyo.report.base.f r5 = (com.yy.hiyo.report.base.f) r.j0(this.b.a());
            if (r5 == null) goto L15;
            Integer r6 = Integer.valueOf(r5.d());
        L16:
            r4.f(String.valueOf(r6));
            return;
        L15:
            r6 = null;
            goto L16
        L5:
            if (r2.length() == 0) goto L8;
            r0 = false;
            goto L9
        }
    }

    public static final class i implements com.yy.report.ui.callback.b {
        final /* synthetic */ BannedService a;

        i(BannedService r1) {
            this.a = r1;
        }

        @Override // com.yy.report.ui.callback.b
        public void a() {
            BannedService.h(this.a).a();
        }

        @Override // com.yy.report.ui.callback.b
        public void c() {
            BannedService.h(this.a).a();
        }
    }

    public static final class j implements com.yy.report.ui.callback.b {
        final /* synthetic */ BannedService a;
        final /* synthetic */ String b;

        j(BannedService r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.report.ui.callback.b
        public void a() {
            com.yy.report.hiido.a.a.e(this.b);
            BannedService.h(this.a).a();
        }

        @Override // com.yy.report.ui.callback.b
        public void c() {
            BannedService.h(this.a).a();
        }
    }

    public static final class k implements com.yy.report.ui.callback.b {
        final /* synthetic */ BannedService a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;

        k(BannedService r1, String r2, int r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.report.ui.callback.b
        public void a() {
            BannedService.h(this.a).a();
            int r0 = 30 - ((int) ((System.currentTimeMillis() - BannedService.f(this.a)) * 0.001d));
            if (r0 <= 0) goto L6;
            ToastUtils.n(BannedService.l(this.a), x0.l(R.string.tips_click_limit, new Object[]{Integer.valueOf(r0)}));
            return;
        L6:
            BannedService.u(this.a, System.currentTimeMillis());
            BannedService.t(this.a, this.b, this.c);
            com.yy.report.hiido.a.a.j(this.b, this.d);
        }

        @Override // com.yy.report.ui.callback.b
        public void c() {
            BannedService.h(this.a).a();
            com.yy.report.hiido.a.a.g();
        }
    }

    public static final class l implements com.yy.report.ui.callback.b {
        final /* synthetic */ BannedService a;

        l(BannedService r1) {
            this.a = r1;
        }

        @Override // com.yy.report.ui.callback.b
        public void a() {
            BannedService.h(this.a).a();
        }

        @Override // com.yy.report.ui.callback.b
        public void c() {
            BannedService.h(this.a).a();
        }
    }

    public static final class m implements com.yy.report.ui.callback.b {
        final /* synthetic */ BannedService a;

        m(BannedService r1) {
            this.a = r1;
        }

        @Override // com.yy.report.ui.callback.b
        public void a() {
            BannedService.h(this.a).a();
            BannedService r0 = this.a;
            String r1 = UriProvider.w1();
            Intrinsics.checkNotNullExpressionValue(r1, "getVipUnBannedUrl()");
            BannedService.q(r0, r1);
            com.yy.report.hiido.a.a.n();
        }

        @Override // com.yy.report.ui.callback.b
        public void c() {
            BannedService.h(this.a).a();
        }
    }

    public static final class n implements com.yy.report.ui.callback.b {
        final /* synthetic */ BannedService a;

        n(BannedService r1) {
            this.a = r1;
        }

        @Override // com.yy.report.ui.callback.b
        public void a() {
            BannedService.h(this.a).a();
        }

        @Override // com.yy.report.ui.callback.b
        public void c() {
            BannedService.h(this.a).a();
        }
    }

    @SourceDebugExtension
    public static final class o implements x {
        o() {
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            ((i0) ServiceManagerProxy.getService(i0.class)).nO(UriProvider.x1());
            com.yy.report.hiido.a.a.q();
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            com.yy.report.hiido.a.a.p();
        }
    }

    static {
        h = new a(null);
    }

    public BannedService() {
        this.a = kotlin.k.b(BannedService$model$2.INSTANCE);
        this.d = kotlin.k.b(new BannedService$dialogLinkManager$2(this));
        this.f = new BannedService$unbannedDialogTimeRunnable$1(this);
        this.g = kotlin.k.b(BannedService$mContext$2.INSTANCE);
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.framework.core.e.r, this);
    }

    public static final /* synthetic */ void A(BannedService r0) {
        r0.n0();
    }

    public static final /* synthetic */ void C(BannedService r0, String r1) {
        r0.q0(r1);
    }

    private final void D(List<PunishType> r5) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return;
    L11:
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r3 instanceof q2) == false) goto L14;
        boolean r4 = ((q2) r3).a().q1;
    L16:
        if (r4 == true) goto L19;
        com.yy.base.logger.m.l("BannedService", "showNextPunishDialog return  bannedWarningDialogSwitch " + r4, new Object[0]);
        return;
    L19:
        UnBannedDataModel r6 = K();
        Intrinsics.e(r5);
        if (r6.p(r5) == false) goto L22;
        d0();
        return;
    L22:
        List<com.yy.hiyo.report.base.f> r7 = K().m(r5);
        if (r7 != null) goto L25;
    L28:
        if (r0 == false) goto L31;
        com.yy.base.logger.m.l("BannedService", "showNextPunishDialog isShowPunishDialog is  null", new Object[0]);
        return;
    L31:
        List<com.yy.hiyo.report.base.f> r1 = K().h();
        UnBannedDataModel r8 = K();
        Intrinsics.e(r7);
        r8.i(r7, r1, null, new b(this, r7));
        return;
    L25:
        if (r7.isEmpty() == true) goto L28;
        r0 = false;
        goto L28
    L14:
        r4 = false;
        goto L16
    L5:
        if (r5.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    private static final void E(BannedService r1, PunishType[] r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$type");
        r1.D(kotlin.collections.j.l0(r2));
    }

    private final com.yy.framework.core.ui.dialog.frame.h H() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.d.getValue();
    }

    private final Context J() {
        return (Context) this.g.getValue();
    }

    private final UnBannedDataModel K() {
        return (UnBannedDataModel) this.a.getValue();
    }

    private static final void N(BannedService r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ArrayList r0 = new ArrayList();
        r0.add(PunishType.PT_BAN_USER_LOGIN);
        r0.add(PunishType.PT_BAN_DEV);
        r2.D(r0);
    }

    private final void O(GlobalBanInterface.b r14) {
        if (r14 != null) goto L6;
        com.yy.base.logger.m.l("BannedService", "openUnBannedDialog return fastUnsealInfo == null", new Object[0]);
        return;
    L6:
        SpannableStringBuilder r2 = new SpannableStringBuilder(x0.l(R.string.tips_banned_reason, new Object[]{"{{img}}", Long.valueOf(r14.c)}));
        Drawable r15 = x0.e(R.drawable.icon_integrate);
        Intrinsics.checkNotNullExpressionValue(r15, "getDrawable(R.drawable.icon_integrate)");
        float r4 = 15;
        r15.setBounds(0, 0, w0.d(r4), w0.d(r4));
        String r7 = r2.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "spannableString.toString()");
        int r5 = kotlin.text.h.h0(r7, "{{img}}", 0, false, 6, null);
        if (r5 >= 0) goto L10;
        com.yy.base.logger.m.l("BannedService", "openUnBannedDialog return", new Object[0]);
        return;
    L10:
        r2.setSpan(new com.yy.weight.span.h(r15, 2, 0.0f), r5, r5 + 7, 1);
        Context r0 = J();
        Intrinsics.checkNotNullExpressionValue(r0, "mContext");
        String r1 = x0.k(R.string.tips_banned_title);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_banned_title)");
        H().x(new t0.a(r0, r2, r1, new d(this)).o());
        com.yy.report.hiido.a.a.l();
    }

    private static final void R(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void S(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void T(String r4) {
        v.r().j(com.yy.appbase.a.u, 1);
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r4;
        ((h0) ServiceManagerProxy.getService(h0.class)).loadUrl(r0);
    }

    private final void W(long r4) {
        if (r4 > 0) goto L5;
        return;
    L5:
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).l3(r4, new BannedService$reqBlack$1(this), new BannedService$reqBlack$2(this));
    }

    private final void X(String r3, int r4) {
        h0();
        K().s(r3, r4, new e(this));
    }

    private final void Z(long r12, int r14, String r15, String r16, String r17, String r18, String r19) {
        if (r12 > 0) goto L5;
        return;
    L5:
        if (r15.length() != 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == true) goto L13;
        Context r1 = J();
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        com.yy.report.ui.dialog.d r2 = new com.yy.report.ui.dialog.d.a(r1, r17, r16, new g(this, r15, r12, r14, r18, r19)).o();
        H().x(r2);
        c0.a.a(1000);
        com.yy.report.hiido.a.a.b(r15, r18, String.valueOf(r12), r19);
        return;
    L13:
        return;
    L7:
        r0 = false;
        goto L8
    }

    public static /* synthetic */ void b(BannedService r0, PunishType[] r1) {
        E(r0, r1);
    }

    public static /* synthetic */ void c(Function0 r0) {
        S(r0);
    }

    public static /* synthetic */ void d(Function0 r0) {
        R(r0);
    }

    private final void d0() {
        com.yy.hiyo.report.base.g r0 = K().l();
        if (r0 == null) goto L6;
        K().i(r.X0(r0.a()), null, r0.b(), new h(this, r0));
        return;
    }

    public static /* synthetic */ void e(BannedService r0) {
        N(r0);
    }

    public static final /* synthetic */ long f(BannedService r2) {
        return r2.b;
    }

    private final void g0(String r9) {
        if (H().m() == false) goto L5;
        return;
    L5:
        Context r2 = J();
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        String r3 = x0.k(R.string.tips_unban_rule_dialog_title);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(\n            R…e_dialog_title,\n        )");
        String r4 = x0.k(R.string.tips_unban_rule_dialog_btn);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(\n            R…ule_dialog_btn,\n        )");
        com.yy.report.ui.dialog.g r10 = new com.yy.report.ui.dialog.g.a(r2, r3, r4, r9, ca.b.b(), new i(this)).m();
        H().x(r10);
        K().g();
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h h(BannedService r0) {
        return r0.H();
    }

    private final void h0() {
        m0 r0 = new m0();
        H().x(r0);
    }

    public static final /* synthetic */ GlobalBanInterface.b i(BannedService r0) {
        return r0.c;
    }

    private final void i0(String r9, String r10) {
        if (H().m() == false) goto L5;
        return;
    L5:
        Context r2 = J();
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        String r3 = x0.k(R.string.tips_banned_finish);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(\n            R…_banned_finish,\n        )");
        String r4 = x0.k(R.string.tips_banned_finish_btn);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(\n            R…ned_finish_btn,\n        )");
        com.yy.report.ui.dialog.k r11 = new com.yy.report.ui.dialog.k.a(r2, r3, r4, r9, 5, new j(this, r10)).n();
        H().x(r11);
        K().f();
    }

    private final void k0(int r4, String r5, String r6, String r7) {
        boolean r1 = true;
        if (r6.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
    L15:
        com.yy.base.logger.m.l("BannedService", "showSitDownBannedDialog return,msg " + r6 + " cid" + r5, new Object[0]);
        return;
    L8:
        if (r5.length() == 0) goto L11;
        r1 = false;
    L11:
        if (r1 == true) goto L15;
        Context r2 = J();
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        H().x(new f0.a(r2, r6, new k(this, r5, r4, r7)).o());
        com.yy.report.hiido.a.a.h(r5, r7);
        return;
    L5:
        r0 = false;
        goto L6
    }

    public static final /* synthetic */ Context l(BannedService r0) {
        return r0.J();
    }

    private final void l0() {
        Context r1 = J();
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        com.yy.report.ui.dialog.i0 r0 = new com.yy.report.ui.dialog.i0.a(r1, new l(this)).n();
        H().x(r0);
        com.yy.report.hiido.a.a.i();
    }

    private final void m0(long r12) {
        SpannableStringBuilder r1 = new SpannableStringBuilder(x0.l(R.string.tips_unbanned_fail, new Object[]{"{{img}}", Long.valueOf(r12)}));
        Drawable r13 = x0.e(R.drawable.icon_integrate);
        Intrinsics.checkNotNullExpressionValue(r13, "getDrawable(R.drawable.icon_integrate)");
        float r2 = 15;
        r13.setBounds(0, 0, w0.d(r2), w0.d(r2));
        String r5 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r5, "spannableString.toString()");
        int r3 = kotlin.text.h.h0(r5, "{{img}}", 0, false, 6, null);
        if (r3 >= 0) goto L6;
        com.yy.base.logger.m.l("BannedService", "showUnBannedFailDialog return", new Object[0]);
        return;
    L6:
        r1.setSpan(new com.yy.weight.span.h(r13, 2, 0.0f), r3, r3 + 7, 1);
        Context r14 = J();
        Intrinsics.checkNotNullExpressionValue(r14, "mContext");
        String r0 = x0.k(R.string.tips_unbanned_fail_title);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.tips_unbanned_fail_title)");
        H().x(new com.yy.report.ui.dialog.m0.a(r14, r1, r0, new m(this)).o());
        com.yy.report.hiido.a.a.m();
    }

    public static final /* synthetic */ UnBannedDataModel n(BannedService r0) {
        return r0.K();
    }

    private final void n0() {
        Object[] r0 = new Object[1];
        GlobalBanInterface.b r1 = this.c;
        if (r1 == null) goto L5;
        long r2 = r1.e;
    L6:
        r0[0] = Long.valueOf(r2);
        String r3 = x0.l(R.string.tips_unbanned_success, r0);
        Context r4 = J();
        Intrinsics.checkNotNullExpressionValue(r4, "mContext");
        Intrinsics.checkNotNullExpressionValue(r3, "text");
        String r5 = x0.k(R.string.tips_unbanned_success_title);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_unbanned_success_title)");
        p0 r6 = new p0.a(r4, r3, r5, new n(this)).n();
        H().x(r6);
        com.yy.report.hiido.a.a.o();
        return;
    L5:
        r2 = 0;
        goto L6
    }

    public static final /* synthetic */ void p(BannedService r0, GlobalBanInterface.b r1) {
        r0.O(r1);
    }

    public static final /* synthetic */ void q(BannedService r0, String r1) {
        r0.T(r1);
    }

    private final void q0(String r4) {
        if (H().m() == false) goto L5;
        return;
    L5:
        e0 r0 = new e0();
        r0.q(r4 + '\n' + x0.k(R.string.tips_vip_unban_desc));
        String r5 = x0.k(R.string.tips_vip_unban_cancel);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_vip_unban_cancel)");
        r0.o(r5);
        String r6 = x0.k(R.string.tips_vip_unban_confirm);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_vip_unban_confirm)");
        r0.s(r6);
        r0.n(new o());
        H().x(r0);
        com.yy.report.hiido.a.a.r();
    }

    public static final /* synthetic */ void s(BannedService r0, long r1) {
        r0.W(r1);
    }

    public static final /* synthetic */ void t(BannedService r0, String r1, int r2) {
        r0.X(r1, r2);
    }

    public static final /* synthetic */ void u(BannedService r0, long r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void v(BannedService r0, String r1) {
        r0.g0(r1);
    }

    public static final /* synthetic */ void x(BannedService r0, String r1, String r2) {
        r0.i0(r1, r2);
    }

    public static final /* synthetic */ void y(BannedService r0) {
        r0.l0();
    }

    public static final /* synthetic */ void z(BannedService r0, long r1) {
        r0.m0(r1);
    }

    @Override // com.yy.hiyo.report.base.a
    public void Ez(@NotNull final com.yy.hiyo.report.base.j r8, final long r9, final int r11) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        com.yy.weight.extensions.k.w(this, new BannedService$showReportSuccessDialog$1(this, r9, r8, r11));
    }

    @Override // com.yy.hiyo.report.base.a
    public void ME(@NotNull String r3, @Nullable Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "reason");
        if (H().m() == false) goto L5;
        return;
    L5:
        K().o(new c(r4, r3, this));
    }

    @Override // com.yy.hiyo.report.base.a
    public void Vy(long r2, int r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "nick");
        Intrinsics.checkNotNullParameter(r7, "avatar");
        Intrinsics.checkNotNullParameter(r8, "gid");
        Intrinsics.checkNotNullParameter(r9, "role");
        Z(r2, r4, r5, r6, r7, r8, r9);
    }

    public final void Y() {
        h0();
        UnBannedDataModel r0 = K();
        GlobalBanInterface.b r1 = this.c;
        if (r1 == null) goto L5;
        String r2 = r1.d;
    L6:
        if (r2 != null) goto L8;
        r2 = "";
    L8:
        r0.t(r2, new f(this));
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.report.base.a
    public void dL(@NotNull GlobalBanInterface.b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        this.c = r5;
        h0();
        final Function0<Unit> r6 = this.f;
        u.Z(new com.yy.report.controller.d(r6));
        int r7 = ((int) (Math.random() * ((double) 5))) + 10;
        final Function0<Unit> r0 = this.f;
        u.X(new com.yy.report.controller.e(r0), r7 * 1000);
    }

    @Override // com.yy.hiyo.report.base.a
    public void gh(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "curPunish");
        Intrinsics.checkNotNullParameter(r3, "nextPunish");
        K().v(r2, r3);
    }

    @Override // com.yy.hiyo.report.base.a
    public boolean mB() {
        ArrayList r0 = new ArrayList();
        r0.add(PunishType.PT_DEV_SIT_DOWN);
        r0.add(PunishType.PT_SIT_DOWN);
        r0.add(PunishType.PT_BAN_USER_FREE_SIT_DOWN);
        r0.add(PunishType.PT_BAN_DEV_FREE_SIT_DOWN);
        List<com.yy.hiyo.report.base.f> r1 = K().n(r0);
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L10:
        return !r2;
    L5:
        if (r1.isEmpty() == true) goto L8;
        r2 = false;
        goto L10
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        u.r(new com.yy.report.controller.c(this), 8000);
        return;
    L10:
        if (r5 != null) goto L12;
    L14:
        r0 = false;
    L15:
        if (r0 == false) goto L19;
        K().e();
        return;
    L19:
        return;
    L12:
        if (r5.a != com.yy.framework.core.e.r) goto L14;
    L5:
        if (r5.a != com.yy.framework.core.e.q) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.report.base.a
    public void om(@NotNull final PunishType... r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        u.q(new com.yy.report.controller.b(this, r2));
    }

    @Override // com.yy.hiyo.report.base.a
    public void rv(@NotNull com.yy.hiyo.report.base.g r2) {
        Intrinsics.checkNotNullParameter(r2, "unbanBean");
        K().x(r2);
    }

    @Override // com.yy.hiyo.report.base.a
    public void tb(int r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r5, "gid");
        k0(r2, r3, r4, r5);
    }
}
