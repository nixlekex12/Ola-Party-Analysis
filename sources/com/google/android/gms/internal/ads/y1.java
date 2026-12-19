package com.google.android.gms.internal.ads;

import android.media.AudioRouting;
import android.media.AudioTrack;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y1 {
    public static /* bridge */ /* synthetic */ void a(AudioTrack r0, AudioRouting.OnRoutingChangedListener r1) {
        r0.removeOnRoutingChangedListener(r1);
    }
}
