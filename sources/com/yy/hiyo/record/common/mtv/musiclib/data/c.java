package com.yy.hiyo.record.common.mtv.musiclib.data;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.hiyo.record.common.mtv.musiclib.data.bean.MusicLibRankingInfo;
import com.yy.hiyo.record.data.MusicInfo;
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
import net.ihago.ktv.api.search.GetRankingRsp;
import net.ihago.ktv.api.search.GetSongBySingerRsp;
import net.ihago.ktv.api.search.RankingType;
import net.ihago.ktv.api.search.SearchRecord;
import net.ihago.ktv.api.search.SearchResponse;
import net.ihago.ktv.api.search.SearchType;
import net.ihago.ktv.api.search.Song;

/* JADX INFO: loaded from: classes9.dex */
public class c implements com.yy.hiyo.record.common.mtv.musiclib.data.a {
    private Set<String> a;
    private Set<String> b;
    private Set<String> c;
    private CopyOnWriteArraySet<String> d;
    private CopyOnWriteArrayList<String> e;
    private CopyOnWriteArrayList<MusicInfo> f;
    private List<MusicInfo> g;
    private CopyOnWriteArrayList<MusicInfo> h;
    private String i;
    private String j;
    private ConcurrentHashMap<Integer, MusicLibRankingInfo> k;
    private String l;

    class a implements com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<GetRankingRsp> {
        final /* synthetic */ MusicLibRankingInfo a;
        final /* synthetic */ boolean b;
        final /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a c;
        final /* synthetic */ c d;

