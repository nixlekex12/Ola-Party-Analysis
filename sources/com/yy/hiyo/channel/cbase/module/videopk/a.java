package com.yy.hiyo.channel.cbase.module.videopk;

import com.google.gson.annotations.SerializedName;
import com.yy.webservice.event.IJsEventCallback;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @SerializedName("source")
    @NotNull
    private final String a;

    @SerializedName("activityId")
    @NotNull
    private final String b;

    @Nullable
    private IJsEventCallback c;

    public a() {
        this.a = "h5";
        this.b = "";
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @Nullable
    public final IJsEventCallback b() {
        return this.c;
    }

    public final void c(@Nullable IJsEventCallback r1) {
        this.c = r1;
    }
}
