package com.yy.hiyo.channel.service.family.luckybag;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.utils.n0;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.EmptyReq;
import net.ihago.money.api.family.GainReq;
import net.ihago.money.api.family.GainRsp;
import net.ihago.money.api.family.GetConfRsp;
import net.ihago.money.api.family.GetHighContributorsReq;
import net.ihago.money.api.family.GetHighContributorsRes;
import net.ihago.money.api.family.GetInfoByFidReq;
import net.ihago.money.api.family.GetInfoByFidRsp;
import net.ihago.money.api.family.IsDividingReq;
import net.ihago.money.api.family.IsDividingRsp;
import net.ihago.money.api.family.IsPreparingReq;
import net.ihago.money.api.family.IsPreparingRsp;
import net.ihago.money.api.family.Prize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final C1700a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.family.luckybag.a$a, reason: collision with other inner class name */
    public static final class C1700a {
        private C1700a() {
        }

        public /* synthetic */ C1700a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<GainRsp> {
        final /* synthetic */ Function1<com.yy.hiyo.channel.base.bean.family.c, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super com.yy.hiyo.channel.base.bean.family.c, Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GainRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GainRsp r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, CrashHianalyticsData.MESSAGE);
            super.l(r8, r9, r11);
            Long r3 = Long.valueOf(r9);
            List<Prize> r4 = r8.prizes;
            Intrinsics.checkNotNullExpressionValue(r4, "message.prizes");
            com.yy.hiyo.channel.base.bean.family.c r2 = new com.yy.hiyo.channel.base.bean.family.c(r3, r11, r4);
            String r5 = r8.conditions;
            boolean r6 = true;
            if (r5 != null) goto L5;
        L10:
            r6 = false;
        L11:
            if (r6 == true) goto L34;
        L25:
            Function1<com.yy.hiyo.channel.base.bean.family.c, Unit> r0 = this.d;
            if (r0 == null) goto L28;
            r0.invoke(r2);
        L28:
            StringBuilder r1 = new StringBuilder();
            r1.append("gain result=");
            List<Prize> r10 = r8.prizes;
            if (r10 == null) goto L31;
            Integer r12 = Integer.valueOf(r10.size());
        L32:
            r1.append(r12);
            r1.append(", code=");
            r1.append(r9);
            r1.append(", msg=");
            r1.append(r11);
            m.b("FamilyLuckyBagModel", r1.toString(), new Object[0]);
            return;
        L31:
            r12 = null;
            goto L32
        L34:
            JSONObject r7 = com.yy.base.utils.json.a.f(r8.conditions);     // Catch: Exception -> L23
            if (r7.has("integral_required") == false) goto L18;
            JSONObject r13 = r7.getJSONObject("integral_required");     // Catch: Exception -> L23
        L16:
            int r14 = r13.getInt("required");     // Catch: Exception -> L23
        L21:
            r2.d(r14);     // Catch: Exception -> L23
            goto L25
        L18:
            if (r7.has("member_lv") == false) goto L20;
            r13 = r7.getJSONObject("member_lv");     // Catch: Exception -> L23
            goto L16
        L20:
            r14 = 0;
        L23:
            e = move-exception;
            e.printStackTrace();
            goto L25
        L5:
            if (r5.length() <= 0) goto L7;
            boolean r15 = true;
        L8:
            if (r15 != true) goto L10;
        L7:
            r15 = false;
            goto L8
        }
    }

    public static final class c extends k<GetConfRsp> {
        final /* synthetic */ Function1<GetConfRsp, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super GetConfRsp, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetConfRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("FamilyLuckyBagModel", "getConf onError:" + r4 + "; reason:" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetConfRsp) r1, r2, r4);
        }

        public void x(@NotNull GetConfRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            Function1<GetConfRsp, Unit> r4 = this.g;
            if (r4 == null) goto L6;
            r4.invoke(r2);
            return;
        }
    }

    public static final class d extends k<GetInfoByFidRsp> {
        final /* synthetic */ Function1<GetInfoByFidRsp, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super GetInfoByFidRsp, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetInfoByFidRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("FamilyLuckyBagModel", "getFamilyVault onError:" + r4 + "; reason:" + r3, new Object[0]);
            Function1<GetInfoByFidRsp, Unit> r5 = this.g;
            if (r5 == null) goto L6;
            r5.invoke(null);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetInfoByFidRsp) r1, r2, r4);
        }

        public void x(@NotNull GetInfoByFidRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            Function1<GetInfoByFidRsp, Unit> r4 = this.g;
            if (r4 == null) goto L6;
            r4.invoke(r2);
            return;
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<IsDividingRsp> {
        final /* synthetic */ Function1<IsDividingRsp, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super IsDividingRsp, Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(IsDividingRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull IsDividingRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            Function1<IsDividingRsp, Unit> r4 = this.d;
            if (r4 == null) goto L6;
            r4.invoke(r2);
            return;
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.d<IsPreparingRsp> {
        final /* synthetic */ Function1<IsPreparingRsp, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function1<? super IsPreparingRsp, Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(IsPreparingRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull IsPreparingRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            Function1<IsPreparingRsp, Unit> r4 = this.d;
            if (r4 == null) goto L6;
            r4.invoke(r2);
            return;
        }
    }

    public static final class g extends k<GetHighContributorsRes> {
        final /* synthetic */ Function1<GetHighContributorsRes, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        g(Function1<? super GetHighContributorsRes, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetHighContributorsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("FamilyLuckyBagModel", "fetchFamilyHighContributors onError:" + r4 + "; reason:" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetHighContributorsRes) r1, r2, r4);
        }

        public void x(@NotNull GetHighContributorsRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            this.g.invoke(r2);
        }
    }

    static {
        a = new C1700a(null);
    }

    public a() {
    }

    private final String d(String r2, long r3, String r5, long r6) {
        String r4 = n0.g(r2 + r3 + r5 + r6 + "zfvUL6gWCW");
        Intrinsics.checkNotNullExpressionValue(r4, "getMD5String(\"$bid$uid$fid$ts$token\")");
        return r4;
    }

    public final void a(@NotNull String r11, @NotNull String r12, @Nullable Function1<? super com.yy.hiyo.channel.base.bean.family.c, Unit> r13) {
        Intrinsics.checkNotNullParameter(r11, "fid");
        Intrinsics.checkNotNullParameter(r12, "bagId");
        long r8 = System.currentTimeMillis();
        String r14 = d(r12, com.yy.appbase.account.b.n(), r11, r8);
        GainReq r15 = new GainReq.Builder().id(r12).sign(r14).ts(Long.valueOf(r8)).build();
        r.o().H(r15, new b(r13));
    }

    public final void b(@Nullable Function1<? super GetConfRsp, Unit> r4) {
        EmptyReq r0 = new EmptyReq.Builder().build();
        r.o().H(r0, new c(r4));
    }

    public final void c(@NotNull String r3, @Nullable Function1<? super GetInfoByFidRsp, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "familyId");
        GetInfoByFidReq r5 = new GetInfoByFidReq.Builder().fid(r3).build();
        r.o().H(r5, new d(r4));
    }

    public final void e(@NotNull String r3, @Nullable Function1<? super IsDividingRsp, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "familyId");
        IsDividingReq r5 = new IsDividingReq.Builder().fid(r3).build();
        r.o().H(r5, new e(r4));
    }

    public final void f(@NotNull String r3, @Nullable Function1<? super IsPreparingRsp, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "familyId");
        IsPreparingReq r5 = new IsPreparingReq.Builder().fid(r3).build();
        r.o().H(r5, new f(r4));
    }

    public final void g(@NotNull String r3, @NotNull Function1<? super GetHighContributorsRes, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "fid");
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetHighContributorsReq r5 = new GetHighContributorsReq.Builder().fid(r3).build();
        r.o().M(r5, new g(r4));
    }
}
