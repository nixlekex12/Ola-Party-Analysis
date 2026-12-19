package com.yy.pushsvc.facknotification;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public class FakeNotificationConfig implements Serializable {
    private boolean fakeNotificationEnable;
    private boolean landscapeEnable;
    private boolean onlyUnlockShow;
    private int showTime;

    public FakeNotificationConfig() {
        this.landscapeEnable = true;
        this.showTime = 3000;
    }

    public FakeNotificationConfig(boolean r1, boolean r2, boolean r3, int r4) {
        this.fakeNotificationEnable = r1;
        this.onlyUnlockShow = r2;
        this.landscapeEnable = r3;
        this.showTime = r4;
    }

    public static FakeNotificationConfig getDefault() {
        return new FakeNotificationConfig(false, false, true, 3000);
    }

    public int getShowTime() {
        return this.showTime;
    }

    public boolean isFakeNotificationEnable() {
        return this.fakeNotificationEnable;
    }

    public boolean isLandscapeEnable() {
        return this.landscapeEnable;
    }

    public boolean isOnlyUnlockShow() {
        return this.onlyUnlockShow;
    }

    public void setFakeNotificationEnable(boolean r1) {
        this.fakeNotificationEnable = r1;
    }

    public void setLandscapeEnable(boolean r1) {
        this.landscapeEnable = r1;
    }

    public void setOnlyUnlockShow(boolean r1) {
        this.onlyUnlockShow = r1;
    }

    public void setShowTime(int r1) {
        this.showTime = r1;
    }
}
