package com.yy.hiyo.channel.plugins.micup.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class SeatUser extends com.yy.base.event.kvo.e {

    @KvoFieldAnnotation(name = "index")
    private int index;

    @KvoFieldAnnotation(name = "isFirst")
    private boolean isFirst;
    public final PlayerInfo playerInfo;

    @KvoFieldAnnotation(name = "state")
    private int state;
    public UserInfoKS userInfoKS;

    @Retention(RetentionPolicy.SOURCE)
    public @interface SeatStatus {
    }

    public SeatUser(@NotNull PlayerInfo r1) {
        this.playerInfo = r1;
    }

    public int getIndex() {
        return this.index;
    }

    public int getState() {
        return this.state;
    }

    public boolean isFirst() {
        return this.isFirst;
    }

    public void setFirst(boolean r2) {
        setValue("isFirst", Boolean.valueOf(r2));
    }

    public void setIndex(int r2) {
        setValue("index", Integer.valueOf(r2));
    }

    public void setState(int r2) {
        setValue("state", Integer.valueOf(r2));
    }
}
