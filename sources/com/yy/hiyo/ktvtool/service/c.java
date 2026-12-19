package com.yy.hiyo.ktvtool.service;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.c1;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import java.util.Arrays;
import net.ihago.bbs.srv.mgr.GetKTVDraftListReq;
import net.ihago.bbs.srv.mgr.GetKTVDraftListRes;
import net.ihago.bbs.srv.mgr.GetKTVDraftNumReq;
import net.ihago.bbs.srv.mgr.GetKTVDraftNumRes;
import net.ihago.bbs.srv.mgr.KTVDraft;
import net.ihago.bbs.srv.mgr.SaveKTVDraftReq;
import net.ihago.bbs.srv.mgr.SaveKTVDraftRes;
import net.ihago.ktv.api.biz.CommonRetInfo;
import net.ihago.ktv.api.biz.ExtendKey;
import net.ihago.ktv.api.biz.GetConfigReq;
import net.ihago.ktv.api.biz.GetConfigRes;
import net.ihago.ktv.api.biz.GetRoomKaraokeInfoReq;
import net.ihago.ktv.api.biz.GetRoomKaraokeInfoRsp;
import net.ihago.ktv.api.biz.KaraokeAddSongReq;
import net.ihago.ktv.api.biz.KaraokeAddSongRsp;
import net.ihago.ktv.api.biz.KaraokeDelSongReq;
import net.ihago.ktv.api.biz.KaraokeDelSongRsp;
import net.ihago.ktv.api.biz.KaraokePauseSongReq;
import net.ihago.ktv.api.biz.KaraokePauseSongRsp;
import net.ihago.ktv.api.biz.KaraokeSongDragSortReq;
import net.ihago.ktv.api.biz.KaraokeSongDragSortRes;
import net.ihago.ktv.api.biz.KaraokeSongSetTopReq;
import net.ihago.ktv.api.biz.KaraokeSongSetTopRsp;
import net.ihago.ktv.api.biz.KaraokeStartSingReq;
import net.ihago.ktv.api.biz.KaraokeStartSingRsp;
import net.ihago.ktv.api.biz.KaraokeTerminateSongReq;
import net.ihago.ktv.api.biz.KaraokeTerminateSongRsp;
import net.ihago.ktv.api.biz.ReportAudioPositionReq;
import net.ihago.ktv.api.biz.ReportAudioPositionRsp;
import net.ihago.ktv.api.biz.UserTermOwnConSongListReq;
import net.ihago.ktv.api.biz.UserTermOwnConSongListRes;
import net.ihago.ktv.api.search.DirectlySearchReq;
import net.ihago.ktv.api.search.DirectlySearchRsp;
import net.ihago.ktv.api.search.Get3DSongListReq;
import net.ihago.ktv.api.search.Get3DSongListRes;
import net.ihago.ktv.api.search.GetHotRequest;
import net.ihago.ktv.api.search.GetHotResponse;
import net.ihago.ktv.api.search.GetRankingReq;
import net.ihago.ktv.api.search.GetRankingRsp;
import net.ihago.ktv.api.search.GetSingerReq;
import net.ihago.ktv.api.search.GetSingerRsp;
import net.ihago.ktv.api.search.GetSongBySingerReq;
import net.ihago.ktv.api.search.GetSongBySingerRsp;
import net.ihago.ktv.api.search.GetSuggestRequest;
import net.ihago.ktv.api.search.GetSuggestResponse;
import net.ihago.ktv.api.search.RankingType;
import net.ihago.ktv.api.search.RepoGetRequest;
import net.ihago.ktv.api.search.RepoGetResponse;
import net.ihago.ktv.api.search.SearchRequest;
import net.ihago.ktv.api.search.SearchResponse;
import net.ihago.ktv.api.search.SearchType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    class a extends com.yy.hiyo.proto.callback.k<SearchResponse> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        a(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((SearchResponse) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/searchSong", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((SearchResponse) r1);
        }

        public void x(@Nullable SearchResponse r11) {
            if (r11 != null) goto L6;
            com.yy.hiyo.ktvtool.base.callback.d r0 = this.g;
            int r1 = -1000;
            String r2 = "result is null";
        L4:
            com.yy.hiyo.ktvtool.service.b.a(r0, r1, r2);
        L11:
            long r5 = SystemClock.uptimeMillis() - this.h;
            if (r11 != null) goto L14;
            long r3 = -1;
        L15:
            c.a("ktv/searchSong", r5, true, r3);
            return;
        L14:
            r3 = r11.err_code.longValue();
            goto L15
        L6:
            if (r11.err_code.longValue() != 404) goto L8;
        L10:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r11);
            goto L11
        L8:
            if (com.yy.hiyo.ktvtool.service.b.e(r11.err_code.longValue()) == false) goto L10;
            r0 = this.g;
            r1 = r11.err_code.intValue();
            r2 = "search target song error.";
            goto L4
        }
    }

    class b extends com.yy.hiyo.proto.callback.k<GetHotResponse> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        b(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((GetHotResponse) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/fetchSongLibrary", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((GetHotResponse) r1);
        }

        public void x(@Nullable GetHotResponse r11) {
            if (r11 != null) goto L6;
            com.yy.hiyo.ktvtool.base.callback.d r0 = this.g;
            int r1 = -1000;
            String r2 = "result is null";
        L4:
            com.yy.hiyo.ktvtool.service.b.a(r0, r1, r2);
        L9:
            long r5 = SystemClock.uptimeMillis() - this.h;
            if (r11 != null) goto L12;
            long r3 = -1;
        L13:
            c.a("ktv/fetchSongLibrary", r5, true, r3);
            return;
        L12:
            r3 = r11.err_code.longValue();
            goto L13
        L6:
            if (com.yy.hiyo.ktvtool.service.b.e(r11.err_code.longValue()) == false) goto L8;
            r0 = this.g;
            r1 = r11.err_code.intValue();
            r2 = "fetch song library error.";
            goto L4
        L8:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r11);
            goto L9
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.service.c$c, reason: collision with other inner class name */
    class C2009c extends com.yy.hiyo.proto.callback.k<RepoGetResponse> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        C2009c(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((RepoGetResponse) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/fetchSongByResourceId", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((RepoGetResponse) r1);
        }

        public void x(@Nullable RepoGetResponse r11) {
            if (r11 != null) goto L6;
            com.yy.hiyo.ktvtool.base.callback.d r0 = this.g;
            int r1 = -1000;
            String r2 = "result is null";
        L4:
            com.yy.hiyo.ktvtool.service.b.a(r0, r1, r2);
        L9:
            long r5 = SystemClock.uptimeMillis() - this.h;
            if (r11 != null) goto L12;
            long r3 = -1;
        L13:
            c.a("ktv/fetchSongByResourceId", r5, true, r3);
            return;
        L12:
            r3 = r11.err_code.longValue();
            goto L13
        L6:
            if (com.yy.hiyo.ktvtool.service.b.e(r11.err_code.longValue()) == false) goto L8;
            r0 = this.g;
            r1 = r11.err_code.intValue();
            r2 = "query target song library error.";
            goto L4
        L8:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r11);
            goto L9
        }
    }

    class d extends com.yy.hiyo.proto.callback.k<GetSingerRsp> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        d(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((GetSingerRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/fetchSingers", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((GetSingerRsp) r1);
        }

        public void x(@Nullable GetSingerRsp r9) {
            if (r9 != null) goto L6;
            com.yy.hiyo.ktvtool.base.callback.d r0 = this.g;
            int r1 = -1000;
            String r2 = "result is null";
        L4:
            com.yy.hiyo.ktvtool.service.b.a(r0, r1, r2);
        L9:
            long r3 = -1;
            if (r9 == null) goto L12;
            r3 = r9.err_code.longValue();
        L12:
            long r6 = r3;
            c.a("ktv/fetchSingers", SystemClock.uptimeMillis() - this.h, true, r6);
            return;
        L6:
            if (com.yy.hiyo.ktvtool.service.b.e(r9.err_code.longValue()) == false) goto L8;
            r0 = this.g;
            r1 = r9.err_code.intValue();
            r2 = "fetch all singers error.";
            goto L4
        L8:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r9);
            goto L9
        }
    }

    class e extends com.yy.hiyo.proto.callback.k<GetRankingRsp> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        e(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((GetRankingRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/fetchRankingList", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((GetRankingRsp) r1);
        }

        public void x(@Nullable GetRankingRsp r9) {
            if (r9 != null) goto L6;
            com.yy.hiyo.ktvtool.base.callback.d r0 = this.g;
            int r1 = -1000;
            String r2 = "result is null";
        L4:
            com.yy.hiyo.ktvtool.service.b.a(r0, r1, r2);
        L9:
            long r3 = -1;
            if (r9 == null) goto L12;
            r3 = r9.err_code.longValue();
        L12:
            long r6 = r3;
            c.a("ktv/fetchRankingList", SystemClock.uptimeMillis() - this.h, true, r6);
            return;
        L6:
            if (com.yy.hiyo.ktvtool.service.b.e(r9.err_code.longValue()) == false) goto L8;
            r0 = this.g;
            r1 = r9.err_code.intValue();
            r2 = "fetch ranking error.";
            goto L4
        L8:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r9);
            goto L9
        }
    }

    class f extends com.yy.hiyo.proto.callback.k<GetSongBySingerRsp> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        f(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((GetSongBySingerRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/fetchSingerSongList", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((GetSongBySingerRsp) r1);
        }

        public void x(@Nullable GetSongBySingerRsp r9) {
            if (r9 != null) goto L6;
            com.yy.hiyo.ktvtool.base.callback.d r0 = this.g;
            int r1 = -1000;
            String r2 = "result is null";
        L4:
            com.yy.hiyo.ktvtool.service.b.a(r0, r1, r2);
        L9:
            long r3 = -1;
            if (r9 == null) goto L12;
            r3 = r9.err_code.longValue();
        L12:
            long r6 = r3;
            c.a("ktv/fetchSingerSongList", SystemClock.uptimeMillis() - this.h, true, r6);
            return;
        L6:
            if (com.yy.hiyo.ktvtool.service.b.e(r9.err_code.longValue()) == false) goto L8;
            r0 = this.g;
            r1 = r9.err_code.intValue();
            r2 = "fetch singers song error.";
            goto L4
        L8:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r9);
            goto L9
        }
    }

    class g extends com.yy.hiyo.proto.callback.k<SaveKTVDraftRes> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ c h;

        g(c r1, com.yy.hiyo.ktvtool.base.callback.d r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((SaveKTVDraftRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r3, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((SaveKTVDraftRes) r1, r2, r4);
        }

        public void x(@NonNull SaveKTVDraftRes r1, long r2, String r4) {
            if (r1 != null) goto L4;
            com.yy.hiyo.ktvtool.service.b.a(this.g, -1000, "result is null");
            return;
        L4:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r1);
        }
    }

    class h extends com.yy.hiyo.proto.callback.k<GetKTVDraftListRes> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ c h;

        h(c r1, com.yy.hiyo.ktvtool.base.callback.d r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetKTVDraftListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r3, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetKTVDraftListRes) r1, r2, r4);
        }

        public void x(@NonNull GetKTVDraftListRes r1, long r2, String r4) {
            if (r1 != null) goto L4;
            com.yy.hiyo.ktvtool.service.b.a(this.g, -1000, "result is null");
            return;
        L4:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r1);
        }
    }

    class i extends com.yy.hiyo.proto.callback.k<GetKTVDraftNumRes> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ c h;

        i(c r1, com.yy.hiyo.ktvtool.base.callback.d r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetKTVDraftNumRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r3, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetKTVDraftNumRes) r1, r2, r4);
        }

        public void x(@NonNull GetKTVDraftNumRes r1, long r2, String r4) {
            if (r1 != null) goto L4;
            com.yy.hiyo.ktvtool.service.b.a(this.g, -1000, "result is null");
            return;
        L4:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r1);
        }
    }

    class j extends com.yy.hiyo.proto.callback.k<GetRoomKaraokeInfoRsp> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        j(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((GetRoomKaraokeInfoRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/fetchSongInfo", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((GetRoomKaraokeInfoRsp) r1);
        }

        public void x(@Nullable GetRoomKaraokeInfoRsp r9) {
            if (r9 == null) goto L10;
            CommonRetInfo r0 = r9.common_ret;
            if (r0 == null) goto L10;
            if (com.yy.hiyo.ktvtool.service.b.c(r0) == false) goto L9;
            com.yy.hiyo.ktvtool.base.callback.d r1 = this.g;
            int r2 = r9.common_ret.err_code.intValue();
            String r3 = r9.common_ret.err_string;
        L11:
            com.yy.hiyo.ktvtool.service.b.a(r1, r2, r3);
        L12:
            long r4 = -1;
            if (r9 == null) goto L17;
            CommonRetInfo r10 = r9.common_ret;
            if (r10 == null) goto L17;
            r4 = r10.err_code.intValue();
        L17:
            c.a("ktv/fetchSongInfo", SystemClock.uptimeMillis() - this.h, true, r4);
            return;
        L9:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r9);
        L10:
            r1 = this.g;
            r2 = -1000;
            r3 = "result is null";
            goto L11
        }
    }

    class k extends com.yy.hiyo.proto.callback.k<GetSuggestResponse> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        k(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((GetSuggestResponse) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            super.u(r11, r12);
            c.a("ktv/associateSearch", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((GetSuggestResponse) r1);
        }

        public void x(@Nullable GetSuggestResponse r9) {
            super.v(r9);
            if (r9 != null) goto L6;
            com.yy.hiyo.ktvtool.service.b.a(this.g, -1000, "result is null");
        L12:
            long r0 = -1;
            if (r9 == null) goto L15;
            r0 = r9.err_code.longValue();
        L15:
            long r6 = r0;
            c.a("ktv/associateSearch", SystemClock.uptimeMillis() - this.h, true, r6);
            return;
        L6:
            if (r9.err_code.longValue() == 404) goto L12;
            long r1 = r9.err_code.longValue();
            com.yy.hiyo.ktvtool.base.callback.d r2 = this.g;
            if (r1 != 0) goto L11;
            com.yy.hiyo.ktvtool.service.b.b(r2, r9);
            goto L12
        L11:
            r2.onError(r9.err_code.intValue(), "服务器出错");
            goto L12
        }
    }

    class l extends com.yy.hiyo.proto.callback.k<DirectlySearchRsp> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        l(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((DirectlySearchRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            super.u(r11, r12);
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/directlySearch", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((DirectlySearchRsp) r1);
        }

        public void x(@Nullable DirectlySearchRsp r9) {
            super.v(r9);
            if (r9 != null) goto L7;
            com.yy.hiyo.ktvtool.base.callback.d r0 = this.g;
            int r1 = -1000;
            String r2 = "result is null";
        L5:
            com.yy.hiyo.ktvtool.service.b.a(r0, r1, r2);
        L10:
            long r3 = -1;
            if (r9 == null) goto L13;
            r3 = r9.err_code.longValue();
        L13:
            long r6 = r3;
            c.a("ktv/directlySearch", SystemClock.uptimeMillis() - this.h, true, r6);
            return;
        L7:
            if (com.yy.hiyo.ktvtool.service.b.f(r9.err_code.longValue()) == false) goto L9;
            com.yy.hiyo.ktvtool.service.b.b(this.g, r9);
            goto L10
        L9:
            r0 = this.g;
            r1 = r9.err_code.intValue();
            r2 = "search target song error.";
            goto L5
        }
    }

    class m extends com.yy.hiyo.proto.callback.k<KaraokeSongDragSortRes> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ c h;

        m(c r1, com.yy.hiyo.ktvtool.base.callback.d r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull @NotNull Object r1, long r2, String r4) {
            x((KaraokeSongDragSortRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            com.yy.hiyo.ktvtool.service.b.a(this.g, r4, r3);
            com.yy.base.featurelog.d.a("FTKTVRoomService", "uploadSongDragSort onError code: %d,error: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull @NotNull AndroidMessage r1, long r2, String r4) {
            x((KaraokeSongDragSortRes) r1, r2, r4);
        }

        public void x(@NonNull @NotNull KaraokeSongDragSortRes r2, long r3, String r5) {
            super.w(r2, r3, r5);
            if (com.yy.hiyo.proto.r.u(r3) == true) goto L5;
            com.yy.hiyo.ktvtool.service.b.a(this.g, (int) r3, r5);
            com.yy.base.featurelog.d.a("FTKTVRoomService", "uploadSongDragSort onError code: %d,error: %s", new Object[]{Long.valueOf(r3), r5});
            return;
        L5:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r2);
        }
    }

    class n extends com.yy.hiyo.proto.callback.k<GetConfigRes> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ c h;

        n(c r1, com.yy.hiyo.ktvtool.base.callback.d r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull @NotNull Object r1, long r2, String r4) {
            x((GetConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.ktvtool.service.b.a(this.g, r3, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull @NotNull AndroidMessage r1, long r2, String r4) {
            x((GetConfigRes) r1, r2, r4);
        }

        public void x(@NonNull @NotNull GetConfigRes r2, long r3, String r5) {
            super.w(r2, r3, r5);
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L5;
            com.yy.hiyo.ktvtool.service.b.b(this.g, r2);
            return;
        L5:
            com.yy.hiyo.ktvtool.service.b.a(this.g, (int) r3, r5);
        }
    }

    class o extends com.yy.hiyo.proto.callback.k<Get3DSongListRes> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ c h;

        o(c r1, com.yy.hiyo.ktvtool.base.callback.d r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((Get3DSongListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.l("KTVProtoService", "fetchNewSongList error code: %s, reason: %s", new Object[]{Integer.valueOf(r5), r4});
            com.yy.hiyo.ktvtool.service.b.a(this.g, r5, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((Get3DSongListRes) r1, r2, r4);
        }

        public void x(@NonNull Get3DSongListRes r4, long r5, String r7) {
            super.w(r4, r5, r7);
            com.yy.base.logger.m.l("KTVProtoService", "fetchNewSongList response code: %s, msgTip: %s", new Object[]{Long.valueOf(r5), r7});
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            com.yy.hiyo.ktvtool.service.b.b(this.g, r4);
            return;
        L5:
            com.yy.hiyo.ktvtool.service.b.a(this.g, (int) r5, r7);
        }
    }

    class p extends com.yy.hiyo.proto.callback.k<KaraokeAddSongRsp> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        p(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((KaraokeAddSongRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/addSong", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((KaraokeAddSongRsp) r1);
        }

        public void x(@Nullable KaraokeAddSongRsp r9) {
            com.yy.base.logger.m.l("KTVAddSong", "receive add song response current time: %s", new Object[]{Long.valueOf(System.currentTimeMillis())});
            if (r9 == null) goto L11;
            CommonRetInfo r0 = r9.common_ret;
            if (r0 == null) goto L11;
            if (com.yy.hiyo.ktvtool.service.b.c(r0) == false) goto L10;
            com.yy.hiyo.ktvtool.base.callback.d r1 = this.g;
            int r2 = r9.common_ret.err_code.intValue();
            String r3 = r9.common_ret.err_string;
        L12:
            com.yy.hiyo.ktvtool.service.b.a(r1, r2, r3);
        L13:
            long r4 = -1;
            if (r9 == null) goto L18;
            CommonRetInfo r10 = r9.common_ret;
            if (r10 == null) goto L18;
            r4 = r10.err_code.intValue();
        L18:
            c.a("ktv/addSong", SystemClock.uptimeMillis() - this.h, true, r4);
            return;
        L10:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r9);
        L11:
            r1 = this.g;
            r2 = -1000;
            r3 = "result is null";
            goto L12
        }
    }

    class q extends com.yy.hiyo.proto.callback.k<KaraokeStartSingRsp> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        q(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((KaraokeStartSingRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/startSong", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((KaraokeStartSingRsp) r1);
        }

        public void x(@Nullable KaraokeStartSingRsp r9) {
            if (r9 == null) goto L10;
            CommonRetInfo r0 = r9.common_ret;
            if (r0 == null) goto L10;
            if (com.yy.hiyo.ktvtool.service.b.c(r0) == false) goto L9;
            com.yy.hiyo.ktvtool.base.callback.d r1 = this.g;
            int r2 = r9.common_ret.err_code.intValue();
            String r3 = r9.common_ret.err_string;
        L11:
            com.yy.hiyo.ktvtool.service.b.a(r1, r2, r3);
        L12:
            long r4 = -1;
            if (r9 == null) goto L17;
            CommonRetInfo r10 = r9.common_ret;
            if (r10 == null) goto L17;
            r4 = r10.err_code.intValue();
        L17:
            c.a("ktv/startSong", SystemClock.uptimeMillis() - this.h, true, r4);
            return;
        L9:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r9);
        L10:
            r1 = this.g;
            r2 = -1000;
            r3 = "result is null";
            goto L11
        }
    }

    class r extends com.yy.hiyo.proto.callback.k<KaraokeSongSetTopRsp> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        r(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((KaraokeSongSetTopRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/setTopSong", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((KaraokeSongSetTopRsp) r1);
        }

        public void x(@Nullable KaraokeSongSetTopRsp r9) {
            if (r9 == null) goto L10;
            CommonRetInfo r0 = r9.common_ret;
            if (r0 == null) goto L10;
            if (com.yy.hiyo.ktvtool.service.b.c(r0) == false) goto L9;
            com.yy.hiyo.ktvtool.base.callback.d r1 = this.g;
            int r2 = r9.common_ret.err_code.intValue();
            String r3 = r9.common_ret.err_string;
        L11:
            com.yy.hiyo.ktvtool.service.b.a(r1, r2, r3);
        L12:
            long r4 = -1;
            if (r9 == null) goto L17;
            CommonRetInfo r10 = r9.common_ret;
            if (r10 == null) goto L17;
            r4 = r10.err_code.intValue();
        L17:
            c.a("ktv/setTopSong", SystemClock.uptimeMillis() - this.h, true, r4);
            return;
        L9:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r9);
        L10:
            r1 = this.g;
            r2 = -1000;
            r3 = "result is null";
            goto L11
        }
    }

    class s extends com.yy.hiyo.proto.callback.k<KaraokeDelSongRsp> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        s(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((KaraokeDelSongRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/deleteSong", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((KaraokeDelSongRsp) r1);
        }

        public void x(@Nullable KaraokeDelSongRsp r9) {
            if (r9 == null) goto L10;
            CommonRetInfo r0 = r9.common_ret;
            if (r0 == null) goto L10;
            if (com.yy.hiyo.ktvtool.service.b.c(r0) == false) goto L9;
            com.yy.hiyo.ktvtool.base.callback.d r1 = this.g;
            int r2 = r9.common_ret.err_code.intValue();
            String r3 = r9.common_ret.err_string;
        L11:
            com.yy.hiyo.ktvtool.service.b.a(r1, r2, r3);
        L12:
            long r4 = -1;
            if (r9 == null) goto L17;
            CommonRetInfo r10 = r9.common_ret;
            if (r10 == null) goto L17;
            r4 = r10.err_code.intValue();
        L17:
            c.a("ktv/deleteSong", SystemClock.uptimeMillis() - this.h, true, r4);
            return;
        L9:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r9);
        L10:
            r1 = this.g;
            r2 = -1000;
            r3 = "result is null";
            goto L11
        }
    }

    class t extends com.yy.hiyo.proto.callback.k<KaraokePauseSongRsp> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        t(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((KaraokePauseSongRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/pauseSong", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((KaraokePauseSongRsp) r1);
        }

        public void x(@Nullable KaraokePauseSongRsp r9) {
            if (r9 == null) goto L10;
            CommonRetInfo r0 = r9.common_ret;
            if (r0 == null) goto L10;
            if (com.yy.hiyo.ktvtool.service.b.c(r0) == false) goto L9;
            com.yy.hiyo.ktvtool.base.callback.d r1 = this.g;
            int r2 = r9.common_ret.err_code.intValue();
            String r3 = r9.common_ret.err_string;
        L11:
            com.yy.hiyo.ktvtool.service.b.a(r1, r2, r3);
        L12:
            long r4 = -1;
            if (r9 == null) goto L17;
            CommonRetInfo r10 = r9.common_ret;
            if (r10 == null) goto L17;
            r4 = r10.err_code.intValue();
        L17:
            c.a("ktv/pauseSong", SystemClock.uptimeMillis() - this.h, true, r4);
            return;
        L9:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r9);
        L10:
            r1 = this.g;
            r2 = -1000;
            r3 = "result is null";
            goto L11
        }
    }

    class u extends com.yy.hiyo.proto.callback.k<KaraokeTerminateSongRsp> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ long h;
        final /* synthetic */ c i;

        u(c r1, com.yy.hiyo.ktvtool.base.callback.d r2, long r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((KaraokeTerminateSongRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r12, r11);
            c.a("ktv/terminateSong", SystemClock.uptimeMillis() - this.h, false, r12);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((KaraokeTerminateSongRsp) r1);
        }

        public void x(@Nullable KaraokeTerminateSongRsp r9) {
            if (r9 == null) goto L10;
            CommonRetInfo r0 = r9.common_ret;
            if (r0 == null) goto L10;
            if (com.yy.hiyo.ktvtool.service.b.c(r0) == false) goto L9;
            com.yy.hiyo.ktvtool.base.callback.d r1 = this.g;
            int r2 = r9.common_ret.err_code.intValue();
            String r3 = r9.common_ret.err_string;
        L11:
            com.yy.hiyo.ktvtool.service.b.a(r1, r2, r3);
        L12:
            long r4 = -1;
            if (r9 == null) goto L17;
            CommonRetInfo r10 = r9.common_ret;
            if (r10 == null) goto L17;
            r4 = r10.err_code.intValue();
        L17:
            c.a("ktv/terminateSong", SystemClock.uptimeMillis() - this.h, true, r4);
            return;
        L9:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r9);
        L10:
            r1 = this.g;
            r2 = -1000;
            r3 = "result is null";
            goto L11
        }
    }

    class v extends com.yy.hiyo.proto.callback.k<UserTermOwnConSongListRes> {
        final /* synthetic */ c g;

        v(c r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((UserTermOwnConSongListRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            com.yy.base.logger.m.l("KTVProtoService", "downStageReq fail code:" + r4 + "reason:" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((UserTermOwnConSongListRes) r1);
        }

        public void x(@Nullable UserTermOwnConSongListRes r5) {
            if (r5 != null) goto L5;
        L7:
            com.yy.base.logger.m.l("KTVProtoService", "downStageReq fail: message null", new Object[0]);
            return;
        L5:
            if (r5.result == null) goto L7;
            com.yy.base.logger.m.l("KTVProtoService", "downStageReq code:" + r5.result.errcode, new Object[0]);
        }
    }

    class w extends com.yy.hiyo.proto.callback.k<ReportAudioPositionRsp> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d g;
        final /* synthetic */ c h;

        w(c r1, com.yy.hiyo.ktvtool.base.callback.d r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((ReportAudioPositionRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            com.yy.hiyo.ktvtool.service.b.a(this.g, r3, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((ReportAudioPositionRsp) r1);
        }

        public void x(@Nullable ReportAudioPositionRsp r3) {
            if (r3 == null) goto L10;
            CommonRetInfo r0 = r3.common_ret;
            if (r0 == null) goto L10;
            if (com.yy.hiyo.ktvtool.service.b.c(r0) == false) goto L9;
            com.yy.hiyo.ktvtool.service.b.a(this.g, r3.common_ret.err_code.intValue(), r3.common_ret.err_string);
            return;
        L9:
            com.yy.hiyo.ktvtool.service.b.b(this.g, r3);
            return;
        L10:
            com.yy.hiyo.ktvtool.service.b.a(this.g, -1000, "result is null");
        }
    }

    private static final class x {
        static final c a = null;

        static {
            a = new c(null);
        }
    }

    private c() {
    }

    /* synthetic */ c(j r1) {
        this();
    }

    static /* synthetic */ void a(String r0, long r1, boolean r3, long r4) {
        y(r0, r1, r3, r4);
    }

    public static c n() {
        return x.a;
    }

    private static void y(String r2, long r3, boolean r5, long r6) {
        if (c1.d() == true) goto L7;
        if (d1.g("ktvmetrics", false) == true) goto L7;
        return;
    L7:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L10;
        if (r5 == true) goto L10;
        r6 = 250;
    L10:
        if (r5 == false) goto L12;
        r6 = 0;
    L12:
        com.yy.yylite.commonbase.hiido.i.I(r2, r3, String.valueOf(r6));
    }

    public void b(String r4, com.yy.hiyo.ktvtool.base.callback.d<GetConfigRes> r5) {
        GetConfigReq r0 = new GetConfigReq.Builder().build();
        com.yy.hiyo.proto.r.o().N(r4, r0, new n(this, r5));
    }

    public void c(@NonNull String r4, String r5, String r6, @NonNull com.yy.hiyo.ktvtool.base.callback.d<DirectlySearchRsp> r7) {
        DirectlySearchReq r8 = new DirectlySearchReq.Builder().query(r5).cursor(r6).build();
        long r0 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().N(r4, r8, new l(this, r7, r0));
    }

    public void d(@NonNull String r4) {
        com.yy.base.logger.m.l("KTVProtoService", "downStageReq", new Object[0]);
        UserTermOwnConSongListReq r0 = new UserTermOwnConSongListReq.Builder().build();
        com.yy.hiyo.proto.r.o().I(r4, r0, new v(this));
    }

    public void e(String r6, int r7, int r8, @Nullable com.yy.hiyo.ktvtool.base.callback.d<GetRoomKaraokeInfoRsp> r9) {
        GetRoomKaraokeInfoReq r10 = new GetRoomKaraokeInfoReq.Builder().offset(Integer.valueOf(r7)).query_count(Integer.valueOf(r8)).keys(Arrays.asList(new ExtendKey[]{ExtendKey.Nick, ExtendKey.Avatar, ExtendKey.SongName, ExtendKey.OriginalSinger})).build();
        com.yy.base.logger.m.l("KTVProtoService", "req: %s", new Object[]{r10.toString()});
        com.yy.hiyo.proto.r.o().I(r6, r10, new j(this, r9, SystemClock.uptimeMillis()));
    }

    public void f(@NonNull com.yy.hiyo.ktvtool.base.callback.d<GetKTVDraftListRes> r4) {
        GetKTVDraftListReq r0 = new GetKTVDraftListReq.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        com.yy.hiyo.proto.r.o().M(r0, new h(this, r4));
    }

    public void g(@NonNull com.yy.hiyo.ktvtool.base.callback.d<GetKTVDraftNumRes> r4) {
        GetKTVDraftNumReq r0 = new GetKTVDraftNumReq.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        com.yy.hiyo.proto.r.o().M(r0, new i(this, r4));
    }

    public void h(String r4, String r5, com.yy.hiyo.ktvtool.base.callback.d<Get3DSongListRes> r6) {
        Get3DSongListReq r7 = new Get3DSongListReq.Builder().cursor(r5).build();
        com.yy.base.logger.m.l("KTVProtoService", "fetchNewSongList req: %s", new Object[]{r7.cursor});
        com.yy.hiyo.proto.r.o().N(r4, r7, new o(this, r6));
    }

    public void i(@NonNull String r4, RankingType r5, String r6, @NonNull com.yy.hiyo.ktvtool.base.callback.d<GetRankingRsp> r7) {
        GetRankingReq r8 = new GetRankingReq.Builder().type(r5).cursor(r6).build();
        long r0 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().I(r4, r8, new e(this, r7, r0));
    }

    public void j(@NonNull String r3, long r4, String r6, @NonNull com.yy.hiyo.ktvtool.base.callback.d<GetSongBySingerRsp> r7) {
        GetSongBySingerReq r5 = new GetSongBySingerReq.Builder().singer_id(Long.valueOf(r4)).cursor(r6).build();
        long r8 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().I(r3, r5, new f(this, r7, r8));
    }

    public void k(@NonNull String r6, @NonNull com.yy.hiyo.ktvtool.base.callback.d<GetSingerRsp> r7) {
        GetSingerReq r0 = new GetSingerReq.Builder().build();
        long r1 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().I(r6, r0, new d(this, r7, r1));
    }

    public void l(@NonNull String r5, @NonNull String r6, @NonNull com.yy.hiyo.ktvtool.base.callback.d<RepoGetResponse> r7) {
        RepoGetRequest r8 = new RepoGetRequest.Builder().song_id(r6).build();
        long r0 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().I(r5, r8, new C2009c(this, r7, r0));
    }

    public void m(@NonNull String r5, @NonNull String r6, @NonNull com.yy.hiyo.ktvtool.base.callback.d<GetHotResponse> r7) {
        GetHotRequest r8 = new GetHotRequest.Builder().cursor(r6).build();
        long r0 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().I(r5, r8, new b(this, r7, r0));
    }

    public void o(@NonNull String r5, String r6, com.yy.hiyo.ktvtool.base.callback.d<KaraokeAddSongRsp> r7) {
        KaraokeAddSongReq r8 = new KaraokeAddSongReq.Builder().resource_id(r6).build();
        long r0 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().I(r5, r8, new p(this, r7, r0));
    }

    public void p(@NonNull String r5, String r6, com.yy.hiyo.ktvtool.base.callback.d<KaraokeDelSongRsp> r7) {
        KaraokeDelSongReq r8 = new KaraokeDelSongReq.Builder().song_id(r6).build();
        long r0 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().I(r5, r8, new s(this, r7, r0));
    }

    public void q(@NonNull String r5, String r6, com.yy.hiyo.ktvtool.base.callback.d<KaraokePauseSongRsp> r7) {
        KaraokePauseSongReq r8 = new KaraokePauseSongReq.Builder().song_id(r6).build();
        long r0 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().I(r5, r8, new t(this, r7, r0));
    }

    public void r(@NonNull String r5, String r6, com.yy.hiyo.ktvtool.base.callback.d<KaraokeSongSetTopRsp> r7) {
        KaraokeSongSetTopReq r8 = new KaraokeSongSetTopReq.Builder().song_id(r6).build();
        long r0 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().I(r5, r8, new r(this, r7, r0));
    }

    public void s(@NonNull String r5, String r6, com.yy.hiyo.ktvtool.base.callback.d<KaraokeStartSingRsp> r7) {
        KaraokeStartSingReq r8 = new KaraokeStartSingReq.Builder().song_id(r6).mode(com.yy.hiyo.channel.cbase.module.common.e.a.a()).build();
        long r0 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().I(r5, r8, new q(this, r7, r0));
    }

    public void t(@NonNull String r4, String r5, int r6, com.yy.hiyo.ktvtool.base.callback.d<KaraokeTerminateSongRsp> r7) {
        KaraokeTerminateSongReq r8 = new KaraokeTerminateSongReq.Builder().song_id(r5).flag(Integer.valueOf(r6)).build();
        long r0 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().I(r4, r8, new u(this, r7, r0));
    }

    public void u(@NonNull String r5, String r6, @NonNull com.yy.hiyo.ktvtool.base.callback.d<GetSuggestResponse> r7) {
        GetSuggestRequest r8 = new GetSuggestRequest.Builder().query(r6).build();
        long r0 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().N(r5, r8, new k(this, r7, r0));
    }

    public void v(@NonNull String r3, @NonNull com.yy.hiyo.channel.cbase.module.ktv.bean.a r4, com.yy.hiyo.ktvtool.base.callback.d<ReportAudioPositionRsp> r5) {
        ReportAudioPositionReq r6 = new ReportAudioPositionReq.Builder().pos(com.yy.hiyo.channel.cbase.module.ktv.bean.a.a(r4)).build();
        com.yy.hiyo.proto.r.o().I(r3, r6, new w(this, r5));
    }

    public void w(String r2, String r3, String r4, KTVRoomSongInfo r5, @NonNull com.yy.hiyo.ktvtool.base.callback.d<SaveKTVDraftRes> r6) {
        KTVDraft r7 = new KTVDraft.Builder().digest(r2).audio_url(r3).lyric_url(r4).uid(Long.valueOf(r5.getUid())).song_id(r5.getResourceId()).song_name(r5.getSongName()).cover_url(r5.getCoverImageUrl()).nick(r5.getOriginalSinger()).build();
        SaveKTVDraftReq r8 = new SaveKTVDraftReq.Builder().draft(r7).build();
        com.yy.hiyo.proto.r.o().M(r8, new g(this, r6));
    }

    public void x(@NonNull String r3, String r4, String r5, SearchType r6, @NonNull com.yy.hiyo.ktvtool.base.callback.d<SearchResponse> r7) {
        SearchRequest r8 = new SearchRequest.Builder().query(r4).cursor(r5).type(r6).build();
        long r9 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().I(r3, r8, new a(this, r7, r9));
    }

    public void z(String r2, String r3, String r4, com.yy.hiyo.ktvtool.base.callback.d<KaraokeSongDragSortRes> r5) {
        KaraokeSongDragSortReq r6 = new KaraokeSongDragSortReq.Builder().drag_song_id(r4).after_song_id(r3).build();
        com.yy.hiyo.proto.r.o().N(r2, r6, new m(this, r5));
    }
}
