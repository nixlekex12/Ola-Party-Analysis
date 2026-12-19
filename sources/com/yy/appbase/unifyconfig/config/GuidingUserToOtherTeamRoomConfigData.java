package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class GuidingUserToOtherTeamRoomConfigData {

    @SerializedName("dialog_popup_time_in_seconds")
    private int dialogPopupTimeInSeconds;

    @SerializedName("enable")
    private boolean enable;

    @SerializedName("if_online_user_less_than")
    private int ifOnlineUserLessThan;

    public GuidingUserToOtherTeamRoomConfigData() {
        this.dialogPopupTimeInSeconds = 5;
        this.ifOnlineUserLessThan = 5;
    }

    public final int getDialogPopupTimeInSeconds() {
        return this.dialogPopupTimeInSeconds;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getIfOnlineUserLessThan() {
        return this.ifOnlineUserLessThan;
    }

    public final void setDialogPopupTimeInSeconds(int r1) {
        this.dialogPopupTimeInSeconds = r1;
    }

    public final void setEnable(boolean r1) {
        this.enable = r1;
    }

    public final void setIfOnlineUserLessThan(int r1) {
        this.ifOnlineUserLessThan = r1;
    }
}
