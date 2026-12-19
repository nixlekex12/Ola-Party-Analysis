package com.ycloud.mediarecord.audio;

import com.ycloud.api.common.g;
import com.ycloud.toolbox.log.c;
import com.yy.hiyo.aab.aop.a;

/* JADX INFO: loaded from: classes4.dex */
public class AudioVoiceChangerToolbox {
    private static AudioVoiceChangerToolbox mAudioVoiceChangerToolbox;
    private long handle;

    static {
        g.e(false);     // Catch: UnsatisfiedLinkError -> L5
        a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        c.e("AudioVoiceChangerToolbox", "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
        if (e.getMessage() != null) goto L9;
        return;
    L9:
        if (e.getMessage().isEmpty() == false) goto L11;
        return;
    L11:
        if (e.getMessage().contains("unexpected e_machine: 40") == false) goto L18;
        g.e(true);
        return;
    }

    private AudioVoiceChangerToolbox() {
    }

    private native long create(int r1, int r2);

    private native void destroy(long r1);

    public static synchronized AudioVoiceChangerToolbox getInstance() {
        monitor-enter(AudioVoiceChangerToolbox.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (mAudioVoiceChangerToolbox != null) goto L7;
        mAudioVoiceChangerToolbox = new AudioVoiceChangerToolbox();     // Catch: Throwable -> L10
    L7:
        AudioVoiceChangerToolbox r1 = mAudioVoiceChangerToolbox;     // Catch: Throwable -> L10
        monitor-exit(AudioVoiceChangerToolbox.class);
        return r1;
    }

    private native int process(long r1, byte[] r3);

    private native boolean setVoiceEffectOption(long r1, int r3);

    public int audioEngineProcess(byte[] r3) {
        return process(this.handle, r3);
    }

    public void deInit() {
        destroy(this.handle);
        this.handle = 0;
    }

    public long initWithSampleRate(int r1, int r2) {
        long r3 = create(r1, r2);
        this.handle = r3;
        return r3;
    }

    public boolean setEffectMode(int r3) {
        return setVoiceEffectOption(this.handle, r3);
    }
}
