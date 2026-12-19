package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class sc {

    @SerializedName("enable")
    private boolean a;

    @SerializedName("partyModulesData")
    @NotNull
    private u8 b;

    @SerializedName("gameModulesData")
    @NotNull
    private p4 c;

    @SerializedName("marketsList")
    @NotNull
    private List<String> d;

    public sc() {
        this.a = true;
        this.b = new u8();
        this.c = new p4();
        this.d = new ArrayList();
    }
}
