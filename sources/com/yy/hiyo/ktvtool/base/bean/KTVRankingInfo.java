package com.yy.hiyo.ktvtool.base.bean;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class KTVRankingInfo {
    private String mCursor;
    private Set<String> mRankingIds;
    private CopyOnWriteArrayList<KTVMusicInfo> mRankingList;

    public KTVRankingInfo() {
        this.mCursor = "";
        this.mRankingList = new CopyOnWriteArrayList();
        this.mRankingIds = new HashSet();
    }

    public void clear() {
        this.mCursor = "";
        this.mRankingList.clear();
        this.mRankingIds.clear();
    }

    public String getCursor() {
        return this.mCursor;
    }

    public Set<String> getRankingIds() {
        return this.mRankingIds;
    }

    public CopyOnWriteArrayList<KTVMusicInfo> getRankingList() {
        return this.mRankingList;
    }

    public void setCursor(String r1) {
        this.mCursor = r1;
    }

    public void setRankingIds(Set<String> r1) {
        this.mRankingIds = r1;
    }

    public void setRankingList(CopyOnWriteArrayList<KTVMusicInfo> r1) {
        this.mRankingList = r1;
    }
}
