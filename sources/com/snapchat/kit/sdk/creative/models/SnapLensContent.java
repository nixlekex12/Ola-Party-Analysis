package com.snapchat.kit.sdk.creative.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.snapchat.kit.sdk.creative.media.SnapLensLaunchData;
import com.snapchat.kit.sdk.creative.media.SnapSticker;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class SnapLensContent extends SnapContent {

    @NonNull
    private String b;

    @Nullable
    private SnapLensLaunchData c;

    public SnapLensContent(@NonNull String r1) {
        this.b = r1;
    }

    public SnapLensContent(@NonNull String r1, @Nullable SnapLensLaunchData r2) {
        this.b = r1;
        this.c = r2;
    }

    @Override // com.snapchat.kit.sdk.creative.models.SnapContent
    public String getDeeplinkUrlPath() {
        return "camera";
    }

    @Override // com.snapchat.kit.sdk.creative.models.SnapContent
    public String getIntentType() {
        return "*/*";
    }

    @NonNull
    public String getLensId() {
        return this.b;
    }

    @Override // com.snapchat.kit.sdk.creative.models.SnapContent
    @Nullable
    public File getMediaFile() {
        return null;
    }

    @Nullable
    public SnapLensLaunchData getSnapLensLaunchData() {
        return this.c;
    }

    @Nullable
    public String getSnapLensLaunchDataString() {
        SnapLensLaunchData r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getLensLaunchData();
    }

    public void setLensId(@NonNull String r1) {
        this.b = r1;
    }

    public void setSnapLensLaunchData(@Nullable SnapLensLaunchData r1) {
        this.c = r1;
    }

    @Override // com.snapchat.kit.sdk.creative.models.SnapContent
    public void setSnapSticker(SnapSticker r1) {
        this.a = null;
    }
}
