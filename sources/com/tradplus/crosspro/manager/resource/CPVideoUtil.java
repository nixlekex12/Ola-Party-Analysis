package com.tradplus.crosspro.manager.resource;

import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes4.dex */
public class CPVideoUtil {

    public static class Size {
        public int height;
        public int width;

        public Size() {
        }
    }

    public CPVideoUtil() {
    }

    public static Size getAdaptiveVideoSize(FileDescriptor r3, int r4, int r5) {
        Size r6 = getVideoSize(r3);
        if (r6 != null) goto L6;
        return null;
    L6:
        float r0 = (r6.width * 1.0f) / r6.height;
        if (r0 >= ((r4 * 1.0f) / r5)) goto L9;
        r6.height = r5;
        r6.width = (int) (r5 * r0);
    L10:
        return r6;
    L9:
        r6.width = r4;
        r6.height = (int) (r4 / r0);
        goto L10
    }

    public static Size getAdaptiveVideoSize(String r3, int r4, int r5) {
        Size r6 = getVideoSize(r3);
        if (r6 != null) goto L6;
        return null;
    L6:
        float r0 = (r6.width * 1.0f) / r6.height;
        if (r0 >= ((r4 * 1.0f) / r5)) goto L9;
        r6.height = r5;
        r6.width = (int) (r5 * r0);
    L10:
        return r6;
    L9:
        r6.width = r4;
        r6.height = (int) (r4 / r0);
        goto L10
    }

    public static Size getVideoSize(FileDescriptor r3) {
        Size r0 = null;
        if (r3 != null) goto L13;
        return null;
    L13:
        Size r1 = new Size();     // Catch: Exception -> L10
        MediaMetadataRetriever r2 = new MediaMetadataRetriever();     // Catch: Exception -> L8
        r2.setDataSource(r3);     // Catch: Exception -> L8
        String r4 = r2.extractMetadata(18);     // Catch: Exception -> L8
        String r5 = r2.extractMetadata(19);     // Catch: Exception -> L8
        r2.release();     // Catch: Exception -> L8
        r1.width = Integer.parseInt(r4);     // Catch: Exception -> L8
        r1.height = Integer.parseInt(r5);     // Catch: Exception -> L8
        return r1;
    L8:
        e = e;
        r0 = r1;
    L11:
        e.printStackTrace();
        return r0;
    L10:
        e = e;
        goto L11
    }

    public static Size getVideoSize(String r3) {
        Size r1 = null;
        if (TextUtils.isEmpty(r3) == false) goto L13;
        return null;
    L13:
        Size r0 = new Size();     // Catch: Exception -> L10
        MediaMetadataRetriever r2 = new MediaMetadataRetriever();     // Catch: Exception -> L8
        r2.setDataSource(r3);     // Catch: Exception -> L8
        String r4 = r2.extractMetadata(18);     // Catch: Exception -> L8
        String r5 = r2.extractMetadata(19);     // Catch: Exception -> L8
        r2.release();     // Catch: Exception -> L8
        r0.width = Integer.parseInt(r4);     // Catch: Exception -> L8
        r0.height = Integer.parseInt(r5);     // Catch: Exception -> L8
        return r0;
    L8:
        e = e;
        r1 = r0;
    L11:
        e.printStackTrace();
        return r1;
    L10:
        e = e;
        goto L11
    }
}
