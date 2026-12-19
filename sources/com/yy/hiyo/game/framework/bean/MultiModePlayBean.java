package com.yy.hiyo.game.framework.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;

/* JADX INFO: loaded from: classes8.dex */
public class MultiModePlayBean extends com.yy.base.event.kvo.e {

    @KvoFieldAnnotation(name = "multiModeId")
    private int multiModeId;

    @KvoFieldAnnotation(name = "totalCount")
    private int totalCount;

    @KvoFieldAnnotation(name = "winCount")
    private int winCount;

    public MultiModePlayBean() {
    }

    public int getMultiModeId() {
        return this.multiModeId;
    }

    public int getWinCount() {
        return this.winCount;
    }

    public void setMultiModeId(int r2) {
        setValue("multiModeId", Integer.valueOf(r2));
    }

    public void setTotalCount(int r2) {
        setValue("totalCount", Integer.valueOf(r2));
    }

    public void setWinCount(int r2) {
        setValue("winCount", Integer.valueOf(r2));
    }
}
