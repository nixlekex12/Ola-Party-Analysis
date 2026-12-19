package com.yy.hiyo.channel.component.profile.honor;

import androidx.lifecycle.t;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.d2;
import com.yy.hiyo.channel.base.bean.h0;
import com.yy.hiyo.channel.base.service.b1;
import com.yy.hiyo.proto.r;
import common.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.medal.EntranceType;
import net.ihago.money.api.medal.GetMedalConfsReq;
import net.ihago.money.api.medal.GetMedalConfsRes;
import net.ihago.money.api.medal.GetMedalsReq;
import net.ihago.money.api.medal.GetMedalsRes;
import net.ihago.money.api.medal.GetMiniCardMedalsReq;
import net.ihago.money.api.medal.GetMiniCardMedalsRes;
import net.ihago.money.api.medal.MedalConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class HonorDataOldModel {

    @NotNull
    public static final a g = null;

    @NotNull
    private final Map<Integer, h0> a;

    @NotNull
    private final t<d2> b;
    private int c;

    @NotNull
    private String d;

    @NotNull
    private final List<Integer> e;

    @NotNull
    private final kotlin.j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<GetMedalConfsRes> {
        final /* synthetic */ HonorDataOldModel d;

        b(HonorDataOldModel r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            com.yy.base.featurelog.d.b("FTHonor", "requestHonorData error, errorCode:%s, errorInfo:%s", new Object[]{Integer.valueOf(r4), r3});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTHonor", "requestHonorData timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetMedalConfsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetMedalConfsRes r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            super.l(r4, r5, r7);
            if (r.u(r5) == true) goto L6;
            Result r6 = r4.result;
            com.yy.base.featurelog.d.b("FTHonor", "requestHonorData errorCode:%s, errorInfo:%s", new Object[]{r6.errcode, r6.errmsg});
            return;
        L6:
            HonorDataOldModel r8 = this.d;
            String r1 = r4.version;
            Intrinsics.checkNotNullExpressionValue(r1, "message.version");
            HonorDataOldModel.g(r8, r1);
            List<MedalConf> r9 = r4.medal_confs;
            if (r9 != null) goto L10;
            com.yy.base.featurelog.d.b("FTHonor", "requestHonorData data null", new Object[0]);
            return;
        L10:
            com.yy.base.featurelog.d.b("FTHonor", "requestHonorData result:%s", new Object[]{r9});
            Iterator<MedalConf> r10 = r9.iterator();
        L12:
            if (r10.hasNext() == false) goto L16;
            h0 r11 = h0.r(r10.next());
            if (r11 == null) goto L12;
            HonorDataOldModel.f(this.d).put(Integer.valueOf(r11.d()), r11);
            goto L12
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<GetMiniCardMedalsRes> {
        final /* synthetic */ b1 d;

        c(b1 r1) {
            this.d = r1;
        }

        public static /* synthetic */ void m(b1 r0, GetMiniCardMedalsRes r1) {
            q(r0, r1);
        }

        public static /* synthetic */ void n(b1 r0, int r1, String r2) {
            r(r0, r1, r2);
        }

        public static /* synthetic */ void o(b1 r0) {
            s(r0);
        }

        private static final void q(b1 r2, GetMiniCardMedalsRes r3) {
            Intrinsics.checkNotNullParameter(r3, "$message");
            if (r2 == null) goto L6;
            Long r0 = r3.result.errcode;
            Intrinsics.checkNotNullExpressionValue(r0, "message.result.errcode");
            r2.a(r0.longValue(), r3.result.errmsg);
            return;
        }

        private static final void r(b1 r2, int r3, String r4) {
            Intrinsics.checkNotNullParameter(r4, "$reason");
            if (r2 == null) goto L6;
            r2.a(r3, r4);
            return;
        }

        private static final void s(b1 r3) {
            if (r3 == null) goto L5;
            r3.a(-1, "timeout");
            return;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @NotNull final String r5, final int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            com.yy.base.featurelog.d.b("FTHonor", "requestMiniCardHonorData error, errorCode:%s, errorInfo:%s", new Object[]{Integer.valueOf(r6), r5});
            final b1 r7 = this.d;
            u.W(new i(r7, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTHonor", "requestMiniCardHonorData timeout", new Object[0]);
            final b1 r0 = this.d;
            u.W(new k(r0));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetMiniCardMedalsRes r1, long r2, String r4) {
            p(r1, r2, r4);
        }

        public void p(@NotNull final GetMiniCardMedalsRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.l(r3, r4, r6);
            if (r.u(r4) == true) goto L6;
            Result r7 = r3.result;
            com.yy.base.featurelog.d.b("FTHonor", "requestMiniCardHonorData errorCode:%s, errorInfo:%s", new Object[]{r7.errcode, r7.errmsg});
            final b1 r5 = this.d;
            u.W(new j(r5, r3));
            return;
        L6:
            b1 r8 = this.d;
            if (r8 == null) goto L10;
            List<Integer> r9 = r3.light_medals;
            List<Integer> r10 = r3.gray_medals;
            Integer r0 = r3.light_up_amount;
            Intrinsics.checkNotNullExpressionValue(r0, "message.light_up_amount");
            int r1 = r0.intValue();
            String r11 = r3.wall_url;
            Intrinsics.checkNotNullExpressionValue(r11, "message.wall_url");
            r8.b(r9, r10, r1, r11);
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<GetMedalsRes> {
        final /* synthetic */ HonorDataOldModel d;
        final /* synthetic */ long f;

        d(HonorDataOldModel r1, long r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            com.yy.base.featurelog.d.b("FTHonor", "requestSelfHonorIds error, errorCode:%s, errorInfo:%s", new Object[]{Integer.valueOf(r4), r3});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTHonor", "requestSelfHonorIds timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetMedalsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetMedalsRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.l(r3, r4, r6);
            if (r.u(r4) == true) goto L6;
            Result r5 = r3.result;
            com.yy.base.featurelog.d.b("FTHonor", "requestSelfHonorIds errorCode:%s, errorInfo:%s", new Object[]{r5.errcode, r5.errmsg});
            return;
        L6:
            HonorDataOldModel r7 = this.d;
            HonorDataOldModel.h(r7, HonorDataOldModel.e(r7) + 1);
            List<Integer> r8 = r3.ids;
            if (r8 != null) goto L10;
            com.yy.base.featurelog.d.b("FTHonor", "requestSelfHonorIds data null", new Object[0]);
            return;
        L10:
            com.yy.base.featurelog.d.b("FTHonor", "requestSelfHonorIds success:%s", new Object[]{r8});
            if (this.f != com.yy.appbase.account.b.n()) goto L14;
            this.d.t(r3.ids);
            return;
        }
    }

    static {
        g = new a(null);
    }

    public HonorDataOldModel(@NotNull t<d2> r3) {
        Intrinsics.checkNotNullParameter(r3, "userTag");
        this.a = new LinkedHashMap();
        this.b = r3;
        this.d = "";
        this.e = new ArrayList();
        this.f = kotlin.k.b(HonorDataOldModel$frequencyLimitExecutor$2.INSTANCE);
        o();
        final Function1<d2, Unit> r0 = new AnonymousClass1(this);
        r3.k(new f(r0));
    }

    public static /* synthetic */ void a(Function1 r0, Object r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(HonorDataOldModel r0) {
        p(r0);
    }

    public static /* synthetic */ void c(b1 r0) {
        r(r0);
    }

    private static final void d(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    public static final /* synthetic */ int e(HonorDataOldModel r0) {
        return r0.c;
    }

    public static final /* synthetic */ Map f(HonorDataOldModel r0) {
        return r0.a;
    }

    public static final /* synthetic */ void g(HonorDataOldModel r0, String r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void h(HonorDataOldModel r0, int r1) {
        r0.c = r1;
    }

    private final boolean i(int r5) {
        d2 r0 = this.b.f();
        boolean r1 = false;
        if (r0 == null) goto L9;
        List<Integer> r2 = r0.e();
        if (r2 == null) goto L9;
        if (r2.contains(Integer.valueOf(r5)) != true) goto L9;
        r1 = true;
    L9:
        if (r1 == false) goto L11;
        return true;
    L11:
        return this.a.containsKey(Integer.valueOf(r5));
    }

    private final com.yy.base.taskexecutor.g j() {
        return (com.yy.base.taskexecutor.g) this.f.getValue();
    }

    private final boolean n(List<Integer> r4) {
        if (r4 != null) goto L4;
        return false;
    L4:
        if (r4.isEmpty() == true) goto L18;
        Iterator<Integer> r5 = r4.iterator();
        boolean r1 = true;
    L8:
        if (r5.hasNext() == false) goto L12;
        r1 = i(r5.next().intValue());
        if (r1 == true) goto L8;
    L12:
        return !r1;
    L18:
        return false;
    }

    private final void o() {
        j().execute(new g(this));
    }

    private static final void p(HonorDataOldModel r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        GetMedalConfsReq r0 = new GetMedalConfsReq.Builder().version(r3.d).build();
        r.o().M(r0, new b(r3));
    }

    private static final void r(b1 r3) {
        if (r3 == null) goto L5;
        r3.a(-1, "uid null");
        return;
    }

    @Nullable
    public final h0 k(int r5) {
        d2 r0 = this.b.f();
        boolean r1 = true;
        if (r0 == null) goto L9;
        List<Integer> r2 = r0.e();
        if (r2 == null) goto L9;
        if (r2.contains(Integer.valueOf(r5)) != true) goto L9;
    L10:
        if (r1 == false) goto L14;
        return null;
    L14:
        return this.a.get(Integer.valueOf(r5));
    L9:
        r1 = false;
        goto L10
    }

    @NotNull
    public final List<h0> l(@NotNull List<Integer> r7) {
        Intrinsics.checkNotNullParameter(r7, "honorIds");
        ArrayList r0 = new ArrayList();
        Iterator<Integer> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L15;
        int r1 = r8.next().intValue();
        d2 r2 = this.b.f();
        boolean r3 = true;
        if (r2 == null) goto L12;
        List<Integer> r4 = r2.e();
        if (r4 == null) goto L12;
        if (r4.contains(Integer.valueOf(r1)) != true) goto L12;
    L13:
        if (r3 == true) goto L4;
        r0.add(this.a.get(Integer.valueOf(r1)));
    L12:
        r3 = false;
        goto L13
    L15:
        return r0;
    }

    @NotNull
    public final List<Integer> m() {
        return this.e;
    }

    public final void q(long r4, @Nullable final b1 r6) {
        if (r4 > 0) goto L6;
        com.yy.base.featurelog.d.b("FTHonor", "requestMiniCardHonorData uid null", new Object[0]);
        u.W(new h(r6));
        return;
    L6:
        GetMiniCardMedalsReq r5 = new GetMiniCardMedalsReq.Builder().uid(Long.valueOf(r4)).entrance(Integer.valueOf(EntranceType.EntranceTypeMiniCard.getValue())).build();
        r.o().M(r5, new c(r6));
    }

    public final void s(long r4) {
        if (r4 > 0) goto L6;
        com.yy.base.featurelog.d.b("FTHonor", "requestSelfHonorIds uid null", new Object[0]);
        return;
    L6:
        GetMedalsReq r0 = new GetMedalsReq.Builder().uid(Long.valueOf(r4)).build();
        r.o().M(r0, new d(this, r4));
    }

    public final void t(@Nullable List<Integer> r5) {
        if (n(r5) == false) goto L5;
        com.yy.base.featurelog.d.b("FTHonor", "receive medal new", new Object[0]);
        o();
    L5:
        if (r5 != null) goto L8;
        com.yy.base.featurelog.d.b("FTHonor", "updateSelfHonorIds null", new Object[0]);
        return;
    L8:
        this.e.clear();
        this.e.addAll(r5);
    }
}
