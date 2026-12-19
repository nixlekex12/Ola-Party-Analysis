package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class z3 {

    @SerializedName("voiceRoom")
    private final boolean a;

    @SerializedName("showRoom")
    private final boolean b;

    @SerializedName("multiVideo")
    private final boolean c;

    public z3() {
    }

    public final boolean a() {
        return this.c;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "FlagSwitchData(voiceRoom=" + this.a + ", showRoom=" + this.b + ", multiVideo=" + this.c + ')';
    }
}
