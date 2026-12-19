package com.snapchat.kit.sdk.creative.models;

import androidx.annotation.NonNull;
import com.snapchat.kit.sdk.creative.media.SnapPhotoFile;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class SnapPhotoContent extends SnapContent {
    private SnapPhotoFile b;

    public SnapPhotoContent(@NonNull SnapPhotoFile r1) {
        this.b = r1;
    }

    @Override // com.snapchat.kit.sdk.creative.models.SnapContent
    public String getDeeplinkUrlPath() {
        return "preview";
    }

    @Override // com.snapchat.kit.sdk.creative.models.SnapContent
    public String getIntentType() {
        return "image/*";
    }

    @Override // com.snapchat.kit.sdk.creative.models.SnapContent
    public File getMediaFile() {
        return this.b.getPhotoFile();
    }
}
