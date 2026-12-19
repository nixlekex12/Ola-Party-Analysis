package com.yy.hiyo.channel.cbase.module.audiopk;

import com.google.gson.annotations.SerializedName;
import com.yy.webservice.event.IJsEventCallback;
import net.ihago.channel.srv.roompk.Mode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @SerializedName("source")
    @NotNull
    private final String a;

    @SerializedName("mode")
    private final int b;

    @Nullable
    private IJsEventCallback c;

    public a() {
        this.a = "h5";
        this.b = Mode.MODE_4v4.getValue();
    }

    @Nullable
    public final IJsEventCallback a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    public final void d(@Nullable IJsEventCallback r1) {
        this.c = r1;
    }
}
