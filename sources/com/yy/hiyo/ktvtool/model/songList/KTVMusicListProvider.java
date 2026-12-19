package com.yy.hiyo.ktvtool.model.songList;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.ktvtool.base.bean.KTVRankingInfo;
import com.yy.hiyo.ktvtool.base.common.KTVBaseModel;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import net.ihago.ktv.api.search.DirectlySearchRsp;
import net.ihago.ktv.api.search.Get3DSongListRes;
import net.ihago.ktv.api.search.GetHotResponse;
import net.ihago.ktv.api.search.GetRankingRsp;
import net.ihago.ktv.api.search.GetSongBySingerRsp;
import net.ihago.ktv.api.search.GetSuggestResponse;
import net.ihago.ktv.api.search.ItemRecord;
import net.ihago.ktv.api.search.RankingType;
import net.ihago.ktv.api.search.RepoGetResponse;
import net.ihago.ktv.api.search.SearchRecord;
import net.ihago.ktv.api.search.SearchResponse;
import net.ihago.ktv.api.search.SearchType;
import net.ihago.ktv.api.search.Song;
import net.ihago.ktv.api.search.SuggestedRecord;

/* JADX INFO: loaded from: classes8.dex */
public class KTVMusicListProvider extends KTVBaseModel implements com.yy.hiyo.ktvtool.base.inter.list.a {

    @KvoFieldAnnotation(name = "historyDataChanged")
    private Object historyDataChanged;
    private boolean isDestroy;

    @KvoFieldAnnotation(name = "libraryDataChanged")
    private Object libraryDataChanged;
    private Set<String> mCacheIds;
    private ConcurrentHashMap<String, KTVMusicInfo> mCacheSongMap;
    private String mLibraryCursor;
    private Set<String> mLibraryIds;
    private CopyOnWriteArrayList<KTVMusicInfo> mLibraryList;
    private Set<String> mMusicHistoryIds;
    private CopyOnWriteArrayList<KTVMusicInfo> mMusicHistoryList;
    private ConcurrentHashMap<Integer, KTVRankingInfo> mRankingDataMap;
    private String mRoomId;
    private String mSearchCuror;
    private CopyOnWriteArrayList<String> mSearchHistory;
    private Set<String> mSearchIds;
    private CopyOnWriteArraySet<String> mSearchKeys;
    private List<KTVMusicInfo> mSearchList;
    private String mSingerSongCuror;
    private Set<String> mSingerSongIds;
    private CopyOnWriteArrayList<KTVMusicInfo> mSingerSongList;

    @KvoFieldAnnotation(name = "rankingDataChanged")
    private Object rankingDataChanged;

    @KvoFieldAnnotation(name = "searchDataChanged")
    private Object searchDataChanged;

    @KvoFieldAnnotation(name = "singerSongDataChanged")
    private Object singerSongDataChanged;

    class a implements com.yy.hiyo.channel.cbase.module.ktv.a<KTVMusicInfo> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.e a;
        final /* synthetic */ KTVMusicListProvider b;

