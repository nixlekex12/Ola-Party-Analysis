package com.yy.appbase.unifyconfig.config.album;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @SerializedName("version")
    private int a;

    @SerializedName(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE)
    private int b;

    @SerializedName("deviceType")
    @Nullable
    private String c;

    public c() {
        this.a = -1;
        this.b = -1;
        this.c = "";
    }

    @Nullable
    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "version " + this.a + ", phoneType " + this.b + ", deviceType " + this.c;
    }
}
