package com.yy.hiyo.tools.revenue.point;

import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.callback.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import net.ihago.money.api.activitycenter.ListBasePrizeReq;
import net.ihago.money.api.activitycenter.ListBasePrizeRes;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    private static final Map<String, GrabReward> a = null;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Function1 a;

        public a(Function1 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(r.e(r.C0(b.a().values(), Random.Default)));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.point.b$b, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC2374b implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ List b;

        public RunnableC2374b(Function1 r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b);
        }
    }

    @SourceDebugExtension
    public static final class c extends k<ListBasePrizeRes> {
        final /* synthetic */ Function1<List<GrabReward>, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super List<GrabReward>, Unit> r1, String r2) {
            this.g = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ListBasePrizeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            this.g.invoke(r.m());
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ListBasePrizeRes) r1, r2, r4);
        }

        public void x(@NotNull ListBasePrizeRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            super.w(r10, r11, r13);
            StringBuilder r12 = new StringBuilder();
            r12.append("fetchRewards onResponse ");
            List<ListBasePrizeRes.prizeItem> r0 = r10.list;
            Intrinsics.checkNotNullExpressionValue(r0, "res.list");
            r12.append(r.r0(r0, null, null, null, 0, null, null, 63, null));
            m.l("PkPoint.Model", r12.toString(), new Object[0]);
            Function1<List<GrabReward>, Unit> r14 = this.g;
            List<ListBasePrizeRes.prizeItem> r15 = r10.list;
            Intrinsics.checkNotNullExpressionValue(r15, "res.list");
            ArrayList r16 = new ArrayList(r.w(r15, 10));
            Iterator<T> r17 = r15.iterator();
        L4:
            if (r17.hasNext() == false) goto L6;
            ListBasePrizeRes.prizeItem r18 = (ListBasePrizeRes.prizeItem) r17.next();
            String r1 = String.valueOf(r18.prize_id);
            String r2 = r18.icon_url;
            Intrinsics.checkNotNullExpressionValue(r2, "it.icon_url");
            String r19 = r18.prize_name;
            Intrinsics.checkNotNullExpressionValue(r19, "it.prize_name");
            r16.add(new GrabReward(r1, r2, r19));
            goto L4
        L6:
            r14.invoke(r16);
        }
    }

    static {
        a = new LinkedHashMap();
    }

    public static final /* synthetic */ Map a() {
        return a;
    }

    public static final void b(@NotNull List<Reward> r20, @NotNull Function1<? super List<GrabReward>, Unit> r21) {
        Intrinsics.checkNotNullParameter(r20, "ids");
        Intrinsics.checkNotNullParameter(r21, "next");
        m.l("PkPoint.Model", "fetchRewards ids: " + r.r0(r20, null, null, null, 0, null, null, 63, null), new Object[0]);
        ArrayList r0 = new ArrayList();
        Iterator<T> r2 = r20.iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        GrabReward r4 = a.get(String.valueOf(((Reward) r2.next()).reward_id));
        if (r4 == null) goto L4;
        r0.add(r4);
        goto L4
    L9:
        if (PkPointModule.i.a() == false) goto L15;
        if ((!a.isEmpty()) == false) goto L15;
        u.X(new a(r21), 0);
        return;
    L15:
        if (r0.size() != r20.size()) goto L17;
        m.l("PkPoint.Model", "fetchRewards use cache " + r.r0(r0, null, null, null, 0, null, null, 63, null), new Object[0]);
        u.X(new RunnableC2374b(r21, r0), 0);
        return;
    L17:
        ListBasePrizeReq.Builder r1 = new ListBasePrizeReq.Builder().sequence(Long.valueOf(System.currentTimeMillis()));
        ArrayList r3 = new ArrayList(r.w(r20, 10));
        Iterator<T> r5 = r20.iterator();
    L19:
        if (r5.hasNext() == false) goto L21;
        Reward r6 = (Reward) r5.next();
        r3.add(new ListBasePrizeReq.prizeField.Builder().prize_id(Long.valueOf(r6.reward_id.intValue())).prize_type(r6.reward_type).build());
        goto L19
    L21:
        com.yy.hiyo.proto.r.o().H(r1.prize_fields(r3).build(), new c(r21, "PkPoint.Model.fetchRewards"));
    }
}