        a(KTVMusicListProvider r1, com.yy.hiyo.ktvtool.base.callback.e r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(KTVMusicInfo r3) {
            com.yy.hiyo.ktvtool.base.callback.e r0 = this.a;
            if (r0 == null) goto L5;
            r0.a(r3, false);
        L5:
            com.yy.base.featurelog.d.b("FTKTVList", "getMusicInfo, onSelected : %s", new Object[]{r3});
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public void onFail(int r3, String r4) {
            com.yy.hiyo.ktvtool.base.callback.e r0 = this.a;
            if (r0 == null) goto L5;
            r0.onFail(r4);
        L5:
            com.yy.base.featurelog.d.b("FTKTVList", "getMusicInfo, onFail : code = %s, errorMessage = %s", new Object[]{Integer.valueOf(r3), r4});
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public /* bridge */ /* synthetic */ void onSuccess(KTVMusicInfo r1) {
            a(r1);
        }
    }

    class b implements com.yy.hiyo.ktvtool.base.callback.d<RepoGetResponse> {
        final /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.a a;
        final /* synthetic */ KTVMusicListProvider b;

        b(KTVMusicListProvider r1, com.yy.hiyo.channel.cbase.module.ktv.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull RepoGetResponse r4) {
            if (KTVMusicListProvider.access$000(this.b) == false) goto L5;
            return;
        L5:
            com.yy.base.featurelog.d.b("FTKTVList", "query song onSelected", new Object[0]);
            com.yy.hiyo.channel.cbase.module.ktv.a r0 = this.a;
            if (r0 == null) goto L14;
            ItemRecord r5 = r4.item;
            if (r5 == null) goto L12;
            Song r6 = r5.song;
            if (r6 == null) goto L12;
            r0.onSuccess(KTVMusicInfo.convertTo(r6));
            return;
        L12:
            r0.onFail(-1000, "no response");
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r4, String r5) {
            if (KTVMusicListProvider.access$000(this.b) == false) goto L5;
            return;
        L5:
            com.yy.base.featurelog.d.a("FTKTVList", "query song error: %s", new Object[]{r5});
            com.yy.hiyo.channel.cbase.module.ktv.a r0 = this.a;
            if (r0 == null) goto L9;
            r0.onFail(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull RepoGetResponse r1) {
            a(r1);
        }
    }

    class c implements com.yy.hiyo.ktvtool.base.callback.d<GetSuggestResponse> {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.a b;
        final /* synthetic */ KTVMusicListProvider c;

        class a implements Runnable {
            final /* synthetic */ GetSuggestResponse a;
            final /* synthetic */ c b;

            /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.model.songList.KTVMusicListProvider$c$a$a, reason: collision with other inner class name */
            class RunnableC2004a implements Runnable {
                final /* synthetic */ List a;
                final /* synthetic */ a b;

                RunnableC2004a(a r1, List r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.b.b.b.onSuccess(this.a);
                }
            }

            a(c r1, GetSuggestResponse r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (KTVMusicListProvider.access$000(this.b.c) == false) goto L5;
                return;
            L5:
                List<SuggestedRecord> r0 = this.a.suggested_queries;
                ArrayList r1 = new ArrayList();
                int r2 = 0;
            L7:
                if (r2 >= r0.size()) goto L9;
                SuggestedRecord r3 = r0.get(r2);
                c r4 = this.b;
                String r5 = KTVMusicListProvider.access$1800(r4.c, r4.a, r3.value);
                r1.add(new com.yy.hiyo.ktvtool.base.bean.a.b().d(r5).e(r3).c());
                r2 = r2 + 1;
                goto L7
            L9:
                u.W(new RunnableC2004a(this, r1));
            }
        }

        c(KTVMusicListProvider r1, String r2, com.yy.hiyo.channel.cbase.module.ktv.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(@NonNull GetSuggestResponse r2) {
            u.q(new a(this, r2));
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r1, String r2) {
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull GetSuggestResponse r1) {
            a(r1);
        }
    }

    class d implements com.yy.hiyo.ktvtool.base.callback.d<DirectlySearchRsp> {
        final /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.a a;
        final /* synthetic */ KTVMusicListProvider b;

        class a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ d c;

            a(d r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.cbase.module.ktv.a r0 = this.c.a;
                if (r0 == null) goto L6;
                r0.onFail(this.a, this.b);
                return;
            }
        }

        d(KTVMusicListProvider r1, com.yy.hiyo.channel.cbase.module.ktv.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull DirectlySearchRsp r6) {
            if (KTVMusicListProvider.access$000(this.b) == false) goto L5;
            return;
        L5:
            com.yy.base.featurelog.d.b("FTKTVList", "directlySearch, onSuccess, count = %s", new Object[]{Integer.valueOf(r6.search_records.size())});
            KTVMusicListProvider.access$1000(this.b).clear();
            KTVMusicListProvider.access$1100(this.b).clear();
            if (r6.search_records.size() <= 0) goto L22;
            Iterator<SearchRecord> r7 = r6.search_records.iterator();
        L9:
            if (r7.hasNext() == false) goto L22;
            SearchRecord r1 = r7.next();
            if (r1 == null) goto L9;
            Song r2 = r1.song;
            if (r2 == null) goto L9;
            KTVMusicInfo r3 = KTVMusicInfo.convertTo(r2);
            KTVMusicListProvider.access$400(this.b, r3);
            if (KTVMusicListProvider.access$1000(this.b).contains(r3.getSongId()) == true) goto L9;
            KTVMusicListProvider.access$1000(this.b).add(r3.getSongId());
            if (this.b.getKtvManager().a().isMySong(r3.getSongId()) == false) goto L19;
            r3.setRequested(true);
        L20:
            KTVMusicListProvider.access$1100(this.b).add(r3);
            if (KTVMusicListProvider.access$1100(this.b).size() <= 50) goto L9;
        L19:
            r3.setRequested(false);
        L22:
            com.yy.hiyo.channel.cbase.module.ktv.a r8 = this.a;
            if (r8 == null) goto L36;
            r8.onSuccess(KTVMusicListProvider.access$1100(this.b));
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r4, String r5) {
            com.yy.base.featurelog.d.b("FTKTVList", "directlySearch, onError, code = %s, message = %s", new Object[]{Integer.valueOf(r4), r5});
            u.W(new a(this, r4, r5));
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull DirectlySearchRsp r1) {
            a(r1);
        }
    }

    class e implements com.yy.hiyo.ktvtool.base.callback.d<Get3DSongListRes> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d a;
        final /* synthetic */ KTVMusicListProvider b;

        e(KTVMusicListProvider r1, com.yy.hiyo.ktvtool.base.callback.d r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull Get3DSongListRes r6) {
            if (KTVMusicListProvider.access$000(this.b) == false) goto L5;
            return;
        L5:
            ArrayList r0 = new ArrayList();
            if (r.f(r6.song_lists) == true) goto L19;
            Iterator<ItemRecord> r1 = r6.song_lists.iterator();
        L9:
            if (r1.hasNext() == false) goto L19;
            ItemRecord r2 = r1.next();
            if (r2 == null) goto L9;
            Song r3 = r2.song;
            if (r3 == null) goto L9;
            KTVMusicInfo r4 = KTVMusicInfo.convertTo(r3);
            KTVMusicListProvider.access$400(this.b, r4);
            if (this.b.getKtvManager().a().isMySong(r4.getSongId()) == false) goto L17;
            boolean r5 = true;
        L18:
            r4.setRequested(r5);
            r0.add(r4);
            goto L9
        L17:
            r5 = false;
        L19:
            com.yy.hiyo.ktvtool.base.callback.d r7 = this.a;
            if (r7 == null) goto L30;
            r7.onSuccess(r6);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r2, String r3) {
            com.yy.hiyo.ktvtool.base.callback.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull Get3DSongListRes r1) {
            a(r1);
        }
    }

    class f implements com.yy.hiyo.ktvtool.base.callback.d<GetHotResponse> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d a;
        final /* synthetic */ boolean b;
        final /* synthetic */ KTVMusicListProvider c;

        f(KTVMusicListProvider r1, com.yy.hiyo.ktvtool.base.callback.d r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(@NonNull GetHotResponse r7) {
            if (KTVMusicListProvider.access$000(this.c) == false) goto L5;
            return;
        L5:
            com.yy.base.featurelog.d.b("FTKTVList", "getPagingMusicList, onSelected, cursor = %s, hasNext = %s, count = %s", new Object[]{KTVMusicListProvider.access$100(this.c), r7.has_next, Integer.valueOf(r7.hot_queries.size())});
            if (TextUtils.isEmpty(KTVMusicListProvider.access$100(this.c)) == false) goto L8;
            KTVMusicListProvider.access$200(this.c).clear();
            KTVMusicListProvider.access$300(this.c).clear();
        L8:
            KTVMusicListProvider.access$102(this.c, r7.cursor);
            if (r7.hot_queries.size() <= 0) goto L24;
            Iterator<SearchRecord> r0 = r7.hot_queries.iterator();
        L12:
            if (r0.hasNext() == false) goto L24;
            SearchRecord r1 = r0.next();
            if (r1 == null) goto L12;
            Song r2 = r1.song;
            if (r2 == null) goto L12;
            KTVMusicInfo r3 = KTVMusicInfo.convertTo(r2);
            KTVMusicListProvider.access$400(this.c, r3);
            if (KTVMusicListProvider.access$200(this.c).contains(r3.getSongId()) == true) goto L12;
            KTVMusicListProvider.access$200(this.c).add(r3.getSongId());
            if (this.c.getKtvManager().a().isMySong(r3.getSongId()) == false) goto L22;
            r3.setRequested(true);
        L23:
            KTVMusicListProvider.access$300(this.c).add(r3);
            goto L12
        L22:
            r3.setRequested(false);
        L24:
            com.yy.hiyo.ktvtool.base.bean.h r4 = new com.yy.hiyo.ktvtool.base.bean.h(r7.has_next.booleanValue(), KTVMusicListProvider.access$300(this.c), false);
            com.yy.hiyo.ktvtool.base.callback.d r8 = this.a;
            if (r8 == null) goto L28;
            r8.onSuccess(r4);
        L28:
            if (this.b == false) goto L40;
            KTVMusicListProvider.access$500(this.c, "Music_List");
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r4, String r5) {
            com.yy.base.featurelog.d.b("FTKTVList", "getPagingSongList, onError, code = %s, message = %s", new Object[]{Integer.valueOf(r4), r5});
            com.yy.hiyo.ktvtool.base.callback.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull GetHotResponse r1) {
            a(r1);
        }
    }

    class g implements com.yy.hiyo.ktvtool.base.callback.d<GetRankingRsp> {
        final /* synthetic */ KTVRankingInfo a;
        final /* synthetic */ boolean b;
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d c;
        final /* synthetic */ KTVMusicListProvider d;

        g(KTVMusicListProvider r1, KTVRankingInfo r2, boolean r3, com.yy.hiyo.ktvtool.base.callback.d r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public void a(@NonNull GetRankingRsp r7) {
            if (KTVMusicListProvider.access$000(this.d) == false) goto L5;
            return;
        L5:
            this.a.setCursor(r7.cursor);
            com.yy.base.featurelog.d.b("FTKTVRoomService", "获取排行榜列表 成功 mHasNext:%s, size:%s", new Object[]{r7.has_next, Integer.valueOf(r7.records.size())});
            if (this.b == false) goto L8;
            this.a.getRankingIds().clear();
            this.a.getRankingList().clear();
        L8:
            Iterator<SearchRecord> r0 = r7.records.iterator();
        L10:
            if (r0.hasNext() == false) goto L22;
            SearchRecord r1 = r0.next();
            if (r1 == null) goto L10;
            Song r2 = r1.song;
            if (r2 == null) goto L10;
            KTVMusicInfo r3 = KTVMusicInfo.convertTo(r2);
            KTVMusicListProvider.access$400(this.d, r3);
            if (this.a.getRankingIds().contains(r3.getSongId()) == true) goto L10;
            this.a.getRankingIds().add(r3.getSongId());
            if (this.d.getKtvManager().a().isMySong(r3.getSongId()) == false) goto L20;
            r3.setRequested(true);
        L21:
            this.a.getRankingList().add(r3);
            goto L10
        L20:
            r3.setRequested(false);
            goto L21
        L22:
            com.yy.hiyo.ktvtool.base.callback.d r4 = this.c;
            if (r4 == null) goto L35;
            r4.onSuccess(new com.yy.hiyo.ktvtool.base.bean.h(r7.has_next.booleanValue(), this.a.getRankingList(), false));
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r4, String r5) {
            com.yy.base.featurelog.d.a("FTKTVRoomService", "获取排行榜列表 失败, code:%s", new Object[]{Integer.valueOf(r4)});
            if (this.b == false) goto L8;
            com.yy.hiyo.ktvtool.base.callback.d r0 = this.c;
            if (r0 == null) goto L9;
            r0.onError(r4, r5);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull GetRankingRsp r1) {
            a(r1);
        }
    }

    class h implements com.yy.hiyo.ktvtool.base.callback.d<GetSongBySingerRsp> {
        final /* synthetic */ boolean a;
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d b;
        final /* synthetic */ KTVMusicListProvider c;

        h(KTVMusicListProvider r1, boolean r2, com.yy.hiyo.ktvtool.base.callback.d r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(@NonNull GetSongBySingerRsp r7) {
            if (KTVMusicListProvider.access$000(this.c) == false) goto L5;
            return;
        L5:
            KTVMusicListProvider.access$602(this.c, r7.cursor);
            com.yy.base.featurelog.d.b("FTKTVRoomService", "获取排行榜列表 成功 mHasNext:%s, size:%s", new Object[]{r7.has_next, Integer.valueOf(r7.records.size())});
            if (this.a == false) goto L8;
            KTVMusicListProvider.access$700(this.c).clear();
            KTVMusicListProvider.access$800(this.c).clear();
        L8:
            Iterator<SearchRecord> r0 = r7.records.iterator();
        L10:
            if (r0.hasNext() == false) goto L22;
            SearchRecord r1 = r0.next();
            if (r1 == null) goto L10;
            Song r2 = r1.song;
            if (r2 == null) goto L10;
            KTVMusicInfo r3 = KTVMusicInfo.convertTo(r2);
            KTVMusicListProvider.access$400(this.c, r3);
            if (KTVMusicListProvider.access$700(this.c).contains(r3.getSongId()) == true) goto L10;
            KTVMusicListProvider.access$700(this.c).add(r3.getSongId());
            if (this.c.getKtvManager().a().isMySong(r3.getSongId()) == false) goto L20;
            r3.setRequested(true);
        L21:
            KTVMusicListProvider.access$800(this.c).add(r3);
            goto L10
        L20:
            r3.setRequested(false);
            goto L21
        L22:
            com.yy.hiyo.ktvtool.base.callback.d r4 = this.b;
            if (r4 == null) goto L35;
            r4.onSuccess(new com.yy.hiyo.ktvtool.base.bean.h(r7.has_next.booleanValue(), KTVMusicListProvider.access$800(this.c), false));
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r4, String r5) {
            com.yy.base.featurelog.d.a("FTKTVRoomService", "获取排行榜列表 失败, code:%s", new Object[]{Integer.valueOf(r4)});
            if (this.a == false) goto L8;
            com.yy.hiyo.ktvtool.base.callback.d r0 = this.b;
            if (r0 == null) goto L9;
            r0.onError(r4, r5);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull GetSongBySingerRsp r1) {
            a(r1);
        }
    }

    class i implements com.yy.hiyo.ktvtool.base.callback.d<SearchResponse> {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.d a;
        final /* synthetic */ KTVMusicListProvider b;

        i(KTVMusicListProvider r1, com.yy.hiyo.ktvtool.base.callback.d r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull SearchResponse r8) {
            if (KTVMusicListProvider.access$000(this.b) == false) goto L5;
            return;
        L5:
            com.yy.base.featurelog.d.b("FTKTVList", "searchMusic, onSelected, cursor = %s, hasNext = %s, count = %s", new Object[]{KTVMusicListProvider.access$900(this.b), r8.has_next, Integer.valueOf(r8.search_records.size())});
            if (TextUtils.isEmpty(KTVMusicListProvider.access$900(this.b)) == false) goto L8;
            KTVMusicListProvider.access$1000(this.b).clear();
            KTVMusicListProvider.access$1100(this.b).clear();
        L8:
            KTVMusicListProvider.access$902(this.b, r8.cursor);
            if (r8.search_records.size() <= 0) goto L24;
            Iterator<SearchRecord> r0 = r8.search_records.iterator();
        L12:
            if (r0.hasNext() == false) goto L24;
            SearchRecord r1 = r0.next();
            if (r1 == null) goto L12;
            Song r2 = r1.song;
            if (r2 == null) goto L12;
            KTVMusicInfo r3 = KTVMusicInfo.convertTo(r2);
            KTVMusicListProvider.access$400(this.b, r3);
            if (KTVMusicListProvider.access$1000(this.b).contains(r3.getSongId()) == true) goto L12;
            KTVMusicListProvider.access$1000(this.b).add(r3.getSongId());
            if (this.b.getKtvManager().a().isMySong(r3.getSongId()) == false) goto L22;
            r3.setRequested(true);
        L23:
            KTVMusicListProvider.access$1100(this.b).add(r3);
            goto L12
        L22:
            r3.setRequested(false);
        L24:
            long r4 = r8.err_code.longValue();
            boolean r9 = r8.has_next.booleanValue();
            List r5 = KTVMusicListProvider.access$1100(this.b);
            if (r4 != 404) goto L27;
            com.yy.hiyo.ktvtool.base.bean.h r6 = new com.yy.hiyo.ktvtool.base.bean.h(r9, r5, true);
        L28:
            com.yy.hiyo.ktvtool.base.callback.d r10 = this.a;
            if (r10 == null) goto L41;
            r10.onSuccess(r6);
            return;
        L41:
            return;
        L27:
            r6 = new com.yy.hiyo.ktvtool.base.bean.h(r9, r5, false);
            goto L28
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r4, String r5) {
            com.yy.base.featurelog.d.b("FTKTVList", "searchMusic, onError, code = %s, message = %s", new Object[]{Integer.valueOf(r4), r5});
            com.yy.hiyo.ktvtool.base.callback.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull SearchResponse r1) {
            a(r1);
        }
    }

    class j implements Runnable {
        final /* synthetic */ KTVMusicListProvider a;

        class a extends com.google.gson.reflect.a<List<KTVMusicInfo>> {
            final /* synthetic */ j a;

            a(j r1) {
                this.a = r1;
            }
        }

        j(KTVMusicListProvider r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] r2 = w1.q0(KTVMusicListProvider.access$1300(com.yy.appbase.account.b.n(), KTVMusicListProvider.access$1200(this.a)));     // Catch: Exception -> L16
            if (r2 == null) goto L24;
            List r3 = (List) com.yy.base.utils.json.a.k(p1.a(r2), new a(this).getType());     // Catch: Exception -> L16
            if (r.f(r3) == true) goto L25;
            KTVMusicListProvider.access$1402(this.a, new CopyOnWriteArrayList(r3));     // Catch: Exception -> L16
            Iterator r4 = KTVMusicListProvider.access$1400(this.a).iterator();     // Catch: Exception -> L16
        L8:
            if (r4.hasNext() == false) goto L26;
            KTVMusicInfo r5 = (KTVMusicInfo) r4.next();     // Catch: Exception -> L16
            if (this.a.getKtvManager().a().isMySong(r5.getSongId()) == false) goto L13;
            r5.setRequested(true);     // Catch: Exception -> L16
        L14:
            KTVMusicListProvider.access$1500(this.a).add(r5.getSongId());     // Catch: Exception -> L16
            KTVMusicListProvider.access$400(this.a, r5);     // Catch: Exception -> L16
            goto L8
        L13:
            r5.setRequested(false);     // Catch: Exception -> L16
            goto L14
        L26:
            return;
        L25:
            return;
        L24:
            return;
        L16:
            e = move-exception;
            com.yy.base.featurelog.d.b("FTKTVList", "cacheMusicHistoryFromFile, exception : %s", new Object[]{e});
        }
    }

    class k implements Runnable {
        final /* synthetic */ KTVMusicListProvider a;

        class a extends com.google.gson.reflect.a<List<String>> {
            final /* synthetic */ k a;

            a(k r1) {
                this.a = r1;
            }
        }

        k(KTVMusicListProvider r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] r0 = w1.q0(KTVMusicListProvider.access$1300(com.yy.appbase.account.b.n(), "Search_History"));     // Catch: Exception -> L11
            if (r0 == null) goto L18;
            List r1 = (List) com.yy.base.utils.json.a.k(p1.a(r0), new a(this).getType());     // Catch: Exception -> L11
            if (r.f(r1) == true) goto L19;
            KTVMusicListProvider.access$1602(this.a, new CopyOnWriteArrayList(r1));     // Catch: Exception -> L11
            Iterator r2 = KTVMusicListProvider.access$1600(this.a).iterator();     // Catch: Exception -> L11
        L8:
            if (r2.hasNext() == false) goto L20;
            KTVMusicListProvider.access$1700(this.a).add((String) r2.next());     // Catch: Exception -> L11
            goto L8
        L20:
            return;
        L19:
            return;
        L18:
            return;
        L11:
            e = move-exception;
            com.yy.base.featurelog.d.b("FTKTVList", "cacheSearchHistoryFromFile, exception : %s", new Object[]{e});
        }
    }

    class l implements Runnable {
        final /* synthetic */ KTVMusicListProvider a;

        class a extends com.google.gson.reflect.a<List<KTVMusicInfo>> {
            final /* synthetic */ l a;

            a(l r1) {
                this.a = r1;
            }
        }

        l(KTVMusicListProvider r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] r2 = w1.q0(KTVMusicListProvider.access$1300(com.yy.appbase.account.b.n(), "Music_List"));     // Catch: Exception -> L17
            if (r2 == null) goto L25;
            List r3 = (List) com.yy.base.utils.json.a.k(p1.a(r2), new a(this).getType());     // Catch: Exception -> L17
            if (r.f(r3) == true) goto L15;
            KTVMusicListProvider.access$302(this.a, new CopyOnWriteArrayList(r3));     // Catch: Exception -> L17
            Iterator r4 = KTVMusicListProvider.access$300(this.a).iterator();     // Catch: Exception -> L17
        L9:
            if (r4.hasNext() == false) goto L15;
            KTVMusicInfo r5 = (KTVMusicInfo) r4.next();     // Catch: Exception -> L17
            if (this.a.getKtvManager().a().isMySong(r5.getSongId()) == false) goto L13;
            r5.setRequested(true);     // Catch: Exception -> L17
        L14:
            KTVMusicListProvider.access$400(this.a, r5);     // Catch: Exception -> L17
            goto L9
        L13:
            r5.setRequested(false);     // Catch: Exception -> L17
        L15:
            this.a.setLibraryDataChanged(new Object());     // Catch: Exception -> L17
            return;
        L25:
            return;
        L17:
            e = move-exception;
            com.yy.base.featurelog.d.b("FTKTVList", "cacheMusicListFromFile, exception : %s", new Object[]{e});
        }
    }

    class m implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ KTVMusicListProvider b;

        class a extends com.google.gson.reflect.a<List<KTVMusicInfo>> {
            final /* synthetic */ m a;

            a(m r1) {
                this.a = r1;
            }
        }

        class b extends com.google.gson.reflect.a<List<KTVMusicInfo>> {
            final /* synthetic */ m a;

            b(m r1) {
                this.a = r1;
            }
        }

        class c extends com.google.gson.reflect.a<List<String>> {
            final /* synthetic */ m a;

            c(m r1) {
                this.a = r1;
            }
        }

        m(KTVMusicListProvider r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p1.k(this.a, KTVMusicListProvider.access$1200(this.b)) == false) goto L7;
            ArrayList r0 = new ArrayList(KTVMusicListProvider.access$1400(this.b));
            com.google.gson.reflect.a r1 = new a(this);
        L5:
            String r2 = com.yy.base.utils.json.a.p(r0, r1.getType());
        L13:
            w1.G0(r2, KTVMusicListProvider.access$1300(com.yy.appbase.account.b.n(), this.a));
            return;
        L7:
            if (p1.k(this.a, "Music_List") == false) goto L10;
            r0 = new ArrayList(KTVMusicListProvider.access$300(this.b));
            r1 = new b(this);
            goto L5
        L10:
            if (p1.k(this.a, "Search_History") == false) goto L12;
            r0 = new ArrayList(KTVMusicListProvider.access$1600(this.b));
            r1 = new c(this);
            goto L5
        L12:
            r2 = "";
            goto L13
        }
    }

    class n implements Runnable {
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.e a;
        final /* synthetic */ KTVMusicInfo b;
        final /* synthetic */ KTVMusicListProvider c;

        n(KTVMusicListProvider r1, com.yy.hiyo.ktvtool.base.callback.e r2, KTVMusicInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.ktvtool.base.callback.e r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(this.b, true);
            return;
        }
    }

    public KTVMusicListProvider(com.yy.hiyo.ktvtool.base.common.d r2) {
        super(r2);
        this.mLibraryIds = new HashSet();
        this.mMusicHistoryIds = new HashSet();
        this.mSearchIds = new HashSet();
        this.mSingerSongIds = new HashSet();
        this.mCacheIds = new HashSet();
        this.mSearchKeys = new CopyOnWriteArraySet();
        this.mSearchHistory = new CopyOnWriteArrayList();
        this.mLibraryList = new CopyOnWriteArrayList();
        this.mMusicHistoryList = new CopyOnWriteArrayList();
        this.mSearchList = new ArrayList();
        this.mSingerSongList = new CopyOnWriteArrayList();
        this.mSearchCuror = "";
        this.mCacheSongMap = new ConcurrentHashMap();
        this.mRankingDataMap = new ConcurrentHashMap();
        this.libraryDataChanged = new Object();
        this.historyDataChanged = new Object();
        this.searchDataChanged = new Object();
        this.rankingDataChanged = new Object();
        this.singerSongDataChanged = new Object();
        this.mRoomId = "";
        this.isDestroy = false;
    }

    static /* synthetic */ boolean access$000(KTVMusicListProvider r0) {
        return r0.isDestroy;
    }

    static /* synthetic */ String access$100(KTVMusicListProvider r0) {
        return r0.mLibraryCursor;
    }

    static /* synthetic */ Set access$1000(KTVMusicListProvider r0) {
        return r0.mSearchIds;
    }

    static /* synthetic */ String access$102(KTVMusicListProvider r0, String r1) {
        r0.mLibraryCursor = r1;
        return r1;
    }

    static /* synthetic */ List access$1100(KTVMusicListProvider r0) {
        return r0.mSearchList;
    }

    static /* synthetic */ String access$1200(KTVMusicListProvider r0) {
        return r0.getMusicHistoryFileName();
    }

    static /* synthetic */ String access$1300(long r0, String r2) {
        return getPath(r0, r2);
    }

    static /* synthetic */ CopyOnWriteArrayList access$1400(KTVMusicListProvider r0) {
        return r0.mMusicHistoryList;
    }

    static /* synthetic */ CopyOnWriteArrayList access$1402(KTVMusicListProvider r0, CopyOnWriteArrayList r1) {
        r0.mMusicHistoryList = r1;
        return r1;
    }

    static /* synthetic */ Set access$1500(KTVMusicListProvider r0) {
        return r0.mMusicHistoryIds;
    }

    static /* synthetic */ CopyOnWriteArrayList access$1600(KTVMusicListProvider r0) {
        return r0.mSearchHistory;
    }

    static /* synthetic */ CopyOnWriteArrayList access$1602(KTVMusicListProvider r0, CopyOnWriteArrayList r1) {
        r0.mSearchHistory = r1;
        return r1;
    }

    static /* synthetic */ CopyOnWriteArraySet access$1700(KTVMusicListProvider r0) {
        return r0.mSearchKeys;
    }

    static /* synthetic */ String access$1800(KTVMusicListProvider r0, String r1, String r2) {
        return r0.stringMax(r1, r2);
    }

    static /* synthetic */ Set access$200(KTVMusicListProvider r0) {
        return r0.mLibraryIds;
    }

    static /* synthetic */ CopyOnWriteArrayList access$300(KTVMusicListProvider r0) {
        return r0.mLibraryList;
    }

    static /* synthetic */ CopyOnWriteArrayList access$302(KTVMusicListProvider r0, CopyOnWriteArrayList r1) {
        r0.mLibraryList = r1;
        return r1;
    }

    static /* synthetic */ void access$400(KTVMusicListProvider r0, KTVMusicInfo r1) {
        r0.addMusicToCache(r1);
    }

    static /* synthetic */ void access$500(KTVMusicListProvider r0, String r1) {
        r0.updateFile(r1);
    }

    static /* synthetic */ String access$602(KTVMusicListProvider r0, String r1) {
        r0.mSingerSongCuror = r1;
        return r1;
    }

    static /* synthetic */ Set access$700(KTVMusicListProvider r0) {
        return r0.mSingerSongIds;
    }

    static /* synthetic */ CopyOnWriteArrayList access$800(KTVMusicListProvider r0) {
        return r0.mSingerSongList;
    }

    static /* synthetic */ String access$900(KTVMusicListProvider r0) {
        return r0.mSearchCuror;
    }

    static /* synthetic */ String access$902(KTVMusicListProvider r0, String r1) {
        r0.mSearchCuror = r1;
        return r1;
    }

    private void addMusicToCache(KTVMusicInfo r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (this.mCacheIds.contains(r3.getSongId()) == true) goto L8;
        this.mCacheIds.add(r3.getSongId());
        this.mCacheSongMap.put(r3.getSongId(), r3);
        com.yy.base.featurelog.d.b("FTKTVList", "addMusicToCache, songId : %s", new Object[]{r3.getSongId()});
        return;
    }

    private void cacheMusicHistoryFromFile() {
        u.q(new j(this));
    }

    private void cacheMusicListFromFile() {
        u.q(new l(this));
    }

    private void cacheSearchHistoryFromFile() {
        u.q(new k(this));
    }

    private String getMusicHistoryFileName() {
        com.yy.hiyo.ktvtool.base.common.f r0 = this.mContext;
        if (r0 != null) goto L5;
        return "Music_History";
    L5:
        if (r0.a().getChannel().R2().yf().isKtv3D() == false) goto L10;
        return "Music_History_Ktv_3d";
    L10:
        return "Music_History";
    }

    private static String getPath(long r4, String r6) {
        File r0 = com.yy.base.g.b.getExternalCacheDir();
        if (r0 == null) goto L7;
        return r0.getAbsolutePath() + File.separator + r4 + "_KTV_" + r6 + ".txt";
    L7:
        return "/sdcard/" + com.yy.base.g.m + File.separator + r4 + "_KTV_" + r6 + ".txt";
    }

    private void initRankingDataList() {
        this.mRankingDataMap.clear();
        this.mRankingDataMap.put(Integer.valueOf(RankingType.kRankingWeek.getValue()), new KTVRankingInfo());
        this.mRankingDataMap.put(Integer.valueOf(RankingType.kRankingMonth.getValue()), new KTVRankingInfo());
        this.mRankingDataMap.put(Integer.valueOf(RankingType.kRankingAll.getValue()), new KTVRankingInfo());
    }

    private String stringMax(String r11, String r12) {
        if (r11.length() >= r12.length()) goto L6;
        r12 = r11;
        r11 = r12;
    L6:
        if (r11.contains(r12) == false) goto L8;
        return r12;
    L8:
        String r1 = null;
        int r2 = 0;
        boolean r3 = false;
    L10:
        if (r2 >= r12.length()) goto L27;
        int r4 = 0;
    L12:
        if (r4 > r2) goto L22;
        String r5 = r12.substring(r4, (r12.length() - r2) + r4);
        System.out.println("第" + r2 + "次比较：" + r5);
        ArrayList r6 = new ArrayList();
        dfs("", r5, r6, 0);
        int r7 = 0;
    L15:
        if (r7 >= r6.size()) goto L20;
        String r8 = r6.get(r7);
        if (r11.contains(r8) == true) goto L18;
        r7 = r7 + 1;
        goto L15
    L18:
        r1 = r8;
        r3 = true;
    L20:
        r4 = r4 + 1;
        goto L12
    L22:
        if (r12.substring(0, r12.length() - r2).length() == 2) goto L23;
        if (r3 == true) goto L27;
        r2 = r2 + 1;
        goto L10
    L23:
        System.out.println("没有相同的子字符串");
    L27:
        return r1;
    }

    private void updateFile(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        u.q(new m(this, r2));
        return;
    }

    private void updateHistory(KTVMusicInfo r8, boolean r9) {
        com.yy.base.featurelog.d.b("FTKTVList", "updateHistory, musicInfo : %s, isRequested : %s", new Object[]{r8, Boolean.valueOf(r9)});
        if (r8 == null) goto L34;
        if (r9 == true) goto L6;
        Iterator<KTVMusicInfo> r0 = this.mMusicHistoryList.iterator();
    L22:
        if (r0.hasNext() == false) goto L26;
        KTVMusicInfo r3 = r0.next();
        if (p1.k(r3.getSongId(), r8.getSongId()) == false) goto L22;
        r3.setRequested(r9);
        com.yy.base.featurelog.d.b("FTKTVList", "updateHistory, set request status", new Object[0]);
    L26:
        setHistoryDataChanged(new Object());
        return;
    L6:
        if (this.mMusicHistoryIds.contains(r8.getSongId()) == false) goto L8;
        Iterator<KTVMusicInfo> r1 = this.mMusicHistoryList.iterator();
    L16:
        if (r1.hasNext() == false) goto L26;
        KTVMusicInfo r4 = r1.next();
        if (p1.k(r4.getSongId(), r8.getSongId()) == false) goto L16;
        r4.setRequested(r9);
        com.yy.base.featurelog.d.b("FTKTVList", "updateHistory, add one to history", new Object[0]);
        goto L26
    L8:
        if (this.mMusicHistoryList.size() != 20) goto L13;
        CopyOnWriteArrayList<KTVMusicInfo> r2 = this.mMusicHistoryList;
        KTVMusicInfo r5 = r2.remove(r2.size() - 1);
        if (r5 == null) goto L12;
        this.mMusicHistoryIds.remove(r5.getSongId());
    L12:
        com.yy.base.featurelog.d.b("FTKTVList", "updateHistory, reach limit, remove the first", new Object[0]);
    L13:
        com.yy.base.featurelog.d.b("FTKTVList", "updateHistory, add one to history", new Object[0]);
        r8.setRequested(r9);
        this.mMusicHistoryIds.add(r8.getSongId());
        this.mMusicHistoryList.add(0, r8);
        updateFile(getMusicHistoryFileName());
        goto L26
    }

    private void updateSearchHistory(String r3) {
        if (this.mSearchKeys.contains(r3) == false) goto L5;
        return;
    L5:
        if (this.mSearchHistory.size() < 10) goto L7;
        CopyOnWriteArrayList<String> r0 = this.mSearchHistory;
        this.mSearchKeys.remove(r0.remove(r0.size() - 1));
    L7:
        this.mSearchHistory.add(0, r3);
        this.mSearchKeys.add(r3);
        updateFile("Search_History");
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.list.a
    public void clearSearchHistory() {
        this.mSearchHistory.clear();
        this.mSearchKeys.clear();
        updateFile("Search_History");
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.list.a
    public void clearSearchResult() {
        this.mSearchIds.clear();
        this.mSearchList.clear();
    }

    public void dfs(String r3, String r4, List<String> r5, int r6) {
        if (r6 != r4.length()) goto L5;
        r5.add(r3);
        return;
    L5:
        char r0 = r4.charAt(r6);
        if (Character.isLetter(r0) == true) goto L8;
        String r7 = r3 + r0;
        int r8 = r6 + 1;
    L9:
        dfs(r7, r4, r5, r8);
        return;
    L8:
        char r1 = Character.toLowerCase(r0);
        r8 = r6 + 1;
        dfs(r3 + r1, r4, r5, r8);
        r7 = r3 + Character.toUpperCase(r1);
        goto L9
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.list.a
    public void directlySearch(String r4, String r5, com.yy.hiyo.channel.cbase.module.ktv.a<List<KTVMusicInfo>> r6) {
        if (p1.E(r4) == true) goto L5;
        updateSearchHistory(r4);
    L5:
        com.yy.hiyo.ktvtool.service.c.n().c(this.mRoomId, r4, r5, new d(this, r6));
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.list.a
    public void fetchNewSongList(String r4, com.yy.hiyo.ktvtool.base.callback.d<Get3DSongListRes> r5) {
        com.yy.hiyo.ktvtool.service.c.n().h(this.mRoomId, r4, new e(this, r5));
    }

    public List<KTVMusicInfo> getLibraryList() {
        return this.mLibraryList;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.list.a
    public List<KTVMusicInfo> getMusicHistoryList() {
        return this.mMusicHistoryList;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.list.a
    public KTVMusicInfo getMusicInfo(String r6, @NonNull com.yy.hiyo.ktvtool.base.callback.e<KTVMusicInfo> r7) {
        com.yy.base.featurelog.d.b("FTKTVList", "getMusicInfo, resourceId : %s", new Object[]{r6});
        KTVMusicInfo r1 = this.mCacheSongMap.get(r6);
        if (r1 != null) goto L5;
        com.yy.base.featurelog.d.b("FTKTVList", "getMusicInfo, cache does not have the music, get from server", new Object[0]);
        queryMusic(r6, new a(this, r7));
        return null;
    L5:
        if (u.O() == false) goto L8;
        if (r7 == null) goto L9;
        r7.a(r1, true);
    L9:
        com.yy.base.featurelog.d.b("FTKTVList", "getMusicInfo, get music from cache, songInfo : %s", new Object[]{r1});
        return r1;
    L8:
        u.W(new n(this, r7, r1));
        goto L9
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.list.a
    public void getPagingMusicList(boolean r5, com.yy.hiyo.ktvtool.base.callback.d<com.yy.hiyo.ktvtool.base.bean.h> r6) {
        if (r5 == false) goto L5;
        this.mLibraryCursor = "";
    L7:
        com.yy.base.featurelog.d.b("FTKTVList", "getPagingMusicList, isFirstPage = %s", new Object[]{Boolean.valueOf(r5)});
        com.yy.hiyo.ktvtool.service.c.n().m(this.mRoomId, this.mLibraryCursor, new f(this, r6, r5));
        return;
    L5:
        if (this.mLibraryCursor != null) goto L7;
    }

    public ConcurrentHashMap<Integer, KTVRankingInfo> getRankingDataMap() {
        return this.mRankingDataMap;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.list.a
    public void getRankingList(RankingType r8, boolean r9, com.yy.hiyo.ktvtool.base.callback.d<com.yy.hiyo.ktvtool.base.bean.h> r10) {
        KTVRankingInfo r0 = this.mRankingDataMap.get(Integer.valueOf(r8.getValue()));
        if (r0 != null) goto L7;
        com.yy.base.featurelog.d.b("FTKTVRoomService", "获取排行榜列表 rankingInfo=null", new Object[0]);
        return;
    L7:
        if (r9 == false) goto L9;
        String r4 = "";
    L10:
        com.yy.base.featurelog.d.b("FTKTVRoomService", "获取排行榜列表 mRoomId:%s, type:%s, isRefresh:%s, cursor:%s", new Object[]{this.mRoomId, Integer.valueOf(r8.getValue()), Boolean.valueOf(r9), r4});
        if (r4 != null) goto L15;
        if (r10 == null) goto L17;
        r10.onError(-1, "");
        return;
    L17:
        return;
    L15:
        com.yy.hiyo.ktvtool.service.c.n().i(this.mRoomId, r8, r4, new g(this, r0, r9, r10));
        return;
    L9:
        r4 = r0.getCursor();
        goto L10
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.list.a
    public List<String> getSearchHistory() {
        return this.mSearchHistory;
    }

    public List<KTVMusicInfo> getSearchResult() {
        return this.mSearchList;
    }

    public List<KTVMusicInfo> getSingerSongList() {
        return this.mSingerSongList;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.list.a
    public void getSingerSongList(long r9, boolean r11, com.yy.hiyo.ktvtool.base.callback.d<com.yy.hiyo.ktvtool.base.bean.h> r12) {
        if (r11 == false) goto L5;
        String r6 = "";
    L6:
        com.yy.base.featurelog.d.b("FTKTVRoomService", "获取排行榜列表 mRoomId:%s, singerid:%s, isRefresh:%s, cursor:%s", new Object[]{this.mRoomId, Long.valueOf(r9), Boolean.valueOf(r11), r6});
        if (r6 != null) goto L11;
        if (r12 == null) goto L13;
        r12.onError(-1, "");
        return;
    L13:
        return;
    L11:
        com.yy.hiyo.ktvtool.service.c.n().j(this.mRoomId, r9, r6, new h(this, r11, r12));
        return;
    L5:
        r6 = this.mSingerSongCuror;
        goto L6
    }

    public void ktvAssociateSearch(String r4, @NonNull com.yy.hiyo.channel.cbase.module.ktv.a<List<com.yy.hiyo.ktvtool.base.bean.a>> r5) {
        com.yy.hiyo.ktvtool.service.c.n().u(this.mRoomId, r4, new c(this, r4, r5));
    }

    @Override // com.yy.hiyo.ktvtool.base.common.KTVBaseModel, com.yy.hiyo.ktvtool.base.common.e
    public void onCreate(com.yy.hiyo.ktvtool.base.common.f r1) {
        super.onCreate(r1);
        this.mRoomId = r1.b().getRoomId();
        cacheMusicHistoryFromFile();
        cacheSearchHistoryFromFile();
        cacheMusicListFromFile();
        initRankingDataList();
    }

    @Override // com.yy.hiyo.ktvtool.base.common.KTVBaseModel, com.yy.hiyo.ktvtool.base.common.e
    public void onDestroy() {
        super.onDestroy();
        this.isDestroy = true;
        this.mRoomId = "";
        this.mLibraryIds.clear();
        this.mMusicHistoryIds.clear();
        this.mSearchIds.clear();
        this.mCacheIds.clear();
        this.mSingerSongIds.clear();
        this.mLibraryList.clear();
        this.mMusicHistoryList.clear();
        this.mSearchList.clear();
        this.mSingerSongList.clear();
        this.mLibraryCursor = "";
        this.mSearchCuror = "";
        this.mSingerSongCuror = "";
        this.mCacheSongMap.clear();
        this.mSearchKeys.clear();
        this.mSearchHistory.clear();
        Iterator<Map.Entry<Integer, KTVRankingInfo>> r0 = this.mRankingDataMap.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Map.Entry<Integer, KTVRankingInfo> r1 = r0.next();
        if (r1.getValue() == null) goto L4;
        r1.getValue().clear();
        goto L4
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.list.a
    public void queryMusic(@NonNull String r4, @NonNull com.yy.hiyo.channel.cbase.module.ktv.a<KTVMusicInfo> r5) {
        com.yy.base.featurelog.d.b("FTKTVList", "query song resource id: %s", new Object[]{r4});
        com.yy.hiyo.ktvtool.service.c.n().l(this.mRoomId, r4, new b(this, r5));
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.list.a
    public void searchMusic(boolean r9, String r10, SearchType r11, com.yy.hiyo.ktvtool.base.callback.d<com.yy.hiyo.ktvtool.base.bean.h> r12) {
        if (r9 == false) goto L6;
        this.mSearchCuror = "";
        if (p1.E(r10) == true) goto L6;
        updateSearchHistory(r10);
    L6:
        com.yy.base.featurelog.d.b("FTKTVList", "searchMusic, isFirstPage = %s", new Object[]{Boolean.valueOf(r9)});
        com.yy.hiyo.ktvtool.service.c.n().x(this.mRoomId, r10, this.mSearchCuror, r11, new i(this, r12));
    }

    public void setHistoryDataChanged(Object r2) {
        setValue("historyDataChanged", r2);
    }

    public void setLibraryDataChanged(Object r2) {
        setValue("libraryDataChanged", r2);
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.list.a
    public void setMusicRequestStatus(String r9, boolean r10) {
        com.yy.base.featurelog.d.b("FTKTVList", "setMusicRequestStatus, songId = %s, isRequested = %s", new Object[]{r9, Boolean.valueOf(r10)});
        Iterator<KTVMusicInfo> r0 = this.mLibraryList.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        KTVMusicInfo r4 = r0.next();
        if (r4 == null) goto L4;
        if (p1.k(r9, r4.getSongId()) == false) goto L4;
        r4.setRequested(r10);
        com.yy.base.featurelog.d.b("FTKTVList", "setMusicRequestStatus, set music library", new Object[0]);
        goto L4
    L10:
        Iterator<KTVMusicInfo> r1 = this.mSearchList.iterator();
    L12:
        if (r1.hasNext() == false) goto L18;
        KTVMusicInfo r5 = r1.next();
        if (r5 == null) goto L12;
        if (p1.k(r9, r5.getSongId()) == false) goto L12;
        r5.setRequested(r10);
        com.yy.base.featurelog.d.b("FTKTVList", "setMusicRequestStatus, set search result", new Object[0]);
        goto L12
    L18:
        Iterator<Map.Entry<Integer, KTVRankingInfo>> r2 = this.mRankingDataMap.entrySet().iterator();
    L20:
        if (r2.hasNext() == false) goto L33;
        Map.Entry<Integer, KTVRankingInfo> r6 = r2.next();
        if (r6 == null) goto L20;
        if (r6.getValue() == null) goto L20;
        Iterator<KTVMusicInfo> r7 = r6.getValue().getRankingList().iterator();
    L27:
        if (r7.hasNext() == false) goto L20;
        KTVMusicInfo r8 = r7.next();
        if (r8 == null) goto L27;
        if (p1.k(r9, r8.getSongId()) == false) goto L27;
        r8.setRequested(r10);
        com.yy.base.featurelog.d.b("FTKTVList", "setMusicRequestStatus, set ranking result. type:%s", new Object[]{r6.getKey()});
        goto L27
    L33:
        Iterator<KTVMusicInfo> r3 = this.mSingerSongList.iterator();
    L35:
        if (r3.hasNext() == false) goto L41;
        KTVMusicInfo r11 = r3.next();
        if (r11 == null) goto L35;
        if (p1.k(r9, r11.getSongId()) == false) goto L35;
        r11.setRequested(r10);
        com.yy.base.featurelog.d.b("FTKTVList", "setMusicRequestStatus, set singerSong result", new Object[0]);
        goto L35
    L41:
        updateHistory(getMusicInfo(r9, null), r10);
        setLibraryDataChanged(new Object());
        setSearchDataChanged(new Object());
        setRankingDataChanged(new Object());
        setSingerSongDataChanged(new Object());
    }

    public void setRankingDataChanged(Object r2) {
        setValue("rankingDataChanged", r2);
    }

    public void setSearchDataChanged(Object r2) {
        setValue("searchDataChanged", r2);
    }

    public void setSingerSongDataChanged(Object r2) {
        setValue("singerSongDataChanged", r2);
    }
}
