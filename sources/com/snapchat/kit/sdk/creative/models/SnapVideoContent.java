package com.snapchat.kit.sdk.creative.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.snapchat.kit.sdk.creative.media.SnapVideoFile;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class SnapVideoContent extends SnapContent {
    private SnapVideoFile b;

    public SnapVideoContent(@NonNull SnapVideoFile r1) {
        this.b = r1;
    }

    @Override // com.snapchat.kit.sdk.creative.models.SnapContent
    public String getDeeplinkUrlPath() {
        return "preview";
    }

    @Override // com.snapchat.kit.sdk.creative.models.SnapContent
    public String getIntentType() {
        return "snapvideo/*";
    }

    @Override // com.snapchat.kit.sdk.creative.models.SnapContent
    @Nullable
    public File getMediaFile() {
        return this.b.getVideoFile();
    }
}
