package com.yy.hiyo.channel.base.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class LiveDataNationConfig {

    @SerializedName("nation")
    @Nullable
    private String nation;

    @SerializedName("zone")
    @Nullable
    private String zone;

    public LiveDataNationConfig() {
        this.nation = "";
        this.zone = "";
    }

    @Nullable
    public final String getNation() {
        return this.nation;
    }

    @Nullable
    public final String getZone() {
        return this.zone;
    }

    public final void setNation(@Nullable String r1) {
        this.nation = r1;
    }

    public final void setZone(@Nullable String r1) {
        this.zone = r1;
    }
}
