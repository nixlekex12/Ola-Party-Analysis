package com.inmobi.media;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class gf {
    public v3 a;

    @NotNull
    public final a b;

    public static final class a implements v3.e {
        public a() {
        }

        @Override // com.inmobi.media.v3.e
        public void a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "key");
            fd.a("ResourceDiskCacheFileMissing", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("urlKey", r4)}), null, 4);
        }

        @Override // com.inmobi.media.v3.e
        public void a(@Nullable String r2, int r3, @NotNull File r4) {
            Intrinsics.checkNotNullParameter(r4, "file");
            if (r2 == null) goto L12;
            if (r3 != 0) goto L13;
            String r5 = le.a(new InputStreamReader(new FileInputStream(r4), le.b));     // Catch: Exception -> L7
            Intrinsics.checkNotNullExpressionValue(r5, "readFully(InputStreamReader(ins, Util.UTF_8))");     // Catch: Exception -> L7
        L8:
            fd.a("ResourceDiskCacheFileEvicted", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("urlKey", r2), kotlin.o.a(RemoteMessageConst.Notification.URL, r5)}), null, 4);
            return;
        L7:
            r5 = "";
            goto L8
        L13:
            return;
        }
    }

    public gf() {
        this.b = new a();
    }

    public gf(@NotNull final Context r2, @NotNull final AdConfig.WebAssetCacheConfig r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "webAssetCacheConfig");
        this();
        vc.a(new sg(r3, this, r2));
    }

    public static final void a(AdConfig.WebAssetCacheConfig r7, gf r8, Context r9) {
        Intrinsics.checkNotNullParameter(r7, "$webAssetCacheConfig");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$context");
        long r0 = u3.a.e();     // Catch: Exception -> L9
        if (r0 >= r7.getMinAvailableDiskSpace()) goto L7;
        r8.a(r9, r0);     // Catch: Exception -> L9
        t6.b.a(r9, "web_asset_file_key").b("cache_enabled", false);     // Catch: Exception -> L9
    L12:
        return;
    L7:
        r8.a(r9, r7, r0);     // Catch: Exception -> L9
        t6.b.a(r9, "web_asset_file_key").b("cache_enabled", true);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        w5.a.a(new g2(e));
        Intrinsics.o("Failed to initialize diskLruCache with: ", e.getMessage());
    }

    @Nullable
    public final InputStream a(@NotNull String r7, @Nullable l5 r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
        if (a() == true) goto L27;
        if (r8 == null) goto L7;
        r8.c("WebAssetLRUCacheHelper", Intrinsics.o("Disk Cache Failed to Initialize. Failed readFromCache: ", r7));
    L7:
        return null;
    L27:
        v3 r0 = this.a;     // Catch: Exception -> L22
        if (r0 != null) goto L11;
        Intrinsics.x("diskLruCache");     // Catch: Exception -> L22
        r0 = null;
    L11:
        v3.f r1 = r0.b(String.valueOf(r7.hashCode()));     // Catch: Exception -> L22
        if (r1 != null) goto L15;
    L18:
        if (r8 == null) goto L26;
        r8.c("WebAssetLRUCacheHelper", Intrinsics.o("did not find any valid cache entry for ", r7));     // Catch: Exception -> L22
    L26:
        return null;
    L15:
        if (Intrinsics.c(r7, le.a(new InputStreamReader(r1.a[0], le.b))) == false) goto L18;
        return r1.a[1];
    L22:
        e = move-exception;
        if (r8 == null) goto L26;
        r8.c("WebAssetLRUCacheHelper", "Failed to read from cache with: " + e.getMessage() + " for " + r7);
        goto L26
    }

    public final void a(Context r3, long r4) {
        fd.a("LowAvailableSpaceForCache", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("size", Long.valueOf(r4)), kotlin.o.a("state", Boolean.valueOf(t6.b.a(r3, "web_asset_file_key").a("cache_enabled", false)))}), null, 4);
    }

    public final void a(Context r11, AdConfig.WebAssetCacheConfig r12, long r13) {
        File r7 = new File(r11.getFilesDir(), "inmobiwebassetcache");
        Intrinsics.checkNotNullParameter(r12, "webAssetCacheConfig");
        if (r13 != (-1)) goto L5;
        int r14 = 0;
    L6:
        long r8 = (((long) r14) * 1024) * ((long) Segment.SHARE_MINIMUM);
        a r15 = this.b;
        Pattern r16 = v3.p;
        if (r8 <= 0) goto L24;
        File r17 = new File(r7, "journal.bkp");
        if (r17.exists() == false) goto L14;
        File r0 = new File(r7, "journal");
        if (r0.exists() == false) goto L13;
        r17.delete();
        goto L14
    L13:
        v3.a(r17, r0, false);
    L14:
        v3 r18 = new v3(r7, 1, 2, r8, r15);
        if (r18.b.exists() == true) goto L25;
    L20:
        r7.mkdirs();
        r18 = new v3(r7, 1, 2, r8, r15);
        r18.e();
    L21:
        Intrinsics.checkNotNullExpressionValue(r18, "open(\n            cacheD…skCacheListener\n        )");
        this.a = r18;
        return;
    L25:
        r18.d();     // Catch: IOException -> L18
        r18.c();     // Catch: IOException -> L18
        r18.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(r18.b, true), le.a));     // Catch: IOException -> L18
    L18:
        e = move-exception;
        System.out.println("DiskLruCache " + r7 + " is corrupt: " + e.getMessage() + ", removing");
        r18.close();
        le.a(r18.a);
        goto L20
    L24:
        throw new IllegalArgumentException("maxSize <= 0");
    L5:
        r14 = Math.min(r12.getCacheSize(), (int) ((r13 * ((long) r12.getCacheSizeToDiskSpaceMaxPercent())) / ((long) 100)));
        goto L6
    }

    public final boolean a() {
        if (this.a == null) goto L5;
        return true;
    L5:
        return false;
    }
}
