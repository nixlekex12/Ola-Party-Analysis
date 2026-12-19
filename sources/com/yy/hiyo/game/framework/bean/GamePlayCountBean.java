package com.yy.hiyo.game.framework.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;

/* JADX INFO: loaded from: classes8.dex */
public class GamePlayCountBean extends com.yy.base.event.kvo.e {

    @KvoFieldAnnotation(name = "gid")
    private String gid;

    @KvoFieldAnnotation(name = "totalCount")
    private int totalCount;

    @KvoFieldAnnotation(name = "winCount")
    private int winCount;

    public GamePlayCountBean() {
    }

    public void setGid(String r2) {
        setValue("gid", r2);
    }

    public void setTotalCount(int r2) {
        setValue("totalCount", Integer.valueOf(r2));
    }

    public void setWinCount(int r2) {
        setValue("winCount", Integer.valueOf(r2));
    }
}
