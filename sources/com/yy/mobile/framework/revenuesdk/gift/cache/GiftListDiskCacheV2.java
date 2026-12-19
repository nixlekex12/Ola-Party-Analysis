package com.yy.mobile.framework.revenuesdk.gift.cache;

import android.content.Context;
import android.os.SystemClock;
import android.util.Base64;
import androidx.annotation.WorkerThread;
import com.yy.mobile.framework.revenuesdk.gift.GiftListFrom;
import com.yy.mobile.framework.revenuesdk.gift.bean.f;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.io.TextStreamsKt;
import kotlin.io.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class GiftListDiskCacheV2 implements com.yy.mobile.framework.revenuesdk.gift.cache.a {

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

    public GiftListDiskCacheV2() {
    }

    private final void j(int r6, int r7, int r8, String r9, File r10) {
        File r1 = this.a;
        if (r1 != null) goto L5;
        Intrinsics.x("fileCacheDir");
        r1 = null;
    L5:
        File r0 = new File(r1, "gifts_cache_" + r6 + '_' + r7 + '_' + r8 + '_' + r9);
        if (r0.exists() == false) goto L51;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListDiskCacheV2", "Start migrate old data to new data");
        LinkedHashMap r11 = new LinkedHashMap();     // Catch: Exception -> L46
        Reader r2 = new InputStreamReader(new FileInputStream(r0), kotlin.text.b.b);     // Catch: Exception -> L46
        if ((r2 instanceof BufferedReader) == false) goto L12;
        BufferedReader r3 = (BufferedReader) r2;     // Catch: Exception -> L46
    L52:
        String r12 = TextStreamsKt.f(r3);     // Catch: Throwable -> L41
        kotlin.io.b.a(r3, null);     // Catch: Exception -> L46
        Iterator<T> r13 = l(r12).iterator();     // Catch: Exception -> L46
    L16:
        if (r13.hasNext() == false) goto L19;
        f r4 = (f) r13.next();     // Catch: Exception -> L46
        r11.put(Integer.valueOf(r4.h()), r4);     // Catch: Exception -> L46
        goto L16
    L19:
        if (r10.exists() == false) goto L36;
        Reader r5 = new InputStreamReader(new FileInputStream(r10), kotlin.text.b.b);     // Catch: Exception -> L46
        if ((r5 instanceof BufferedReader) == false) goto L24;
        BufferedReader r14 = (BufferedReader) r5;     // Catch: Exception -> L46
    L59:
        String r15 = TextStreamsKt.f(r14);     // Catch: Throwable -> L31
        kotlin.io.b.a(r14, null);     // Catch: Exception -> L46
        Iterator<T> r16 = l(r15).iterator();     // Catch: Exception -> L46
    L28:
        if (r16.hasNext() == false) goto L36;
        f r17 = (f) r16.next();     // Catch: Exception -> L46
        r11.put(Integer.valueOf(r17.h()), r17);     // Catch: Exception -> L46
        goto L28
    L31:
        th = move-exception;
        throw th;     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        kotlin.io.b.a(r14, th);     // Catch: Exception -> L46
        throw th;     // Catch: Exception -> L46
    L24:
        r14 = new BufferedReader(r5, Segment.SIZE);     // Catch: Exception -> L46
    L36:
        boolean r18 = t(r10, s(r.U0(r11.values())));     // Catch: Exception -> L46
        if (r18 == false) goto L39;
        r0.delete();     // Catch: Exception -> L46
    L39:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListDiskCacheV2", "migrate old data to new data: result = " + r18);     // Catch: Exception -> L46
        return;
    L41:
        th = move-exception;
        throw th;     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        kotlin.io.b.a(r3, th);     // Catch: Exception -> L46
        throw th;     // Catch: Exception -> L46
    L12:
        r3 = new BufferedReader(r2, Segment.SIZE);     // Catch: Exception -> L46
    L46:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCacheV2", "checkNeedMigrateData exception", e);
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == true) goto L64;
        throw e;
    L64:
        return;
    }

    private final void k(int r3, int r4, int r5, String r6) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GiftListDiskCacheV2", "deleteInvalidCacheFile");
        File r7 = m(r3, r4, r5, r6);
    L7:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L12;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCacheV2", "deleteInvalidCacheFile exception", e);
        return;
    L12:
        throw e;
    L4:
        if (r7.exists() == false) goto L15;
        g.w(r7);     // Catch: Exception -> L7
        return;
    }

    private final List<f> l(String r7) {
        int r0 = 0;
        JSONArray r1 = new JSONArray(com.yy.mobile.framework.revenuesdk.gift.util.a.b(Base64.decode(r7, 0)));     // Catch: JSONException -> L8
        ArrayList r8 = new ArrayList();     // Catch: JSONException -> L8
        int r2 = r1.length();     // Catch: JSONException -> L8
    L4:
        if (r0 >= r2) goto L7;
        JSONObject r4 = r1.optJSONObject(r0);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r4, "jsonArray.optJSONObject(i)");     // Catch: JSONException -> L8
        r8.add(new f(r4));     // Catch: JSONException -> L8
        r0 = r0 + 1;
        goto L4
    L7:
        return r8;
    L8:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCacheV2", "fromGiftListJson exception", e);
        return r.m();
    }

    private final File m(int r5, int r6, int r7, String r8) {
        File r1 = this.a;
        if (r1 != null) goto L6;
        Intrinsics.x("fileCacheDir");
        r1 = null;
    L6:
        return new File(r1, "ids_cache_" + r5 + '_' + r6 + '_' + r7 + '_' + r8);
    }

    private final File n(int r8, int r9, int r10, String r11, boolean r12) {
        File r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("fileCacheDir");
        r0 = null;
    L5:
        File r6 = new File(r0, "gifts_cache_" + r11);
        if (r12 == false) goto L8;
        j(r8, r9, r10, r11, r6);
    L8:
        return r6;
    }

    static /* synthetic */ File o(GiftListDiskCacheV2 r6, int r7, int r8, int r9, String r10, boolean r11, int r12, Object r13) {
        if ((r12 & 16) == 0) goto L5;
        boolean r5 = true;
    L7:
        return r6.n(r7, r8, r9, r10, r5);
    L5:
        r5 = r11;
        goto L7
    }

    private final String p(int r3, int r4, int r5, String r6) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCacheV2", "readChannelPropsList start");     // Catch: Exception -> L19
        File r7 = m(r3, r4, r5, r6);     // Catch: Exception -> L19
        if (r7.exists() == false) goto L31;
        Charset r8 = kotlin.text.b.b;     // Catch: Exception -> L19
        Reader r9 = new InputStreamReader(new FileInputStream(r7), r8);     // Catch: Exception -> L19
        if ((r9 instanceof BufferedReader) == false) goto L9;
        BufferedReader r10 = (BufferedReader) r9;     // Catch: Exception -> L19
    L27:
        String r11 = TextStreamsKt.f(r10);     // Catch: Throwable -> L14
        kotlin.io.b.a(r10, null);     // Catch: Exception -> L19
        return r11;
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        kotlin.io.b.a(r10, th);     // Catch: Exception -> L19
        throw th;     // Catch: Exception -> L19
    L9:
        r10 = new BufferedReader(r9, Segment.SIZE);     // Catch: Exception -> L19
        goto L27
    L31:
        return "";
    L19:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L25;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCacheV2", "loadGiftList exception", e);
        return "";
    L25:
        throw e;
    }

    private final String q(File r10) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCacheV2", "readMd5VersionFromFile: file = " + r10);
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
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCacheV2", "readMd5VersionFromFile end: cost = " + (SystemClock.elapsedRealtime() - r5) + "ms");
        return r2;
    L21:
        th = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCacheV2", "readMd5VersionFromFile end: cost = " + (SystemClock.elapsedRealtime() - r5) + "ms");
        throw th;
    L23:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L28;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCacheV2", "readMd5VersionFromFile exception", e);     // Catch: Throwable -> L21
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCacheV2", "readMd5VersionFromFile end: cost = " + (SystemClock.elapsedRealtime() - r5) + "ms");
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

    private final List<f> r(int r11, int r12, int r13, String r14, List<Integer> r15) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCacheV2", "readPropsList start");     // Catch: Exception -> L28
        File r16 = o(this, r11, r12, r13, r14, false, 16, null);     // Catch: Exception -> L28
        if (r16.exists() == false) goto L33;
        Reader r17 = new InputStreamReader(new FileInputStream(r16), kotlin.text.b.b);     // Catch: Exception -> L28
        if ((r17 instanceof BufferedReader) == false) goto L9;
        BufferedReader r18 = (BufferedReader) r17;     // Catch: Exception -> L28
    L35:
        String r19 = TextStreamsKt.f(r18);     // Catch: Throwable -> L23
        kotlin.io.b.a(r18, null);     // Catch: Exception -> L28
        List<f> r110 = l(r19);     // Catch: Exception -> L28
        if ((!r15.isEmpty()) == false) goto L22;
        ArrayList r111 = new ArrayList();     // Catch: Exception -> L28
        Iterator<T> r112 = r110.iterator();     // Catch: Exception -> L28
    L16:
        if (r112.hasNext() == false) goto L21;
        Object r113 = r112.next();     // Catch: Exception -> L28
        if (r15.contains(Integer.valueOf(((f) r113).h())) == false) goto L16;
        r111.add(r113);     // Catch: Exception -> L28
        goto L16
    L21:
        return r111;
    L22:
        return r110;
    L23:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        kotlin.io.b.a(r18, th);     // Catch: Exception -> L28
        throw th;     // Catch: Exception -> L28
    L9:
        r18 = new BufferedReader(r17, Segment.SIZE);     // Catch: Exception -> L28
    L33:
        return r.m();
    L28:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L34;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCacheV2", "loadGiftList exception", e);
        goto L33
    L34:
        throw e;
    }

    private final String s(List<f> r3) {
        JSONArray r0 = new JSONArray();     // Catch: JSONException -> L8
        Iterator<T> r4 = r3.iterator();     // Catch: JSONException -> L8
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.put(((f) r4.next()).e());     // Catch: JSONException -> L8
        goto L4
    L6:
        byte[] r5 = Base64.encode(com.yy.mobile.framework.revenuesdk.gift.util.a.a(r0.toString()), 0);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r5, "encode(GZipUtil.compress…tring()), Base64.DEFAULT)");     // Catch: JSONException -> L8
        return new String(r5, kotlin.text.b.b);
    L8:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCacheV2", "toGiftListJson exception", e);
        return "";
    }

    private final boolean t(File r10, String r11) {
    L46:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L51;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCacheV2", "writeCacheFile exception", e);
    L50:
        return false;
    L51:
        throw e;
    L4:
        if (r11.length() != 0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L11;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GiftListDiskCacheV2", "writeCacheFile fail: cacheData is null or empty");     // Catch: Exception -> L46
        return false;
    L11:
        if (r10.exists() == false) goto L33;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCacheV2", "cacheFile exists, so write to temp file.");     // Catch: Exception -> L46
        String r3 = r10.getName() + ".tmp";     // Catch: Exception -> L46
        File r7 = this.a;     // Catch: Exception -> L46
        if (r7 != null) goto L15;
        Intrinsics.x("fileCacheDir");     // Catch: Exception -> L46
        r7 = null;
    L15:
        File r6 = new File(r7, r3);     // Catch: Exception -> L46
        if (r6.exists() == false) goto L18;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCacheV2", "delete temp file: result = " + r6.delete());     // Catch: Exception -> L46
    L18:
        Writer r8 = new OutputStreamWriter(new FileOutputStream(r6), kotlin.text.b.b);     // Catch: Exception -> L46
        if ((r8 instanceof BufferedWriter) == false) goto L22;
        BufferedWriter r9 = (BufferedWriter) r8;     // Catch: Exception -> L46
    L52:
        r9.write(r11);     // Catch: Throwable -> L28
        r9.flush();     // Catch: Throwable -> L28
        Unit r12 = Unit.a;     // Catch: Throwable -> L28
        kotlin.io.b.a(r9, null);     // Catch: Exception -> L46
        boolean r13 = r10.delete();     // Catch: Exception -> L46
        boolean r14 = r6.renameTo(r10);     // Catch: Exception -> L46
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListDiskCacheV2", "rename temp file to dest file: deleteResult = " + r13 + ", renameResult = " + r14);     // Catch: Exception -> L46
        if (r13 == false) goto L50;
        if (r14 == false) goto L50;
        return true;
    L28:
        th = move-exception;
        throw th;     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        kotlin.io.b.a(r9, th);     // Catch: Exception -> L46
        throw th;     // Catch: Exception -> L46
    L22:
        r9 = new BufferedWriter(r8, Segment.SIZE);     // Catch: Exception -> L46
        goto L52
    L33:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCacheV2", "cacheFile not exists, so write directly.");     // Catch: Exception -> L46
        Writer r15 = new OutputStreamWriter(new FileOutputStream(r10), kotlin.text.b.b);     // Catch: Exception -> L46
        if ((r15 instanceof BufferedWriter) == false) goto L37;
        BufferedWriter r16 = (BufferedWriter) r15;     // Catch: Exception -> L46
    L54:
        r16.write(r11);     // Catch: Throwable -> L41
        r16.flush();     // Catch: Throwable -> L41
        Unit r17 = Unit.a;     // Catch: Throwable -> L41
        kotlin.io.b.a(r16, null);     // Catch: Exception -> L46
        return true;
    L41:
        th = move-exception;
        throw th;     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        kotlin.io.b.a(r16, th);     // Catch: Exception -> L46
        throw th;     // Catch: Exception -> L46
    L37:
        r16 = new BufferedWriter(r15, Segment.SIZE);     // Catch: Exception -> L46
        goto L54
    L6:
        r2 = false;
        goto L7
    }

    private final boolean u(int r9, int r10, int r11, String r12, List<f> r13, boolean r14) {
        File r15 = o(this, r9, r10, r11, r12, false, 16, null);
        if (r15.exists() == false) goto L34;
        if (r14 == true) goto L34;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListDiskCacheV2", "writeGiftsCache need merge.");
        LinkedHashMap r16 = new LinkedHashMap();     // Catch: Exception -> L28
        Charset r17 = kotlin.text.b.b;     // Catch: Exception -> L28
        Reader r1 = new InputStreamReader(new FileInputStream(r15), r17);     // Catch: Exception -> L28
        if ((r1 instanceof BufferedReader) == false) goto L10;
        BufferedReader r2 = (BufferedReader) r1;     // Catch: Exception -> L28
    L36:
        String r18 = TextStreamsKt.f(r2);     // Catch: Throwable -> L23
        kotlin.io.b.a(r2, null);     // Catch: Exception -> L28
        Iterator<T> r19 = l(r18).iterator();     // Catch: Exception -> L28
    L15:
        if (r19.hasNext() == false) goto L17;
        f r110 = (f) r19.next();     // Catch: Exception -> L28
        r16.put(Integer.valueOf(r110.h()), r110);     // Catch: Exception -> L28
        goto L15
    L17:
        Iterator<T> r111 = r13.iterator();     // Catch: Exception -> L28
    L19:
        if (r111.hasNext() == false) goto L21;
        f r112 = (f) r111.next();     // Catch: Exception -> L28
        r16.put(Integer.valueOf(r112.h()), r112);     // Catch: Exception -> L28
        goto L19
    L21:
        r13 = r.U0(r16.values());     // Catch: Exception -> L28
        goto L34
    L23:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        kotlin.io.b.a(r2, th);     // Catch: Exception -> L28
        throw th;     // Catch: Exception -> L28
    L10:
        r2 = new BufferedReader(r1, Segment.SIZE);     // Catch: Exception -> L28
    L28:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L32;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCacheV2", "writeGiftsCache exception", e);
        goto L34
    L32:
        throw e;
    L34:
        return t(r15, s(r13));
    }

    static /* synthetic */ boolean v(GiftListDiskCacheV2 r7, int r8, int r9, int r10, String r11, List r12, boolean r13, int r14, Object r15) {
        if ((r14 & 32) == 0) goto L5;
        boolean r6 = false;
    L7:
        return r7.u(r8, r9, r10, r11, r12, r6);
    L5:
        r6 = r13;
        goto L7
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @NotNull
    public synchronized com.yy.mobile.framework.revenuesdk.gift.cache.a.c a(int r2, int r3, int r4, @NotNull String r5, @NotNull List<Integer> r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "language");     // Catch: Throwable -> L6
        Intrinsics.checkNotNullParameter(r6, "propsIdList");     // Catch: Throwable -> L6
        String r0 = p(r2, r3, r4, r5);     // Catch: Throwable -> L6
        com.yy.mobile.framework.revenuesdk.gift.cache.a.c r7 = new com.yy.mobile.framework.revenuesdk.gift.cache.a.c(r(r2, r3, r4, r5, r6), "", r0, i());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r7;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @WorkerThread
    @NotNull
    public synchronized com.yy.mobile.framework.revenuesdk.gift.cache.a.c b(int r9, int r10, int r11, @NotNull String r12) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r12, "language");     // Catch: Throwable -> L13
        String r0 = p(r9, r10, r11, r12);     // Catch: Throwable -> L13
        List<f> r1 = new com.yy.mobile.framework.revenuesdk.gift.protocol.g(r0, false, 2, null).j();     // Catch: Throwable -> L13
        ArrayList r7 = new ArrayList(r.w(r1, 10));     // Catch: Throwable -> L13
        Iterator<T> r2 = r1.iterator();     // Catch: Throwable -> L13
    L5:
        if (r2.hasNext() == false) goto L7;
        r7.add(Integer.valueOf(((f) r2.next()).h()));     // Catch: Throwable -> L13
        goto L5
    L7:
        List<f> r3 = r(r9, r10, r11, r12, r7);     // Catch: Throwable -> L13
        if (r3.isEmpty() == false) goto L10;
        k(r9, r10, r11, r12);     // Catch: Throwable -> L13
    L10:
        com.yy.mobile.framework.revenuesdk.gift.cache.a.c r13 = new com.yy.mobile.framework.revenuesdk.gift.cache.a.c(r3, "", r0, i());     // Catch: Throwable -> L13
        monitor-exit(this);
        return r13;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @WorkerThread
    @Nullable
    public synchronized com.yy.mobile.framework.revenuesdk.gift.cache.a.C2663a c(int r9, int r10, int r11, int r12, @NotNull String r13) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r13, "language");     // Catch: Throwable -> L14
        String r0 = p(r11, r10, r12, r13);     // Catch: Throwable -> L14
        Iterator<f> r14 = r(r11, r10, r12, r13, r.e(Integer.valueOf(r9))).iterator();     // Catch: Throwable -> L14
    L5:
        if (r14.hasNext() == false) goto L12;
        f r15 = r14.next();     // Catch: Throwable -> L14
        if (r15.h() != r9) goto L5;
        com.yy.mobile.framework.revenuesdk.gift.cache.a.C2663a r16 = new com.yy.mobile.framework.revenuesdk.gift.cache.a.C2663a(r15, r0);     // Catch: Throwable -> L14
        monitor-exit(this);
        return r16;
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
        File r5 = new File(r4.a(), "gift_list_cache");     // Catch: Exception -> L10
        this.a = r5;     // Catch: Exception -> L10
        if (r5.exists() == true) goto L18;
        File r6 = this.a;     // Catch: Exception -> L10
        if (r6 != null) goto L8;
        Intrinsics.x("fileCacheDir");     // Catch: Exception -> L10
        r6 = null;
    L8:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListDiskCacheV2", "init fileCacheDir: result = " + r6.mkdirs());     // Catch: Exception -> L10
        return;
    L18:
        return;
    L10:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L15;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCacheV2", "init exception", e);
        return;
    L15:
        throw e;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @WorkerThread
    @NotNull
    public synchronized String e(int r2, int r3, int r4, @NotNull String r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "language");     // Catch: Throwable -> L17
        File r6 = m(r2, r3, r4, r5);     // Catch: Exception -> L9 Throwable -> L17
        if (r6.exists() == false) goto L14;
        String r7 = q(r6);     // Catch: Exception -> L9 Throwable -> L17
        monitor-exit(this);
        return r7;
    L14:
        monitor-exit(this);
        return "";
    L9:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L16;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListDiskCacheV2", "lastMd5Hash exception", e);     // Catch: Throwable -> L17
        goto L14
    L16:
        throw e;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    public synchronized void f(int r10, int r11, int r12, @NotNull String r13, @NotNull final Map<Integer, Integer> r14) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r13, "language");     // Catch: Throwable -> L10
        Intrinsics.checkNotNullParameter(r14, "propsIdVersionMap");     // Catch: Throwable -> L10
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListDiskCacheV2", "clean expired cache start");     // Catch: Throwable -> L10
        List<f> r0 = r(r10, r11, r12, r13, r.m());     // Catch: Throwable -> L10
        if ((!r0.isEmpty()) == false) goto L8;
        List<f> r1 = r.X0(r0);     // Catch: Throwable -> L10
        r.H(r1, new GiftListDiskCacheV2$cleanExpiredCache$1(r14));     // Catch: Throwable -> L10
        if (r1.size() >= r0.size()) goto L8;
        u(r10, r11, r12, r13, r1, true);     // Catch: Throwable -> L10
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListDiskCacheV2", "clean expired cache end: oldSize = " + r0.size() + ", newSize = " + r1.size());     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @WorkerThread
    public synchronized void g(int r11, int r12, int r13, @NotNull String r14, @NotNull com.yy.mobile.framework.revenuesdk.gift.cache.a.b r15) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r14, "language");     // Catch: Throwable -> L16
        Intrinsics.checkNotNullParameter(r15, "cacheRequest");     // Catch: Throwable -> L16
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCacheV2", "updateGiftList start");     // Catch: Throwable -> L16
        File r0 = m(r11, r12, r13, r14);     // Catch: Throwable -> L16
        if (r0.exists() == false) goto L11;
        if (Intrinsics.c(q(r0), r15.b()) == false) goto L11;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListDiskCacheV2", "updateGiftList but not changed: md5Version = " + r15.b());     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L11:
        if (v(this, r11, r12, r13, r14, r15.c(), false, 32, null) == false) goto L13;
        t(r0, r15.d());     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return;
    L13:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GiftListDiskCacheV2", "updateGiftList write gifts failed");     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    public synchronized void h(int r11, int r12, int r13, @NotNull String r14, @NotNull List<f> r15) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r14, "language");     // Catch: Throwable -> L6
        Intrinsics.checkNotNullParameter(r15, "propsList");     // Catch: Throwable -> L6
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListDiskCacheV2", "updateGift result = " + v(this, r11, r12, r13, r14, r15, false, 32, null));     // Catch: Throwable -> L6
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
