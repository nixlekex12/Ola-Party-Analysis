package com.yy.hiyo.bbs.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class PreSetMediaInfo {

    @SerializedName("image")
    @Nullable
    private List<SingeMediaInfo> imageInfo;

    @SerializedName("mediaUri")
    @Nullable
    private String mediaUri;

    @SerializedName("text")
    @Nullable
    private String textInfo;

    @SerializedName("video")
    @Nullable
    private SingeMediaInfo videoInfo;

    public PreSetMediaInfo() {
    }

    @Nullable
    public final List<SingeMediaInfo> getImageInfo() {
        return this.imageInfo;
    }

    @Nullable
    public final String getMediaUri() {
        return this.mediaUri;
    }

    @Nullable
    public final String getTextInfo() {
        return this.textInfo;
    }

    @Nullable
    public final SingeMediaInfo getVideoInfo() {
        return this.videoInfo;
    }

    public final void setImageInfo(@Nullable List<SingeMediaInfo> r1) {
        this.imageInfo = r1;
    }

    public final void setMediaUri(@Nullable String r1) {
        this.mediaUri = r1;
    }

    public final void setTextInfo(@Nullable String r1) {
        this.textInfo = r1;
    }

    public final void setVideoInfo(@Nullable SingeMediaInfo r1) {
        this.videoInfo = r1;
    }
}
