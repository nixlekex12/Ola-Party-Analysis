package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
final class ChannelZombieJsonData {

    @SerializedName("account")
    @NotNull
    private List<Long> account;

    @SerializedName("account_range")
    @NotNull
    private List<RangeJsonData> accountRange;

    @SerializedName("region")
    @NotNull
    private String region;

    public ChannelZombieJsonData() {
        this.region = "";
        this.account = new ArrayList();
        this.accountRange = new ArrayList();
    }

    @NotNull
    public final List<Long> getAccount() {
        return this.account;
    }

    @NotNull
    public final List<RangeJsonData> getAccountRange() {
        return this.accountRange;
    }

    @NotNull
    public final String getRegion() {
        return this.region;
    }

    public final void setAccount(@NotNull List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.account = r2;
    }

    public final void setAccountRange(@NotNull List<RangeJsonData> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.accountRange = r2;
    }

    public final void setRegion(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.region = r2;
    }
}
