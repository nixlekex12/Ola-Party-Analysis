package com.yy.hiyo.bbs.base.bean.sectioninfo;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class PostImage {

    @SerializedName("h")
    @Nullable
    private Integer mHeight;

    @Nullable
    private String mRealThumbnail;

    @Nullable
    private String mThumbnail;

    @SerializedName(RemoteMessageConst.Notification.URL)
    @Nullable
    private String mUrl;

    @SerializedName("w")
    @Nullable
    private Integer mWidth;

    public PostImage() {
    }

    @Nullable
    public final Integer getMHeight() {
        return this.mHeight;
    }

    @Nullable
    public final String getMRealThumbnail() {
        return this.mRealThumbnail;
    }

    @Nullable
    public final String getMThumbnail() {
        return this.mThumbnail;
    }

    @Nullable
    public final String getMUrl() {
        return this.mUrl;
    }

    @Nullable
    public final Integer getMWidth() {
        return this.mWidth;
    }

    @NotNull
    public final String getThumbnailUrl() {
        if (CommonExtensionsKt.k(this.mRealThumbnail) == false) goto L6;
        String r0 = this.mRealThumbnail;
    L5:
        Intrinsics.e(r0);
        return r0;
    L6:
        String r1 = this.mThumbnail;
        if (r1 != null) goto L9;
    L11:
        return "";
    L9:
        if (Intrinsics.c(r1, this.mUrl) == true) goto L11;
        r0 = this.mThumbnail;
        goto L5
    }

    public final void setMHeight(@Nullable Integer r1) {
        this.mHeight = r1;
    }

    public final void setMRealThumbnail(@Nullable String r1) {
        this.mRealThumbnail = r1;
    }

    public final void setMThumbnail(@Nullable String r1) {
        this.mThumbnail = r1;
    }

    public final void setMUrl(@Nullable String r1) {
        this.mUrl = r1;
    }

    public final void setMWidth(@Nullable Integer r1) {
        this.mWidth = r1;
    }
}
