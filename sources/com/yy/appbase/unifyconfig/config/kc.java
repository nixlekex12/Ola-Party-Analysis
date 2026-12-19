package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class kc {

    @SerializedName("enableVoiceThread")
    private boolean a;

    @SerializedName("enableDestroyMetaBoltRole")
    private boolean b;

    @SerializedName("audioPermData")
    @NotNull
    private l2 c;

    @SerializedName("enableSpeakingOnMain")
    private boolean d;

    public kc() {
        this.a = true;
        this.c = new l2();
    }

    @NotNull
    public final l2 a() {
        return this.c;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c() {
        return this.d;
    }
}
