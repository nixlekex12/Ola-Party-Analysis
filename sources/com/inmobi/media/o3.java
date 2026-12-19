package com.inmobi.media;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class o3 {

    @NotNull
    public static final o3 a = null;

    @Nullable
    public static SQLiteDatabase b;

    @NotNull
    public static final Object c = null;

    static {
        a = new o3();
        c = new Object();
        b = new n3(vc.d()).getWritableDatabase();     // Catch: Exception -> L5
        return;
    }

    public o3() {
    }

    @JvmStatic
    public static final int a(@Nullable String r6, @Nullable ContentValues r7, @Nullable String r8, @Nullable String[] r9) {
        Object r0 = c;
        monitor-enter(r0);
        long r1 = a(r6, r7);     // Catch: Throwable -> L12
        if (r1 != (-1)) goto L9;
        int r10 = b(r6, r7, r8, r9);     // Catch: Throwable -> L12
        monitor-exit(r0);
        return r10;
    L9:
        int r11 = (int) r1;
        monitor-exit(r0);
        return r11;
    L12:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final int a(@Nullable String r2, @Nullable String r3, @Nullable String[] r4) {
        Object r0 = c;
        monitor-enter(r0);
        SQLiteDatabase r1 = b;     // Catch: Throwable -> L13
        if (r1 != null) goto L7;
        Integer r5 = null;
    L8:
        if (r5 != null) goto L10;
        Intrinsics.checkNotNullExpressionValue("o3", "TAG");     // Catch: Throwable -> L13
        int r6 = 0;
    L11:
        monitor-exit(r0);
        return r6;
    L10:
        r6 = r5.intValue();     // Catch: Throwable -> L13
        goto L11
    L7:
        r5 = Integer.valueOf(r1.delete(r2, r3, r4));     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final int a(@Nullable String r11, @Nullable String[] r12, @Nullable String r13, @Nullable String[] r14, @Nullable String r15, @Nullable String r16, @Nullable String r17, @Nullable String r18) {
        Object r1 = c;
        monitor-enter(r1);
        SQLiteDatabase r2 = b;     // Catch: Throwable -> L26
        if (r2 != null) goto L7;
        Cursor r3 = null;
    L8:
        Unit r4 = Unit.a;     // Catch: Throwable -> L26
        monitor-exit(r1);
        int r5 = 0;
        if (r3 != null) goto L32;
    L25:
        return r5;
    L32:
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        kotlin.io.b.a(r3, th);     // Catch: Exception -> L29
        throw th;     // Catch: Exception -> L29
    L14:
        if (r3.moveToFirst() == false) goto L16;
        r5 = r3.getInt(r3.getColumnIndex("count"));     // Catch: Throwable -> L18
    L16:
        kotlin.io.b.a(r3, null);     // Catch: Exception -> L29
        goto L25
    L7:
        r3 = r2.query(r11, new String[]{"COUNT(*) AS count"}, r13, r14, r15, r16, r17, r18);     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final long a(@Nullable String r4, @Nullable ContentValues r5) {
        Object r0 = c;
        monitor-enter(r0);
        SQLiteDatabase r1 = b;     // Catch: Throwable -> L13
        Long r2 = null;
        if (r1 == null) goto L8;
        r2 = Long.valueOf(r1.insertWithOnConflict(r4, null, r5, 4));     // Catch: Throwable -> L13
    L8:
        if (r2 != null) goto L10;
        Intrinsics.checkNotNullExpressionValue("o3", "TAG");     // Catch: Throwable -> L13
        long r6 = -1;
    L11:
        monitor-exit(r0);
        return r6;
    L10:
        r6 = r2.longValue();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final void a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tableName");
        String r3 = "DROP TABLE IF EXISTS \"" + r2 + '\"';
        Object r0 = c;
        monitor-enter(r0);
        SQLiteDatabase r1 = b;     // Catch: Throwable -> L10
        if (r1 == null) goto L8;
        r1.execSQL(r3);     // Catch: Throwable -> L10
        Unit r4 = Unit.a;     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final int b(@Nullable String r7, @Nullable ContentValues r8, @Nullable String r9, @Nullable String[] r10) {
        Object r0 = c;
        monitor-enter(r0);
        SQLiteDatabase r1 = b;     // Catch: Throwable -> L13
        if (r1 != null) goto L7;
        Integer r11 = null;
    L8:
        if (r11 != null) goto L10;
        Intrinsics.checkNotNullExpressionValue("o3", "TAG");     // Catch: Throwable -> L13
        int r12 = -1;
    L11:
        monitor-exit(r0);
        return r12;
    L10:
        r12 = r11.intValue();     // Catch: Throwable -> L13
        goto L11
    L7:
        r11 = Integer.valueOf(r1.updateWithOnConflict(r7, r8, r9, r10, 4));     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    @NotNull
    public static final List<ContentValues> b(@Nullable String r11, @Nullable String[] r12, @Nullable String r13, @Nullable String[] r14, @Nullable String r15, @Nullable String r16, @Nullable String r17, @Nullable String r18) {
        Object r1 = c;
        monitor-enter(r1);
        SQLiteDatabase r2 = b;     // Catch: Throwable -> L26
        ArrayList r0 = null;
        if (r2 != null) goto L7;
        Cursor r3 = null;
    L8:
        Unit r4 = Unit.a;     // Catch: Throwable -> L26
        monitor-exit(r1);
        if (r3 != null) goto L29;
    L17:
        if (r0 == null) goto L19;
        return r0;
    L19:
        return kotlin.collections.r.m();
    L29:
        ArrayList r5 = new ArrayList();     // Catch: Throwable -> L20
        if (r3.moveToFirst() == false) goto L16;
    L14:
        ContentValues r6 = new ContentValues();     // Catch: Throwable -> L20
        DatabaseUtils.cursorRowToContentValues(r3, r6);     // Catch: Throwable -> L20
        r5.add(r6);     // Catch: Throwable -> L20
        if (r3.moveToNext() == true) goto L14;
    L16:
        kotlin.io.b.a(r3, null);
        r0 = r5;
    L20:
        th = move-exception;
        throw th;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        kotlin.io.b.a(r3, th);
        throw th;
    L7:
        r3 = r2.query(r11, r12, r13, r14, r15, r16, r17, r18);     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }

    public final void a(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "tableName");
        Intrinsics.checkNotNullParameter(r4, "tableSchema");
        String r5 = "CREATE TABLE IF NOT EXISTS " + r3 + r4 + ';';
        Object r6 = c;
        monitor-enter(r6);
        SQLiteDatabase r0 = b;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.execSQL(r5);     // Catch: Throwable -> L10
        Unit r7 = Unit.a;     // Catch: Throwable -> L10
    L8:
        monitor-exit(r6);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
