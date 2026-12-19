package com.yy.hiyo.gamelist.home.roogamematch.model;

import biz.ESexType;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.util.w;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.home.roogamematch.bean.SexOption;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import kotlin.reflect.l;
import net.ihago.room.srv.discover_players.DiscoverPlayersReq;
import net.ihago.room.srv.discover_players.DiscoverPlayersRes;
import net.ihago.room.srv.discover_players.GetEntranceReq;
import net.ihago.room.srv.discover_players.GetEntranceRes;
import net.ihago.room.srv.discover_players.PlayerItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c {
    static final /* synthetic */ l<Object>[] b = null;

    @NotNull
    private final w a;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SexOption.values().length];
            r0[SexOption.ALL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[SexOption.MALE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[SexOption.FEMALE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b extends d<DiscoverPlayersRes> {
        final /* synthetic */ Object[] d;
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.hiyo.gamelist.home.roogamematch.bean.d> f;
        final /* synthetic */ c g;

        b(Object[] r1, com.yy.appbase.callback.b<com.yy.hiyo.gamelist.home.roogamematch.bean.d> r2, c r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            StringBuilder r6 = new StringBuilder();
            r6.append("discoverPlayer retryWhenError reason:");
            r6.append(r4);
            r6.append(" code:");
            r6.append(r5);
            r6.append(' ');
            String r7 = Arrays.toString(this.d);
            Intrinsics.checkNotNullExpressionValue(r7, "toString(this)");
            r6.append(r7);
            m.l("RoomGameMatchModel", r6.toString(), new Object[0]);
            com.yy.appbase.callback.b<com.yy.hiyo.gamelist.home.roogamematch.bean.d> r8 = this.f;
            Object[] r9 = this.d;
            r8.W8(-1, "retryWhenError", Arrays.copyOf(r9, r9.length));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            StringBuilder r6 = new StringBuilder();
            r6.append("discoverPlayer retryWhenTimeout ");
            String r0 = Arrays.toString(this.d);
            Intrinsics.checkNotNullExpressionValue(r0, "toString(this)");
            r6.append(r0);
            m.l("RoomGameMatchModel", r6.toString(), new Object[0]);
            com.yy.appbase.callback.b<com.yy.hiyo.gamelist.home.roogamematch.bean.d> r7 = this.f;
            Object[] r1 = this.d;
            r7.W8(-1, "retryWhenTimeout", Arrays.copyOf(r1, r1.length));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(DiscoverPlayersRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull DiscoverPlayersRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.l(r5, r6, r8);
            if (r.u(r6) == false) goto L12;
            List<PlayerItem> r7 = r5.list;
            if (r7 != null) goto L7;
            r7 = kotlin.collections.r.m();
        L7:
            ArrayList r9 = new ArrayList(kotlin.collections.r.w(r7, 10));
            Iterator<T> r10 = r7.iterator();
        L9:
            if (r10.hasNext() == false) goto L11;
            PlayerItem r11 = (PlayerItem) r10.next();
            com.yy.hiyo.gamelist.home.roogamematch.bean.c.a r0 = com.yy.hiyo.gamelist.home.roogamematch.bean.c.l;
            Intrinsics.checkNotNullExpressionValue(r11, "it");
            r9.add(r0.a(r11));
            goto L9
        L11:
            List r12 = c.a(this.g, r9);
            Page r13 = r5.page;
            com.yy.hiyo.gamelist.home.roogamematch.bean.d r14 = new com.yy.hiyo.gamelist.home.roogamematch.bean.d(r12, new Page(r13.snap, Long.valueOf(r13.offset.longValue() + ((long) r12.size())), r13.limit, r13.total));
            com.yy.appbase.callback.b<com.yy.hiyo.gamelist.home.roogamematch.bean.d> r15 = this.f;
            Object[] r16 = this.d;
            r15.O1(r14, Arrays.copyOf(r16, r16.length));
            return;
        L12:
            StringBuilder r1 = new StringBuilder();
            r1.append("discoverPlayer ");
            String r2 = Arrays.toString(this.d);
            Intrinsics.checkNotNullExpressionValue(r2, "toString(this)");
            r1.append(r2);
            r1.append(" onResponse failed code:");
            r1.append(r6);
            r1.append(" message:");
            r1.append(r5);
            m.l("RoomGameMatchModel", r1.toString(), new Object[0]);
            com.yy.appbase.callback.b<com.yy.hiyo.gamelist.home.roogamematch.bean.d> r17 = this.f;
            int r18 = (int) r6;
            Object[] r19 = this.d;
            r17.W8(r18, r8, Arrays.copyOf(r19, r19.length));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.roogamematch.model.c$c, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1922c extends d<GetEntranceRes> {
        final /* synthetic */ Object[] d;
        final /* synthetic */ com.yy.appbase.callback.b<List<com.yy.hiyo.gamelist.home.roogamematch.bean.c>> f;
        final /* synthetic */ c g;

        C1922c(Object[] r1, com.yy.appbase.callback.b<List<com.yy.hiyo.gamelist.home.roogamematch.bean.c>> r2, c r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            StringBuilder r6 = new StringBuilder();
            r6.append("getHomeEntryData retryWhenError reason:");
            r6.append(r4);
            r6.append(" code:");
            r6.append(r5);
            r6.append(' ');
            String r7 = Arrays.toString(this.d);
            Intrinsics.checkNotNullExpressionValue(r7, "toString(this)");
            r6.append(r7);
            m.l("RoomGameMatchModel", r6.toString(), new Object[0]);
            com.yy.appbase.callback.b<List<com.yy.hiyo.gamelist.home.roogamematch.bean.c>> r8 = this.f;
            Object[] r9 = this.d;
            r8.W8(-1, "retryWhenError", Arrays.copyOf(r9, r9.length));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            StringBuilder r6 = new StringBuilder();
            r6.append("getHomeEntryData retryWhenTimeout ");
            String r0 = Arrays.toString(this.d);
            Intrinsics.checkNotNullExpressionValue(r0, "toString(this)");
            r6.append(r0);
            m.l("RoomGameMatchModel", r6.toString(), new Object[0]);
            com.yy.appbase.callback.b<List<com.yy.hiyo.gamelist.home.roogamematch.bean.c>> r7 = this.f;
            Object[] r1 = this.d;
            r7.W8(-1, "retryWhenTimeout", Arrays.copyOf(r1, r1.length));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetEntranceRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetEntranceRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            if (r.u(r5) == false) goto L9;
            List<PlayerItem> r6 = r4.list;
            Intrinsics.checkNotNullExpressionValue(r6, "message.list");
            ArrayList r8 = new ArrayList(kotlin.collections.r.w(r6, 10));
            Iterator<T> r9 = r6.iterator();
        L6:
            if (r9.hasNext() == false) goto L8;
            PlayerItem r10 = (PlayerItem) r9.next();
            com.yy.hiyo.gamelist.home.roogamematch.bean.c.a r11 = com.yy.hiyo.gamelist.home.roogamematch.bean.c.l;
            Intrinsics.checkNotNullExpressionValue(r10, "it");
            r8.add(r11.a(r10));
            goto L6
        L8:
            List<com.yy.hiyo.gamelist.home.roogamematch.bean.c> r12 = c.a(this.g, r8);
            com.yy.appbase.callback.b<List<com.yy.hiyo.gamelist.home.roogamematch.bean.c>> r13 = this.f;
            Object[] r14 = this.d;
            r13.O1(r12, Arrays.copyOf(r14, r14.length));
            return;
        L9:
            StringBuilder r0 = new StringBuilder();
            r0.append("getHomeEntryData ");
            String r1 = Arrays.toString(this.d);
            Intrinsics.checkNotNullExpressionValue(r1, "toString(this)");
            r0.append(r1);
            r0.append(" onResponse failed code:");
            r0.append(r5);
            r0.append(" message:");
            r0.append(r4);
            m.l("RoomGameMatchModel", r0.toString(), new Object[0]);
            com.yy.appbase.callback.b<List<com.yy.hiyo.gamelist.home.roogamematch.bean.c>> r15 = this.f;
            int r16 = (int) r5;
            Object[] r17 = this.d;
            r15.W8(r16, r7, Arrays.copyOf(r17, r17.length));
        }
    }

    static {
        b = new l[]{z.i(new PropertyReference1Impl(c.class, "gameInfoService", "getGameInfoService()Lcom/yy/hiyo/game/service/IGameInfoService;", 0))};
    }

    public c() {
        this.a = new w(i.class);
    }

    public static final /* synthetic */ List a(c r0, List r1) {
        return r0.e(r1);
    }

    private final Page b() {
        return new Page.Builder().limit(30L).offset(0L).build();
    }

    private final List<com.yy.hiyo.gamelist.home.roogamematch.bean.c> e(List<com.yy.hiyo.gamelist.home.roogamematch.bean.c> r10) {
        i r0 = f();
        boolean r1 = false;
        if (r0 == null) goto L18;
        List<GameInfo> r2 = r0.getVoiceRoomGameInfoList();
        if (r2 == null) goto L18;
        ArrayList r4 = new ArrayList();
        Iterator<T> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L19;
        Object r5 = r3.next();
        GameInfo r6 = (GameInfo) r5;
        if (Intrinsics.c(r6.gid, "radio") == false) goto L12;
    L15:
        boolean r7 = true;
    L16:
        if (r7 == true) goto L8;
        r4.add(r5);
        goto L8
    L12:
        if (Intrinsics.c(r6.gid, "chat") == true) goto L15;
        r7 = false;
    L19:
        if (r4 != null) goto L21;
    L22:
        r1 = true;
    L23:
        if (r1 == true) goto L42;
        if (r10.isEmpty() == true) goto L42;
        ArrayList r8 = new ArrayList();
        Iterator<com.yy.hiyo.gamelist.home.roogamematch.bean.c> r11 = r10.iterator();
    L29:
        if (r11.hasNext() == false) goto L40;
        com.yy.hiyo.gamelist.home.roogamematch.bean.c r9 = r11.next();
        Iterator r12 = r4.iterator();
    L32:
        if (r12.hasNext() == false) goto L36;
        Object r13 = r12.next();
        if (Intrinsics.c(r9.g(), ((GameInfo) r13).gid) == false) goto L32;
    L37:
        GameInfo r14 = (GameInfo) r13;
        if (r14 == null) goto L29;
        String r15 = r14.getIconUrl();
        Intrinsics.checkNotNullExpressionValue(r15, "iconUrl");
        r9.l(r15);
        String r16 = r14.getGname();
        Intrinsics.checkNotNullExpressionValue(r16, "gname");
        r9.m(r16);
        r8.add(r9);
        goto L29
    L36:
        r13 = null;
        goto L37
    L40:
        return r8;
    L42:
        return kotlin.collections.r.m();
    L21:
        if (r4.isEmpty() == false) goto L23;
    L18:
        r4 = null;
        goto L19
    }

    private final i f() {
        return (i) this.a.a(this, b[0]);
    }

    public final void c(@NotNull com.yy.hiyo.gamelist.home.roogamematch.bean.b r3, @Nullable Page r4, boolean r5, @NotNull com.yy.appbase.callback.b<com.yy.hiyo.gamelist.home.roogamematch.bean.d> r6, @NotNull Object... r7) {
        Intrinsics.checkNotNullParameter(r3, "filter");
        Intrinsics.checkNotNullParameter(r6, "callback");
        Intrinsics.checkNotNullParameter(r7, "ext");
        if (r4 != null) goto L5;
        r4 = b();
    L5:
        DiscoverPlayersReq.Builder r8 = new DiscoverPlayersReq.Builder().page(r4);
        Object r0 = r3.a().c();
        Intrinsics.checkNotNullExpressionValue(r0, "filter.ageRangeOption.lower");
        if (((Number) r0).intValue() > 15) goto L8;
        int r1 = 15;
    L9:
        DiscoverPlayersReq.Builder r9 = r8.min_age(r1);
        Object r2 = r3.a().d();
        Intrinsics.checkNotNullExpressionValue(r2, "filter.ageRangeOption.upper");
        if (((Number) r2).intValue() < 40) goto L12;
        int r10 = 1000;
    L13:
        DiscoverPlayersReq.Builder r11 = r9.max_age(r10).nearby(Boolean.valueOf(r3.d()));
        int r12 = a.a[r3.c().ordinal()];
        if (r12 != 1) goto L16;
        ESexType r13 = ESexType.ESTUnknown;
    L24:
        DiscoverPlayersReq.Builder r14 = r11.sex(Long.valueOf(r13.getValue()));
        com.yy.hiyo.gamelist.home.roogamematch.bean.a r15 = r3.b();
        if (Intrinsics.c(r15, com.yy.hiyo.gamelist.home.roogamematch.bean.a.C1920a.a) == false) goto L28;
        List<String> r16 = kotlin.collections.r.m();
    L30:
        r.o().H(r14.game_ids(r16).refresh(Boolean.valueOf(r5)).build(), new b(r7, r6, this));
        return;
    L28:
        if ((r15 instanceof com.yy.hiyo.gamelist.home.roogamematch.bean.a.b) == false) goto L33;
        r16 = ((com.yy.hiyo.gamelist.home.roogamematch.bean.a.b) r3.b()).a();
        goto L30
    L33:
        throw new NoWhenBranchMatchedException();
    L16:
        if (r12 != 2) goto L18;
        r13 = ESexType.ESTMale;
        goto L24
    L18:
        if (r12 != 3) goto L21;
        r13 = ESexType.ESTFemale;
        goto L24
    L21:
        throw new NoWhenBranchMatchedException();
    L12:
        r10 = (Integer) r3.a().d();
        goto L13
    L8:
        r1 = (Integer) r3.a().c();
        goto L9
    }

    public final void d(@NotNull com.yy.hiyo.gamelist.home.roogamematch.bean.b r8, boolean r9, @NotNull com.yy.appbase.callback.b<com.yy.hiyo.gamelist.home.roogamematch.bean.d> r10, @NotNull Object... r11) {
        Intrinsics.checkNotNullParameter(r8, "filter");
        Intrinsics.checkNotNullParameter(r10, "callback");
        Intrinsics.checkNotNullParameter(r11, "ext");
        c(r8, b(), r9, r10, Arrays.copyOf(r11, r11.length));
    }

    public final void g(@NotNull com.yy.appbase.callback.b<List<com.yy.hiyo.gamelist.home.roogamematch.bean.c>> r4, @NotNull Object... r5) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "ext");
        GetEntranceReq r0 = new GetEntranceReq.Builder().build();
        r.o().H(r0, new C1922c(r5, r4, this));
    }
}
