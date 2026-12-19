package com.yy.hiyo.channel.module.recommend.v2.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.recommend.bean.s;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.module.recommend.base.bean.p0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.themeroom.GetRoomListRes;
import net.ihago.channel.srv.themeroom.RoomItem;
import net.ihago.channel.srv.themeroom.RoomResource;
import net.ihago.channel.srv.themeroom.ThemeItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends com.yy.hiyo.channel.module.recommend.v2.data.a {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.n e;

    @NotNull
    private p0 f;

    @SourceDebugExtension
    public static final class a implements com.yy.appbase.common.f<GetRoomListRes> {
        final /* synthetic */ b a;
        final /* synthetic */ t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> b;

        a(b r1, t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("ChatThemeRoomRepository", "requestLoadMore(groupId=" + this.a.k().c() + ") onFailure, code=" + r4 + ", msg=" + r6, new Object[0]);
            this.a.c().q(Boolean.FALSE);
            this.b.q(com.yy.appbase.common.m.a.a(r4, r6));
        }

        public void b(@Nullable GetRoomListRes r17) {
            t<Boolean> r2 = this.a.c();
            Boolean r3 = Boolean.FALSE;
            r2.q(r3);
            boolean r4 = false;
            if (r17 == null) goto L14;
            b r5 = this.a;
            Long r6 = r17.page.offset;
            Intrinsics.checkNotNullExpressionValue(r6, "data.page.offset");
            r5.g(r6.longValue());
            Long r7 = r17.page.total;
            Intrinsics.checkNotNullExpressionValue(r7, "data.page.total");
            if (r7.longValue() <= this.a.a()) goto L7;
            r4 = true;
        L7:
            b r8 = this.a;
            Long r9 = r17.page.snap;
            Intrinsics.checkNotNullExpressionValue(r9, "data.page.snap");
            long r10 = r9.longValue();
            Long r11 = r17.page.offset;
            Intrinsics.checkNotNullExpressionValue(r11, "data.page.offset");
            long r12 = r11.longValue();
            Long r13 = r17.page.limit;
            Intrinsics.checkNotNullExpressionValue(r13, "data.page.limit");
            long r14 = r13.longValue();
            Long r15 = r17.page.total;
            Intrinsics.checkNotNullExpressionValue(r15, "data.page.total");
            b.i(r8, new p0(r10, r12, r14, r15.longValue(), r4));
            this.a.b().q(Boolean.valueOf(r4));
            b r16 = this.a;
            List<RoomItem> r18 = r17.room_items;
            Intrinsics.checkNotNullExpressionValue(r18, "data.room_items");
            List<RoomResource> r1 = r17.room_resources;
            Intrinsics.checkNotNullExpressionValue(r1, "data.room_resources");
            List r19 = b.h(r16, r18, r1);
            HashSet r20 = new HashSet();
            ArrayList r21 = new ArrayList();
            Iterator r22 = r19.iterator();
        L9:
            if (r22.hasNext() == false) goto L13;
            Object r23 = r22.next();
            if (r20.add(((com.yy.appbase.recommend.bean.c) r23).getId()) == false) goto L9;
            r21.add(r23);
            goto L9
        L13:
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.a(r21, r4)));
            this.a.d().addAll(r21);
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).Dm(this.a.k(), r21);
            return;
        L14:
            this.a.g(0);
            this.a.b().q(r3);
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.a(r.m(), false, 2, null)));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(GetRoomListRes r1) {
            b(r1);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.data.b$b, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1448b implements com.yy.appbase.common.f<GetRoomListRes> {
        final /* synthetic */ b a;
        final /* synthetic */ t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> b;

        C1448b(b r1, t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("ChatThemeRoomRepository", "requestRefresh(groupId=" + this.a.k().c() + ") onFailure, code=" + r4 + ", msg=" + r6, new Object[0]);
            this.a.c().q(Boolean.FALSE);
            this.b.q(com.yy.appbase.common.m.a.a(r4, r6));
        }

        public void b(@Nullable GetRoomListRes r17) {
            t<Boolean> r2 = this.a.c();
            Boolean r3 = Boolean.FALSE;
            r2.q(r3);
            this.a.d().clear();
            boolean r4 = false;
            if (r17 == null) goto L14;
            b r5 = this.a;
            Long r6 = r17.page.offset;
            Intrinsics.checkNotNullExpressionValue(r6, "data.page.offset");
            r5.g(r6.longValue());
            Long r7 = r17.page.total;
            Intrinsics.checkNotNullExpressionValue(r7, "data.page.total");
            if (r7.longValue() <= this.a.a()) goto L7;
            r4 = true;
        L7:
            b r8 = this.a;
            Long r9 = r17.page.snap;
            Intrinsics.checkNotNullExpressionValue(r9, "data.page.snap");
            long r10 = r9.longValue();
            Long r11 = r17.page.offset;
            Intrinsics.checkNotNullExpressionValue(r11, "data.page.offset");
            long r12 = r11.longValue();
            Long r13 = r17.page.limit;
            Intrinsics.checkNotNullExpressionValue(r13, "data.page.limit");
            long r14 = r13.longValue();
            Long r15 = r17.page.total;
            Intrinsics.checkNotNullExpressionValue(r15, "data.page.total");
            b.i(r8, new p0(r10, r12, r14, r15.longValue(), r4));
            this.a.b().q(Boolean.valueOf(r4));
            b r16 = this.a;
            List<RoomItem> r18 = r17.room_items;
            Intrinsics.checkNotNullExpressionValue(r18, "data.room_items");
            List<RoomResource> r1 = r17.room_resources;
            Intrinsics.checkNotNullExpressionValue(r1, "data.room_resources");
            List r19 = b.h(r16, r18, r1);
            HashSet r20 = new HashSet();
            ArrayList r21 = new ArrayList();
            Iterator r22 = r19.iterator();
        L9:
            if (r22.hasNext() == false) goto L13;
            Object r23 = r22.next();
            if (r20.add(((com.yy.appbase.recommend.bean.c) r23).getId()) == false) goto L9;
            r21.add(r23);
            goto L9
        L13:
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.j(r21, r4)));
            this.a.d().addAll(r21);
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).uj(this.a.k(), r21);
            return;
        L14:
            this.a.g(0);
            this.a.b().q(r3);
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.j(r.m(), false, 2, null)));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(GetRoomListRes r1) {
            b(r1);
        }
    }

    public b(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.n r14) {
        Intrinsics.checkNotNullParameter(r14, "group");
        this.e = r14;
        this.f = new p0(0, 0, 10, 0, false, 27, null);
    }

    public static final /* synthetic */ List h(b r0, List r1, List r2) {
        return r0.l(r1, r2);
    }

    public static final /* synthetic */ void i(b r0, p0 r1) {
        r0.f = r1;
    }

    private final String j(ThemeItem r4, List<RoomResource> r5) {
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L11;
        RoomResource r0 = (RoomResource) r6.next();
        if (Intrinsics.c(r0.theme_id, r4.theme_id) == false) goto L4;
        if (Intrinsics.c(r0.theme_lv, r4.theme_lv) == false) goto L4;
        String r7 = r0.rectangle_bg;
        Intrinsics.checkNotNullExpressionValue(r7, "it.rectangle_bg");
        return r7;
    L11:
        return "";
    }

    private final List<com.yy.appbase.recommend.bean.c> l(List<RoomItem> r21, List<RoomResource> r22) {
        ArrayList r0 = new ArrayList();
        Iterator r1 = r21.iterator();
    L4:
        if (r1.hasNext() == false) goto L16;
        RoomItem r2 = (RoomItem) r1.next();
        String r4 = r2.cid;
        Intrinsics.checkNotNullExpressionValue(r4, "it.cid");
        com.yy.appbase.recommend.bean.g r3 = new com.yy.appbase.recommend.bean.g(r4);
        String r5 = r2.cinfo.name;
        Intrinsics.checkNotNullExpressionValue(r5, "it.cinfo.name");
        r3.setName(r5);
        ThemeItem r6 = r2.theme_item;
        Intrinsics.checkNotNullExpressionValue(r6, "it.theme_item");
        r3.setGroupBgUrl(j(r6, r22));
        String r7 = r2.avatar;
        Intrinsics.checkNotNullExpressionValue(r7, "it.avatar");
        r3.setOwnerAvatar(r7);
        Long r8 = r2.online_cnt;
        Intrinsics.checkNotNullExpressionValue(r8, "it.online_cnt");
        r3.setPlayerNum(r8.longValue());
        Integer r9 = r2.seat_cnt;
        Intrinsics.checkNotNullExpressionValue(r9, "it.seat_cnt");
        r3.setFreeSeatNum(r9.intValue());
        List<Integer> r10 = r2.tags;
        Intrinsics.checkNotNullExpressionValue(r10, "it.tags");
        if ((!r10.isEmpty()) == false) goto L8;
        r3.setTagId(String.valueOf(r2.tags.get(0)));
    L8:
        List<UserInfo> r11 = r2.users;
        Intrinsics.checkNotNullExpressionValue(r11, "it.users");
        if ((!r11.isEmpty()) == false) goto L14;
        List<UserInfo> r12 = r2.users;
        Intrinsics.checkNotNullExpressionValue(r12, "it.users");
        Iterator<T> r13 = r12.iterator();
    L12:
        if (r13.hasNext() == false) goto L14;
        UserInfo r14 = (UserInfo) r13.next();
        List<s> r15 = r3.getUserOnSeats();
        Long r16 = r14.uid;
        Intrinsics.checkNotNullExpressionValue(r16, "user.uid");
        long r17 = r16.longValue();
        Long r18 = r14.sex;
        Intrinsics.checkNotNullExpressionValue(r18, "user.sex");
        long r19 = r18.longValue();
        String r110 = r14.nick;
        Intrinsics.checkNotNullExpressionValue(r110, "user.nick");
        String r111 = r14.avatar;
        Intrinsics.checkNotNullExpressionValue(r111, "user.avatar");
        String r20 = r14.birthday;
        Intrinsics.checkNotNullExpressionValue(r20, "user.birthday");
        r15.add(new s(r17, r19, r110, r111, r20, "", 0, false));
        r1 = r1;
    L14:
        r0.add(r3);
        r1 = r1;
        goto L4
    L16:
        return r0;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.data.a
    @NotNull
    public LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> e(@Nullable String r5) {
        c().q(Boolean.TRUE);
        t r6 = new t();
        DataFetcher.a.h(false, this.f, new a(this, r6));
        return r6;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.data.a
    @NotNull
    public LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> f(@Nullable String r14) {
        c().q(Boolean.TRUE);
        t r15 = new t();
        p0 r12 = new p0(0, 0, 10, 0, false, 27, null);
        this.f = r12;
        DataFetcher.a.h(false, r12, new C1448b(this, r15));
        return r15;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.n k() {
        return this.e;
    }
}
