package com.yy.hiyo.record.common.mtv.musiclib.data;

import android.os.SystemClock;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.utils.c1;
import com.yy.base.utils.d1;
import com.yy.base.utils.network.g;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.IncrSongRequestCountReq;
import net.ihago.bbs.srv.mgr.IncrSongRequestCountRes;
import net.ihago.ktv.api.search.DirectlySearchReq;
import net.ihago.ktv.api.search.DirectlySearchRsp;
import net.ihago.ktv.api.search.GetRankingReq;
import net.ihago.ktv.api.search.GetRankingRsp;
import net.ihago.ktv.api.search.GetSingerReq;
import net.ihago.ktv.api.search.GetSingerRsp;
import net.ihago.ktv.api.search.GetSongBySingerReq;
import net.ihago.ktv.api.search.GetSongBySingerRsp;
import net.ihago.ktv.api.search.RankingType;
import net.ihago.ktv.api.search.SearchRequest;
import net.ihago.ktv.api.search.SearchResponse;
import net.ihago.ktv.api.search.SearchType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    @NotNull
    public static final d a = null;

    public static final class a extends k<DirectlySearchRsp> {
        final /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<DirectlySearchRsp> g;
        final /* synthetic */ long h;

        a(com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<DirectlySearchRsp> r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((DirectlySearchRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r9, int r10) {
            Intrinsics.checkNotNullParameter(r9, "reason");
            super.u(r9, r10);
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, r10, r9);
            d.a(d.a, "ktv/directlySearch", SystemClock.uptimeMillis() - this.h, false, r10);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((DirectlySearchRsp) r1);
        }

        public void x(@Nullable DirectlySearchRsp r11) {
            if (r11 != null) goto L5;
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, -1000, "result is null");
        L9:
            long r1 = -1;
            if (r11 == null) goto L12;
            Long r12 = r11.err_code;
            Intrinsics.checkNotNullExpressionValue(r12, "message.err_code");
            r1 = r12.longValue();
        L12:
            d r3 = d.a;
            long r5 = SystemClock.uptimeMillis() - this.h;
            d.a(r3, "ktv/directlySearch", r5, true, r1);
            return;
        L5:
            Long r2 = r11.err_code;
            Intrinsics.checkNotNullExpressionValue(r2, "message.err_code");
            if (com.yy.hiyo.record.common.mtv.musiclib.data.b.d(r2.longValue()) == false) goto L8;
            com.yy.hiyo.record.common.mtv.musiclib.data.b.b(this.g, r11);
            goto L9
        L8:
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, (int) r11.err_code.longValue(), "search target song error.");
            goto L9
        }
    }

    public static final class b extends k<GetRankingRsp> {
        final /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<GetRankingRsp> g;
        final /* synthetic */ long h;

        b(com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<GetRankingRsp> r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((GetRankingRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r9, int r10) {
            Intrinsics.checkNotNullParameter(r9, "reason");
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, r10, r9);
            d.a(d.a, "ktv/fetchRankingList", SystemClock.uptimeMillis() - this.h, false, r10);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((GetRankingRsp) r1);
        }

        public void x(@Nullable GetRankingRsp r11) {
            if (r11 != null) goto L5;
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, -1000, "result is null");
        L9:
            long r1 = -1;
            if (r11 == null) goto L12;
            Long r12 = r11.err_code;
            Intrinsics.checkNotNullExpressionValue(r12, "message.err_code");
            r1 = r12.longValue();
        L12:
            d r3 = d.a;
            long r5 = SystemClock.uptimeMillis() - this.h;
            d.a(r3, "ktv/fetchRankingList", r5, true, r1);
            return;
        L5:
            Long r2 = r11.err_code;
            Intrinsics.checkNotNullExpressionValue(r2, "message.err_code");
            if (com.yy.hiyo.record.common.mtv.musiclib.data.b.c(r2.longValue()) == false) goto L8;
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, (int) r11.err_code.longValue(), "fetch ranking error.");
            goto L9
        L8:
            com.yy.hiyo.record.common.mtv.musiclib.data.b.b(this.g, r11);
            goto L9
        }
    }

    public static final class c extends k<GetSongBySingerRsp> {
        final /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<GetSongBySingerRsp> g;
        final /* synthetic */ long h;

        c(com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<GetSongBySingerRsp> r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((GetSongBySingerRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r9, int r10) {
            Intrinsics.checkNotNullParameter(r9, "reason");
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, r10, r9);
            d.a(d.a, "ktv/fetchSingerSongList", SystemClock.uptimeMillis() - this.h, false, r10);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((GetSongBySingerRsp) r1);
        }

        public void x(@Nullable GetSongBySingerRsp r11) {
            if (r11 != null) goto L5;
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, -1000, "result is null");
        L9:
            long r1 = -1;
            if (r11 == null) goto L12;
            Long r12 = r11.err_code;
            Intrinsics.checkNotNullExpressionValue(r12, "message.err_code");
            r1 = r12.longValue();
        L12:
            d r3 = d.a;
            long r5 = SystemClock.uptimeMillis() - this.h;
            d.a(r3, "ktv/fetchSingerSongList", r5, true, r1);
            return;
        L5:
            Long r2 = r11.err_code;
            Intrinsics.checkNotNullExpressionValue(r2, "message.err_code");
            if (com.yy.hiyo.record.common.mtv.musiclib.data.b.c(r2.longValue()) == false) goto L8;
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, (int) r11.err_code.longValue(), "fetch singers song error.");
            goto L9
        L8:
            com.yy.hiyo.record.common.mtv.musiclib.data.b.b(this.g, r11);
            goto L9
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.record.common.mtv.musiclib.data.d$d, reason: collision with other inner class name */
    public static final class C2260d extends k<GetSingerRsp> {
        final /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<GetSingerRsp> g;
        final /* synthetic */ long h;

        C2260d(com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<GetSingerRsp> r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((GetSingerRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r9, int r10) {
            Intrinsics.checkNotNullParameter(r9, "reason");
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, r10, r9);
            d.a(d.a, "ktv/fetchSingers", SystemClock.uptimeMillis() - this.h, false, r10);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((GetSingerRsp) r1);
        }

        public void x(@Nullable GetSingerRsp r11) {
            if (r11 != null) goto L5;
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, -1000, "result is null");
        L9:
            long r1 = -1;
            if (r11 == null) goto L12;
            Long r12 = r11.err_code;
            Intrinsics.checkNotNullExpressionValue(r12, "message.err_code");
            r1 = r12.longValue();
        L12:
            d r3 = d.a;
            long r5 = SystemClock.uptimeMillis() - this.h;
            d.a(r3, "ktv/fetchSingers", r5, true, r1);
            return;
        L5:
            Long r2 = r11.err_code;
            Intrinsics.checkNotNullExpressionValue(r2, "message.err_code");
            if (com.yy.hiyo.record.common.mtv.musiclib.data.b.c(r2.longValue()) == false) goto L8;
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, (int) r11.err_code.longValue(), "fetch all singers error.");
            goto L9
        L8:
            com.yy.hiyo.record.common.mtv.musiclib.data.b.b(this.g, r11);
            goto L9
        }
    }

    public static final class e extends k<IncrSongRequestCountRes> {
        e() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((IncrSongRequestCountRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            m.l("KTVAddSong", "onError " + r4 + ' ' + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((IncrSongRequestCountRes) r1, r2, r4);
        }

        public void x(@NotNull IncrSongRequestCountRes r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, "res");
            m.l("KTVAddSong", "onResponse " + r2 + ' ', new Object[0]);
        }
    }

    public static final class f extends k<SearchResponse> {
        final /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<SearchResponse> g;
        final /* synthetic */ long h;

        f(com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<SearchResponse> r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((SearchResponse) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r9, int r10) {
            Intrinsics.checkNotNullParameter(r9, "reason");
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, r10, r9);
            d.a(d.a, "ktv/searchSong", SystemClock.uptimeMillis() - this.h, false, r10);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((SearchResponse) r1);
        }

        public void x(@Nullable SearchResponse r9) {
            if (r9 != null) goto L4;
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, -1000, "result is null");
        L13:
            d r1 = d.a;
            long r3 = SystemClock.uptimeMillis() - this.h;
            if (r9 != null) goto L16;
            Long r10 = -1L;
        L17:
            Intrinsics.checkNotNullExpressionValue(r10, "if (message == null) -1 else message.err_code");
            d.a(r1, "ktv/searchSong", r3, true, r10.longValue());
            return;
        L16:
            r10 = r9.err_code;
            goto L17
        L4:
            Long r0 = r9.err_code;
            if (r0 != null) goto L8;
        L9:
            Long r2 = r9.err_code;
            Intrinsics.checkNotNullExpressionValue(r2, "message.err_code");
            if (com.yy.hiyo.record.common.mtv.musiclib.data.b.c(r2.longValue()) == false) goto L12;
            com.yy.hiyo.record.common.mtv.musiclib.data.b.a(this.g, (int) r9.err_code.longValue(), "search target song error.");
        L12:
            com.yy.hiyo.record.common.mtv.musiclib.data.b.b(this.g, r9);
            goto L13
        L8:
            if (r0.longValue() == 404) goto L12;
            goto L9
        }
    }

    static {
        a = new d();
    }

    private d() {
    }

    public static final /* synthetic */ void a(d r0, String r1, long r2, boolean r4, long r5) {
        r0.h(r1, r2, r4, r5);
    }

    private final void h(String r3, long r4, boolean r6, long r7) {
        if (c1.d() == true) goto L7;
        if (d1.g("ktvmetrics", false) == true) goto L7;
        return;
    L7:
        if (g.N(com.yy.base.g.b) == true) goto L10;
        if (r6 == true) goto L10;
        r7 = 250;
    L10:
        if (r6 == false) goto L12;
        String r8 = "0";
    L13:
        i.I(r3, r4, r8);
        return;
    L12:
        r8 = String.valueOf(r7);
        goto L13
    }

    public final void b(@NotNull String r4, @Nullable String r5, @Nullable String r6, @NotNull com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<DirectlySearchRsp> r7) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        Intrinsics.checkNotNullParameter(r7, "callback");
        DirectlySearchReq r8 = new DirectlySearchReq.Builder().query(r5).cursor(r6).build();
        long r0 = SystemClock.uptimeMillis();
        r.o().N(r4, r8, new a(r7, r0));
    }

    public final void c(@NotNull String r4, @Nullable RankingType r5, @Nullable String r6, @NotNull com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<GetRankingRsp> r7) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        Intrinsics.checkNotNullParameter(r7, "callback");
        GetRankingReq r8 = new GetRankingReq.Builder().type(r5).cursor(r6).build();
        long r0 = SystemClock.uptimeMillis();
        r.o().I(r4, r8, new b(r7, r0));
    }

    public final void d(@NotNull String r3, long r4, @Nullable String r6, @NotNull com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<GetSongBySingerRsp> r7) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        Intrinsics.checkNotNullParameter(r7, "callback");
        GetSongBySingerReq r5 = new GetSongBySingerReq.Builder().singer_id(Long.valueOf(r4)).cursor(r6).build();
        long r8 = SystemClock.uptimeMillis();
        r.o().I(r3, r5, new c(r7, r8));
    }

    public final void e(@NotNull String r6, @NotNull com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<GetSingerRsp> r7) {
        Intrinsics.checkNotNullParameter(r6, "roomId");
        Intrinsics.checkNotNullParameter(r7, "callback");
        GetSingerReq r0 = new GetSingerReq.Builder().build();
        long r1 = SystemClock.uptimeMillis();
        r.o().I(r6, r0, new C2260d(r7, r1));
    }

    public final void f(@Nullable String r3) {
        IncrSongRequestCountReq r4 = new IncrSongRequestCountReq.Builder().song_id(r3).build();
        r.o().M(r4, new e());
    }

    public final void g(@NotNull String r3, @Nullable String r4, @Nullable String r5, @Nullable SearchType r6, @NotNull com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<SearchResponse> r7) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        Intrinsics.checkNotNullParameter(r7, "callback");
        SearchRequest r8 = new SearchRequest.Builder().query(r4).cursor(r5).type(r6).build();
        long r9 = SystemClock.uptimeMillis();
        r.o().I(r3, r8, new f(r7, r9));
    }
}