        a(c r1, MusicLibRankingInfo r2, boolean r3, com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public void a(@NonNull GetRankingRsp r6) {
            this.a.setCursor(r6.cursor);
            m.l("MusicLibListProvider", "获取排行榜列表 成功 mHasNext:%s, size:%s", new Object[]{r6.has_next, Integer.valueOf(r6.records.size())});
            if (this.b == false) goto L5;
            this.a.getRankingIds().clear();
            this.a.getRankingList().clear();
        L5:
            Iterator<SearchRecord> r0 = r6.records.iterator();
        L7:
            if (r0.hasNext() == false) goto L15;
            SearchRecord r1 = r0.next();
            if (r1 == null) goto L7;
            Song r2 = r1.song;
            if (r2 == null) goto L7;
            MusicInfo r3 = MusicInfo.Companion.a(r2);
            if (this.a.getRankingIds().contains(r3.getSongId()) == true) goto L7;
            this.a.getRankingIds().add(r3.getSongId());
            this.a.getRankingList().add(r3);
            goto L7
        L15:
            com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a r4 = this.c;
            if (r4 == null) goto L28;
            r4.onSuccess(new h(r6.has_next.booleanValue(), this.a.getRankingList(), false));
            return;
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public void onError(int r4, String r5) {
            m.d("MusicLibListProvider", "获取排行榜列表 失败, code:%s", new Object[]{Integer.valueOf(r4)});
            if (this.b == false) goto L8;
            com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a r0 = this.c;
            if (r0 == null) goto L9;
            r0.onError(r4, r5);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull GetRankingRsp r1) {
            a(r1);
        }
    }

    class b implements com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<GetSongBySingerRsp> {
        final /* synthetic */ boolean a;
        final /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a b;
        final /* synthetic */ c c;

        b(c r1, boolean r2, com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(@NonNull GetSongBySingerRsp r6) {
            c.g(this.c, r6.cursor);
            m.l("MusicLibListProvider", "获取排行榜列表 成功 mHasNext:%s, size:%s", new Object[]{r6.has_next, Integer.valueOf(r6.records.size())});
            if (this.a == false) goto L5;
            c.h(this.c).clear();
            c.j(this.c).clear();
        L5:
            Iterator<SearchRecord> r0 = r6.records.iterator();
        L7:
            if (r0.hasNext() == false) goto L15;
            SearchRecord r1 = r0.next();
            if (r1 == null) goto L7;
            Song r2 = r1.song;
            if (r2 == null) goto L7;
            MusicInfo r3 = MusicInfo.Companion.a(r2);
            if (c.h(this.c).contains(r3.getSongId()) == true) goto L7;
            c.h(this.c).add(r3.getSongId());
            c.j(this.c).add(r3);
            goto L7
        L15:
            com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a r4 = this.b;
            if (r4 == null) goto L28;
            r4.onSuccess(new h(r6.has_next.booleanValue(), c.j(this.c), false));
            return;
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public void onError(int r4, String r5) {
            m.d("MusicLibListProvider", "获取排行榜列表 失败, code:%s", new Object[]{Integer.valueOf(r4)});
            if (this.a == false) goto L8;
            com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a r0 = this.b;
            if (r0 == null) goto L9;
            r0.onError(r4, r5);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull GetSongBySingerRsp r1) {
            a(r1);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.record.common.mtv.musiclib.data.c$c, reason: collision with other inner class name */
    class C2259c implements com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<SearchResponse> {
        final /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a a;
        final /* synthetic */ c b;

        C2259c(c r1, com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull SearchResponse r8) {
            m.l("MusicLibListProvider", "searchMusic, onSelected, cursor = %s, hasNext = %s, count = %s", new Object[]{c.k(this.b), r8.has_next, Integer.valueOf(r8.search_records.size())});
            if (TextUtils.isEmpty(c.k(this.b)) == false) goto L5;
            c.m(this.b).clear();
            c.n(this.b).clear();
        L5:
            c.l(this.b, r8.cursor);
            if (r8.search_records.size() <= 0) goto L17;
            Iterator<SearchRecord> r0 = r8.search_records.iterator();
        L9:
            if (r0.hasNext() == false) goto L17;
            SearchRecord r1 = r0.next();
            if (r1 == null) goto L9;
            Song r2 = r1.song;
            if (r2 == null) goto L9;
            MusicInfo r3 = MusicInfo.Companion.a(r2);
            if (c.m(this.b).contains(r3.getSongId()) == true) goto L9;
            c.m(this.b).add(r3.getSongId());
            c.n(this.b).add(r3);
        L17:
            long r4 = r8.err_code.longValue();
            boolean r9 = r8.has_next.booleanValue();
            List r5 = c.n(this.b);
            if (r4 != 404) goto L20;
            h r6 = new h(r9, r5, true);
        L21:
            com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a r10 = this.a;
            if (r10 == null) goto L34;
            r10.onSuccess(r6);
            return;
        L34:
            return;
        L20:
            r6 = new h(r9, r5, false);
            goto L21
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public void onError(int r4, String r5) {
            m.l("MusicLibListProvider", "searchMusic, onError, code = %s, message = %s", new Object[]{Integer.valueOf(r4), r5});
            com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull SearchResponse r1) {
            a(r1);
        }
    }

    class d implements Runnable {
        final /* synthetic */ c a;

        class a extends com.google.gson.reflect.a<List<MusicInfo>> {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }
        }

        d(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] r1 = w1.q0(c.o(com.yy.appbase.account.b.n(), "Music_History"));     // Catch: Exception -> L12
            if (r1 == null) goto L19;
            List r2 = (List) com.yy.base.utils.json.a.k(p1.a(r1), new a(this).getType());     // Catch: Exception -> L12
            if (r.f(r2) == true) goto L20;
            c.q(this.a, new CopyOnWriteArrayList(r2));     // Catch: Exception -> L12
            Iterator r3 = c.p(this.a).iterator();     // Catch: Exception -> L12
        L9:
            if (r3.hasNext() == false) goto L21;
            MusicInfo r4 = (MusicInfo) r3.next();     // Catch: Exception -> L12
            r4.setPlayState(3);     // Catch: Exception -> L12
            r4.setRequested(false);     // Catch: Exception -> L12
            c.r(this.a).add(r4.getSongId());     // Catch: Exception -> L12
            goto L9
        L21:
            return;
        L20:
            return;
        L19:
            return;
        L12:
            e = move-exception;
            m.l("MusicLibListProvider", "cacheMusicHistoryFromFile, exception : %s", new Object[]{e});
        }
    }

    class e implements Runnable {
        final /* synthetic */ c a;

        class a extends com.google.gson.reflect.a<List<String>> {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }
        }

        e(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] r0 = w1.q0(c.o(com.yy.appbase.account.b.n(), "Search_History"));     // Catch: Exception -> L11
            if (r0 == null) goto L18;
            List r1 = (List) com.yy.base.utils.json.a.k(p1.a(r0), new a(this).getType());     // Catch: Exception -> L11
            if (r.f(r1) == true) goto L19;
            c.t(this.a, new CopyOnWriteArrayList(r1));     // Catch: Exception -> L11
            Iterator r2 = c.s(this.a).iterator();     // Catch: Exception -> L11
        L8:
            if (r2.hasNext() == false) goto L20;
            c.i(this.a).add((String) r2.next());     // Catch: Exception -> L11
            goto L8
        L20:
            return;
        L19:
            return;
        L18:
            return;
        L11:
            e = move-exception;
            m.l("MusicLibListProvider", "cacheSearchHistoryFromFile, exception : %s", new Object[]{e});
        }
    }

    class f implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ c b;

        class a extends com.google.gson.reflect.a<List<MusicInfo>> {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }
        }

        class b extends com.google.gson.reflect.a<List<String>> {
            final /* synthetic */ f a;

            b(f r1) {
                this.a = r1;
            }
        }

        f(c r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p1.k(this.a, "Music_History") == false) goto L7;
            ArrayList r0 = new ArrayList(c.p(this.b));
            com.google.gson.reflect.a r1 = new a(this);
        L5:
            String r2 = com.yy.base.utils.json.a.p(r0, r1.getType());
        L10:
            w1.G0(r2, c.o(com.yy.appbase.account.b.n(), this.a));
            return;
        L7:
            if (p1.k(this.a, "Search_History") == false) goto L9;
            r0 = new ArrayList(c.s(this.b));
            r1 = new b(this);
            goto L5
        L9:
            r2 = "";
            goto L10
        }
    }

