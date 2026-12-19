package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ThunderExternalVideoSource implements ThunderCustomVideoSource {
    public ThunderExternalVideoSource() {
    }

    public int getThunderVideoBufferType() {
        return 1;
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
