package com.yy.hiyo.channel.service.family.luckybag;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.e0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.f0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.proto.r;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import net.ihago.money.api.family.CoffersLuckyBagCreate;
import net.ihago.money.api.family.CoffersLuckyBagReduce;
import net.ihago.money.api.family.ECode;
import net.ihago.money.api.family.FamilyCallNotify;
import net.ihago.money.api.family.FamilyCallStart;
import net.ihago.money.api.family.FamilyPushMsg;
import net.ihago.money.api.family.GetConfRsp;
import net.ihago.money.api.family.GetHighContributorsRes;
import net.ihago.money.api.family.GetInfoByFidRsp;
import net.ihago.money.api.family.IsDividingRsp;
import net.ihago.money.api.family.IsPreparingRsp;
import net.ihago.money.api.family.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements f0, t {

    @NotNull
    private static final a m = null;

    @NotNull
    private final Map<String, androidx.lifecycle.t<List<Long>>> a;

    @NotNull
    private final com.yy.hiyo.channel.service.family.luckybag.a b;

    @NotNull
    private androidx.lifecycle.t<com.yy.hiyo.channel.base.bean.family.b> c;

    @NotNull
    private androidx.lifecycle.t<CoffersLuckyBagReduce> d;

    @NotNull
    private final androidx.lifecycle.t<com.yy.appbase.eventobserver.a<String>> f;

    @NotNull
    private final androidx.lifecycle.t<com.yy.appbase.eventobserver.a<FamilyCallStart>> g;

    @NotNull
    private final com.yy.appbase.safelivedata.a<com.yy.appbase.eventobserver.a<FamilyCallNotify>> h;

    @NotNull
    private final androidx.lifecycle.t<com.yy.appbase.eventobserver.a<Boolean>> i;

    @NotNull
    private final androidx.lifecycle.t<com.yy.appbase.eventobserver.a<Boolean>> j;

    @Nullable
    private String k;

    @NotNull
    private final C1701c l;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Function1<com.yy.hiyo.channel.base.bean.family.c, Unit> {
        final /* synthetic */ c a;
        final /* synthetic */ com.yy.hiyo.channel.base.bean.family.b b;
        final /* synthetic */ Function1<com.yy.hiyo.channel.base.bean.family.c, Unit> c;

        /* JADX WARN: Multi-variable type inference failed */
        b(c r1, com.yy.hiyo.channel.base.bean.family.b r2, Function1<? super com.yy.hiyo.channel.base.bean.family.c, Unit> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@NotNull com.yy.hiyo.channel.base.bean.family.c r9) {
            Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.RESPONSE);
            Long r0 = r9.a();
            long r1 = ECode.CODE_LUCKY_BAG_INVALID.getValue();
            if (r0 != null) goto L6;
        L8:
            long r2 = ECode.CODE_LUCKY_BAG_REPETITION.getValue();
            if (r0 != null) goto L12;
        L16:
            long r3 = ECode.CODE_OK.getValue();
            if (r0 != null) goto L20;
        L26:
            long r4 = ECode.CODE_LUCKY_BAG_RISK_LIMIT.getValue();
            if (r0 != null) goto L30;
        L32:
            Function1<com.yy.hiyo.channel.base.bean.family.c, Unit> r5 = this.c;
            if (r5 == null) goto L36;
            r5.invoke(r9);
            return;
        L36:
            return;
        L30:
            if (r0.longValue() != r4) goto L32;
            this.a.l9().n(null);
            c.p(this.a);
            goto L32
        L20:
            if (r0.longValue() != r3) goto L26;
            c.n(this.a, this.b.b());
            com.yy.hiyo.channel.base.bean.family.b r6 = this.a.l9().f();
            if (r6 == null) goto L25;
            r6.k(true);
        L25:
            this.a.l9().n(this.a.l9().f());
            goto L32
        L12:
            if (r0.longValue() != r2) goto L16;
            com.yy.hiyo.channel.base.bean.family.b r7 = this.a.l9().f();
            if (r7 == null) goto L32;
            r7.k(true);
            goto L32
        L6:
            if (r0.longValue() != r1) goto L8;
            this.a.l9().n(null);
            goto L32
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.yy.hiyo.channel.base.bean.family.c r1) {
            a(r1);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.family.luckybag.c$c, reason: collision with other inner class name */
    public static final class C1701c implements com.yy.hiyo.proto.callback.f<FamilyPushMsg> {
        final /* synthetic */ c a;

        C1701c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull FamilyPushMsg r9) {
            Intrinsics.checkNotNullParameter(r9, "notify");
            Integer r0 = r9.uri;
            int r1 = Uri.UriLuckyBagCreate.getValue();
            String r4 = null;
            boolean r5 = true;
            if (r0 != null) goto L6;
        L25:
            int r2 = Uri.UriLuckyBagReduce.getValue();
            if (r0 != null) goto L29;
        L45:
            int r3 = Uri.UriLuckyBagExhaust.getValue();
            if (r0 != null) goto L49;
        L52:
            int r6 = Uri.UriHighContributors.getValue();
            if (r0 != null) goto L56;
        L58:
            int r7 = Uri.UriFamilyUpgrade.getValue();
            if (r0 != null) goto L62;
        L72:
            int r8 = Uri.UriFamilyCall.getValue();
            if (r0 != null) goto L76;
        L78:
            int r10 = Uri.UriFamilyCallStart.getValue();
            if (r0 != null) goto L82;
        L84:
            int r11 = Uri.UriLuckyBagPrepare.getValue();
            if (r0 != null) goto L88;
        L91:
            int r12 = Uri.UriLuckyBagCanBeDivided.getValue();
            if (r0 != null) goto L95;
        L98:
            int r13 = Uri.UriCoffersTasksChange.getValue();
            if (r0 != null) goto L102;
            return;
        L102:
            if (r0.intValue() != r13) goto L113;
            androidx.lifecycle.t r14 = c.i(this.a);
            com.yy.appbase.eventobserver.a r15 = new com.yy.appbase.eventobserver.a(Boolean.TRUE);
        L97:
            r14.q(r15);
            return;
        L113:
            return;
        L95:
            if (r0.intValue() != r12) goto L98;
            r14 = c.h(this.a);
            r15 = new com.yy.appbase.eventobserver.a(Boolean.TRUE);
            goto L97
        L88:
            if (r0.intValue() != r11) goto L91;
            androidx.lifecycle.t<com.yy.hiyo.channel.base.bean.family.b> r16 = this.a.l9();
            com.yy.hiyo.channel.base.bean.family.b r17 = com.yy.hiyo.channel.base.bean.family.b.j.b(r9.coffersLuckyBagPrepare);
        L90:
            r16.n(r17);
            return;
        L82:
            if (r0.intValue() != r10) goto L84;
            androidx.lifecycle.t r18 = c.d(this.a);
            com.yy.appbase.eventobserver.a r19 = new com.yy.appbase.eventobserver.a(r9.startInfo);
        L71:
            r18.n(r19);
            return;
        L76:
            if (r0.intValue() != r8) goto L78;
            m.l("FamilyLuckyBagService", "Uri.UriFamilyCall: " + r9.callInfo.fid + ", " + r9.callInfo.new_effect_url + "，seqid:" + r9.header.seqid, new Object[0]);
            c.e(this.a).n(new com.yy.appbase.eventobserver.a(r9.callInfo));
            return;
        L62:
            if (r0.intValue() != r7) goto L72;
            String r20 = r9.upgradeInfo.fid;
            if (r20 != null) goto L66;
        L69:
            if (r5 == true) goto L108;
            r18 = c.f(this.a);
            Intrinsics.checkNotNullExpressionValue(r20, "fid");
            r19 = new com.yy.appbase.eventobserver.a(r20);
            goto L71
        L108:
            return;
        L66:
            if (h.C(r20) == true) goto L69;
            r5 = false;
            goto L69
        L56:
            if (r0.intValue() != r6) goto L58;
            m.l("FamilyLuckyBagService", "onNotify  UriHighContributors : " + r9 + ' ', new Object[0]);
            c r21 = this.a;
            String r22 = r9.familyHighContributors.fid;
            Intrinsics.checkNotNullExpressionValue(r22, "notify.familyHighContributors.fid");
            r21.T4(r22).q(r9.familyHighContributors.uids);
            return;
        L49:
            if (r0.intValue() != r3) goto L52;
            androidx.lifecycle.t<com.yy.hiyo.channel.base.bean.family.b> r23 = this.a.l9();
        L51:
            r23.n(null);
            return;
        L29:
            if (r0.intValue() != r2) goto L45;
            CoffersLuckyBagReduce r24 = r9.coffersLuckyBagReduce;
            if (r24 == null) goto L105;
            c r25 = this.a;
            r25.mH().n(r24);
            Long r26 = r24.remain;
            Intrinsics.checkNotNullExpressionValue(r26, "remain");
            if (r26.longValue() > 0) goto L34;
        L24:
            r23 = r25.l9();
            goto L51
        L34:
            r17 = com.yy.hiyo.channel.base.bean.family.b.j.c(r24);
            com.yy.hiyo.channel.base.bean.family.b r27 = r25.l9().f();
            if (r17 == null) goto L44;
            String r28 = r17.b();
            if (r27 == null) goto L40;
            r4 = r27.b();
        L40:
            if (Intrinsics.c(r28, r4) == false) goto L44;
            if (r27.e() == false) goto L44;
            return;
        L44:
            r16 = r25.l9();
            goto L90
        L105:
            return;
        L6:
            if (r0.intValue() != r1) goto L25;
            CoffersLuckyBagCreate r29 = r9.coffersLuckyBagCreate;
            if (r29 == null) goto L104;
            r25 = this.a;
            String r30 = r29.bagId;
            if (r30 == null) goto L17;
            Intrinsics.checkNotNullExpressionValue(r30, "bagId");
            if (r30.length() <= 0) goto L14;
            boolean r31 = true;
        L15:
            if (r31 != true) goto L17;
        L18:
            if (r5 == false) goto L24;
            Long r32 = r29.amount;
            Intrinsics.checkNotNullExpressionValue(r32, "amount");
            if (r32.longValue() <= 0) goto L24;
            if (Intrinsics.c(r29.bagId, c.c(r25)) == true) goto L24;
            r16 = r25.l9();
            r17 = com.yy.hiyo.channel.base.bean.family.b.j.a(r29);
            goto L90
        L14:
            r31 = false;
        L17:
            r5 = false;
            goto L18
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.family";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((FamilyPushMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class d implements Function1<GetHighContributorsRes, Unit> {
        final /* synthetic */ c a;
        final /* synthetic */ String b;

        d(c r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable GetHighContributorsRes r4) {
            androidx.lifecycle.t<List<Long>> r0 = this.a.T4(this.b);
            List<Long> r1 = null;
            if (r4 == null) goto L5;
            List<Long> r2 = r4.uids;
        L6:
            r0.q(r2);
            StringBuilder r3 = new StringBuilder();
            r3.append("fetchFamilyHighContributors success ");
            if (r4 == null) goto L9;
            r1 = r4.uids;
        L9:
            r3.append(r1);
            r3.append(' ');
            m.l("FamilyLuckyBagService", r3.toString(), new Object[0]);
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GetHighContributorsRes r1) {
            a(r1);
            return Unit.a;
        }
    }

    public static final class e implements Function1<IsDividingRsp, Unit> {
        final /* synthetic */ c a;
        final /* synthetic */ String b;

        e(c r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable IsDividingRsp r6) {
            boolean r0 = true;
            if (r6 == null) goto L12;
            String r2 = r6.bagId;
            if (r2 == null) goto L12;
            if (r2.length() <= 0) goto L9;
            boolean r3 = true;
        L10:
            if (r3 != true) goto L12;
        L13:
            if (r0 == false) goto L23;
            Long r1 = r6.num;
            Intrinsics.checkNotNullExpressionValue(r1, "rsp.num");
            if (r1.longValue() <= 0) goto L23;
            Long r4 = r6.remain;
            Intrinsics.checkNotNullExpressionValue(r4, "rsp.remain");
            if (r4.longValue() <= 0) goto L23;
            Boolean r5 = r6.isGain;
            Intrinsics.checkNotNullExpressionValue(r5, "rsp.isGain");
            if (r5.booleanValue() == true) goto L23;
            this.a.l9().n(com.yy.hiyo.channel.base.bean.family.b.j.d(r6));
            return;
        L23:
            this.a.l9().n(null);
            c.l(this.a, this.b);
            return;
        L9:
            r3 = false;
        L12:
            r0 = false;
            goto L13
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IsDividingRsp r1) {
            a(r1);
            return Unit.a;
        }
    }

    public static final class f implements Function1<IsPreparingRsp, Unit> {
        final /* synthetic */ c a;

        f(c r1) {
            this.a = r1;
        }

        public void a(@Nullable IsPreparingRsp r4) {
            boolean r0 = true;
            if (r4 == null) goto L12;
            String r2 = r4.bagId;
            if (r2 == null) goto L12;
            if (r2.length() <= 0) goto L9;
            boolean r3 = true;
        L10:
            if (r3 != true) goto L12;
        L13:
            if (r0 == true) goto L15;
            return;
        L15:
            this.a.l9().n(com.yy.hiyo.channel.base.bean.family.b.j.e(r4));
            return;
        L9:
            r3 = false;
        L12:
            r0 = false;
            goto L13
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IsPreparingRsp r1) {
            a(r1);
            return Unit.a;
        }
    }

    public static final class g implements com.yy.appbase.callback.b<MyJoinChannelItem> {
        final /* synthetic */ c a;

        g(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(MyJoinChannelItem r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.d("FamilyLuckyBagService", "errCode:" + r2 + ", msg:" + r3, new Object[0]);
        }

        public void a(@Nullable MyJoinChannelItem r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            StringBuilder r6 = new StringBuilder();
            r6.append("get joined family channel ");
            if (r4 == null) goto L5;
            String r0 = r4.cid;
        L6:
            r6.append(r0);
            boolean r1 = false;
            m.d("FamilyLuckyBagService", r6.toString(), new Object[0]);
            if (r4 == null) goto L17;
            String r7 = r4.cid;
            if (r7 != null) goto L11;
        L12:
            r1 = true;
        L13:
            if (r1 == true) goto L18;
            c r8 = this.a;
            String r9 = r4.cid;
            Intrinsics.checkNotNullExpressionValue(r9, "data.cid");
            r8.q(r9);
            return;
        L18:
            return;
        L11:
            if (h.C(r7) == false) goto L13;
        L17:
            return;
        L5:
            r0 = null;
            goto L6
        }
    }

    static {
        m = new a(null);
    }

    public c() {
        this.a = new LinkedHashMap();
        this.b = new com.yy.hiyo.channel.service.family.luckybag.a();
        this.c = new androidx.lifecycle.t();
        this.d = new androidx.lifecycle.t();
        this.f = new androidx.lifecycle.t();
        this.g = new androidx.lifecycle.t();
        this.h = new com.yy.appbase.safelivedata.a();
        this.i = new androidx.lifecycle.t();
        this.j = new androidx.lifecycle.t();
        C1701c r0 = new C1701c(this);
        this.l = r0;
        r.o().B(r0);
        z.i().p(com.yy.framework.core.e.r, this);
        z.i().p(v2.g, this);
    }

    public static /* synthetic */ void b(c r0, String r1) {
        t(r0, r1);
    }

    public static final /* synthetic */ String c(c r0) {
        return r0.k;
    }

    public static final /* synthetic */ androidx.lifecycle.t d(c r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a e(c r0) {
        return r0.h;
    }

    public static final /* synthetic */ androidx.lifecycle.t f(c r0) {
        return r0.f;
    }

    public static final /* synthetic */ androidx.lifecycle.t h(c r0) {
        return r0.i;
    }

    public static final /* synthetic */ androidx.lifecycle.t i(c r0) {
        return r0.j;
    }

    public static final /* synthetic */ void l(c r0, String r1) {
        r0.u(r1);
    }

    public static final /* synthetic */ void n(c r0, String r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void p(c r0) {
        r0.v();
    }

    private static final void t(c r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$familyId");
        r1.q(r2);
    }

    private final void u(String r3) {
        this.b.f(r3, new f(this));
    }

    private final void v() {
        e0 r0 = new e0();
        r0.f();
        r0.u(true);
        r0.p(true);
        String r1 = x0.k(R.string.lucky_bag_risk_limit);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.lucky_bag_risk_limit)");
        r0.q(r1);
        new com.yy.framework.core.ui.dialog.frame.h(com.yy.base.startup.a.g().c()).x(r0);
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    @NotNull
    public LiveData<com.yy.appbase.eventobserver.a<String>> Cl() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    public boolean Kd() {
        com.yy.hiyo.channel.base.bean.family.b r0 = l9().f();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.e() == true) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    @NotNull
    public LiveData<com.yy.appbase.eventobserver.a<Boolean>> Of() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    public void Sq(@Nullable Function1<? super com.yy.hiyo.channel.base.bean.family.c, Unit> r6) {
        com.yy.hiyo.channel.base.bean.family.b r0 = l9().f();
        if (r0 != null) goto L5;
        return;
    L5:
        this.b.a(r0.d(), r0.b(), new b(this, r0, r6));
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    @NotNull
    public androidx.lifecycle.t<List<Long>> T4(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "fid");
        if (this.a.containsKey(r3) == true) goto L5;
        this.a.put(r3, new androidx.lifecycle.t());
    L5:
        androidx.lifecycle.t<List<Long>> r4 = this.a.get(r3);
        Intrinsics.e(r4);
        return r4;
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    public void b9(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "fid");
        if (TextUtils.isEmpty(r3) == false) goto L6;
        m.l("FamilyLuckyBagService", "fetchFamilyHighContributors return fid : " + r3 + ' ', new Object[0]);
        return;
    L6:
        this.b.g(r3, new d(this, r3));
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    public boolean k6(long r2, @Nullable String r4) {
        androidx.lifecycle.t<List<Long>> r5 = this.a.get(r4);
        if (r5 == null) goto L7;
        List<Long> r6 = r5.f();
        if (r6 == null) goto L7;
        return r6.contains(Long.valueOf(r2));
    L7:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    @NotNull
    public androidx.lifecycle.t<com.yy.hiyo.channel.base.bean.family.b> l9() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    @NotNull
    public androidx.lifecycle.t<CoffersLuckyBagReduce> mH() {
        return this.d;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.a);
    L6:
        int r2 = com.yy.framework.core.e.r;
        if (r1 != null) goto L10;
    L12:
        int r0 = v2.g;
        if (r1 != null) goto L16;
        return;
    L16:
        if (r1.intValue() != r0) goto L39;
        Object r6 = r5.b;
        if ((r6 instanceof String) == false) goto L40;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");
        String r7 = (String) r6;
        c0 r3 = ServiceManagerProxy.d();
        boolean r4 = true;
        if (r3 == null) goto L34;
        l r8 = (l) r3.U(l.class);
        if (r8 == null) goto L34;
        j r9 = r8.tm(r7);
        if (r9 == null) goto L34;
        com.yy.hiyo.channel.base.service.y r10 = r9.x();
        if (r10 == null) goto L34;
        ChannelDetailInfo r11 = r10.a1();
        if (r11 == null) goto L34;
        ChannelInfo r12 = r11.baseInfo;
        if (r12 == null) goto L34;
        if (r12.isFamily() != true) goto L34;
    L35:
        if (r4 == false) goto L41;
        s(r7, 1000);
        return;
    L41:
        return;
    L34:
        r4 = false;
        goto L35
    L40:
        return;
    L39:
        return;
    L10:
        if (r1.intValue() != r2) goto L12;
        l9().n(null);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    @NotNull
    public LiveData<com.yy.appbase.eventobserver.a<FamilyCallNotify>> np() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    public void ou() {
        com.yy.hiyo.channel.base.bean.family.b r0 = l9().f();
        if (r0 == null) goto L6;
        r0.j(0);
        r0.n(0);
        r0.l(0);
        l9().n(r0);
        return;
    }

    public void q(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "familyId");
        this.b.e(r3, new e(this, r3));
    }

    public void s(@NotNull final String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "familyId");
        if (h.C(r2) == false) goto L5;
        return;
    L5:
        u.r(new com.yy.hiyo.channel.service.family.luckybag.b(this, r2), r3);
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    @NotNull
    public LiveData<com.yy.appbase.eventobserver.a<FamilyCallStart>> s3() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    public void sM() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L9;
        r1.DJ(new g(this));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    public void xv(@Nullable Function1<? super GetConfRsp, Unit> r2) {
        this.b.b(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    @NotNull
    public LiveData<com.yy.appbase.eventobserver.a<Boolean>> yF() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.base.service.f0
    public void yH(@NotNull String r2, @Nullable Function1<? super GetInfoByFidRsp, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "familyId");
        this.b.c(r2, r3);
    }
}
