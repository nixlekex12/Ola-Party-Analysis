package com.yy.hiyo.record.common.mtv.musiclib.data;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.yy.hiyo.record.data.MusicInfo;
import java.util.List;
import net.ihago.ktv.api.search.RankingType;
import net.ihago.ktv.api.search.SearchType;

/* JADX INFO: loaded from: classes9.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.record.common.mtv.musiclib.data.a$a, reason: collision with other inner class name */
    public interface InterfaceC2258a<T> {
        @MainThread
        void onError(int r1, String r2);

        @MainThread
        void onSuccess(@NonNull T r1);
    }

    void a(String r1);

    void b(long r1, boolean r3, InterfaceC2258a<c.h> r4);

    void c(MusicInfo r1, boolean r2);

    void clearSearchHistory();

    void clearSearchResult();

    void d(RankingType r1, boolean r2, InterfaceC2258a<c.h> r3);

    void e(boolean r1, String r2, SearchType r3, InterfaceC2258a<c.h> r4);

    void f(String r1, String r2, InterfaceC2258a<List<MusicInfo>> r3);

    List<MusicInfo> getMusicHistoryList();

    List<String> getSearchHistory();

    void onDestroy();
}