    class g implements com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<DirectlySearchRsp> {
        final /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a a;
        final /* synthetic */ c b;

        class a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ g c;

            a(g r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a r0 = this.c.a;
                if (r0 == null) goto L6;
                r0.onError(this.a, this.b);
                return;
            }
        }

        g(c r1, com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull DirectlySearchRsp r5) {
            m.l("MusicLibListProvider", "directlySearch, onSuccess, count = %s", new Object[]{Integer.valueOf(r5.search_records.size())});
            c.m(this.b).clear();
            c.n(this.b).clear();
            if (r5.search_records.size() <= 0) goto L15;
            Iterator<SearchRecord> r6 = r5.search_records.iterator();
        L6:
            if (r6.hasNext() == false) goto L15;
            SearchRecord r0 = r6.next();
            if (r0 == null) goto L6;
            Song r1 = r0.song;
            if (r1 == null) goto L6;
            MusicInfo r2 = MusicInfo.Companion.a(r1);
            if (c.m(this.b).contains(r2.getSongId()) == true) goto L6;
            c.m(this.b).add(r2.getSongId());
            r2.setRequested(false);
            c.n(this.b).add(r2);
            if (c.n(this.b).size() <= 50) goto L6;
        L15:
            com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a r7 = this.a;
            if (r7 == null) goto L29;
            r7.onSuccess(c.n(this.b));
            return;
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public void onError(int r4, String r5) {
            m.l("MusicLibListProvider", "directlySearch, onError, code = %s, message = %s", new Object[]{Integer.valueOf(r4), r5});
            u.W(new a(this, r4, r5));
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull DirectlySearchRsp r1) {
            a(r1);
        }
    }

    public static class h {
        public boolean a;
        public List<MusicInfo> b;
        public boolean c;

