package com.yy.hiyo.pk.video.data;

import com.squareup.wire.AndroidMessage;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.pk.video.data.entity.l;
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
import moneycom.yy.hiyo.proto.EPrizeType;
import net.ihago.money.api.activitycenter.ListBasePrizeReq;
import net.ihago.money.api.activitycenter.ListBasePrizeRes;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkAwardResource {

    @NotNull
    private final String a;

    @NotNull
    private final Map<Integer, l> b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ List b;

        public a(Function1 r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b);
        }
    }

    @SourceDebugExtension
    public static final class b extends k<ListBasePrizeRes> {
        final /* synthetic */ PkAwardResource g;
        final /* synthetic */ Function1<List<l>, Unit> h;
        final /* synthetic */ List<Reward> i;

        /* JADX WARN: Multi-variable type inference failed */
        b(PkAwardResource r1, Function1<? super List<l>, Unit> r2, List<Reward> r3, String r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            super(r4);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ListBasePrizeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            this.h.invoke(r.m());
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ListBasePrizeRes) r1, r2, r4);
        }

        public void x(@NotNull ListBasePrizeRes r11, long r12, @Nullable String r14) {
            Intrinsics.checkNotNullParameter(r11, "res");
            super.w(r11, r12, r14);
            if (g.f == false) goto L5;
            String r13 = PkAwardResource.b(this.g);
            StringBuilder r15 = new StringBuilder();
            r15.append("fetchRewards onResponse ");
            List<ListBasePrizeRes.prizeItem> r1 = r11.list;
            Intrinsics.checkNotNullExpressionValue(r1, "res.list");
            r15.append(r.r0(r1, null, null, null, 0, null, null, 63, null));
            m.l(r13, r15.toString(), new Object[0]);
        L5:
            List<ListBasePrizeRes.prizeItem> r16 = r11.list;
            Intrinsics.checkNotNullExpressionValue(r16, "res.list");
            PkAwardResource r17 = this.g;
            Iterator<T> r18 = r16.iterator();
        L7:
            if (r18.hasNext() == false) goto L9;
            ListBasePrizeRes.prizeItem r19 = (ListBasePrizeRes.prizeItem) r18.next();
            Map r110 = PkAwardResource.a(r17);
            Integer r0 = Integer.valueOf((int) r19.prize_id.longValue());
            int r3 = (int) r19.prize_id.longValue();
            EPrizeType r2 = r19.prize_type;
            Intrinsics.checkNotNullExpressionValue(r2, "it.prize_type");
            r110.put(r0, new l(r3, r2, r19));
            goto L7
        L9:
            Function1<List<l>, Unit> r111 = this.h;
            List<Reward> r112 = this.i;
            PkAwardResource r113 = this.g;
            ArrayList r114 = new ArrayList();
            Iterator<T> r115 = r112.iterator();
        L11:
            if (r115.hasNext() == false) goto L15;
            Reward r4 = (Reward) r115.next();
            l r5 = (l) PkAwardResource.a(r113).get(r4.reward_id);
            if (r5 == null) goto L11;
            r114.add(r5);
            goto L11
        L15:
            r111.invoke(r114);
        }
    }

    public PkAwardResource() {
        this.a = "PkAwardResource";
        this.b = new LinkedHashMap();
    }

    public static final /* synthetic */ Map a(PkAwardResource r0) {
        return r0.b;
    }

    public static final /* synthetic */ String b(PkAwardResource r0) {
        return r0.a;
    }

    public final void c(@NotNull List<Reward> r14, @NotNull Function1<? super List<l>, Unit> r15) {
        Intrinsics.checkNotNullParameter(r14, "ids");
        Intrinsics.checkNotNullParameter(r15, "callback");
        m.l(this.a, "fetchRewards ids: " + r.r0(r14, null, null, null, 0, null, null, 63, null), new Object[0]);
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r14.iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        l r3 = this.b.get(((Reward) r1.next()).reward_id);
        if (r3 == null) goto L4;
        r0.add(r3);
        goto L4
    L9:
        if (r0.size() == r14.size()) goto L11;
        ArrayList r2 = new ArrayList();
        ListBasePrizeReq.filterField r4 = new ListBasePrizeReq.filterField.Builder().key("lang").val(SystemUtils.f()).build();
        Intrinsics.checkNotNullExpressionValue(r4, "lang");
        r2.add(r4);
        ListBasePrizeReq.Builder r5 = new ListBasePrizeReq.Builder().sequence(Long.valueOf(System.currentTimeMillis()));
        ArrayList r6 = new ArrayList(r.w(r14, 10));
        Iterator<T> r7 = r14.iterator();
    L17:
        if (r7.hasNext() == false) goto L19;
        Reward r8 = (Reward) r7.next();
        r6.add(new ListBasePrizeReq.prizeField.Builder().prize_id(Long.valueOf(r8.reward_id.intValue())).prize_type(r8.reward_type).build());
        goto L17
    L19:
        ListBasePrizeReq r9 = r5.prize_fields(r6).filter_fields(r2).build();
        com.yy.hiyo.proto.r.o().H(r9, new b(this, r15, r14, this.a + ".fetchRewards"));
        return;
    L11:
        if (g.f == false) goto L13;
        m.l(this.a, "fetchRewards use cache " + r.r0(r0, null, null, null, 0, null, null, 63, null), new Object[0]);
    L13:
        u.X(new a(r15, r0), 0);
    }

    public final void d(@NotNull List<Reward> r2, @NotNull final Function1<? super Map<Integer, l>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "ids");
        Intrinsics.checkNotNullParameter(r3, "callback");
        c(r2, new PkAwardResource$fetchRewardsForMap$1(r3));
    }
}
