package com.yy.mobile.framework.revenuesdk.payapi.purchasestatus;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.yy.mobile.framework.revenuesdk.baseapi.RevenuePurchaseState;
import com.yy.mobile.framework.revenuesdk.baseapi.e;
import com.yy.mobile.framework.revenuesdk.baseapi.utils.f;
import com.yy.mobile.framework.revenuesdk.payapi.bean.j;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.io.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final ConcurrentHashMap<String, a> b = null;
    private static volatile boolean c;

    @Metadata
    private static final class a implements Comparable<a> {

        @NotNull
        private final j a;
        private long b;

        public a(@NotNull j r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "info");
            this.a = r2;
            this.b = r3;
        }

        public int a(@NotNull a r5) {
            Intrinsics.checkNotNullParameter(r5, "other");
            return (int) (this.b - r5.b);
        }

        @NotNull
        public final j b() {
            return this.a;
        }

        public final long c() {
            return this.b;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(a r1) {
            return a(r1);
        }

        public final void d(long r1) {
            this.b = r1;
        }
    }

    static {
        a = new c();
        b = new ConcurrentHashMap();
    }

    private c() {
    }

    public static /* synthetic */ void a(Context r0, j r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void b(Context r0, String r1, com.yy.mobile.framework.revenuesdk.baseapi.a r2) {
        m(r0, r1, r2);
    }

    private final void c(Context r10) {
        if (c == true) goto L15;
        h(r10);
        List<j> r0 = i(r10);
        boolean r2 = false;
        if ((!r0.isEmpty()) == false) goto L15;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "loadCacheFromDisk merge migration data");
        Iterator<j> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        j r4 = r1.next();
        ConcurrentHashMap<String, a> r5 = b;
        if (r5.containsKey(r4.h) == false) goto L11;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "loadCacheFromDisk merge migration data conflict: chOrderId = " + r4.h);
        goto L8
    L11:
        String r3 = r4.h;
        Intrinsics.checkNotNullExpressionValue(r3, "info.chorderid");
        r5.put(r3, new a(r4, System.currentTimeMillis()));
        r2 = true;
        goto L8
    L13:
        if (r2 == false) goto L15;
        d(r10);
    L15:
        c = true;
    }

    private final void d(Context r10) {
        JSONArray r1 = new JSONArray();     // Catch: Exception -> L33
        ArrayList r2 = new ArrayList();     // Catch: Exception -> L33
        Collection<a> r3 = b.values();     // Catch: Exception -> L33
        Intrinsics.checkNotNullExpressionValue(r3, "purchaseStatusCache.values");     // Catch: Exception -> L33
        r2.addAll(r3);     // Catch: Exception -> L33
        if (r2.size() <= 100) goto L10;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "need clean " + (r2.size() - 100));     // Catch: Exception -> L33
        PriorityQueue r4 = new PriorityQueue(r2);     // Catch: Exception -> L33
    L7:
        if (r4.size() <= 100) goto L9;
        r4.poll();     // Catch: Exception -> L33
        goto L7
    L9:
        r2.clear();     // Catch: Exception -> L33
        r.Q0(r4, r2);     // Catch: Exception -> L33
    L10:
        Iterator r5 = r2.iterator();     // Catch: Exception -> L33
    L12:
        if (r5.hasNext() == false) goto L14;
        a r6 = (a) r5.next();     // Catch: Exception -> L33
        j r7 = r6.b();     // Catch: Exception -> L33
        JSONObject r8 = new JSONObject();     // Catch: Exception -> L33
        k(r8, "chorderid", r7.h);     // Catch: Exception -> L33
        k(r8, "productid", r7.a);     // Catch: Exception -> L33
        k(r8, "orderid", r7.b);     // Catch: Exception -> L33
        k(r8, "developerpayload", r7.e);     // Catch: Exception -> L33
        r8.put("status", r7.d);     // Catch: Exception -> L33
        r8.put("uid", r7.c);     // Catch: Exception -> L33
        r8.put("updatetime", r6.c());     // Catch: Exception -> L33
        RevenuePurchaseState r9 = r7.f;     // Catch: Exception -> L33
        Intrinsics.checkNotNullExpressionValue(r9, "info.payStatus");     // Catch: Exception -> L33
        r8.put("paystatus", e.a(r9));     // Catch: Exception -> L33
        k(r8, "gporderid", r7.g);     // Catch: Exception -> L33
        r1.put(r8);     // Catch: Exception -> L33
        goto L12
    L14:
        File r11 = e(r10, "purchaseStatus.json.tmp", true);     // Catch: Exception -> L33
        Charset r12 = Charset.forName("UTF-8");     // Catch: Exception -> L33
        Intrinsics.checkNotNullExpressionValue(r12, "forName(\"UTF-8\")");     // Catch: Exception -> L33
        Writer r13 = new OutputStreamWriter(new FileOutputStream(r11), r12);     // Catch: Exception -> L33
        if ((r13 instanceof BufferedWriter) == false) goto L18;
        BufferedWriter r14 = (BufferedWriter) r13;     // Catch: Exception -> L33
    L37:
        r14.write(r1.toString());     // Catch: Throwable -> L28
        r14.flush();     // Catch: Throwable -> L28
        c r15 = a;     // Catch: Throwable -> L28
        boolean r16 = r11.renameTo(r15.e(r10, "purchaseStatus.json", true));     // Catch: Throwable -> L28
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "ensurePurchaseStatusToDisk: renameResult = " + r16);     // Catch: Throwable -> L28
        if (r16 == false) goto L25;
        File r17 = r15.j(r10);     // Catch: Throwable -> L28
        if (r17.exists() == false) goto L25;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "ensurePurchaseStatusToDisk: deleteMigrationResult = " + g.w(r17));     // Catch: Throwable -> L28
    L25:
        Unit r18 = Unit.a;     // Catch: Throwable -> L28
        kotlin.io.b.a(r14, null);     // Catch: Exception -> L33
        return;
    L28:
        th = move-exception;
        throw th;     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        kotlin.io.b.a(r14, th);     // Catch: Exception -> L33
        throw th;     // Catch: Exception -> L33
    L18:
        r14 = new BufferedWriter(r13, Segment.SIZE);     // Catch: Exception -> L33
    L33:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("Revenue.PurchaseStatusHelper", "ensurePurchaseStatusToDisk exception: " + e.getMessage(), new Object[0]);
    }

    public static /* synthetic */ File f(c r0, Context r1, String r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = false;
    L6:
        return r0.e(r1, r2, r3);
    }

    private final String g(Properties r2, String r3) {
        String r4 = r2.getProperty(r3, "");
        Intrinsics.checkNotNullExpressionValue(r4, "getProperty(key, \"\")");
        return r4;
    }

    private final void h(Context r14) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "loadCacheFromDisk");
        b.clear();     // Catch: Exception -> L28
        File r15 = f(this, r14, "purchaseStatus.json", false, 4, null);     // Catch: Exception -> L28
        if (r15.isFile() == true) goto L7;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "loadCacheFromDisk fail: cacheFile not is file");     // Catch: Exception -> L28
        return;
    L7:
        Charset r3 = Charset.forName("UTF-8");     // Catch: Exception -> L28
        Intrinsics.checkNotNullExpressionValue(r3, "forName(\"UTF-8\")");     // Catch: Exception -> L28
        String r16 = g.j(r15, r3);     // Catch: Exception -> L28
        if (r16.length() != 0) goto L10;
        boolean r4 = true;
    L11:
        if (r4 == false) goto L13;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "loadCacheFromDisk fail: jsonStr is empty");     // Catch: Exception -> L28
    L13:
        JSONArray r5 = new JSONArray(r16);     // Catch: Exception -> L28
        int r17 = r5.length();     // Catch: Exception -> L28
        int r6 = 0;
    L14:
        if (r6 >= r17) goto L26;
        JSONObject r7 = r5.optJSONObject(r6);     // Catch: Exception -> L28
        j r8 = new j(r7.optString("chorderid", ""));     // Catch: Exception -> L28
        String r9 = r8.h;     // Catch: Exception -> L28
        if (r9 != null) goto L18;
    L21:
        boolean r10 = true;
    L22:
        if (r10 == false) goto L24;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PurchaseStatusHelper", "loadCacheFromDisk continue: chorderid is null or empty");     // Catch: Exception -> L28
    L25:
        r6 = r6 + 1;     // Catch: Exception -> L28
        goto L14
    L24:
        r8.a = r7.optString("productid", "");     // Catch: Exception -> L28
        r8.b = r7.optString("orderid", "");     // Catch: Exception -> L28
        r8.e = r7.optString("developerpayload", "");     // Catch: Exception -> L28
        r8.d = r7.optInt("status", 0);     // Catch: Exception -> L28
        r8.c = r7.optLong("uid", 0);     // Catch: Exception -> L28
        r8.f = e.b(r7.optInt("paystatus", 0));     // Catch: Exception -> L28
        r8.g = r7.optString("gporderid", "");     // Catch: Exception -> L28
        a r11 = new a(r8, r7.optLong("updatetime", 0));     // Catch: Exception -> L28
        ConcurrentHashMap<String, a> r12 = b;     // Catch: Exception -> L28
        String r13 = r8.h;     // Catch: Exception -> L28
        Intrinsics.checkNotNullExpressionValue(r13, "info.chorderid");     // Catch: Exception -> L28
        r12.put(r13, r11);     // Catch: Exception -> L28
        goto L25
    L18:
        if (r9.length() == 0) goto L21;
        r10 = false;
        goto L22
    L26:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "loadCacheFromDisk: result = " + b.size());     // Catch: Exception -> L28
        return;
    L10:
        r4 = false;
    L28:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("Revenue.PurchaseStatusHelper", "loadCacheFromDisk exception: " + e.getMessage(), new Object[0]);
    }

    private final List<j> i(Context r15) {
        File r16 = j(r15);     // Catch: Exception -> L61
        if (r16.isDirectory() == true) goto L7;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "migration fail: cacheDir not is directory");     // Catch: Exception -> L61
        return r.m();
    L7:
        File[] r1 = r16.listFiles();     // Catch: Exception -> L61
        Intrinsics.checkNotNullExpressionValue(r1, "listFiles");     // Catch: Exception -> L61
        if (r1.length != 0) goto L10;
        boolean r2 = true;
    L11:
        if (r2 == false) goto L14;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "delete migration cache dir: " + g.w(r16));     // Catch: Exception -> L61
        return r.m();
    L14:
        ArrayList r17 = new ArrayList();     // Catch: Exception -> L61
        int r3 = r1.length;     // Catch: Exception -> L61
        int r5 = 0;
    L15:
        if (r5 >= r3) goto L59;
        File r6 = r1[r5];     // Catch: Exception -> L61
        Intrinsics.checkNotNullExpressionValue(r6, "file");     // Catch: Exception -> L61
        FileInputStream r7 = new FileInputStream(r6);     // Catch: Exception -> L61
        Properties r8 = new Properties();     // Catch: Throwable -> L54
        r8.load(r7);     // Catch: Throwable -> L54
        c r10 = a;     // Catch: Throwable -> L54
        j r9 = new j(r10.g(r8, "chorderid"));     // Catch: Throwable -> L54
        String r11 = r9.h;     // Catch: Throwable -> L54
        if (r11 != null) goto L21;
    L24:
        boolean r12 = true;
    L25:
        if (r12 == false) goto L27;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "migration continue: chOrderId is null or empty");     // Catch: Throwable -> L54
    L51:
        Unit r13 = Unit.a;     // Catch: Throwable -> L54
        kotlin.io.b.a(r7, null);     // Catch: Exception -> L61
        r5 = r5 + 1;
        goto L15
    L27:
        r9.a = r10.g(r8, "productid");     // Catch: Throwable -> L54
        r9.b = r8.getProperty("orderid");     // Catch: Throwable -> L54
        String r14 = r10.g(r8, "payload");     // Catch: Throwable -> L54
        if (r14.length() <= 0) goto L30;
        boolean r18 = true;
    L31:
        if (r18 == false) goto L70;
        String r19 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.d(r14);     // Catch: Throwable -> L54
        if (r19 != null) goto L35;
    L38:
        boolean r110 = true;
    L39:
        if (r110 == true) goto L42;
        r14 = r19;
    L42:
        r9.e = r14;     // Catch: Throwable -> L54
        goto L70
    L35:
        if (r19.length() == 0) goto L38;
        r110 = false;
    L70:
        int r111 = Integer.parseInt(r10.g(r8, "status"));     // Catch: NumberFormatException -> L45 Throwable -> L54
    L46:
        r9.d = r111;     // Catch: Throwable -> L54
        long r112 = Long.parseLong(a.g(r8, "uid"));     // Catch: NumberFormatException -> L49 Throwable -> L54
    L50:
        r9.c = r112;     // Catch: Throwable -> L54
        r17.add(r9);     // Catch: Throwable -> L54
    L49:
        r112 = 0;
    L45:
        r111 = 0;
        goto L46
    L30:
        r18 = false;
        goto L31
    L21:
        if (r11.length() == 0) goto L24;
        r12 = false;
        goto L25
    L54:
        th = move-exception;
        throw th;     // Catch: Throwable -> L56
    L56:
        th = move-exception;
        kotlin.io.b.a(r7, th);     // Catch: Exception -> L61
        throw th;     // Catch: Exception -> L61
    L59:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "migration data: files = " + r1.length + ", purchaseStatusList = " + r17.size());     // Catch: Exception -> L61
        return r17;
    L10:
        r2 = false;
    L61:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PurchaseStatusHelper", "migration exception: " + e.getMessage());
        return r.m();
    }

    private final File j(Context r3) {
        return new File(r3.getCacheDir(), "PurchaseStatus");
    }

    private final void k(JSONObject r2, String r3, String r4) {
        if (r4 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        r2.put(r3, r4);
        return;
    L4:
        if (r4.length() == 0) goto L7;
        r0 = false;
        goto L8
    }

    @JvmStatic
    public static final void l(@Nullable final Context r4, @Nullable final String r5, @Nullable final com.yy.mobile.framework.revenuesdk.baseapi.a<j> r6) {
        if (r4 != null) goto L8;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PurchaseStatusHelper", "readPurchaseStatus fail: context is null");
        if (r6 == null) goto L21;
        r6.b(-1, "context is null", null);
        return;
    L21:
        return;
    L8:
        if (r5 != null) goto L10;
    L13:
        boolean r3 = true;
    L14:
        if (r3 == false) goto L19;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PurchaseStatusHelper", "readPurchaseStatus fail: chOrderId is null or empty");
        if (r6 == null) goto L22;
        r6.b(-1, "chOrderId is null or empty", null);
        return;
    L22:
        return;
    L19:
        f.b().a().execute(new b(r4, r5, r6));
        return;
    L10:
        if (r5.length() == 0) goto L13;
        r3 = false;
        goto L14
    }

    private static final void m(Context r2, String r3, com.yy.mobile.framework.revenuesdk.baseapi.a r4) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "readPurchaseStatus start");
        a.c(r2);
        a r5 = b.get(r3);
        if (r5 != null) goto L6;
        if (r4 == null) goto L9;
        r4.b(-1, "readPurchaseStatus fail", null);
        return;
    L9:
        return;
    L6:
        if (r4 == null) goto L11;
        r4.a(r5.b(), null);
        return;
    }

    @JvmStatic
    public static final void n(@Nullable final Context r2, @Nullable final j r3) {
        if (r2 != null) goto L6;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PurchaseStatusHelper", "savePurchaseStatus fail: context is null");
        return;
    L6:
        if (r3 != null) goto L9;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PurchaseStatusHelper", "savePurchaseStatus fail: info is null");
        return;
    L9:
        String r1 = r3.h;
        if (r1 != null) goto L12;
    L15:
        boolean r4 = true;
    L16:
        if (r4 == false) goto L19;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PurchaseStatusHelper", "savePurchaseStatus fail: chOrder is null or empty");
        return;
    L19:
        f.b().a().execute(new com.yy.mobile.framework.revenuesdk.payapi.purchasestatus.a(r2, r3));
        return;
    L12:
        if (r1.length() == 0) goto L15;
        r4 = false;
        goto L16
    }

    private static final void o(Context r7, j r8) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PurchaseStatusHelper", "savePurchaseStatus start");
        c r0 = a;
        r0.c(r7);
        ConcurrentHashMap<String, a> r1 = b;
        a r2 = r1.get(r8.h);
        if (r2 != null) goto L5;
        r2 = new a(new j(r8.h), System.currentTimeMillis());
        String r3 = r8.h;
        Intrinsics.checkNotNullExpressionValue(r3, "info.chorderid");
        r1.put(r3, r2);
    L5:
        r2.d(System.currentTimeMillis());
        j r4 = r2.b();
        r4.d = r8.d;
        long r5 = r8.c;
        if (r5 == 0) goto L8;
        r4.c = r5;
    L8:
        String r6 = r8.a;
        boolean r9 = false;
        if (r6 != null) goto L11;
    L14:
        boolean r10 = true;
    L15:
        if (r10 == true) goto L17;
        r4.a = r8.a;
    L17:
        String r11 = r8.e;
        if (r11 != null) goto L20;
    L23:
        boolean r12 = true;
    L24:
        if (r12 == true) goto L26;
        r4.e = r8.e;
    L26:
        String r13 = r8.b;
        if (r13 != null) goto L29;
    L32:
        boolean r14 = true;
    L33:
        if (r14 == true) goto L35;
        r4.b = r8.b;
    L35:
        RevenuePurchaseState r15 = r8.f;
        if (r15 == RevenuePurchaseState.UNSPECIFIED_STATE) goto L38;
        r4.f = r15;
    L38:
        String r16 = r8.g;
        if (r16 != null) goto L41;
    L42:
        r9 = true;
    L43:
        if (r9 == true) goto L45;
        r4.g = r8.g;
    L45:
        r0.d(r7);
        return;
    L41:
        if (r16.length() != 0) goto L43;
    L29:
        if (r13.length() == 0) goto L32;
        r14 = false;
        goto L33
    L20:
        if (r11.length() == 0) goto L23;
        r12 = false;
        goto L24
    L11:
        if (r6.length() == 0) goto L14;
        r10 = false;
        goto L15
    }

    @VisibleForTesting
    @NotNull
    public final File e(@NotNull Context r3, @NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "fileName");
        File r0 = new File(r3.getFilesDir(), "PurchaseStatus");
        if (r5 == true) goto L5;
    L10:
        File r6 = new File(r0, r4);
        if (r5 == true) goto L13;
    L18:
        return r6;
    L13:
        if (r6.isFile() == true) goto L18;
        if (r6.exists() == false) goto L17;
        g.w(r6);
    L17:
        r6.createNewFile();
        goto L18
    L5:
        if (r0.isDirectory() == true) goto L10;
        if (r0.exists() == false) goto L9;
        g.w(r0);
    L9:
        r0.mkdirs();
        goto L10
    }
}
