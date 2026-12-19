package org.twebrtc.audio;

import android.media.AudioRecord;
import android.media.AudioTimestamp;

/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class w {
    public static /* bridge */ /* synthetic */ int a(AudioRecord r0, AudioTimestamp r1, int r2) {
        return r0.getTimestamp(r1, r2);
    }
}