        public h(boolean r1, List<MusicInfo> r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    public c() {
        this.a = new HashSet();
        this.b = new HashSet();
        this.c = new HashSet();
        this.d = new CopyOnWriteArraySet();
        this.e = new CopyOnWriteArrayList();
        this.f = new CopyOnWriteArrayList();
        this.g = new ArrayList();
        this.h = new CopyOnWriteArrayList();
        this.i = "";
        this.k = new ConcurrentHashMap();
        this.l = "";
    }

    private void A(String r3) {
        if (this.d.contains(r3) == false) goto L5;
        return;
    L5:
        if (this.e.size() < 10) goto L7;
        CopyOnWriteArrayList<String> r0 = this.e;
        this.d.remove(r0.remove(r0.size() - 1));
    L7:
        this.e.add(0, r3);
        this.d.add(r3);
        z("Search_History");
    }

    static /* synthetic */ String g(c r0, String r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ Set h(c r0) {
        return r0.c;
    }

    static /* synthetic */ CopyOnWriteArraySet i(c r0) {
        return r0.d;
    }

    static /* synthetic */ CopyOnWriteArrayList j(c r0) {
        return r0.h;
    }

    static /* synthetic */ String k(c r0) {
        return r0.i;
    }

    static /* synthetic */ String l(c r0, String r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ Set m(c r0) {
        return r0.b;
    }

    static /* synthetic */ List n(c r0) {
        return r0.g;
    }

    static /* synthetic */ String o(long r0, String r2) {
        return w(r0, r2);
    }

    static /* synthetic */ CopyOnWriteArrayList p(c r0) {
        return r0.f;
    }

    static /* synthetic */ CopyOnWriteArrayList q(c r0, CopyOnWriteArrayList r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ Set r(c r0) {
        return r0.a;
    }

    static /* synthetic */ CopyOnWriteArrayList s(c r0) {
        return r0.e;
    }

    static /* synthetic */ CopyOnWriteArrayList t(c r0, CopyOnWriteArrayList r1) {
        r0.e = r1;
        return r1;
    }

    private void u() {
        u.q(new d(this));
    }

    private void v() {
        u.q(new e(this));
    }

    private static String w(long r4, String r6) {
        File r0 = com.yy.base.g.b.getExternalCacheDir();
        if (r0 == null) goto L7;
        return r0.getAbsolutePath() + File.separator + r4 + "_RecordKTV_" + r6 + ".txt";
    L7:
        return "/sdcard/" + com.yy.base.g.m + File.separator + r4 + "_RecordKTV_" + r6 + ".txt";
    }

    private void x() {
        this.k.clear();
        this.k.put(Integer.valueOf(RankingType.kRankingWeek.getValue()), new MusicLibRankingInfo());
        this.k.put(Integer.valueOf(RankingType.kRankingMonth.getValue()), new MusicLibRankingInfo());
        this.k.put(Integer.valueOf(RankingType.kRankingAll.getValue()), new MusicLibRankingInfo());
    }

    private void z(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        u.q(new f(this, r2));
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a
    public void a(String r2) {
        com.yy.hiyo.record.common.mtv.musiclib.data.d.a.f(r2);
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a
    public void b(long r9, boolean r11, com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<h> r12) {
        if (r11 == false) goto L5;
        String r6 = "";
    L6:
        m.l("MusicLibListProvider", "获取排行榜列表 mRoomId:%s, singerid:%s, isRefresh:%s, cursor:%s", new Object[]{this.l, Long.valueOf(r9), Boolean.valueOf(r11), r6});
        if (r6 != null) goto L11;
        if (r12 == null) goto L13;
        r12.onError(-1, "");
        return;
    L13:
        return;
    L11:
        com.yy.hiyo.record.common.mtv.musiclib.data.d.a.d(this.l, r9, r6, new b(this, r11, r12));
        return;
    L5:
        r6 = this.j;
        goto L6
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a
    public void c(MusicInfo r7, boolean r8) {
        m.l("MusicLibListProvider", "updateHistory, musicInfo : %s, isRequested : %s", new Object[]{r7, Boolean.valueOf(r8)});
        if (r7 == null) goto L33;
        if (r8 == true) goto L6;
        Iterator<MusicInfo> r0 = this.f.iterator();
    L22:
        if (r0.hasNext() == false) goto L37;
        MusicInfo r3 = r0.next();
        if (p1.k(r3.getSongId(), r7.getSongId()) == false) goto L22;
        r3.setRequested(r8);
        m.l("MusicLibListProvider", "updateHistory, set request status", new Object[0]);
        return;
    L37:
        return;
    L6:
        if (this.a.contains(r7.getSongId()) == false) goto L8;
        Iterator<MusicInfo> r1 = this.f.iterator();
    L16:
        if (r1.hasNext() == false) goto L36;
        MusicInfo r4 = r1.next();
        if (p1.k(r4.getSongId(), r7.getSongId()) == false) goto L16;
        r4.setRequested(r8);
        m.l("MusicLibListProvider", "updateHistory, refresh request", new Object[0]);
        return;
    L36:
        return;
    L8:
        if (this.f.size() != 20) goto L13;
        CopyOnWriteArrayList<MusicInfo> r2 = this.f;
        MusicInfo r5 = r2.remove(r2.size() - 1);
        if (r5 == null) goto L12;
        this.a.remove(r5.getSongId());
    L12:
        m.l("MusicLibListProvider", "updateHistory, reach limit, remove the first", new Object[0]);
    L13:
        m.l("MusicLibListProvider", "updateHistory, add one to history", new Object[0]);
        r7.setRequested(r8);
        this.a.add(r7.getSongId());
        this.f.add(0, r7);
        z("Music_History");
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a
    public void clearSearchHistory() {
        this.e.clear();
        this.d.clear();
        z("Search_History");
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a
    public void clearSearchResult() {
        this.b.clear();
        this.g.clear();
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a
    public void d(RankingType r7, boolean r8, com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<h> r9) {
        MusicLibRankingInfo r0 = this.k.get(Integer.valueOf(r7.getValue()));
        if (r0 != null) goto L6;
        return;
    L6:
        if (r8 == false) goto L8;
        String r2 = "";
    L9:
        m.l("MusicLibListProvider", "获取排行榜列表 mRoomId:%s, type:%s, isRefresh:%s, cursor:%s", new Object[]{this.l, Integer.valueOf(r7.getValue()), Boolean.valueOf(r8), r2});
        if (r2 != null) goto L14;
        if (r9 == null) goto L16;
        r9.onError(-1, "");
        return;
    L16:
        return;
    L14:
        com.yy.hiyo.record.common.mtv.musiclib.data.d.a.c(this.l, r7, r2, new a(this, r0, r8, r9));
        return;
    L8:
        r2 = r0.getCursor();
        goto L9
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a
    public void e(boolean r9, String r10, SearchType r11, com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<h> r12) {
        if (r9 == false) goto L6;
        this.i = "";
        if (p1.E(r10) == true) goto L6;
        A(r10);
    L6:
        m.l("MusicLibListProvider", "searchMusic, isFirstPage = %s", new Object[]{Boolean.valueOf(r9)});
        com.yy.hiyo.record.common.mtv.musiclib.data.d.a.g(this.l, r10, this.i, r11, new C2259c(this, r12));
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a
    public void f(String r4, String r5, com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<List<MusicInfo>> r6) {
        if (p1.E(r4) == true) goto L5;
        A(r4);
    L5:
        com.yy.hiyo.record.common.mtv.musiclib.data.d.a.b(this.l, r4, r5, new g(this, r6));
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a
    public List<MusicInfo> getMusicHistoryList() {
        return this.f;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a
    public List<String> getSearchHistory() {
        return this.e;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a
    public void onDestroy() {
        this.l = "";
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.f.clear();
        this.g.clear();
        this.h.clear();
        this.i = "";
        this.j = "";
        this.d.clear();
        this.e.clear();
        Iterator<Map.Entry<Integer, MusicLibRankingInfo>> r0 = this.k.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Map.Entry<Integer, MusicLibRankingInfo> r1 = r0.next();
        if (r1.getValue() == null) goto L4;
        r1.getValue().clear();
        goto L4
    }

    public void y() {
        u();
        v();
        x();
    }
}
