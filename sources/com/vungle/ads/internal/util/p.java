package com.vungle.ads.internal.util;

import android.content.Context;
import android.os.StatFs;
import java.io.File;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class p {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final File cleverCacheDir;

    @NotNull
    private final Context context;

    @NotNull
    private final File downloadsDir;

    @NotNull
    private final File jsDir;

    @NotNull
    private final File vungleDir;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public p(@NotNull Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        this.context = r6;
        File r0 = new File(r6.getNoBackupFilesDir(), "vungle_cache");
        this.vungleDir = r0;
        File r7 = new File(r0, "downloads");
        this.downloadsDir = r7;
        File r1 = new File(r0, "js");
        this.jsDir = r1;
        File r2 = new File(r0, "clever_cache");
        this.cleverCacheDir = r2;
        Iterator r8 = kotlin.collections.r.p(new File[]{r0, r7, r1, r2}).iterator();
    L4:
        if (r8.hasNext() == false) goto L8;
        File r3 = (File) r8.next();
        if (r3.exists() == true) goto L4;
        r3.mkdirs();
        goto L4
    }

    public final long getAvailableBytes(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "path");
        return new StatFs(r4).getAvailableBytes();
    L5:
        e = move-exception;
        o.Companion.w("PathProvider", "Failed to get available bytes " + e.getMessage());
        return -1;
    }

    @NotNull
    public final File getCleverCacheDir() {
        if (this.cleverCacheDir.exists() == true) goto L6;
        this.cleverCacheDir.mkdirs();
    L6:
        return this.cleverCacheDir;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final File getDownloadDir() {
        if (this.downloadsDir.exists() == true) goto L6;
        this.downloadsDir.mkdirs();
    L6:
        return this.downloadsDir;
    }

    @Nullable
    public final File getDownloadsDirForAd(@Nullable String r4) {
        if (r4 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L11;
        return null;
    L11:
        File r1 = new File(getDownloadDir().getPath() + File.separator + r4);
        if (r1.exists() == true) goto L14;
        r1.mkdirs();
    L14:
        return r1;
    L4:
        if (r4.length() == 0) goto L7;
        r0 = false;
        goto L8
    }

    @NotNull
    public final File getJsAssetDir(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "jsVersion");
        File r0 = new File(getJsDir(), r3);
        if (r0.exists() == true) goto L5;
        r0.mkdirs();
    L5:
        return r0;
    }

    @NotNull
    public final File getJsDir() {
        if (this.jsDir.exists() == true) goto L6;
        this.jsDir.mkdirs();
    L6:
        return this.jsDir;
    }

    @NotNull
    public final File getSharedPrefsDir() {
        File r0 = this.context.getNoBackupFilesDir();
        Intrinsics.checkNotNullExpressionValue(r0, "{\n        context.noBackupFilesDir\n    }");
        return r0;
    }

    @NotNull
    public final File getUnclosedAdFile(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "name");
        return new File(getSharedPrefsDir(), r3);
    }

    @NotNull
    public final File getVungleDir() {
        if (this.vungleDir.exists() == true) goto L6;
        this.vungleDir.mkdirs();
    L6:
        return this.vungleDir;
    }
}
