package com.yy.hiyo.channel.cbase.module.ktv.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;

/* JADX INFO: loaded from: classes6.dex */
public class KTVRoleInfo extends e {

    @KvoFieldAnnotation(name = "closeKTVPolicy")
    @KTVDef$KTV_CLOSEKTV_POLICY
    private int closeKTVPolicy;

    @KTVDef$KTV_CUTSONG_POLICY
    @KvoFieldAnnotation(name = "cutSongPolicy")
    private int cutSongPolicy;

    @KvoFieldAnnotation(name = "pauseSongPolicy")
    @KTVDef$KTV_PAUSEKTV_POLICY
    private int pauseSongPolicy;

    @KTVDef$KTV_CHOICESONG_POLICY
    @KvoFieldAnnotation(name = "selectSongPolicy")
    private int selectSongPolicy;

    public KTVRoleInfo() {
    }

    public int getCloseKTVPolicy() {
        return this.closeKTVPolicy;
    }

    public int getCutSongPolicy() {
        return this.cutSongPolicy;
    }

    public void setCloseKTVPolicy(int r2) {
        setValue("closeKTVPolicy", Integer.valueOf(r2));
    }

    public void setCutSongPolicy(int r2) {
        setValue("cutSongPolicy", Integer.valueOf(r2));
    }

    public void setPauseSongPolicy(int r2) {
        setValue("pauseSongPolicy", Integer.valueOf(r2));
    }

    public void setSelectSongPolicy(int r2) {
        setValue("selectSongPolicy", Integer.valueOf(r2));
    }

    public String toString() {
        return "KTVRoleInfo{selectSongPolicy=" + this.selectSongPolicy + ", closeKTVPolicy=" + this.closeKTVPolicy + ", cutSongPolicy=" + this.cutSongPolicy + ", pauseSongPolicy=" + this.pauseSongPolicy + '}';
    }
}
