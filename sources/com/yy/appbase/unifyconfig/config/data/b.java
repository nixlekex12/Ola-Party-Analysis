package com.yy.appbase.unifyconfig.config.data;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @SerializedName(HianalyticsBaseData.SDK_VERSION)
    private final int a;

    @SerializedName("brand")
    @NotNull
    private final String b;

    @SerializedName("model")
    @NotNull
    private final String c;

    @SerializedName("gpu_vendor")
    @NotNull
    private final String d;

    @SerializedName("gpu_name")
    @NotNull
    private final String e;

    @SerializedName("webview_version")
    @NotNull
    private final String f;

    @SerializedName("phone_type")
    private final int g;

    public b() {
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.e;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    public final int e() {
        return this.g;
    }

    public final int f() {
        return this.a;
    }

    @NotNull
    public final String g() {
        return this.f;
    }
}
