package com.yy.mobile.framework.revenuesdk.gift.cache;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.yy.mobile.framework.revenuesdk.gift.GiftListFrom;
import com.yy.mobile.framework.revenuesdk.gift.bean.f;
import com.yy.mobile.framework.revenuesdk.gift.protocol.g;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c implements com.yy.mobile.framework.revenuesdk.gift.cache.a {

    @NotNull
    public static final a b = null;
    private File a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public c() {
    }

    private final String j(int r3, int r4) {
        return "gift_disk_cache_" + r3 + '_' + r4;
    }

    private final String k(int r3, int r4) {
        return "gift_disk_cache_" + r3 + '_' + r4 + ".tmp";
    }

    private final String l(File r10) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "readMd5VersionFromFile: file = " + r10);
        Reader r11 = new InputStreamReader(new FileInputStream(r10), kotlin.text.b.b);
        if ((r11 instanceof BufferedReader) == false) goto L5;
        BufferedReader r12 = (BufferedReader) r11;
    L41:
        String r4 = TextStreamsKt.f(r12);     // Catch: Throwable -> L32
        kotlin.io.b.a(r12, null);
        if (r4.length() <= 0) goto L11;
        boolean r13 = true;
    L12:
        String r2 = "";
        if (r13 == false) goto L31;
        long r5 = SystemClock.elapsedRealtime();
        String r14 = new JSONObject(r4).optString("md5Version", "");     // Catch: Throwable -> L21 JSONException -> L23
        if (r14 == null) goto L19;
        r2 = r14;
    L19:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "readMd5VersionFromFile end: cost = " + (SystemClock.elapsedRealtime() - r5) + "ms");
        return r2;
    L21:
        th = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "readMd5VersionFromFile end: cost = " + (SystemClock.elapsedRealtime() - r5) + "ms");
        throw th;
    L23:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L28;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCache", "readMd5VersionFromFile exception", e);     // Catch: Throwable -> L21
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "readMd5VersionFromFile end: cost = " + (SystemClock.elapsedRealtime() - r5) + "ms");
        goto L31
    L28:
        throw e;     // Catch: Throwable -> L21
    L31:
        return "";
    L11:
        r13 = false;
    L32:
        th = move-exception;
        throw th;     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        kotlin.io.b.a(r12, th);
        throw th;
    L5:
        r12 = new BufferedReader(r11, Segment.SIZE);
        goto L41
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @NotNull
    public synchronized com.yy.mobile.framework.revenuesdk.gift.cache.a.c a(int r1, int r2, int r3, @NotNull String r4, @NotNull List<Integer> r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "language");     // Catch: Throwable -> L6
        Intrinsics.checkNotNullParameter(r5, "propsIdList");     // Catch: Throwable -> L6
        com.yy.mobile.framework.revenuesdk.gift.cache.a.c r6 = new com.yy.mobile.framework.revenuesdk.gift.cache.a.c(r.m(), "", "", i());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r6;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @WorkerThread
    @NotNull
    public synchronized com.yy.mobile.framework.revenuesdk.gift.cache.a.c b(int r6, int r7, int r8, @NotNull String r9) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r9, "language");     // Catch: Throwable -> L40
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "loadGiftList start");     // Catch: Exception -> L32 Throwable -> L40
        String r10 = j(r6, r7);     // Catch: Exception -> L32 Throwable -> L40
        File r11 = this.a;     // Catch: Exception -> L32 Throwable -> L40
        if (r11 != null) goto L7;
        Intrinsics.x("fileCacheDir");     // Catch: Exception -> L32 Throwable -> L40
        r11 = null;
    L7:
        File r12 = new File(r11, r10);     // Catch: Exception -> L32 Throwable -> L40
        if (r12.exists() == false) goto L36;
        long r0 = SystemClock.elapsedRealtime();     // Catch: Exception -> L32 Throwable -> L40
        Reader r3 = new InputStreamReader(new FileInputStream(r12), kotlin.text.b.b);     // Catch: Exception -> L32 Throwable -> L40
        if ((r3 instanceof BufferedReader) == false) goto L13;
        BufferedReader r4 = (BufferedReader) r3;     // Catch: Exception -> L32 Throwable -> L40
    L43:
        String r13 = TextStreamsKt.f(r4);     // Catch: Throwable -> L27
        kotlin.io.b.a(r4, null);     // Catch: Exception -> L32 Throwable -> L40
        if (r13.length() <= 0) goto L19;
        boolean r14 = true;
    L20:
        if (r14 == false) goto L36;
        g r15 = new g(r13, true);     // Catch: JSONException -> L24 Exception -> L32 Throwable -> L40
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "parse GetPropsByAppIdResponse: cost = " + (SystemClock.elapsedRealtime() - r0) + "ms, result = " + r15.k() + ", message = " + r15.i());     // Catch: JSONException -> L24 Exception -> L32 Throwable -> L40
        com.yy.mobile.framework.revenuesdk.gift.cache.a.c r16 = new com.yy.mobile.framework.revenuesdk.gift.cache.a.c(r15.j(), r15.h(), b.a(r13), i());     // Catch: JSONException -> L24 Exception -> L32 Throwable -> L40
        monitor-exit(this);
        return r16;
    L24:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GiftListDiskCache", "cache file parsing failed, so delete it: result = " + r12.delete());     // Catch: Exception -> L32 Throwable -> L40
        throw e;     // Catch: Exception -> L32 Throwable -> L40
    L19:
        r14 = false;
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        kotlin.io.b.a(r4, th);     // Catch: Exception -> L32 Throwable -> L40
        throw th;     // Catch: Exception -> L32 Throwable -> L40
    L13:
        r4 = new BufferedReader(r3, Segment.SIZE);     // Catch: Exception -> L32 Throwable -> L40
    L36:
        com.yy.mobile.framework.revenuesdk.gift.cache.a.c r17 = new com.yy.mobile.framework.revenuesdk.gift.cache.a.c(r.m(), "", "", i());     // Catch: Throwable -> L40
        monitor-exit(this);
        return r17;
    L32:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L39;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCache", "loadGiftList exception", e);     // Catch: Throwable -> L40
        goto L36
    L39:
        throw e;     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @WorkerThread
    @Nullable
    public synchronized com.yy.mobile.framework.revenuesdk.gift.cache.a.C2663a c(int r1, int r2, int r3, int r4, @NotNull String r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "language");     // Catch: Throwable -> L14
        com.yy.mobile.framework.revenuesdk.gift.cache.a.c r6 = b(r3, r2, 0, r5);     // Catch: Throwable -> L14
        Iterator<f> r7 = r6.c().iterator();     // Catch: Throwable -> L14
    L5:
        if (r7.hasNext() == false) goto L12;
        f r8 = r7.next();     // Catch: Throwable -> L14
        if (r8.h() != r1) goto L5;
        com.yy.mobile.framework.revenuesdk.gift.cache.a.C2663a r9 = new com.yy.mobile.framework.revenuesdk.gift.cache.a.C2663a(r8, r6.d());     // Catch: Throwable -> L14
        monitor-exit(this);
        return r9;
    L12:
        monitor-exit(this);
        return null;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    public void d(@NotNull Context r3, @NotNull com.yy.mobile.framework.revenuesdk.baseapi.config.a r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "giftListCacheConfig");
        File r5 = r4.a();     // Catch: Exception -> L15
        this.a = r5;     // Catch: Exception -> L15
        File r6 = null;
        if (r5 != null) goto L8;
        Intrinsics.x("fileCacheDir");     // Catch: Exception -> L15
        r5 = null;
    L8:
        if (r5.exists() == true) goto L23;
        File r7 = this.a;     // Catch: Exception -> L15
        if (r7 != null) goto L12;
        Intrinsics.x("fileCacheDir");     // Catch: Exception -> L15
    L13:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListDiskCache", "init fileCacheDir: result = " + r6.mkdirs());     // Catch: Exception -> L15
        return;
    L12:
        r6 = r7;
        goto L13
    L23:
        return;
    L15:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L20;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCache", "init exception", e);
        return;
    L20:
        throw e;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @WorkerThread
    @NotNull
    public synchronized String e(int r1, int r2, int r3, @NotNull String r4) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "language");     // Catch: Throwable -> L20
        String r5 = j(r1, r2);     // Catch: Exception -> L12 Throwable -> L20
        File r6 = this.a;     // Catch: Exception -> L12 Throwable -> L20
        if (r6 != null) goto L7;
        Intrinsics.x("fileCacheDir");     // Catch: Exception -> L12 Throwable -> L20
        r6 = null;
    L7:
        File r7 = new File(r6, r5);     // Catch: Exception -> L12 Throwable -> L20
        if (r7.exists() == false) goto L17;
        String r8 = l(r7);     // Catch: Exception -> L12 Throwable -> L20
        monitor-exit(this);
        return r8;
    L17:
        monitor-exit(this);
        return "";
    L12:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L19;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCache", "lastMd5Hash exception", e);     // Catch: Throwable -> L20
        goto L17
    L19:
        throw e;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    public synchronized void f(int r1, int r2, int r3, @NotNull String r4, @NotNull Map<Integer, Integer> r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "language");     // Catch: Throwable -> L6
        Intrinsics.checkNotNullParameter(r5, "propsIdVersionMap");     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @WorkerThread
    public synchronized void g(int r8, int r9, int r10, @NotNull String r11, @NotNull com.yy.mobile.framework.revenuesdk.gift.cache.a.b r12) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r11, "language");     // Catch: Throwable -> L80
        Intrinsics.checkNotNullParameter(r12, "cacheRequest");     // Catch: Throwable -> L80
        long r13 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L80
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "updateGiftList start: md5Version = " + r12.b());     // Catch: Throwable -> L80
        boolean r1 = true;
        if (r12.a().length() != 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == false) goto L13;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListDiskCache", "updateGiftList fail: jsonMsg is empty");     // Catch: Throwable -> L67 Exception -> L69
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "updateGiftList end: cost = " + (SystemClock.elapsedRealtime() - r13) + "ms");     // Catch: Throwable -> L80
        monitor-exit(this);
        return;
    L13:
        String r2 = j(r8, r9);     // Catch: Throwable -> L67 Exception -> L69
        File r4 = this.a;     // Catch: Throwable -> L67 Exception -> L69
        if (r4 != null) goto L16;
        Intrinsics.x("fileCacheDir");     // Catch: Throwable -> L67 Exception -> L69
        r4 = null;
    L16:
        File r3 = new File(r4, r2);     // Catch: Throwable -> L67 Exception -> L69
        if (r3.exists() == true) goto L19;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "cacheFile not exists, so write directly.");     // Catch: Throwable -> L67 Exception -> L69
        Writer r5 = new OutputStreamWriter(new FileOutputStream(r3), kotlin.text.b.b);     // Catch: Throwable -> L67 Exception -> L69
        if ((r5 instanceof BufferedWriter) == false) goto L56;
        BufferedWriter r6 = (BufferedWriter) r5;     // Catch: Throwable -> L67 Exception -> L69
    L89:
        r6.write(r12.a());     // Catch: Throwable -> L62
        r6.flush();     // Catch: Throwable -> L62
        Unit r14 = Unit.a;     // Catch: Throwable -> L62
        kotlin.io.b.a(r6, null);     // Catch: Throwable -> L67 Exception -> L69
    L59:
        String r15 = "Revenue.GiftListDiskCache";
        String r16 = "updateGiftList end: cost = " + (SystemClock.elapsedRealtime() - r13) + "ms";     // Catch: Throwable -> L80
    L60:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b(r15, r16);     // Catch: Throwable -> L80
        monitor-exit(this);
        return;
    L62:
        th = move-exception;
        throw th;     // Catch: Throwable -> L64
    L64:
        th = move-exception;
        kotlin.io.b.a(r6, th);     // Catch: Throwable -> L67 Exception -> L69
        throw th;     // Catch: Throwable -> L67 Exception -> L69
    L56:
        r6 = new BufferedWriter(r5, Segment.SIZE);     // Catch: Throwable -> L67 Exception -> L69
        goto L89
    L19:
        if (Intrinsics.c(l(r3), r12.b()) == false) goto L24;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "updateGiftList but not changed.");     // Catch: Throwable -> L67 Exception -> L69
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "updateGiftList end: cost = " + (SystemClock.elapsedRealtime() - r13) + "ms");     // Catch: Throwable -> L80
        monitor-exit(this);
        return;
    L24:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "cacheFile exists, so write to temp file.");     // Catch: Throwable -> L67 Exception -> L69
        String r17 = r12.a();     // Catch: Throwable -> L67 Exception -> L69
        if (r17.length() == 0) goto L28;
        r1 = false;
    L28:
        if (r1 == false) goto L33;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GiftListDiskCache", "updateGiftList fail: jsonMsg is null or empty");     // Catch: Throwable -> L67 Exception -> L69
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "updateGiftList end: cost = " + (SystemClock.elapsedRealtime() - r13) + "ms");     // Catch: Throwable -> L80
        monitor-exit(this);
        return;
    L33:
        String r18 = k(r8, r9);     // Catch: Throwable -> L67 Exception -> L69
        File r7 = this.a;     // Catch: Throwable -> L67 Exception -> L69
        if (r7 != null) goto L36;
        Intrinsics.x("fileCacheDir");     // Catch: Throwable -> L67 Exception -> L69
        r7 = null;
    L36:
        File r19 = new File(r7, r18);     // Catch: Throwable -> L67 Exception -> L69
        if (r19.exists() == false) goto L39;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "delete temp file: result = " + r19.delete());     // Catch: Throwable -> L67 Exception -> L69
    L39:
        Writer r20 = new OutputStreamWriter(new FileOutputStream(r19), kotlin.text.b.b);     // Catch: Throwable -> L67 Exception -> L69
        if ((r20 instanceof BufferedWriter) == false) goto L43;
        BufferedWriter r21 = (BufferedWriter) r20;     // Catch: Throwable -> L67 Exception -> L69
    L84:
        r21.write(r17);     // Catch: Throwable -> L47
        r21.flush();     // Catch: Throwable -> L47
        Unit r22 = Unit.a;     // Catch: Throwable -> L47
        kotlin.io.b.a(r21, null);     // Catch: Throwable -> L67 Exception -> L69
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListDiskCache", "rename temp file to dest file: deleteResult = " + r3.delete() + ", renameResult = " + r19.renameTo(r3));     // Catch: Throwable -> L67 Exception -> L69
    L47:
        th = move-exception;
        throw th;     // Catch: Throwable -> L49
    L49:
        th = move-exception;
        kotlin.io.b.a(r21, th);     // Catch: Throwable -> L67 Exception -> L69
        throw th;     // Catch: Throwable -> L67 Exception -> L69
    L43:
        r21 = new BufferedWriter(r20, Segment.SIZE);     // Catch: Throwable -> L67 Exception -> L69
        goto L84
    L7:
        r0 = false;
    L67:
        th = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCache", "updateGiftList end: cost = " + (SystemClock.elapsedRealtime() - r13) + "ms");     // Catch: Throwable -> L80
        throw th;     // Catch: Throwable -> L80
    L69:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L77;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCache", "updateGiftList exception", e);     // Catch: Throwable -> L67
        r15 = "Revenue.GiftListDiskCache";
        r16 = "updateGiftList end: cost = " + (SystemClock.elapsedRealtime() - r13) + "ms";     // Catch: Throwable -> L80
        goto L60
    L77:
        throw e;     // Catch: Throwable -> L67
    L80:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    public synchronized void h(int r1, int r2, int r3, @NotNull String r4, @NotNull List<f> r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "language");     // Catch: Throwable -> L6
        Intrinsics.checkNotNullParameter(r5, "propsList");     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @NotNull
    public GiftListFrom i() {
        return GiftListFrom.FILE;
    }
}
