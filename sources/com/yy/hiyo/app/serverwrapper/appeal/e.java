package com.yy.hiyo.app.serverwrapper.appeal;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    @SerializedName("total")
    private int a;

    @SerializedName("list")
    @NotNull
    private List<d> b;

    public e() {
        this.b = new ArrayList();
    }

    @NotNull
    public final List<d> a() {
        return this.b;
    }
}
