package com.yy.mediaframework.utils;

import android.media.MediaCodec;
import androidx.annotation.RequiresApi;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class HardEncoderDump {
    private int currentDataSize;
    private int currentIndex;
    private FileOutputStream encodedFos;
    private final String savePath;
    private long timeMillis;

    public HardEncoderDump() {
        this.savePath = "/storage/emulated/0/Android/data/yy.com.thunderbolt/files/Movies/";
        checkTime2UpdateOutputStream();
    }

    private void checkTime2UpdateOutputStream() {
        long r0 = System.currentTimeMillis();
        if ((r0 - this.timeMillis) <= 180000) goto L15;
        String r2 = "/storage/emulated/0/Android/data/yy.com.thunderbolt/files/Movies/EncodedDump_" + new SimpleDateFormat("HH_mm_ss", Locale.getDefault()).format(new Date(System.currentTimeMillis())) + ".h26x";
        closeDump();     // Catch: FileNotFoundException -> L10
        File r3 = new File("/storage/emulated/0/Android/data/yy.com.thunderbolt/files/Movies/");     // Catch: FileNotFoundException -> L10
        if (r3.exists() == true) goto L8;
        r3.mkdirs();     // Catch: FileNotFoundException -> L10
    L8:
        this.encodedFos = new FileOutputStream(new File(r2));     // Catch: FileNotFoundException -> L10
        this.timeMillis = r0;     // Catch: FileNotFoundException -> L10
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        this.encodedFos = null;
        return;
    }

    private int fetchFrameType(int r5) {
        int r0 = r5 & 31;
        if (r0 == 1) goto L15;
        if (r0 != 2) goto L6;
    L17:
        return 1;
    L6:
        if (r0 == 3) goto L17;
        if (r0 == 4) goto L17;
        if (r0 != 5) goto L11;
    L14:
        return 4;
    L11:
        if (r0 != 9) goto L14;
        return 255;
    L15:
        if (r5 != 1) goto L17;
        return 2;
    }

    public void closeDump() {
        FileOutputStream r0 = this.encodedFos;     // Catch: IOException -> L6
        if (r0 == null) goto L11;
        r0.flush();     // Catch: IOException -> L6
        this.encodedFos.close();     // Catch: IOException -> L6
        this.encodedFos = null;     // Catch: IOException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    @RequiresApi
    public void write(ByteBuffer r2, MediaCodec.BufferInfo r3) {
        if ((r3.flags & 1) == 0) goto L12;
        checkTime2UpdateOutputStream();
    L12:
    L9:
        e = move-exception;
        e.printStackTrace();
        return;
    L6:
        if (this.encodedFos == null) goto L14;
        int r0 = r3.size;     // Catch: IOException -> L9
        int r4 = r3.offset;     // Catch: IOException -> L9
        byte[] r1 = new byte[r0 - r4];     // Catch: IOException -> L9
        r2.position(r4);     // Catch: IOException -> L9
        r2.get(r1);     // Catch: IOException -> L9
        this.encodedFos.write(r1);     // Catch: IOException -> L9
        return;
    }
}
