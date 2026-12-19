package com.snapchat.kit.sdk.creative.media;

import android.media.MediaMetadataRetriever;
import com.snapchat.kit.sdk.creative.b.c;
import com.snapchat.kit.sdk.creative.exceptions.SnapMediaSizeException;
import com.snapchat.kit.sdk.creative.exceptions.SnapStickerSizeException;
import com.snapchat.kit.sdk.creative.exceptions.SnapVideoLengthException;
import java.io.File;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
public class SnapMediaFactory {
    private final c a;

    @Inject
    SnapMediaFactory(c r1) {
        this.a = r1;
    }

    public SnapPhotoFile getSnapPhotoFromFile(File r6) throws SnapMediaSizeException {
        if (r6.length() < 104857600) goto L5;
        this.a.a("exceptionMediaSize", 1);
        throw new SnapMediaSizeException("Media file size should be under 100MB");
    L5:
        return new SnapPhotoFile(r6);
    }

    public SnapSticker getSnapStickerFromFile(File r6) throws SnapStickerSizeException {
        if (r6.length() < 1048576) goto L5;
        this.a.a("exceptionStickerSize", 1);
        throw new SnapStickerSizeException("Sticker file size should be under 1MB");
    L5:
        return new SnapSticker(r6);
    }

    public SnapVideoFile getSnapVideoFromFile(File r9) throws SnapMediaSizeException, SnapVideoLengthException {
        long r0 = r9.length();
        MediaMetadataRetriever r2 = new MediaMetadataRetriever();
        r2.setDataSource(r9.getPath());
        String r3 = r2.extractMetadata(9);
        r2.release();
        if (Integer.valueOf(r3).intValue() < 60000) goto L5;
        this.a.a("exceptionVideoLength", 1);
        throw new SnapVideoLengthException("Video must be under 1 minute long");
    L5:
        if (r0 >= 104857600) goto L8;
        this.a.b("videoLength", Long.valueOf(r3).longValue());
        return new SnapVideoFile(r9);
    L8:
        this.a.a("exceptionMediaSize", 1);
        throw new SnapMediaSizeException("Media file size should be under 100MB");
    }
}
