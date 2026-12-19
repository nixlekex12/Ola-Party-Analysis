package com.yy.hiyo.newchannellist;

import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.h1;
import kotlinx.coroutines.flow.r1;
import net.ihago.money.api.privilege.BatchGetRoomFrameReq;
import net.ihago.money.api.privilege.BatchGetRoomFrameRes;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(c = "com.yy.hiyo.newchannellist.NewChannelListRequest_RoomFrameKt$addFramesInternal$1", f = "NewChannelListRequest.RoomFrame.kt", l = {BuildConfig.VERSION_CODE, 56}, m = "invokeSuspend")
@SourceDebugExtension
final class NewChannelListRequest_RoomFrameKt$addFramesInternal$1 extends SuspendLambda implements Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ List<l> $items;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    NewChannelListRequest_RoomFrameKt$addFramesInternal$1(List<? extends l> r1, kotlin.coroutines.c<? super NewChannelListRequest_RoomFrameKt$addFramesInternal$1> r2) {
        this.$items = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r2, @NotNull kotlin.coroutines.c<?> r3) {
        return new NewChannelListRequest_RoomFrameKt$addFramesInternal$1(this.$items, r3);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlinx.coroutines.g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((NewChannelListRequest_RoomFrameKt$addFramesInternal$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r23) {
        Object r1 = kotlin.coroutines.intrinsics.a.d();
        int r2 = this.label;
        if (r2 == 0) goto L10;
        if (r2 == 1) goto L9;
        if (r2 != 2) goto L8;
        Map r3 = (Map) this.L$1;
        Map r4 = (Map) this.L$0;
        kotlin.n.b(r23);
        Map r12 = r4;
        Object r5 = r23;
    L48:
        Map r6 = (Map) r5;
        Iterator r7 = r12.entrySet().iterator();
    L50:
        if (r7.hasNext() == false) goto L65;
        Map.Entry r8 = (Map.Entry) r7.next();
        Reward r9 = (Reward) r3.get(r8.getKey());
        if (r9 == null) goto L50;
        PartyFrame r10 = (PartyFrame) r6.get(kotlin.coroutines.jvm.internal.a.c(r9.reward_id.intValue()));
        if (r10 == null) goto L50;
        ConcurrentHashMap r11 = NewChannelListRequest_RoomFrameKt.a();
        Object r13 = r8.getKey();
        Object r14 = r11.get(r13);
        if (r14 != null) goto L63;
        r14 = r1.a(new PartyFrame(null, null, 3, null));
        Object r15 = r11.putIfAbsent(r13, r14);
        if (r15 == null) goto L63;
        r14 = r15;
    L63:
        ((h1) r14).setValue(r10);
        com.yy.base.logger.m.l("NewChannelListRequest.RoomFrame", "addFrames, " + ((String) r8.getKey()) + " -> " + r10, new Object[0]);
        goto L50
    L65:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        Map r16 = (Map) this.L$0;
        kotlin.n.b(r23);
        r12 = r16;
        Object r17 = r23;
    L26:
        BatchGetRoomFrameRes r18 = (BatchGetRoomFrameRes) ((com.yy.hiyo.proto.i0) r17).getRes();
        if (r18 == null) goto L29;
        List<BatchGetRoomFrameRes.RoomFrame> r19 = r18.frame_list;
    L30:
        if (r19 != null) goto L32;
        r19 = r.m();
    L32:
        LinkedHashMap r20 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r19, 10)), 16));
        Iterator<T> r21 = r19.iterator();
    L34:
        if (r21.hasNext() == false) goto L36;
        BatchGetRoomFrameRes.RoomFrame r22 = (BatchGetRoomFrameRes.RoomFrame) r21.next();
        Pair r24 = kotlin.o.a(r22.room_id, r22.frame);
        r20.put(r24.getFirst(), r24.getSecond());
        goto L34
    L36:
        StringBuilder r25 = new StringBuilder();
        r25.append("addFrames, itemsMap.size=");
        r25.append(r12.size());
        r25.append(", ");
        r25.append(r.r0(r.U0(r12.keySet()), null, null, null, 0, null, null, 63, null));
        r25.append(", frames.size=");
        r25.append(r20.size());
        r25.append(", ");
        ArrayList r110 = new ArrayList(r20.size());
        Iterator r26 = r20.entrySet().iterator();
    L38:
        if (r26.hasNext() == false) goto L40;
        Map.Entry r27 = (Map.Entry) r26.next();
        r110.add(((String) r27.getKey()) + " -> " + ((Reward) r27.getValue()).reward_id);
        goto L38
    L40:
        r25.append(r.r0(r110, null, null, null, 0, null, null, 63, null));
        com.yy.base.logger.m.l("NewChannelListRequest.RoomFrame", r25.toString(), new Object[0]);
        if (r20.isEmpty() == true) goto L43;
        List r28 = r.U0(r20.values());
        this.L$0 = r12;
        this.L$1 = r20;
        this.label = 2;
        r5 = NewChannelListRequest_RoomFrameKt.b(r28, this);
        if (r5 != r1) goto L47;
        return r1;
    L47:
        r3 = r20;
        goto L48
    L43:
        return Unit.a;
    L29:
        r19 = null;
        goto L30
    L10:
        kotlin.n.b(r23);
        List<l> r29 = this.$items;
        ArrayList r111 = new ArrayList();
        Iterator<T> r30 = r29.iterator();
    L12:
        if (r30.hasNext() == false) goto L19;
        Object r112 = r30.next();
        if (((l) r112).g().length() <= 0) goto L16;
        boolean r113 = true;
    L17:
        if (r113 == false) goto L12;
        r111.add(r112);
        goto L12
    L16:
        r113 = false;
        goto L17
    L19:
        r12 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r111, 10)), 16));
        Iterator r31 = r111.iterator();
    L21:
        if (r31.hasNext() == false) goto L23;
        Object r114 = r31.next();
        r12.put(((l) r114).g(), r114);
        goto L21
    L23:
        p0.a r32 = p0.a;
        Object r33 = net.ihago.money.api.privilege.b.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r33, "T::class.java.newInstance()");
        BatchGetRoomFrameReq r115 = new BatchGetRoomFrameReq.Builder().room_ids(r.U0(r12.keySet())).build();
        Intrinsics.checkNotNullExpressionValue(r115, "Builder().room_ids(itemsMap.keys.toList()).build()");
        com.yy.hiyo.proto.j0<BatchGetRoomFrameReq, BatchGetRoomFrameRes> r34 = ((net.ihago.money.api.privilege.b) ((com.yy.hiyo.proto.l) r33)).a(r115);
        this.L$0 = r12;
        this.label = 1;
        r17 = r34.c(this);
        if (r17 != r1) goto L26;
        return r1;
    }
}
