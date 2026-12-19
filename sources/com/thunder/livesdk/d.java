package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public class d extends ThunderAudioCapture {
    private a a;
    private int b;
    private int c;
    private int d;

    public interface a {
        void a(byte[] r1, boolean r2);
    }

    d() {
        this.b = 16000;
        this.c = 2;
        this.d = 16;
    }

    public a a() {
        return this.a;
    }

    @Override // com.thunder.livesdk.ThunderAudioCapture
    public int getBitDepth() {
        return this.d;
    }

    @Override // com.thunder.livesdk.ThunderAudioCapture
    public int getChannels() {
        return this.c;
    }

    @Override // com.thunder.livesdk.ThunderAudioCapture
    public int getSampleRate() {
        return this.b;
    }

    @Override // com.thunder.livesdk.ThunderAudioCapture
    public void startCapture(ThunderPublisher.a r1) {
    }

    @Override // com.thunder.livesdk.ThunderAudioCapture
    public void stopCapture() {
    }
}
