package com.thunder.livesdk;

import android.media.projection.MediaProjection;

/* JADX INFO: loaded from: classes4.dex */
public class ScreenRecordSource implements ThunderCustomVideoSource {
    public ThunderScreenCapture mScreenCapture;

    public ScreenRecordSource(MediaProjection r3) {
        this.mScreenCapture = new ThunderScreenCapture(r3, false);
    }

    @Override // com.thunder.livesdk.ThunderCustomVideoSource
    public boolean onDispose() {
        return false;
    }

    @Override // com.thunder.livesdk.ThunderCustomVideoSource
    public boolean onInitialize(ThunderVideoFrameConsumer r1) {
        return false;
    }

    @Override // com.thunder.livesdk.ThunderCustomVideoSource
    public boolean onStart() {
        return false;
    }

    @Override // com.thunder.livesdk.ThunderCustomVideoSource
    public boolean onStop() {
        return false;
    }
}
