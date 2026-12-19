package com.google.android.gms.internal.ads;

import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x1 {
    public static /* bridge */ /* synthetic */ void a(AudioTrack r0, AudioRouting.OnRoutingChangedListener r1, Handler r2) {
        r0.addOnRoutingChangedListener(r1, r2);
    }
}
