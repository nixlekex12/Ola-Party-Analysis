package com.yy.hiyo.ktvtool.base.inter.list;

import androidx.annotation.NonNull;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.ktvtool.base.bean.h;
import com.yy.hiyo.ktvtool.base.callback.d;
import com.yy.hiyo.ktvtool.base.callback.e;
import java.util.List;
import net.ihago.ktv.api.search.Get3DSongListRes;
import net.ihago.ktv.api.search.RankingType;
import net.ihago.ktv.api.search.SearchType;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    void clearSearchHistory();

    void clearSearchResult();

    void directlySearch(String r1, String r2, com.yy.hiyo.channel.cbase.module.ktv.a<List<KTVMusicInfo>> r3);

    void fetchNewSongList(String r1, d<Get3DSongListRes> r2);

    List<KTVMusicInfo> getMusicHistoryList();

    KTVMusicInfo getMusicInfo(String r1, e<KTVMusicInfo> r2);

    void getPagingMusicList(boolean r1, d<h> r2);

    void getRankingList(RankingType r1, boolean r2, d<h> r3);

    List<String> getSearchHistory();

    void getSingerSongList(long r1, boolean r3, d<h> r4);

    void queryMusic(@NonNull String r1, @NonNull com.yy.hiyo.channel.cbase.module.ktv.a<KTVMusicInfo> r2);

    void searchMusic(boolean r1, String r2, SearchType r3, d<h> r4);

    void setMusicRequestStatus(String r1, boolean r2);
}
