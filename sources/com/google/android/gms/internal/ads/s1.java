package com.google.android.gms.internal.ads;

import android.media.AudioDeviceCallback;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s1 {
    public static /* bridge */ /* synthetic */ void a(AudioManager r0, AudioDeviceCallback r1, Handler r2) {
        r0.registerAudioDeviceCallback(r1, r2);
    }
}
