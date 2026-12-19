package com.yy.hiyo.app.web.preload.config.download;

import com.google.gson.annotations.SerializedName;
import com.yy.base.g;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class WebIncrementItem {

    @SerializedName("name")
    @NotNull
    private String name;

    @SerializedName("oldZipMd5")
    @NotNull
    private String oldZipMd5;

    @SerializedName("patchMd5")
    @NotNull
    private String patchMd5;

    @SerializedName("patchUrl")
    @NotNull
    private String patchUrl;

    @SerializedName("zipMd5")
    @NotNull
    private String zipMd5;

    @SerializedName("zipUrl")
    @NotNull
    private String zipUrl;

    public WebIncrementItem() {
        this.name = "";
        this.oldZipMd5 = "";
        this.zipUrl = "";
        this.zipMd5 = "";
        this.patchMd5 = "";
        this.patchUrl = "";
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getOldZipMd5() {
        return this.oldZipMd5;
    }

    @NotNull
    public final String getPatchMd5() {
        return this.patchMd5;
    }

    @NotNull
    public final String getPatchUrl() {
        return this.patchUrl;
    }

    @NotNull
    public final String getZipMd5() {
        return this.zipMd5;
    }

    @NotNull
    public final String getZipUrl() {
        return this.zipUrl;
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.name = r2;
    }

    public final void setOldZipMd5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.oldZipMd5 = r2;
    }

    public final void setPatchMd5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.patchMd5 = r2;
    }

    public final void setPatchUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.patchUrl = r2;
    }

    public final void setZipMd5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.zipMd5 = r2;
    }

    public final void setZipUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.zipUrl = r2;
    }

    @NotNull
    public String toString() {
        if (g.f == false) goto L7;
        return "name:" + this.name + ",oldZipMd5:" + this.oldZipMd5 + ",zipUrl:" + this.zipUrl + ",zipMd5:" + this.zipMd5 + ",patchMd5:" + this.patchMd5 + ", patchUrl:" + this.patchUrl;
    L7:
        return super.toString();
    }
}
