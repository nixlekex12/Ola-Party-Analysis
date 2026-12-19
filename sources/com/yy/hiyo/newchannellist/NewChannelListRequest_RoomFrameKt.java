package com.yy.hiyo.newchannellist;

import com.yy.hiyo.proto.p0;
import commodity.CommodityType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.h1;
import kotlinx.coroutines.flow.r1;
import kotlinx.coroutines.l1;
import net.ihago.money.api.globalmetadata.Commodity;
import net.ihago.money.api.globalmetadata.Resource;
import net.ihago.money.api.metadata.BatchGetCommoditiesReq;
import net.ihago.money.api.metadata.BatchGetCommoditiesRes;
import net.ihago.money.api.metadata.CommoditySpecified;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NewChannelListRequest_RoomFrameKt {

    @NotNull
    private static final ConcurrentHashMap<String, h1<PartyFrame>> a = null;

    static {
        a = new ConcurrentHashMap();
    }

    public static final /* synthetic */ ConcurrentHashMap a() {
        return a;
    }

    public static final /* synthetic */ Object b(List r0, kotlin.coroutines.c r1) {
        return g(r0, r1);
    }

    @NotNull
    public static final l1 c(@NotNull NewChannelListRequest r1, @NotNull List<? extends l> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "items");
        return e(r2);
    }

    @NotNull
    public static final l1 d(@NotNull NewChannelListService r1, @NotNull List<? extends l> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "items");
        return e(r2);
    }

    private static final l1 e(List<? extends l> r6) {
        return kotlinx.coroutines.g.d(o.a(), null, null, new NewChannelListRequest_RoomFrameKt$addFramesInternal$1(r6, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final kotlinx.coroutines.flow.d<PartyFrame> f(@NotNull l r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        ConcurrentHashMap<String, h1<PartyFrame>> r0 = a;
        String r5 = r4.g();
        h1<PartyFrame> r1 = r0.get(r5);
        if (r1 != null) goto L8;
        Resource r3 = null;
        Object[] r6 = 0 == true ? 1 : 0;
        r1 = r1.a(new PartyFrame(r3, r6, 3, 0 == true ? 1 : 0));
        h1<PartyFrame> r7 = r0.putIfAbsent(r5, r1);
        if (r7 == null) goto L8;
        r1 = r7;
    L8:
        Intrinsics.checkNotNullExpressionValue(r1, "frameOfFlow.getOrPut(cha…eFlow(PartyFrame())\n    }");
        return r1;
    }

    private static final Object g(List<Reward> r12, kotlin.coroutines.c<? super Map<Long, PartyFrame>> r13) {
        if ((r13 instanceof NewChannelListRequest_RoomFrameKt$getResource$1) == false) goto L7;
        NewChannelListRequest_RoomFrameKt$getResource$1 r0 = (NewChannelListRequest_RoomFrameKt$getResource$1) r13;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r14 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        kotlin.n.b(r14);
    L21:
        BatchGetCommoditiesRes r15 = (BatchGetCommoditiesRes) ((com.yy.hiyo.proto.i0) r14).getRes();
        if (r15 == null) goto L24;
        List<Commodity> r16 = r15.commodities;
    L25:
        if (r16 != null) goto L27;
        r16 = r.m();
    L27:
        LinkedHashMap r4 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r16, 10)), 16));
        Iterator<T> r17 = r16.iterator();
    L29:
        if (r17.hasNext() == false) goto L31;
        Commodity r18 = (Commodity) r17.next();
        Long r5 = r18.commodity_id;
        Resource r6 = r18.commodity_extend.room_cover_frame_2d_extend.chat_room_frame;
        Intrinsics.checkNotNullExpressionValue(r6, "it.commodity_extend.room…2d_extend.chat_room_frame");
        Resource r19 = r18.commodity_extend.room_cover_frame_2d_extend.show_frame;
        Intrinsics.checkNotNullExpressionValue(r19, "it.commodity_extend.room…rame_2d_extend.show_frame");
        Pair r110 = kotlin.o.a(r5, new PartyFrame(r6, r19));
        r4.put(r110.getFirst(), r110.getSecond());
        goto L29
    L31:
        LinkedHashMap r111 = new LinkedHashMap();
        Iterator r112 = r4.entrySet().iterator();
    L33:
        if (r112.hasNext() == false) goto L47;
        Map.Entry r7 = (Map.Entry) r112.next();
        String r8 = ((PartyFrame) r7.getValue()).b().resource_url;
        Intrinsics.checkNotNullExpressionValue(r8, "it.value.square.resource_url");
        boolean r9 = false;
        if (r8.length() <= 0) goto L37;
        boolean r10 = true;
    L38:
        if (r10 == true) goto L44;
        String r11 = ((PartyFrame) r7.getValue()).a().resource_url;
        Intrinsics.checkNotNullExpressionValue(r11, "it.value.rectangle.resource_url");
        if (r11.length() <= 0) goto L42;
        boolean r20 = true;
    L43:
        if (r20 == true) goto L44;
    L45:
        if (r9 == false) goto L33;
        r111.put(r7.getKey(), r7.getValue());
        goto L33
    L42:
        r20 = false;
    L44:
        r9 = true;
        goto L45
    L37:
        r10 = false;
        goto L38
    L47:
        return r111;
    L24:
        r16 = null;
        goto L25
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r14);
        p0.a r113 = p0.a;
        Object r114 = net.ihago.money.api.metadata.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r114, "T::class.java.newInstance()");
        net.ihago.money.api.metadata.a r115 = (net.ihago.money.api.metadata.a) ((com.yy.hiyo.proto.l) r114);
        BatchGetCommoditiesReq.Builder r21 = new BatchGetCommoditiesReq.Builder();
        Set r116 = r.Z0(r12);
        ArrayList r22 = new ArrayList(r.w(r116, 10));
        Iterator r117 = r116.iterator();
    L16:
        if (r117.hasNext() == false) goto L18;
        Reward r23 = (Reward) r117.next();
        r22.add(new CommoditySpecified(CommodityType.fromValue(r23.getReward_typeValue()), r23.getReward_typeValue(), kotlin.coroutines.jvm.internal.a.c(r23.reward_id.intValue()), kotlin.coroutines.jvm.internal.a.c(0)));
        goto L16
    L18:
        BatchGetCommoditiesReq r118 = r21.commodities(r22).build();
        Intrinsics.checkNotNullExpressionValue(r118, "Builder().commodities(\n …      }\n        ).build()");
        com.yy.hiyo.proto.j0<BatchGetCommoditiesReq, BatchGetCommoditiesRes> r119 = r115.a(r118);
        r0.label = 1;
        r14 = r119.c(r0);
        if (r14 != r2) goto L21;
        return r2;
    L7:
        r0 = new NewChannelListRequest_RoomFrameKt$getResource$1(r13);
        goto L8
    }
}
