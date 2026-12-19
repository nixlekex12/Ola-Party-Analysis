package androidx.sqlite.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public final class b {
    @RestrictTo
    public static boolean a(@NonNull File r0) {
        return SQLiteDatabase.deleteDatabase(r0);
    }

    @RestrictTo
    public static boolean b(@NonNull SQLiteDatabase r0) {
        return r0.isWriteAheadLoggingEnabled();
    }

    @NonNull
    @RestrictTo
    public static Cursor c(@NonNull SQLiteDatabase r6, @NonNull String r7, @NonNull String[] r8, @NonNull String r9, @NonNull CancellationSignal r10, @NonNull SQLiteDatabase.CursorFactory r11) {
        return r6.rawQueryWithFactory(r11, r7, r8, r9, r10);
    }

    @RestrictTo
    public static void d(@NonNull SQLiteOpenHelper r0, boolean r1) {
        r0.setWriteAheadLoggingEnabled(r1);
    }
}
