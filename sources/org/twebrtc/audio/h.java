package org.twebrtc.audio;

import android.media.AudioDeviceInfo;
import android.media.AudioRecord;

/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ AudioDeviceInfo a(AudioRecord r0) {
        return r0.getRoutedDevice();
    }
}
