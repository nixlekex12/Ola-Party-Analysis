package androidx.room.util;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class b {
    @NonNull
    public static Cursor a(@NonNull Cursor r5) {
        MatrixCursor r0 = new MatrixCursor(r5.getColumnNames(), r5.getCount());     // Catch: Throwable -> L30
    L4:
        if (r5.moveToNext() == false) goto L28;
        Object[] r1 = new Object[r5.getColumnCount()];     // Catch: Throwable -> L30
        int r2 = 0;
    L7:
        if (r2 >= r5.getColumnCount()) goto L26;
        int r3 = r5.getType(r2);     // Catch: Throwable -> L30
        if (r3 != 0) goto L11;
        r1[r2] = null;     // Catch: Throwable -> L30
    L25:
        r2 = r2 + 1;     // Catch: Throwable -> L30
        goto L7
    L11:
        if (r3 != 1) goto L13;
        r1[r2] = Long.valueOf(r5.getLong(r2));     // Catch: Throwable -> L30
        goto L25
    L13:
        if (r3 != 2) goto L15;
        r1[r2] = Double.valueOf(r5.getDouble(r2));     // Catch: Throwable -> L30
        goto L25
    L15:
        if (r3 != 3) goto L17;
        r1[r2] = r5.getString(r2);     // Catch: Throwable -> L30
        goto L25
    L17:
        if (r3 != 4) goto L20;
        r1[r2] = r5.getBlob(r2);     // Catch: Throwable -> L30
        goto L25
    L20:
        throw new IllegalStateException();     // Catch: Throwable -> L30
    L26:
        r0.addRow(r1);     // Catch: Throwable -> L30
        goto L4
    L28:
        r5.close();
        return r0;
    L30:
        th = move-exception;
        r5.close();
        throw th;
    }

    private static int b(@NonNull Cursor r3, @NonNull String r4) {
        if (Build.VERSION.SDK_INT <= 25) goto L6;
        return -1;
    L6:
        if (r4.length() != 0) goto L9;
        return -1;
    L9:
        return c(r3.getColumnNames(), r4);
    }

    @VisibleForTesting
    static int c(String[] r7, String r8) {
        String r0 = "." + r8;
        String r1 = "." + r8 + "`";
        int r3 = 0;
    L4:
        if (r3 >= r7.length) goto L16;
        String r4 = r7[r3];
        if (r4.length() < (r8.length() + 2)) goto L15;
        if (r4.endsWith(r0) == true) goto L9;
        if (r4.charAt(0) != '`') goto L15;
        if (r4.endsWith(r1) == false) goto L15;
        return r3;
    L9:
        return r3;
    L15:
        r3 = r3 + 1;
        goto L4
    L16:
        return -1;
    }

    public static int d(@NonNull Cursor r2, @NonNull String r3) {
        int r0 = r2.getColumnIndex(r3);
        if (r0 < 0) goto L5;
        return r0;
    L5:
        int r1 = r2.getColumnIndex("`" + r3 + "`");
        if (r1 < 0) goto L9;
        return r1;
    L9:
        return b(r2, r3);
    }

    public static int e(@NonNull Cursor r3, @NonNull String r4) {
        int r0 = d(r3, r4);
        if (r0 < 0) goto L10;
        return r0;
    L10:
        String r5 = Arrays.toString(r3.getColumnNames());     // Catch: Exception -> L7
    L9:
        throw new IllegalArgumentException("column '" + r4 + "' does not exist. Available columns: " + r5);
    L7:
        r5 = "";
        goto L9
    }
}
