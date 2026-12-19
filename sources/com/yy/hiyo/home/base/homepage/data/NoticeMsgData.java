package com.yy.hiyo.home.base.homepage.data;

import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class NoticeMsgData extends e {

    @NotNull
    private final List<String> avatarList;

    @NotNull
    private final List<String> nickList;
    private long noticeNum;

    public NoticeMsgData() {
        this.avatarList = new ArrayList();
        this.nickList = new ArrayList();
    }

    @NotNull
    public final List<String> getAvatarList() {
        return this.avatarList;
    }

    @NotNull
    public final List<String> getNickList() {
        return this.nickList;
    }

    public final long getNoticeNum() {
        return this.noticeNum;
    }

    public final void setNoticeNum(long r1) {
        this.noticeNum = r1;
    }
}
