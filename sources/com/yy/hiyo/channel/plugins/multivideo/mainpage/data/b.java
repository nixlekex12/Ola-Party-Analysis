package com.yy.hiyo.channel.plugins.multivideo.mainpage.data;

import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.GetMultiVideoCInfoListReq;
import net.ihago.channel.srv.mgr.GetMultiVideoCInfoListRes;
import net.ihago.room.api.rrec.GetMultiVideoMainPageReq;
import net.ihago.room.api.rrec.GetMultiVideoMainPageRes;
import net.ihago.room.api.rrec.GetMultiVideoRoomsReq;
import net.ihago.room.api.rrec.GetMultiVideoRoomsRes;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final b a = null;

    public static final class a extends k<GetMultiVideoCInfoListRes> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.a g;

        a(com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.a r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetMultiVideoCInfoListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("MultiVideoRoomDataRequest", "getMultiVideoCInfoList onError code: %d, reason: %s", new Object[]{Integer.valueOf(r5), r4});
            com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.a r6 = this.g;
            if (r6 == null) goto L6;
            r6.a(r5);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetMultiVideoCInfoListRes) r1, r2, r4);
        }

        public void x(@NotNull GetMultiVideoCInfoListRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            if (q(r5) == false) goto L7;
            m.l("MultiVideoRoomDataRequest", "getMultiVideoCInfoList onResponse code: %d, cinfos.size: %d, ", new Object[]{Long.valueOf(r5), Integer.valueOf(r4.cinfos.size())});
            com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.a r6 = this.g;
            if (r6 == null) goto L11;
            List<CInfo> r8 = r4.cinfos;
            Intrinsics.checkNotNullExpressionValue(r8, "res.cinfos");
            r6.b(r8);
            return;
        L11:
            return;
        L7:
            m.d("MultiVideoRoomDataRequest", "getMultiVideoCInfoList onResponse code: %d", new Object[]{Long.valueOf(r5)});
            com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.a r9 = this.g;
            if (r9 == null) goto L13;
            r9.a(r5);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.multivideo.mainpage.data.b$b, reason: collision with other inner class name */
    public static final class C1601b extends k<GetMultiVideoMainPageRes> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.b g;

        C1601b(com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.b r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetMultiVideoMainPageRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("MultiVideoRoomDataRequest", "getMultiVideoMainPageData onError code: %d, reason: %s", new Object[]{Integer.valueOf(r5), r4});
            com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.b r6 = this.g;
            if (r6 == null) goto L6;
            r6.a(r5);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetMultiVideoMainPageRes) r1, r2, r4);
        }

        public void x(@NotNull GetMultiVideoMainPageRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            m.l("MultiVideoRoomDataRequest", "getMultiVideoMainPageData onResponse code: %d, msg: %s, playerNum: %d", new Object[]{Long.valueOf(r6), r8, r5.total_player_num});
            if (q(r6) == false) goto L7;
            ArrayList r7 = new ArrayList();
            List<String> r9 = r5.cid_info.girls_avatar_on_seat;
            Intrinsics.checkNotNullExpressionValue(r9, "res.cid_info.girls_avatar_on_seat");
            r7.addAll(r9);
            List<String> r10 = r5.cid_info.boys_avatar_on_seat;
            Intrinsics.checkNotNullExpressionValue(r10, "res.cid_info.boys_avatar_on_seat");
            r7.addAll(r10);
            com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.b r11 = this.g;
            if (r11 == null) goto L11;
            Integer r12 = r5.total_player_num;
            Intrinsics.checkNotNullExpressionValue(r12, "res.total_player_num");
            int r13 = r12.intValue();
            String r0 = r5.cid;
            Intrinsics.checkNotNullExpressionValue(r0, "res.cid");
            String r14 = r5.middleware_info;
            Intrinsics.checkNotNullExpressionValue(r14, "res.middleware_info");
            r11.b(r13, r0, r14, r7);
            return;
        L11:
            return;
        L7:
            m.d("MultiVideoRoomDataRequest", "getMultiVideoMainPageData onResponse code: %d", new Object[]{Long.valueOf(r6)});
            com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.b r15 = this.g;
            if (r15 == null) goto L13;
            r15.a(r6);
            return;
        }
    }

    public static final class c extends k<GetMultiVideoRoomsRes> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.c g;

        c(com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.c r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetMultiVideoRoomsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("MultiVideoRoomDataRequest", "getMultiVideoRoomDatas onError code: %d, reason: %s", new Object[]{Integer.valueOf(r5), r4});
            com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.c r6 = this.g;
            if (r6 == null) goto L6;
            r6.a(r5);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetMultiVideoRoomsRes) r1, r2, r4);
        }

        public void x(@NotNull GetMultiVideoRoomsRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, "res");
            super.w(r6, r7, r9);
            m.l("MultiVideoRoomDataRequest", "getMultiVideoRoomDatas onResponse code: %d, msg: %s, channels.size: %d, offset: %d, more:" + r6.has_more, new Object[]{Long.valueOf(r7), r9, Integer.valueOf(r6.channels.size()), r6.offset});
            if (q(r7) == false) goto L7;
            com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.c r8 = this.g;
            if (r8 == null) goto L11;
            b r10 = b.a;
            List<RoomTabItem> r11 = r6.channels;
            Intrinsics.checkNotNullExpressionValue(r11, "res.channels");
            List<com.yy.hiyo.channel.plugins.multivideo.mainpage.data.c> r12 = r10.d(r11);
            Long r13 = r6.offset;
            Intrinsics.checkNotNullExpressionValue(r13, "res.offset");
            long r0 = r13.longValue();
            Boolean r14 = r6.has_more;
            Intrinsics.checkNotNullExpressionValue(r14, "res.has_more");
            r8.b(r12, r0, r14.booleanValue());
            return;
        L11:
            return;
        L7:
            m.d("MultiVideoRoomDataRequest", "getMultiVideoRoomDatas onResponse code: %d", new Object[]{Long.valueOf(r7)});
            com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.c r15 = this.g;
            if (r15 == null) goto L13;
            r15.a(r7);
            return;
        }
    }

    static {
        a = new b();
    }

    private b() {
    }

    public final void a(@Nullable com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.a r4) {
        m.l("MultiVideoRoomDataRequest", "getMultiVideoCInfoList", new Object[0]);
        GetMultiVideoCInfoListReq r0 = new GetMultiVideoCInfoListReq.Builder().build();
        r.o().M(r0, new a(r4));
    }

    public final void b(@Nullable com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.b r4) {
        m.l("MultiVideoRoomDataRequest", "getMultiVideoMainPageData", new Object[0]);
        GetMultiVideoMainPageReq r0 = new GetMultiVideoMainPageReq.Builder().build();
        r.o().M(r0, new C1601b(r4));
    }

    public final void c(long r4, @Nullable com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.c r6) {
        m.l("MultiVideoRoomDataRequest", "getMultiVideoRoomDatas", new Object[0]);
        GetMultiVideoRoomsReq r5 = new GetMultiVideoRoomsReq.Builder().offset(Long.valueOf(r4)).build();
        r.o().M(r5, new c(r6));
    }

    @NotNull
    public final List<com.yy.hiyo.channel.plugins.multivideo.mainpage.data.c> d(@NotNull List<RoomTabItem> r4) {
        Intrinsics.checkNotNullParameter(r4, "mList");
        ArrayList r0 = new ArrayList();
        Iterator<RoomTabItem> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        RoomTabItem r1 = r5.next();
        r0.add(com.yy.hiyo.channel.plugins.multivideo.mainpage.data.a.a.a(r1));
        goto L4
    L6:
        return r0;
    }
}
