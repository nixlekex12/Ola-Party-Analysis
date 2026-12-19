package com.snapchat.kit.sdk.creative.models;

import androidx.annotation.Nullable;
import com.snapchat.kit.sdk.creative.media.SnapSticker;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public abstract class SnapContent {

    @Nullable
    protected SnapSticker a;

    @Nullable
    private String b;

    @Nullable
    private String c;

    public SnapContent() {
    }

    @Nullable
    public String getAttachmentUrl() {
        return this.b;
    }

    @Nullable
    public String getCaptionText() {
        return this.c;
    }

    public abstract String getDeeplinkUrlPath();

    public abstract String getIntentType();

    @Nullable
    public abstract File getMediaFile();

    @Nullable
    public SnapSticker getSnapSticker() {
        return this.a;
    }

    public void setAttachmentUrl(@Nullable String r1) {
        this.b = r1;
    }

    public void setCaptionText(@Nullable String r1) {
        this.c = r1;
    }

    public void setSnapSticker(@Nullable SnapSticker r1) {
        this.a = r1;
    }
}
