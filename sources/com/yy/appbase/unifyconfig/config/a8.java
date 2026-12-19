package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a8 {

    @SerializedName("code")
    @Nullable
    private String a;

    @SerializedName("name")
    @Nullable
    private String b;

    @SerializedName("flag")
    @Nullable
    private String c;

    @SerializedName("rectFlag")
    @Nullable
    private String d;

    @SerializedName("localizedNames")
    @Nullable
    private Map<String, String> e;

    public a8() {
    }

    @Nullable
    public final String a() {
        return this.c;
    }

    @Nullable
    public final Map<String, String> b() {
        return this.e;
    }

    @Nullable
    public final String c() {
        return this.b;
    }

    @Nullable
    public final String d() {
        return this.d;
    }
}
