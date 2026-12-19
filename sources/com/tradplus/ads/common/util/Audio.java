package com.tradplus.ads.common.util;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes4.dex */
public class Audio {
    public Audio() {
    }

    public static boolean isAudioSilent(Context r1) {
        if (((AudioManager) r1.getSystemService("audio")).getRingerMode() != 0) goto L5;
        return true;
    L5:
        return false;
    }
}
