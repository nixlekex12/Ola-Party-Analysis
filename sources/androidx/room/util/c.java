package androidx.room.util;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.j;
import androidx.sqlite.db.m;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.spi.AbstractInterruptibleChannel;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class c {
    public static void a(j r4) {
        ArrayList r0 = new ArrayList();
        Cursor r1 = r4.X("SELECT name FROM sqlite_master WHERE type = 'trigger'");
    L17:
    L14:
        th = move-exception;
        r1.close();
        throw th;
    L4:
        if (r1.moveToNext() == false) goto L7;
        r0.add(r1.getString(0));     // Catch: Throwable -> L14
        goto L17
    L7:
        r1.close();
        Iterator r2 = r0.iterator();
    L9:
        if (r2.hasNext() == false) goto L13;
        String r3 = (String) r2.next();
        if (r3.startsWith("room_fts_content_sync_") == false) goto L9;
        r4.J("DROP TRIGGER IF EXISTS " + r3);
        goto L9
    }

    @NonNull
    public static Cursor b(@NonNull RoomDatabase r2, @NonNull m r3, boolean r4, @Nullable CancellationSignal r5) {
        Cursor r6 = r2.z(r3, r5);
        if (r4 == true) goto L5;
        return r6;
    L5:
        if ((r6 instanceof AbstractWindowedCursor) == false) goto L16;
        AbstractWindowedCursor r7 = (AbstractWindowedCursor) r6;
        int r8 = r7.getCount();
        if (r7.hasWindow() == false) goto L9;
        int r9 = r7.getWindow().getNumRows();
    L11:
        if (Build.VERSION.SDK_INT < 23) goto L14;
        if (r9 < r8) goto L14;
        return r6;
    L14:
        return b.a(r7);
    L9:
        r9 = r8;
        goto L11
    L16:
        return r6;
    }

    public static int c(@NonNull File r10) throws IOException {
        AbstractInterruptibleChannel r1 = null;
        ByteBuffer r2 = ByteBuffer.allocate(4);     // Catch: Throwable -> L10
        FileChannel r3 = new FileInputStream(r10).getChannel();     // Catch: Throwable -> L10
        r3.tryLock(60, 4, true);     // Catch: Throwable -> L10
        r3.position(60);     // Catch: Throwable -> L10
        if (r3.read(r2) != 4) goto L9;
        r2.rewind();     // Catch: Throwable -> L10
        int r11 = r2.getInt();     // Catch: Throwable -> L10
        r3.close();
        return r11;
    L9:
        throw new IOException("Bad database header, unable to read 4 bytes at offset 60");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (0 == 0) goto L13;
        r1.close();
    L13:
        throw th;
    }
}
