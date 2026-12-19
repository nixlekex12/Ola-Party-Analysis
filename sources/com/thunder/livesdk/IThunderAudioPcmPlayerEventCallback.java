package com.thunder.livesdk;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class IThunderAudioPcmPlayerEventCallback {
    public IThunderAudioPcmPlayerEventCallback() {
    }

    public void onAudioPcmVolumeInfo(long r1, long r3) {
    }

    public int onPullAudioPcmData(ByteBuffer r1) {
        return 0;
    }
}
