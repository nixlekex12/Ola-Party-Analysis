package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.loader;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.yy.base.logger.m;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Album;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class b extends androidx.loader.content.b {
    private static final Uri j = null;
    private static final String[] k = null;
    private static final String[] l = null;
    private final boolean i;

    static {
        j = MediaStore.Files.getContentUri("external");
        k = new String[]{"_id", "_display_name", "mime_type", "_size", "duration", "width", "height"};
        l = new String[]{String.valueOf(1), String.valueOf(3)};
    }

    private b(Context r8, String r9, String[] r10, boolean r11) {
        super(r8, j, k, r9, r10, "datetaken DESC");
        this.i = r11;
    }

    private static String[] d(String r5) {
        return new String[]{String.valueOf(1), String.valueOf(3), r5};
    }

    private static String[] e(int r2, String r3) {
        return new String[]{String.valueOf(r2), r3};
    }

    private static String[] f(int r2) {
        return new String[]{String.valueOf(r2)};
    }

    public static androidx.loader.content.b g(Context r3, Album r4, boolean r5) {
        if (r4.isAll() == false) goto L11;
        String r0 = "media_type=? AND _size>0";
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().c() == false) goto L8;
        String[] r6 = f(1);
    L20:
        return new b(r3, r0, r6, r5);
    L8:
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().d() == false) goto L10;
        r6 = f(3);
        goto L20
    L10:
        r6 = l;
        r0 = "(media_type=? OR media_type=?) AND _size>0";
        goto L20
    L11:
        r0 = "media_type=? AND  bucket_id=? AND _size>0";
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().c() == false) goto L14;
        r6 = e(1, r4.getId());
    L18:
        r5 = false;
        goto L20
    L14:
        boolean r7 = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().d();
        String r8 = r4.getId();
        if (r7 == false) goto L17;
        r6 = e(3, r8);
        goto L18
    L17:
        r6 = d(r8);
        r0 = "(media_type=? OR media_type=?) AND  bucket_id=? AND _size>0";
        goto L18
    }

    @Override // androidx.loader.content.b
    public Cursor b() {
        Cursor r1 = super.b();     // Catch: Exception -> L11
        if (this.i == true) goto L6;
    L10:
        return r1;
    L6:
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils.b.a(getContext()) == false) goto L10;
        MatrixCursor r2 = new MatrixCursor(k);     // Catch: Exception -> L11
        r2.addRow(new Object[]{-1L, "Capture", "", 0, 0});     // Catch: Exception -> L11
        return new MergeCursor(new Cursor[]{r2, r1});
    L11:
        e = move-exception;
        m.d("AlbumMediaLoader", "loadInBackground error: " + Arrays.toString(e.getStackTrace()), new Object[0]);
        return null;
    }

    @Override // androidx.loader.content.a
    public /* bridge */ /* synthetic */ Cursor loadInBackground() {
        return b();
    }

    @Override // androidx.loader.content.c
    public void onContentChanged() {
    }
}
