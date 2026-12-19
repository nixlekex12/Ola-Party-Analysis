package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class LoginCommon {

    @SerializedName("bannedConfig")
    @NotNull
    private k0 bannedConfig;

    @SerializedName("change_bind_account")
    @NotNull
    private ChangedBindAccount changeBindAccount;

    @SerializedName("enable_select_country_china")
    private boolean enableSelectCountryChina;

    @SerializedName("fast_login_max_count")
    private int fastLoginMaxCount;

    @SerializedName("device_manage_enable")
    private boolean isDeviceManageEnable;

    @SerializedName("remove_fast_login_by_kick_off")
    private boolean removeKickOff;

    @SerializedName("wait_main_approve_interval_seconds")
    private int waitMainDeviceApproveIntervalSeconds;

    @SerializedName("wait_main_approve_time_out_seconds")
    private int waitMainDeviceApproveTimeoutSeconds;

    public LoginCommon() {
        this.waitMainDeviceApproveIntervalSeconds = 5;
        this.removeKickOff = true;
        this.isDeviceManageEnable = true;
        this.bannedConfig = new k0();
        this.enableSelectCountryChina = true;
        this.changeBindAccount = new ChangedBindAccount();
    }

    @NotNull
    public final k0 getBannedConfig() {
        return this.bannedConfig;
    }

    @NotNull
    public final ChangedBindAccount getChangeBindAccount() {
        return this.changeBindAccount;
    }

    public final boolean getEnableSelectCountryChina() {
        return this.enableSelectCountryChina;
    }

    public final int getFastLoginMaxCount() {
        return this.fastLoginMaxCount;
    }

    public final boolean getRemoveKickOff() {
        return this.removeKickOff;
    }

    public final int getWaitMainDeviceApproveIntervalSeconds() {
        return this.waitMainDeviceApproveIntervalSeconds;
    }

    public final int getWaitMainDeviceApproveTimeoutSeconds() {
        return this.waitMainDeviceApproveTimeoutSeconds;
    }

    public final boolean isDeviceManageEnable() {
        return this.isDeviceManageEnable;
    }

    public final void setBannedConfig(@NotNull k0 r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.bannedConfig = r2;
    }

    public final void setChangeBindAccount(@NotNull ChangedBindAccount r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.changeBindAccount = r2;
    }

    public final void setDeviceManageEnable(boolean r1) {
        this.isDeviceManageEnable = r1;
    }

    public final void setEnableSelectCountryChina(boolean r1) {
        this.enableSelectCountryChina = r1;
    }

    public final void setFastLoginMaxCount(int r1) {
        this.fastLoginMaxCount = r1;
    }

    public final void setRemoveKickOff(boolean r1) {
        this.removeKickOff = r1;
    }

    public final void setWaitMainDeviceApproveIntervalSeconds(int r1) {
        this.waitMainDeviceApproveIntervalSeconds = r1;
    }

    public final void setWaitMainDeviceApproveTimeoutSeconds(int r1) {
        this.waitMainDeviceApproveTimeoutSeconds = r1;
    }
}
