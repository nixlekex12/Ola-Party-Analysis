package com.yy.hiyo.game.audio;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class PKGameAudioInfo {
    public int audioChannel;
    public String filePath;
    public boolean isInQueue;
    public boolean isLoop;
    public String key;
    public int minVersion;
    public int playTiming;
    public String url;
    public float volume;

    public PKGameAudioInfo() {
        this.minVersion = 1;
        this.audioChannel = 2;
        this.isInQueue = true;
        this.volume = 0.6f;
    }
}
