package androidx.exifinterface.media;

import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.system.ErrnoException;
import android.system.Os;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.io.Closeable;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: androidx.exifinterface.media.a$a, reason: collision with other inner class name */
    @RequiresApi
    static class C0062a {
        @DoNotInline
        static void a(FileDescriptor r0) throws ErrnoException {
            Os.close(r0);
        }

        @DoNotInline
        static FileDescriptor b(FileDescriptor r0) throws ErrnoException {
            return Os.dup(r0);
        }

        @DoNotInline
        static long c(FileDescriptor r0, long r1, int r3) throws ErrnoException {
            return Os.lseek(r0, r1, r3);
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static void a(MediaMetadataRetriever r0, MediaDataSource r1) {
            androidx.exifinterface.media.b.a(r0, r1);
        }
    }

    static String a(byte[] r5) {
        StringBuilder r0 = new StringBuilder(r5.length * 2);
        int r2 = 0;
    L4:
        if (r2 >= r5.length) goto L7;
        r0.append(String.format("%02x", new Object[]{Byte.valueOf(r5[r2])}));
        r2 = r2 + 1;
        goto L4
    L7:
        return r0.toString();
    }

    static void b(Closeable r0) {
        if (r0 != null) goto L9;
        return;
    L9:
        r0.close();     // Catch: RuntimeException -> L5 Exception -> L8
        goto L12
    L11:
        return;
    L5:
        e = move-exception;
        throw e;
    }

    static long[] c(Object r4) {
        if ((r4 instanceof int[]) == false) goto L10;
        int[] r5 = (int[]) r4;
        long[] r0 = new long[r5.length];
        int r1 = 0;
    L6:
        if (r1 >= r5.length) goto L8;
        r0[r1] = r5[r1];
        r1 = r1 + 1;
        goto L6
    L8:
        return r0;
    L10:
        if ((r4 instanceof long[]) == true) goto L12;
        return null;
    L12:
        return (long[]) r4;
    }

    static boolean d(byte[] r4, byte[] r5) {
        if (r4 == null) goto L18;
        if (r5 == null) goto L18;
        if (r4.length >= r5.length) goto L9;
        return false;
    L9:
        int r1 = 0;
    L11:
        if (r1 >= r5.length) goto L16;
        if (r4[r1] != r5[r1]) goto L14;
        r1 = r1 + 1;
        goto L11
    L14:
        return false;
    L16:
        return true;
    L18:
        return false;
    }
}
