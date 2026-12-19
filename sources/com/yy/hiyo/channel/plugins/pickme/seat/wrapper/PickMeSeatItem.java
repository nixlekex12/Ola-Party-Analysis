package com.yy.hiyo.channel.plugins.pickme.seat.wrapper;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class PickMeSeatItem extends SeatItem {
    private boolean isManagerSeat;
    private boolean isVipSeat;

    @KvoFieldAnnotation(name = "pickMode")
    private int pickMode;
    private UserInfoKS pickedPerson;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PickMode {
    }

    public PickMeSeatItem() {
        this.pickMode = 1;
    }

    public static boolean isSameMainMode(int r0, int r1) {
        if ((r0 & r1) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public int getPickMode() {
        return this.pickMode;
    }

    public UserInfoKS getPickedPerson() {
        return this.pickedPerson;
    }

    public boolean isManagerSeat() {
        return this.isManagerSeat;
    }

    public boolean isVipSeat() {
        return this.isVipSeat;
    }

    public void setManagerSeat(boolean r1) {
        this.isManagerSeat = r1;
    }

    public void setPickMode(int r10) {
        int r0 = this.pickMode;
        if (r10 != 2) goto L5;
        int r5 = (r0 & (-5)) | 2;
    L15:
        m.l("PickMeSeatItem", "uid:%d, before:%d, input mode:%d, parse mode:%d, hash:%d", new Object[]{Long.valueOf(this.uid), Integer.valueOf(r0), Integer.valueOf(r10), Integer.valueOf(r5), Integer.valueOf(hashCode())});
        setPickModeInner(r5);
        return;
    L5:
        if (r10 != 4) goto L8;
        r5 = (r0 & (-3)) | 4;
        goto L15
    L8:
        if ((r0 & 4) <= 0) goto L10;
        boolean r6 = true;
    L11:
        if (r6 == false) goto L13;
        int r7 = 4;
    L14:
        r5 = r7 | r10;
        goto L15
    L13:
        r7 = 2;
        goto L14
    L10:
        r6 = false;
        goto L11
    }

    public void setPickModeInner(int r2) {
        setValue("pickMode", Integer.valueOf(r2));
    }

    public void setPickedPerson(UserInfoKS r1) {
        this.pickedPerson = r1;
    }

    public void setVipSeat(boolean r1) {
        this.isVipSeat = r1;
    }
}
