package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import okio.Okio;

/* JADX INFO: loaded from: classes4.dex */
class MediaStoreRequestHandler extends ContentStreamRequestHandler {
    private static final String[] CONTENT_ORIENTATION = null;

    static final enum PicassoKind extends Enum<PicassoKind> {
        private static final /* synthetic */ PicassoKind[] $VALUES = null;
        public static final PicassoKind FULL = null;
        public static final PicassoKind MICRO = null;
        public static final PicassoKind MINI = null;
        final int androidKind;
        final int height;
        final int width;

        static {
            PicassoKind r6 = new PicassoKind("MICRO", 0, 3, 96, 96);
            MICRO = r6;
            PicassoKind r0 = new PicassoKind("MINI", 1, 1, 512, 384);
            MINI = r0;
            PicassoKind r1 = new PicassoKind("FULL", 2, 2, -1, -1);
            FULL = r1;
            $VALUES = new PicassoKind[]{r6, r0, r1};
        }

        private PicassoKind(String r1, int r2, int r3, int r4, int r5) {
            super(r1, r2);
            this.androidKind = r3;
            this.width = r4;
            this.height = r5;
        }

        public static PicassoKind valueOf(String r1) {
            return (PicassoKind) Enum.valueOf(PicassoKind.class, r1);
        }

        public static PicassoKind[] values() {
            return (PicassoKind[]) $VALUES.clone();
        }
    }

    static {
        CONTENT_ORIENTATION = new String[]{"orientation"};
    }

    MediaStoreRequestHandler(Context r1) {
        super(r1);
    }

    static int getExifOrientation(ContentResolver r8, Uri r9) {
        Cursor r1 = null;
        r1 = r8.query(r9, CONTENT_ORIENTATION, null, null, null);     // Catch: Throwable -> L14 RuntimeException -> L18
        if (r1 != null) goto L6;
    L11:
        if (r1 == null) goto L13;
        r1.close();
    L13:
        return 0;
    L6:
        if (r1.moveToFirst() == false) goto L11;
        int r10 = r1.getInt(0);     // Catch: Throwable -> L14 RuntimeException -> L18
        r1.close();
        return r10;
    L14:
        th = move-exception;
        if (r1 == null) goto L17;
        r1.close();
    L17:
        throw th;
    L19:
        if (r1 == null) goto L21;
        r1.close();
    L21:
        return 0;
    }

    static PicassoKind getPicassoKind(int r2, int r3) {
        PicassoKind r0 = PicassoKind.MICRO;
        if (r2 <= r0.width) goto L5;
    L7:
        PicassoKind r1 = PicassoKind.MINI;
        if (r2 > r1.width) goto L13;
        if (r3 > r1.height) goto L13;
        return r1;
    L13:
        return PicassoKind.FULL;
    L5:
        if (r3 > r0.height) goto L7;
        return r0;
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    public boolean canHandleRequest(Request r3) {
        Uri r4 = r3.uri;
        if (RemoteMessageConst.Notification.CONTENT.equals(r4.getScheme()) == true) goto L5;
    L7:
        return false;
    L5:
        if ("media".equals(r4.getAuthority()) == false) goto L7;
        return true;
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    public RequestHandler.Result load(Request r17, int r18) throws IOException {
        ContentResolver r8 = this.context.getContentResolver();
        int r9 = getExifOrientation(r8, r17.uri);
        String r0 = r8.getType(r17.uri);
        if (r0 != null) goto L5;
    L7:
        boolean r11 = false;
    L9:
        if (r17.hasSize() == false) goto L28;
        PicassoKind r13 = getPicassoKind(r17.targetWidth, r17.targetHeight);
        if (r11 == false) goto L13;
    L16:
        long r14 = ContentUris.parseId(r17.uri);
        BitmapFactory.Options r5 = RequestHandler.createBitmapOptions(r17);
        r5.inJustDecodeBounds = true;
        RequestHandler.calculateInSampleSize(r17.targetWidth, r17.targetHeight, r13.width, r13.height, r5, r17);
        if (r11 == true) goto L19;
        Bitmap r1 = MediaStore.Images.Thumbnails.getThumbnail(r8, r14, r13.androidKind, r5);
    L24:
        if (r1 == null) goto L28;
        return new RequestHandler.Result(r1, null, Picasso.LoadedFrom.DISK, r9);
    L19:
        if (r13 != PicassoKind.FULL) goto L21;
        int r2 = 1;
    L22:
        r1 = MediaStore.Video.Thumbnails.getThumbnail(r8, r14, r2, r5);
        goto L24
    L21:
        r2 = r13.androidKind;
        goto L22
    L13:
        if (r13 != PicassoKind.FULL) goto L16;
        return new RequestHandler.Result(null, Okio.source(getInputStream(r17)), Picasso.LoadedFrom.DISK, r9);
    L28:
        return new RequestHandler.Result(null, Okio.source(getInputStream(r17)), Picasso.LoadedFrom.DISK, r9);
    L5:
        if (r0.startsWith("video/") == false) goto L7;
        r11 = true;
        goto L9
    }
}
