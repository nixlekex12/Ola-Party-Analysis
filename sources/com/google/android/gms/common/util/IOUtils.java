package com.google.android.gms.common.util;

import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.annotation.Nullable;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
@Deprecated
public final class IOUtils {
    private IOUtils() {
    }

    @KeepForSdk
    public static void closeQuietly(@Nullable ParcelFileDescriptor r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    @KeepForSdk
    public static void closeQuietly(@Nullable Closeable r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    @Deprecated
    public static long copyStream(@NonNull InputStream r2, @NonNull OutputStream r3) throws IOException {
        return copyStream(r2, r3, false, Segment.SHARE_MINIMUM);
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    @Deprecated
    public static long copyStream(@NonNull InputStream r7, @NonNull OutputStream r8, boolean r9, int r10) throws IOException {
        byte[] r0 = new byte[r10];
        long r1 = 0;
    L16:
        int r4 = r7.read(r0, 0, r10);     // Catch: Throwable -> L11
        if (r4 == (-1)) goto L8;
        r1 = r1 + ((long) r4);     // Catch: Throwable -> L11
        r8.write(r0, 0, r4);     // Catch: Throwable -> L11
        goto L16
    L8:
        if (r9 == false) goto L10;
        closeQuietly(r7);
        closeQuietly(r8);
    L10:
        return r1;
    L11:
        th = move-exception;
        if (r9 == false) goto L15;
        closeQuietly(r7);
        closeQuietly(r8);
    L15:
        throw th;
    }

    @KeepForSdk
    public static boolean isGzipByteBuffer(@NonNull byte[] r3) {
        if (r3.length <= 1) goto L7;
        int r0 = r3[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if ((((r3[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r0) != 35615) goto L7;
        return true;
    L7:
        return false;
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static byte[] readInputStreamFully(@NonNull InputStream r1) throws IOException {
        return readInputStreamFully(r1, true);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static byte[] readInputStreamFully(@NonNull InputStream r2, boolean r3) throws IOException {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        copyStream(r2, r0, r3, Segment.SHARE_MINIMUM);
        return r0.toByteArray();
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static byte[] toByteArray(@NonNull InputStream r4) throws IOException {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        Preconditions.checkNotNull(r4);
        Preconditions.checkNotNull(r0);
        byte[] r1 = new byte[4096];
    L3:
        int r2 = r4.read(r1);
        if (r2 == (-1)) goto L6;
        r0.write(r1, 0, r2);
        goto L3
    L6:
        return r0.toByteArray();
    }
}
