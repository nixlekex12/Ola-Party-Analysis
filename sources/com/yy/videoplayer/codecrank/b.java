package com.yy.videoplayer.codecrank;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.yy.videoplayer.utils.n;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private static b b;
    private MediaCodecList a;

    static {
    }

    private b() {
        this.a = new MediaCodecList(1);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        n.c(this, "[Util    ]", "MediaCodecCapabilities : exception:" + e.getMessage());
        this.a = null;
    }

    public static b a() {
        monitor-enter(b.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (b != null) goto L7;
        b = new b();     // Catch: Throwable -> L10
    L7:
        b r1 = b;     // Catch: Throwable -> L10
        monitor-exit(b.class);     // Catch: Throwable -> L10
        return r1;
    }

    public String b(ArrayList<String> r8) {
        MediaCodecList r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        MediaCodecInfo[] r1 = r0.getCodecInfos();
        int r2 = r1.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L17;
        MediaCodecInfo r4 = r1[r3];
        String r5 = r4.getName();
        boolean r6 = r4.isEncoder();
        if (r5 == null) goto L16;
        if (r6 == true) goto L16;
        Iterator<String> r7 = r8.iterator();
    L12:
        if (r7.hasNext() == false) goto L16;
        if (r5.contains(r7.next()) == false) goto L12;
        return r5;
    L16:
        r3 = r3 + 1;
        goto L6
    L17:
        return null;
    }

    public String c(ArrayList<String> r8) {
        MediaCodecList r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        MediaCodecInfo[] r1 = r0.getCodecInfos();
        int r2 = r1.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L17;
        MediaCodecInfo r4 = r1[r3];
        String r5 = r4.getName();
        boolean r6 = r4.isEncoder();
        if (r5 == null) goto L16;
        if (r6 == false) goto L16;
        Iterator<String> r7 = r8.iterator();
    L12:
        if (r7.hasNext() == false) goto L16;
        if (r5.contains(r7.next()) == false) goto L12;
        return r5;
    L16:
        r3 = r3 + 1;
        goto L6
    L17:
        return null;
    }

    public boolean d(String r5, ArrayList<String> r6, ArrayList<String> r7) {
        if (r5 != null) goto L6;
        return true;
    L6:
        if (r6 == null) goto L14;
        int r2 = 0;
    L9:
        if (r2 >= r6.size()) goto L14;
        if (r6.get(r2).equalsIgnoreCase(r5) == true) goto L12;
        r2 = r2 + 1;
        goto L9
    L12:
        return true;
    L14:
        if (r7 == null) goto L22;
        int r8 = 0;
    L17:
        if (r8 >= r7.size()) goto L22;
        if (r5.startsWith(r7.get(r8)) == true) goto L20;
        r8 = r8 + 1;
        goto L17
    L20:
        return true;
    L22:
        return false;
    }
}
