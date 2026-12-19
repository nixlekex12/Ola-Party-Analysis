package com.yy.hiyo.component.publicscreen.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MsgExtInfo extends e {
    private List<com.yy.hiyo.channel.cbase.publicscreen.b> honers;

    @KvoFieldAnnotation(name = "rankImgHeight")
    private int rankImgHeight;

    @KvoFieldAnnotation(name = "rankImgUrl")
    private String rankImgUrl;

    @KvoFieldAnnotation(name = "rankImgWidth")
    private int rankImgWidth;

    public MsgExtInfo() {
    }

    public List<com.yy.hiyo.channel.cbase.publicscreen.b> getHoners() {
        return this.honers;
    }

    public int getRankImgHeight() {
        return this.rankImgHeight;
    }

    public String getRankImgUrl() {
        return this.rankImgUrl;
    }

    public int getRankImgWidth() {
        return this.rankImgWidth;
    }

    public void setHoners(List<com.yy.hiyo.channel.cbase.publicscreen.b> r1) {
        this.honers = r1;
    }

    public void setRankImgHeight(int r2) {
        setValue("rankImgHeight", Integer.valueOf(r2));
    }

    public void setRankImgUrl(String r2) {
        setValue("rankImgUrl", r2);
    }

    public void setRankImgWidth(int r2) {
        setValue("rankImgWidth", Integer.valueOf(r2));
    }
}
