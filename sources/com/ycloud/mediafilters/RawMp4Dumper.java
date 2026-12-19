package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.ycloud.datamanager.b;
import com.ycloud.datamanager.c;
import com.ycloud.datamanager.d;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class RawMp4Dumper {
    public RawMp4Dumper() {
    }

    @TargetApi(18)
    private int writeAudioToMp4(MediaMuxer r8, MediaCodec.BufferInfo r9, int r10) {
        c r2 = MixedAudioDataManager.instance().readSampleDataForExport();
        if (r2 == null) goto L14;
        r2.a.rewind();
        ByteBuffer r3 = ByteBuffer.allocate(r2.c);
        r3.clear();
        r3.put(r2.a.array(), r2.b, r2.c);
        r3.rewind();
        r2.a.rewind();
        r9.flags = r2.d;
        r9.offset = r2.b;
        r9.presentationTimeUs = r2.e;
        r9.size = r2.c;
        r8.writeSampleData(r10, r3, r9);     // Catch: IllegalArgumentException -> L7 IllegalStateException -> L9
    L12:
        MixedAudioDataManager.instance().advanceForExport();
        return 0;
    L7:
        e = e;
        StringBuilder r11 = new StringBuilder();
        String r12 = "IllegalArgumentException ";
    L11:
        r11.append(r12);
        r11.append(e.toString());
        r11.append(" ");
        r11.append(e.getMessage());
        com.ycloud.toolbox.log.c.e("RawMp4Dumper", r11.toString());
    L9:
        e = e;
        r11 = new StringBuilder();
        r12 = "IllegalStateException ";
        goto L11
    L14:
        return -1;
    }

    @TargetApi(18)
    private int writeVideoToMp4(MediaMuxer r8, MediaCodec.BufferInfo r9, int r10) {
        d r2 = b.q().u();
        if (r2 == null) goto L14;
        r2.a.rewind();
        ByteBuffer r3 = ByteBuffer.allocate(r2.c);
        r3.clear();
        r3.put(r2.a.array(), r2.b, r2.c);
        r3.rewind();
        r2.a.rewind();
        r9.flags = r2.d;
        r9.offset = r2.b;
        r9.presentationTimeUs = r2.e;
        r9.size = r2.c;
        r8.writeSampleData(r10, r3, r9);     // Catch: IllegalArgumentException -> L7 IllegalStateException -> L9
    L12:
        b.q().b();
        return 0;
    L7:
        e = e;
        StringBuilder r11 = new StringBuilder();
        String r12 = "IllegalArgumentException ";
    L11:
        r11.append(r12);
        r11.append(e.toString());
        r11.append(" ");
        r11.append(e.getMessage());
        com.ycloud.toolbox.log.c.e("RawMp4Dumper", r11.toString());
    L9:
        e = e;
        r11 = new StringBuilder();
        r12 = "IllegalStateException ";
        goto L11
    L14:
        return -1;
    }

    @TargetApi(18)
    public int exportAVFromMemToMp4(String r18) {
        com.ycloud.toolbox.log.c.l("RawMp4Dumper", "start exportAVFromMemToMp4 path " + r18);
        long r4 = System.currentTimeMillis();     // Catch: IOException -> L38
        MediaMuxer r6 = new MediaMuxer(r18, 0);     // Catch: IOException -> L38
        MediaFormat r0 = MixedAudioDataManager.instance().getAudioMediaFormat();     // Catch: IOException -> L38
        MediaCodec.BufferInfo r10 = null;
        if (r0 == null) goto L6;
        int r1 = r6.addTrack(r0);     // Catch: IOException -> L38
        MediaCodec.BufferInfo r12 = new MediaCodec.BufferInfo();     // Catch: IOException -> L38
        MixedAudioDataManager.instance().seekToForExport(0, 0);     // Catch: IOException -> L38
        MediaCodec.BufferInfo r13 = r12;
        boolean r14 = true;
        boolean r15 = false;
        int r16 = r1;
    L7:
        MediaFormat r2 = b.q().p();     // Catch: IOException -> L38
        if (r2 == null) goto L10;
        int r3 = r6.addTrack(r2);     // Catch: IOException -> L38
        r10 = new MediaCodec.BufferInfo();     // Catch: IOException -> L38
        b.q().x(0, 0);     // Catch: IOException -> L38
        int r8 = r3;
        boolean r9 = true;
        boolean r11 = false;
    L11:
        if (r9 == true) goto L44;
        if (r14 == true) goto L44;
        com.ycloud.toolbox.log.c.e("RawMp4Dumper", " bVideoEnable " + r9 + " bAudioEnable " + r14);     // Catch: IOException -> L38
        return -1;
    L44:
        r6.start();     // Catch: IllegalStateException -> L17 IOException -> L38
    L20:
        if (r9 == false) goto L25;
        if (r11 == true) goto L25;
        if (writeVideoToMp4(r6, r10, r8) >= 0) goto L25;
        r11 = true;
    L25:
        if (r14 == false) goto L30;
        if (r15 == true) goto L30;
        if (writeAudioToMp4(r6, r13, r16) >= 0) goto L30;
        r15 = true;
    L30:
        if (r11 == false) goto L20;
        if (r15 == false) goto L20;
        r6.stop();     // Catch: IllegalStateException -> L34 IOException -> L38
        r6.release();     // Catch: IllegalStateException -> L34 IOException -> L38
    L36:
        com.ycloud.toolbox.log.c.l("RawMp4Dumper", "exportToMp4 cost " + (System.currentTimeMillis() - r4));     // Catch: IOException -> L38
        return 0;
    L34:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("RawMp4Dumper", "MediaMuxer stop failed," + e.getMessage());     // Catch: IOException -> L38
    L17:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("RawMp4Dumper", "MediaMuxer start failed," + e.getMessage());     // Catch: IOException -> L38
        goto L20
    L10:
        com.ycloud.toolbox.log.c.v("RawMp4Dumper", "videoFormat == null");     // Catch: IOException -> L38
        r8 = -1;
        r9 = false;
        r11 = true;
        goto L11
    L6:
        com.ycloud.toolbox.log.c.v("RawMp4Dumper", "audioFormat == null");     // Catch: IOException -> L38
        r13 = null;
        r16 = -1;
        r14 = false;
        r15 = true;
    L38:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("RawMp4Dumper", "IOException : " + e.getMessage());
        return -1;
    }
}
