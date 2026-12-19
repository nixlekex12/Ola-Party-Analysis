package com.yy.hiyo.im.session.oas.data.msg;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends a {

    @SerializedName("button")
    @NotNull
    private String h;

    @SerializedName("button_url")
    @NotNull
    private String i;

    @SerializedName("img_url")
    @NotNull
    private String j;

    @SerializedName("title")
    @NotNull
    private String k;

    public b() {
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
    }

    @NotNull
    public final String o() {
        return this.h;
    }

    @NotNull
    public final String p() {
        return this.i;
    }

    @NotNull
    public final String q() {
        return this.j;
    }

    @NotNull
    public final String r() {
        return this.k;
    }
}
