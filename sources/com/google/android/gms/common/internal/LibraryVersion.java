package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.IOUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@Deprecated
public class LibraryVersion {
    private static final GmsLogger zza = null;
    private static final LibraryVersion zzb = null;
    private final ConcurrentHashMap zzc;

    static {
        zza = new GmsLogger("LibraryVersion", "");
        zzb = new LibraryVersion();
    }

    @VisibleForTesting
    protected LibraryVersion() {
        this.zzc = new ConcurrentHashMap();
    }

    @NonNull
    @KeepForSdk
    public static LibraryVersion getInstance() {
        return zzb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r7v0 */
    @NonNull
    @KeepForSdk
    @Deprecated
    public String getVersion(@NonNull String r9) {
        Preconditions.checkNotEmpty(r9, "Please provide a valid libraryName");
        if (this.zzc.containsKey(r9) == true) goto L5;
        Properties r2 = new Properties();
        ?? r3 = 0;
        r3 = 0;
        r3 = 0;
        InputStream r4 = null;
        InputStream r5 = LibraryVersion.class.getResourceAsStream(String.format("/%s.properties", new Object[]{r9}));     // Catch: Throwable -> L16 IOException -> L18
        if (r5 == null) goto L10;
        r2.load(r5);     // Catch: Throwable -> L12 IOException -> L14
        String r6 = r2.getProperty("version", null);     // Catch: Throwable -> L12 IOException -> L14
        zza.v("LibraryVersion", r9 + " version is " + r6);     // Catch: Throwable -> L12 IOException -> L14
        r3 = r6;
    L34:
    L22:
        if (r5 == null) goto L24;
        IOUtils.closeQuietly(r5);
    L24:
        if (r3 != 0) goto L26;
        zza.d("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
        r3 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L26:
        this.zzc.put(r9, r3);
        return r3;
    L10:
        zza.w("LibraryVersion", "Failed to get app version for libraryName: " + r9);     // Catch: Throwable -> L12 IOException -> L14
    L14:
        e = e;
        ?? r7 = r3;
        r4 = r5;
    L20:
        zza.e("LibraryVersion", "Failed to get app version for libraryName: " + r9, e);     // Catch: Throwable -> L16
        ?? r8 = r7;
        r5 = r4;
        r3 = r8;
    L12:
        th = th;
        r3 = r5;
    L28:
        if (r3 == 0) goto L30;
        IOUtils.closeQuietly(r3);
    L30:
        throw th;
    L16:
        th = th;
    L18:
        e = e;
        r7 = 0;
        goto L20
    L5:
        return (String) this.zzc.get(r9);
    }
}
