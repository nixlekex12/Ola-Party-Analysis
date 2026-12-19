package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class w7 {

    @SerializedName("resList")
    @NotNull
    private List<x7> a;

    @SerializedName("enableLight")
    private boolean b;

    public w7() {
        this.a = new ArrayList();
        this.b = true;
    }

    public final boolean a() {
        return this.b;
    }

    @NotNull
    public final List<x7> b() {
        return this.a;
    }
}
