package com.applovin.impl.sdk;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i1 {
    public static /* bridge */ /* synthetic */ AudioDeviceInfo[] a(AudioManager r0, int r1) {
        return r0.getDevices(r1);
    }
}
