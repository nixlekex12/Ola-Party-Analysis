package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class t7 {

    @SerializedName("enableConfig")
    private boolean a;

    @SerializedName("deviceList")
    @NotNull
    private List<String> b;

    public t7() {
        this.a = true;
        this.b = new ArrayList();
    }

    @NotNull
    public final List<String> a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }
}
