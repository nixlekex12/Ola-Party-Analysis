package com.yy.hiyo.channel.component.topact.bean;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.channel.base.callback.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.anchortask.EntranceInfo;
import net.ihago.money.api.anchortask.GetEntranceInfoReq;
import net.ihago.money.api.anchortask.GetEntranceInfoRes;
import net.ihago.money.api.anchortask.GetHappyGameReq;
import net.ihago.money.api.anchortask.GetHappyGameRes;
import net.ihago.money.api.anchortask.TemporaryInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final C1372a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.topact.bean.a$a, reason: collision with other inner class name */
    public static final class C1372a {
        private C1372a() {
        }

        public /* synthetic */ C1372a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<GetHappyGameRes> {
        final /* synthetic */ m<GetHappyGameRes> g;

        b(m<GetHappyGameRes> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetHappyGameRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetHappyGameRes) r1, r2, r4);
        }

        public void x(@NotNull GetHappyGameRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L5;
            this.g.onSuccess(r2);
        L5:
            com.yy.base.logger.m.l("AnchorTaskModel", "getEntranceInfo code = %s, msg =%s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    public static final class c extends k<GetEntranceInfoRes> {
        final /* synthetic */ m<com.yy.hiyo.channel.component.topact.bean.c> g;

        c(m<com.yy.hiyo.channel.component.topact.bean.c> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetEntranceInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetEntranceInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetEntranceInfoRes r29, long r30, @Nullable String r32) {
            Intrinsics.checkNotNullParameter(r29, CrashHianalyticsData.MESSAGE);
            super.w(r29, r30, r32);
            if (r.u(r30) == false) goto L13;
            EntranceInfo r1 = r29.entrance;
            com.yy.hiyo.channel.component.topact.bean.b.a r2 = null;
            if (r1 == null) goto L7;
            TemporaryInfo r3 = r1.temporary_info;
        L8:
            if (r3 == null) goto L10;
            r2 = new com.yy.hiyo.channel.component.topact.bean.b.a(r3.pic_url, r3.tip_msg, r3.expire);
        L10:
            com.yy.hiyo.channel.component.topact.bean.b.a r17 = r2;
            if (r1 == null) goto L13;
            m<com.yy.hiyo.channel.component.topact.bean.c> r4 = this.g;
            String r7 = r1.room_id;
            String r8 = r1.jump_url;
            String r9 = r1.pic_url;
            String r10 = r1.msg;
            Float r11 = r1.rate;
            Long r12 = r1.rate_type;
            Long r13 = r1.gift_type;
            String r14 = r1.tip_msg;
            Long r5 = r1.tip_expire;
            Intrinsics.checkNotNullExpressionValue(r5, "it.tip_expire");
            long r15 = r5.longValue();
            Boolean r6 = r1.is_open;
            Long r16 = r1.count_down;
            Intrinsics.checkNotNullExpressionValue(r16, "it.count_down");
            long r19 = r16.longValue();
            String r18 = r1.svga_url;
            Intrinsics.checkNotNullExpressionValue(r18, "it.svga_url");
            Long r20 = r1.svga_repeat;
            Intrinsics.checkNotNullExpressionValue(r20, "it.svga_repeat");
            long r22 = r20.longValue();
            Long r21 = r1.sweep_type;
            Intrinsics.checkNotNullExpressionValue(r21, "it.sweep_type");
            long r24 = r21.longValue();
            Long r23 = r1.sweep_repeat;
            Intrinsics.checkNotNullExpressionValue(r23, "it.sweep_repeat");
            r4.onSuccess(new com.yy.hiyo.channel.component.topact.bean.c(new com.yy.hiyo.channel.component.topact.bean.b(r7, r8, r9, r10, r11, r12, r13, r14, r15, r17, r6, r19, r18, r22, r24, r23.longValue()), r29.is_open));
            goto L13
        L7:
            r3 = null;
        L13:
            com.yy.base.logger.m.l("AnchorTaskModel", "getEntranceInfo code = %s, msg =%s", new Object[]{Long.valueOf(r30), r32});
        }
    }

    static {
        a = new C1372a(null);
    }

    public a() {
    }

    public final void a(@NotNull String r4, @NotNull m<GetHappyGameRes> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r5, "callBack");
        GetHappyGameReq r0 = new GetHappyGameReq.Builder().build();
        r.o().N(r4, r0, new b(r5));
    }

    public final void b(@NotNull String r4, @NotNull m<com.yy.hiyo.channel.component.topact.bean.c> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r5, "callBack");
        GetEntranceInfoReq r0 = new GetEntranceInfoReq.Builder().build();
        r.o().N(r4, r0, new c(r5));
    }
}
