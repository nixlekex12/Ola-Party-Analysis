package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzpq {
    @DoNotInline
    public static void zza(Context r1, AudioDeviceCallback r2, Handler r3) {
        AudioManager r4 = (AudioManager) r1.getSystemService("audio");
        r4.getClass();
        s1.a(r4, r2, r3);
    }

    @DoNotInline
    public static void zzb(Context r1, AudioDeviceCallback r2) {
        AudioManager r3 = (AudioManager) r1.getSystemService("audio");
        r3.getClass();
        r1.a(r3, r2);
    }
}
