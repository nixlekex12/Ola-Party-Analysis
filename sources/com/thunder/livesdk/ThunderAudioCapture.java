package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ThunderAudioCapture {
    public ThunderAudioCapture() {
    }

    public abstract int getBitDepth();

    public abstract int getChannels();

    public abstract int getSampleRate();

    public abstract void startCapture(ThunderPublisher.a r1);

    public abstract void stopCapture();
}
