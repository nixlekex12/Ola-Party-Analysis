package com.thunder.livesdk;

import com.thunder.livesdk.log.ThunderLog;

/* JADX INFO: loaded from: classes4.dex */
public class ExternalAudioSource extends ThunderAudioCapture {
    private int mChannels;
    private ThunderPublisher.a mPublisher;
    private int mSampleBitDepth;
    private int mSampleRate;

    public ExternalAudioSource(int r1, int r2) {
        this.mSampleRate = r1;
        this.mChannels = r2;
        this.mSampleBitDepth = 16;
    }

    @Override // com.thunder.livesdk.ThunderAudioCapture
    public int getBitDepth() {
        return this.mSampleBitDepth;
    }

    @Override // com.thunder.livesdk.ThunderAudioCapture
    public int getChannels() {
        return this.mChannels;
    }

    @Override // com.thunder.livesdk.ThunderAudioCapture
    public int getSampleRate() {
        return this.mSampleRate;
    }

    public void pushCustomAudioFrame(byte[] r2, long r3) {
        ThunderPublisher.a r0 = this.mPublisher;
        if (r0 == null) goto L6;
        r0.a(r2, r3);
        return;
    }

    @Override // com.thunder.livesdk.ThunderAudioCapture
    public void startCapture(ThunderPublisher.a r1) {
        this.mPublisher = r1;
    }

    @Override // com.thunder.livesdk.ThunderAudioCapture
    public void stopCapture() {
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("yrtc", "stop push external audio.");
        return;
    }
}
