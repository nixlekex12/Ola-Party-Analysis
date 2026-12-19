package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.loader;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.LongSparseArray;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Album;
import java.util.HashSet;

/* JADX INFO: loaded from: classes6.dex */
public class a extends androidx.loader.content.b {
    private static final Uri i = null;
    private static final String[] j = null;
    private static final String[] k = null;
    private static final String[] l = null;

    static {
        i = MediaStore.Files.getContentUri("external");
        j = new String[]{"_id", "bucket_id", "bucket_display_name", "uri", "count"};
        k = new String[]{"_id", "bucket_id", "bucket_display_name", "mime_type"};
        l = new String[]{String.valueOf(1), String.valueOf(3)};
    }

    private a(Context r8, String r9, String[] r10) {
        super(r8, i, k, r9, r10, "date_modified DESC");
    }

    private static String[] d(int r2) {
        return new String[]{String.valueOf(r2)};
    }

    private static Uri e(Cursor r3) {
        long r0 = r3.getLong(r3.getColumnIndex("_id"));
        String r4 = r3.getString(r3.getColumnIndex("mime_type"));
        if (f(r4) == false) goto L6;
        Uri r5 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    L10:
        return ContentUris.withAppendedId(r5, r0);
    L6:
        if (g(r4) == false) goto L8;
        r5 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        goto L10
    L8:
        r5 = i;
        goto L10
    }

    public static boolean f(String r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return r1.startsWith("image");
    }

    public static boolean g(String r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return r1.startsWith("video");
    }

    public static androidx.loader.content.b h(Context r3) {
        String r1 = "media_type=? AND _size>0";
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().c() == false) goto L7;
        int r0 = 1;
    L5:
        String[] r2 = d(r0);
    L11:
        return new a(r3, r1, r2);
    L7:
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().d() == false) goto L9;
        r0 = 3;
        goto L5
    L9:
        r2 = l;
        r1 = "(media_type=? OR media_type=?) AND _size>0";
        goto L11
    }

    @Override // androidx.loader.content.b
    public Cursor b() {
        Cursor r2 = super.b();     // Catch: Throwable -> L36
        MatrixCursor r0 = new MatrixCursor(j);     // Catch: Throwable -> L34
        LongSparseArray r3 = new LongSparseArray();     // Catch: Throwable -> L34
        if (r2 != null) goto L7;
    L13:
        MatrixCursor r5 = new MatrixCursor(j);     // Catch: Throwable -> L34
        if (r2 != null) goto L16;
    L25:
        Uri r12 = null;
        int r14 = 0;
    L26:
        String[] r1 = new String[5];     // Catch: Throwable -> L34
        String r4 = Album.ALBUM_ID_ALL;     // Catch: Throwable -> L34
        r1[0] = r4;     // Catch: Throwable -> L34
        r1[1] = r4;     // Catch: Throwable -> L34
        r1[2] = "All";     // Catch: Throwable -> L34
        if (r12 != null) goto L29;
        String r6 = null;
    L30:
        r1[3] = r6;     // Catch: Throwable -> L34
        r1[4] = String.valueOf(r14);     // Catch: Throwable -> L34
        r0.addRow(r1);     // Catch: Throwable -> L34
        MergeCursor r7 = new MergeCursor(new Cursor[]{r0, r5});     // Catch: Throwable -> L34
        if (r2 == null) goto L33;
        r2.close();
    L33:
        return r7;
    L29:
        r6 = r12.toString();     // Catch: Throwable -> L34
        goto L30
    L16:
        if (r2.moveToFirst() == false) goto L25;
        r12 = e(r2);     // Catch: Throwable -> L34
        HashSet r13 = new HashSet();     // Catch: Throwable -> L34
        r14 = 0;
    L18:
        long r8 = r2.getLong(r2.getColumnIndex("bucket_id"));     // Catch: Throwable -> L34
        if (r13.contains(Long.valueOf(r8)) == true) goto L23;
        long r18 = r2.getLong(r2.getColumnIndex("_id"));     // Catch: Throwable -> L34
        String r15 = r2.getString(r2.getColumnIndex("bucket_display_name"));     // Catch: Throwable -> L34
        Uri r20 = e(r2);     // Catch: Throwable -> L34
        long r21 = ((Long) r3.get(r8)).longValue();     // Catch: Throwable -> L34
        r5.addRow(new String[]{Long.toString(r18), Long.toString(r8), r15, r20.toString(), String.valueOf(r21)});     // Catch: Throwable -> L34
        r13.add(Long.valueOf(r8));     // Catch: Throwable -> L34
        r14 = (int) (((long) r14) + r21);     // Catch: Throwable -> L34
    L23:
        if (r2.moveToNext() == true) goto L18;
    L7:
        if (r2.moveToNext() == false) goto L13;
        long r9 = r2.getLong(r2.getColumnIndex("bucket_id"));     // Catch: Throwable -> L34
        Long r10 = (Long) r3.get(r9);     // Catch: Throwable -> L34
        long r11 = 1;
        if (r10 == null) goto L12;
        r11 = 1 + r10.longValue();     // Catch: Throwable -> L34
    L12:
        r3.put(r9, Long.valueOf(r11));     // Catch: Throwable -> L34
    L34:
        th = th;
        Cursor r16 = r2;
    L38:
        if (r16 == null) goto L40;
        r16.close();
    L40:
        throw th;
    L36:
        th = th;
        r16 = null;
        goto L38
    }

    @Override // androidx.loader.content.a
    public /* bridge */ /* synthetic */ Cursor loadInBackground() {
        return b();
    }

    @Override // androidx.loader.content.c
    public void onContentChanged() {
    }
}
