package com.yy.base.utils.filestorage;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import com.yy.base.utils.w1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class FileOperatorQ {

    @NotNull
    public static final FileOperatorQ a = null;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface FileOpenMode {
    }

    static {
        a = new FileOperatorQ();
    }

    private FileOperatorQ() {
    }

    public final boolean a(@Nullable Uri r8) {
        ContentResolver r1 = com.yy.base.b.a().getContentResolver();
        if (r8 != null) goto L5;
        return false;
    L5:
        Cursor r9 = r1.query(r8, null, null, null, null);
        if (r9 != null) goto L8;
    L12:
        com.yy.base.a.c("FileOperatorQ", "检查失败 -> 1.没有找到 Uri 对应的文件 ; 2.目录为空 ", new Object[0]);
        return false;
    L8:
        if (r9.moveToFirst() == false) goto L12;
        r9.close();
        return true;
    }

    public final boolean b(@Nullable String r10, boolean r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r12, "fileName");
        if (r10 != null) goto L72;
    L59:
        return false;
    L72:
        Application r2 = com.yy.base.b.a();     // Catch: Exception -> L57
        ContentValues r3 = new ContentValues();     // Catch: Exception -> L57
        if (r11 == false) goto L7;
        String r4 = Environment.DIRECTORY_MOVIES;     // Catch: Exception -> L57
    L8:
        r3.put("_display_name", r12);     // Catch: Exception -> L57
        r3.put("mime_type", d.g(w1.K(r12)));     // Catch: Exception -> L57
        StringBuilder r5 = new StringBuilder();     // Catch: Exception -> L57
        r5.append(r4);     // Catch: Exception -> L57
        String r6 = File.separator;     // Catch: Exception -> L57
        r5.append(r6);     // Catch: Exception -> L57
        r5.append("app");     // Catch: Exception -> L57
        r5.append(r6);     // Catch: Exception -> L57
        r3.put("relative_path", r5.toString());     // Catch: Exception -> L57
        r3.put("is_pending", 1);     // Catch: Exception -> L57
        if (r11 == false) goto L12;
        Uri r7 = MediaStore.Video.Media.getContentUri("external_primary");     // Catch: Exception -> L57
    L13:
        Uri r8 = r2.getContentResolver().insert(r7, r3);     // Catch: Exception -> L57
        if (r8 == null) goto L59;
        if (r11 == false) goto L46;
        ParcelFileDescriptor r13 = r2.getContentResolver().openFileDescriptor(r8, "w");     // Catch: Exception -> L57
        ParcelFileDescriptor r14 = r13;
        if (r13 != null) goto L60;
    L45:
        kotlin.io.b.a(r14, null);     // Catch: Exception -> L57
    L55:
        r3.clear();     // Catch: Exception -> L57
        r3.put("is_pending", 0);     // Catch: Exception -> L57
        r2.getContentResolver().update(r8, r3, null, null);     // Catch: Exception -> L57
        return true;
    L60:
        FileOutputStream r9 = new FileOutputStream(r13.getFileDescriptor());     // Catch: Throwable -> L40
        FileInputStream r15 = new FileInputStream(new File(r10));     // Catch: Throwable -> L35
        byte[] r16 = new byte[Segment.SIZE];     // Catch: Throwable -> L30
    L23:
        int r17 = r15.read(r16);     // Catch: Throwable -> L30
        if (r17 <= 0) goto L26;
        r9.write(r16, 0, r17);     // Catch: Throwable -> L30
        goto L23
    L26:
        Unit r18 = Unit.a;     // Catch: Throwable -> L30
        kotlin.io.b.a(r15, null);     // Catch: Throwable -> L35
        kotlin.io.b.a(r9, null);     // Catch: Throwable -> L40
        r14 = r13;
        goto L45
    L30:
        th = move-exception;
        throw th;     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        kotlin.io.b.a(r15, th);     // Catch: Throwable -> L35
        throw th;     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        throw th;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        kotlin.io.b.a(r9, th);     // Catch: Throwable -> L40
        throw th;     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        throw th;     // Catch: Throwable -> L42
    L42:
        th = move-exception;
        kotlin.io.b.a(r13, th);     // Catch: Exception -> L57
        throw th;     // Catch: Exception -> L57
    L46:
        OutputStream r19 = r2.getContentResolver().openOutputStream(r8);     // Catch: Exception -> L57
        if (r19 == null) goto L55;
        Bitmap r110 = com.yy.base.memoryrecycle.b.j(r10, new BitmapFactory.Options());     // Catch: Throwable -> L50
        r110.compress(Bitmap.CompressFormat.JPEG, 90, r19);     // Catch: Throwable -> L50
        r110.recycle();     // Catch: Throwable -> L50
        Unit r111 = Unit.a;     // Catch: Throwable -> L50
        r14 = r19;
    L50:
        th = move-exception;
        throw th;     // Catch: Throwable -> L52
    L52:
        th = move-exception;
        kotlin.io.b.a(r19, th);     // Catch: Exception -> L57
        throw th;     // Catch: Exception -> L57
    L12:
        r7 = MediaStore.Images.Media.getContentUri("external_primary");     // Catch: Exception -> L57
        goto L13
    L7:
        r4 = Environment.DIRECTORY_PICTURES;     // Catch: Exception -> L57
    L57:
        e = move-exception;
        com.yy.base.a.c("FileOperatorQ", "Failed to save media file " + e.getMessage(), new Object[0]);
        goto L59
    }
}
