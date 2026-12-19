package com.yy.hiyo.wallet.base.revenue.gift.bean;

import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class GiftDesResponse {

    @Nullable
    private AmbienceComboInfo ambienceCombo;
    private int appId;
    private int cmd;

    public GiftDesResponse() {
    }

    @Nullable
    public final AmbienceComboInfo getAmbienceCombo() {
        return this.ambienceCombo;
    }

    public final int getAppId() {
        return this.appId;
    }

    public final int getCmd() {
        return this.cmd;
    }

    public final void setAmbienceCombo(@Nullable AmbienceComboInfo r1) {
        this.ambienceCombo = r1;
    }

    public final void setAppId(int r1) {
        this.appId = r1;
    }

    public final void setCmd(int r1) {
        this.cmd = r1;
    }
}
