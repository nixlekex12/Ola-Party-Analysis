package com.yy.transvod.player.common;

/* JADX INFO: loaded from: classes10.dex */
public class MixAudioExtraInfo {
    public String uid;
    public int volume;

    public MixAudioExtraInfo() {
        this.uid = "";
    }

    public static native void nativeClassInit();

    public String toString() {
        return " uid=" + this.uid + " volume=" + this.volume;
    }
}
