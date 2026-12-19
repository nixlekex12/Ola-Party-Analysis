package com.duowan.hiyo.virtualscene.module.dressup;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    @SerializedName("imageDataPath")
    @NotNull
    private final String a;

    @SerializedName("width")
    private final int b;

    @SerializedName("height")
    private final int c;

    public b() {
        this.a = "";
    }

    public final int a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "DressScreenshotItem(imageDataPath='" + this.a + "', width=" + this.b + ", height=" + this.c + ')';
    }
}
