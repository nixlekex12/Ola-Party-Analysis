package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class r6 {

    @SerializedName("enable")
    private boolean a;

    @SerializedName("resList")
    @NotNull
    private List<s6> b;

    public r6() {
        this.a = true;
        this.b = new ArrayList();
    }

    public final boolean a() {
        return this.a;
    }

    @NotNull
    public final List<s6> b() {
        return this.b;
    }
}
