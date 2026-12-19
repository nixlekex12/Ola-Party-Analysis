package org.twebrtc.audio;

import android.media.AudioDeviceInfo;
import android.media.AudioRecord;

/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class t {
    public static /* bridge */ /* synthetic */ boolean a(AudioRecord r0, AudioDeviceInfo r1) {
        return r0.setPreferredDevice(r1);
    }
}
