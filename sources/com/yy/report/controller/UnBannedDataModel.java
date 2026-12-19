package com.yy.report.controller;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.im.base.t;
import com.yy.hiyo.proto.j0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.AcceptFreeSitdownApplyReq;
import net.ihago.channel.srv.mgr.FreeSitdownApplyReq;
import net.ihago.inform.srv.mgr.EUnsealType;
import net.ihago.inform.srv.mgr.GetPunishTypeTextReq;
import net.ihago.inform.srv.mgr.GetUnsealScoreReq;
import net.ihago.inform.srv.mgr.PunishItem;
import net.ihago.inform.srv.mgr.PunishType;
import net.ihago.inform.srv.mgr.UnsealAbuseUserReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class UnBannedDataModel {

    @NotNull
    public static final a f = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private List<com.yy.hiyo.report.base.f> c;

    @Nullable
    private List<com.yy.hiyo.report.base.f> d;

    @Nullable
    private com.yy.hiyo.report.base.g e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public UnBannedDataModel() {
        this.a = kotlin.k.b(UnBannedDataModel$rpcService$2.INSTANCE);
        this.b = kotlin.k.b(UnBannedDataModel$rpcChannelService$2.INSTANCE);
        String r0 = com.yy.appbase.account.a.a().getString("key_cur_unban_type", "");
        if (CommonExtensionsKt.k(r0) == false) goto L6;
        this.e = (com.yy.hiyo.report.base.g) com.yy.base.utils.json.a.j(r0, com.yy.hiyo.report.base.g.class);
        return;
    }

    public static /* synthetic */ void a(UnBannedDataModel r0, String r1, String r2) {
        w(r0, r1, r2);
    }

    public static /* synthetic */ void b(UnBannedDataModel r0, com.yy.hiyo.report.base.g r1) {
        y(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(UnBannedDataModel r6, String r7, long r8, int r10, com.yy.appbase.callback.b r11, int r12, Object r13) {
        if ((r12 & 8) == 0) goto L5;
        r11 = null;
    L5:
        r6.c(r7, r8, r10, r11);
    }

    private final net.ihago.channel.srv.mgr.a j() {
        return (net.ihago.channel.srv.mgr.a) this.b.getValue();
    }

    private final net.ihago.inform.srv.mgr.a k() {
        return (net.ihago.inform.srv.mgr.a) this.a.getValue();
    }

    private final List<com.yy.hiyo.report.base.f> q(String r2) {
        if (CommonExtensionsKt.k(r2) == false) goto L7;
        return com.yy.base.utils.json.a.i(r2, com.yy.hiyo.report.base.f.class);
    L7:
        return new ArrayList();
    }

    private final void r(com.yy.hiyo.report.base.g r4) {
        if (this.d != null) goto L5;
        u();
    L5:
        ArrayList r0 = new ArrayList();
        List<com.yy.hiyo.report.base.f> r1 = this.d;
        Intrinsics.e(r1);
        r0.addAll(r1);
        Iterator<T> r5 = r4.a().iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        final com.yy.hiyo.report.base.f r2 = (com.yy.hiyo.report.base.f) r5.next();
        r.H(r0, new UnBannedDataModel$removeAbusePunish$1$1(r2));
        goto L7
    L9:
        this.d = r0;
        com.yy.appbase.account.a.a().putString("key_cur_punish_dialog", com.yy.base.utils.json.a.o(this.d));
    }

    private final void u() {
        this.d = q(com.yy.appbase.account.a.a().getString("key_cur_punish_dialog", ""));
        this.c = q(com.yy.appbase.account.a.a().getString("key_next_punish_dialog", ""));
    }

    private static final void w(UnBannedDataModel r3, String r4, String r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$curPunishStr");
        Intrinsics.checkNotNullParameter(r5, "$nextPunishStr");
        List<com.yy.hiyo.report.base.f> r0 = r3.q(r4);
        com.yy.appbase.account.a.a().putString("key_cur_punish_dialog", r4);
        com.yy.appbase.account.a.a().putString("key_next_punish_dialog", r5);
        r3.d = r0;
        r3.c = r3.q(r5);
    }

    private static final void y(UnBannedDataModel r1, com.yy.hiyo.report.base.g r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$unbanBean");
        r1.r(r2);
        r1.e = r2;
        com.yy.appbase.account.a.a().putString("key_cur_unban_type", com.yy.base.utils.json.a.o(r2));
    }

    public final void c(@NotNull String r3, long r4, int r6, @Nullable final com.yy.appbase.callback.b<Boolean> r7) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        j().a(new AcceptFreeSitdownApplyReq(r3, Long.valueOf(r4), Integer.valueOf(r6))).a().a(new UnBannedDataModel$acceptFreeSitDown$1(r7)).a(new UnBannedDataModel$acceptFreeSitDown$2(r7));
    }

    public final void e() {
        this.d = null;
        this.c = null;
    }

    public final void f() {
        com.yy.appbase.account.a.a().putString("key_next_punish_dialog", "");
        com.yy.appbase.account.a.a().putString("key_cur_punish_dialog", "");
        List<com.yy.hiyo.report.base.f> r0 = this.d;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        List<com.yy.hiyo.report.base.f> r1 = this.c;
        if (r1 == null) goto L9;
        r1.clear();
        return;
    }

    public final void g() {
        com.yy.appbase.account.a.a().putString("key_cur_unban_type", "");
        this.e = null;
    }

    @Nullable
    public final List<com.yy.hiyo.report.base.f> h() {
        if (this.c != null) goto L6;
        u();
    L6:
        return this.c;
    }

    public final void i(@NotNull List<com.yy.hiyo.report.base.f> r10, @Nullable List<com.yy.hiyo.report.base.f> r11, @Nullable List<String> r12, @NotNull final com.yy.appbase.callback.b<String> r13) {
        Intrinsics.checkNotNullParameter(r10, "curPunish");
        Intrinsics.checkNotNullParameter(r13, "callback");
        GetPunishTypeTextReq.Builder r0 = new GetPunishTypeTextReq.Builder();
        ArrayList r1 = new ArrayList(r.w(r10, 10));
        Iterator<T> r14 = r10.iterator();
    L4:
        if (r14.hasNext() == false) goto L6;
        com.yy.hiyo.report.base.f r3 = (com.yy.hiyo.report.base.f) r14.next();
        r1.add(new PunishItem(Integer.valueOf(r3.d()), Long.valueOf(r3.a()), Long.valueOf(r3.b()), Integer.valueOf(r3.c())));
        goto L4
    L6:
        GetPunishTypeTextReq.Builder r15 = r0.cur_punish(r1);
        if (r11 == null) goto L12;
        List<PunishItem> r2 = new ArrayList(r.w(r11, 10));
        Iterator<T> r16 = r11.iterator();
    L10:
        if (r16.hasNext() == false) goto L13;
        com.yy.hiyo.report.base.f r4 = (com.yy.hiyo.report.base.f) r16.next();
        r2.add(new PunishItem(Integer.valueOf(r4.d()), Long.valueOf(r4.a()), Long.valueOf(r4.b()), Integer.valueOf(r4.c())));
    L13:
        if (r2 != null) goto L15;
        r2 = r.m();
    L15:
        GetPunishTypeTextReq.Builder r17 = r15.next_punish(r2);
        if (r12 != null) goto L18;
        r12 = r.m();
    L18:
        GetPunishTypeTextReq r18 = r17.serial(r12).build();
        net.ihago.inform.srv.mgr.a r19 = k();
        Intrinsics.checkNotNullExpressionValue(r18, HiAnalyticsConstant.Direction.REQUEST);
        r19.b(r18).a().a(new UnBannedDataModel$getPunishTypeText$1(r13)).a(new UnBannedDataModel$getPunishTypeText$2(r13));
        return;
    L12:
        r2 = null;
        goto L13
    }

    @Nullable
    public final com.yy.hiyo.report.base.g l() {
        return this.e;
    }

    @Nullable
    public final List<com.yy.hiyo.report.base.f> m(@NotNull List<PunishType> r9) {
        Intrinsics.checkNotNullParameter(r9, "punishFromType");
        if (this.d != null) goto L5;
        u();
    L5:
        List<com.yy.hiyo.report.base.f> r0 = this.d;
        if (r0 != null) goto L8;
    L11:
        boolean r1 = true;
    L13:
        if (r1 == true) goto L35;
        Iterator<T> r10 = r9.iterator();
    L16:
        if (r10.hasNext() == false) goto L35;
        PunishType r2 = (PunishType) r10.next();
        List<com.yy.hiyo.report.base.f> r4 = this.d;
        if (r4 == null) goto L16;
        Iterator<T> r5 = r4.iterator();
    L21:
        if (r5.hasNext() == false) goto L28;
        Object r6 = r5.next();
        if (((com.yy.hiyo.report.base.f) r6).d() != r2.getValue()) goto L25;
        boolean r7 = true;
    L26:
        if (r7 == false) goto L21;
    L29:
        com.yy.hiyo.report.base.f r8 = (com.yy.hiyo.report.base.f) r6;
        if (r8 == null) goto L16;
        if ((r8.a() * ((long) 1000)) >= t.a()) goto L16;
        return this.d;
    L25:
        r7 = false;
        goto L26
    L28:
        r6 = null;
    L35:
        return null;
    L8:
        if (r0.isEmpty() == true) goto L11;
        r1 = false;
        goto L13
    }

    @Nullable
    public final List<com.yy.hiyo.report.base.f> n(@NotNull List<PunishType> r9) {
        Intrinsics.checkNotNullParameter(r9, "punishFromType");
        if (this.d != null) goto L5;
        u();
    L5:
        List<com.yy.hiyo.report.base.f> r0 = this.d;
        if (r0 != null) goto L8;
    L11:
        boolean r1 = true;
    L13:
        if (r1 == true) goto L35;
        Iterator<T> r10 = r9.iterator();
    L16:
        if (r10.hasNext() == false) goto L35;
        PunishType r2 = (PunishType) r10.next();
        List<com.yy.hiyo.report.base.f> r4 = this.d;
        if (r4 == null) goto L16;
        Iterator<T> r5 = r4.iterator();
    L21:
        if (r5.hasNext() == false) goto L28;
        Object r6 = r5.next();
        if (((com.yy.hiyo.report.base.f) r6).d() != r2.getValue()) goto L25;
        boolean r7 = true;
    L26:
        if (r7 == false) goto L21;
    L29:
        com.yy.hiyo.report.base.f r8 = (com.yy.hiyo.report.base.f) r6;
        if (r8 == null) goto L16;
        if ((r8.a() * ((long) 1000)) <= t.a()) goto L16;
        return this.d;
    L25:
        r7 = false;
        goto L26
    L28:
        r6 = null;
    L35:
        return null;
    L8:
        if (r0.isEmpty() == true) goto L11;
        r1 = false;
        goto L13
    }

    public final void o(@NotNull final com.yy.appbase.callback.b<Boolean> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetUnsealScoreReq r0 = new GetUnsealScoreReq.Builder().t(Integer.valueOf(EUnsealType.EUT_LIMIT.getValue())).build();
        net.ihago.inform.srv.mgr.a r1 = k();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.c(r0).a().a(new UnBannedDataModel$isVipUnban$1(r4)).a(new UnBannedDataModel$isVipUnban$2(r4));
    }

    public final boolean p(@NotNull List<PunishType> r8) {
        Intrinsics.checkNotNullParameter(r8, "punishFromType");
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L22;
        PunishType r0 = (PunishType) r9.next();
        com.yy.hiyo.report.base.g r2 = this.e;
        if (r2 == null) goto L4;
        List<com.yy.hiyo.report.base.f> r3 = r2.a();
        if (r3 == null) goto L4;
        Iterator<T> r4 = r3.iterator();
    L11:
        if (r4.hasNext() == false) goto L18;
        Object r5 = r4.next();
        if (((com.yy.hiyo.report.base.f) r5).d() != r0.getValue()) goto L15;
        boolean r6 = true;
    L16:
        if (r6 == false) goto L11;
    L20:
        if (((com.yy.hiyo.report.base.f) r5) == null) goto L4;
        return true;
    L15:
        r6 = false;
        goto L16
    L18:
        r5 = null;
        goto L20
    L22:
        return false;
    }

    public final void s(@NotNull String r3, int r4, @NotNull final com.yy.appbase.callback.b<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r5, "callback");
        j().b(new FreeSitdownApplyReq(r3, Integer.valueOf(r4))).a().a(new UnBannedDataModel$reqUnBannedSeat$1(r5)).a(new UnBannedDataModel$reqUnBannedSeat$2(r5));
    }

    public final void t(@NotNull String r12, @NotNull final com.yy.appbase.callback.b<Boolean> r13) {
        Intrinsics.checkNotNullParameter(r12, "token");
        Intrinsics.checkNotNullParameter(r13, "callback");
        final long r0 = com.yy.appbase.account.b.n();
        j0.a.a(k().d(new UnsealAbuseUserReq(r12)), false, null, 0, 6, null).a().a(new UnBannedDataModel$unsealAbuseUser$1(r0, r13)).a(new UnBannedDataModel$unsealAbuseUser$2(r0, r13));
    }

    public final void v(@NotNull final String r2, @NotNull final String r3) {
        Intrinsics.checkNotNullParameter(r2, "curPunishStr");
        Intrinsics.checkNotNullParameter(r3, "nextPunishStr");
        u.q(new k(this, r2, r3));
    }

    public final void x(@NotNull final com.yy.hiyo.report.base.g r2) {
        Intrinsics.checkNotNullParameter(r2, "unbanBean");
        u.q(new j(this, r2));
    }
}
