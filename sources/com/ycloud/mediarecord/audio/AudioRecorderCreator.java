package com.ycloud.mediarecord.audio;

import android.media.AudioRecord;
import com.ycloud.toolbox.log.c;

/* JADX INFO: loaded from: classes4.dex */
public class AudioRecorderCreator {
    private static final int[] AUDIO_SOURCES = null;
    public static final String TAG = "AudioRecorderCreator";

    static {
        AUDIO_SOURCES = new int[]{5, 1, 0, 7, 6};
    }

    public AudioRecorderCreator() {
    }

    public static AudioRecord create(int r6, int r7, int r8) {
        int[] r0 = AUDIO_SOURCES;
        int r1 = r0.length;
        AudioRecord r2 = null;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L8;
        int r4 = r0[r3];
        c.l("[ymrsdk]", "USE AUDIO SOURCE [" + r4 + "]");
        r2 = createAudioRecord(r6, r7, r8, r4);
        if (r2 != null) goto L8;
        r3 = r3 + 1;
    L8:
        return r2;
    }

    private static AudioRecord createAudioRecord(int r9, int r10, int r11, int r12) {
        c.l("[ymrsdk]", "[audio]createAudioRecord begin");
        AudioRecord r1 = null;
        AudioRecord r8 = new AudioRecord(r12, r9, r10, 2, r11);     // Catch: Exception -> L8
        if (r8.getState() == 1) goto L7;
        c.e("[ymrsdk]", "audio record is not initialized, source:" + r12);     // Catch: Exception -> L8
    L10:
        c.l("[ymrsdk]", "[audio] createAudioRecord success");
        return r1;
    L7:
        r1 = r8;
    L8:
        e = move-exception;
        c.e("[ymrsdk]", "createAudioRecord exception: " + e.toString());
        e.printStackTrace();
        goto L10
    }
}
