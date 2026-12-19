package com.yy.mobile.framework.revenuesdk.payapi.payload;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class PayloadHelper {

    @NotNull
    public static final PayloadHelper a = null;

    @NotNull
    private static final Map<a, String> b = null;

    @Metadata
    public static final enum CacheSource extends Enum<CacheSource> {
        private static final /* synthetic */ CacheSource[] $VALUES = null;
        public static final CacheSource Memory = null;
        public static final CacheSource Sp = null;

        private static final /* synthetic */ CacheSource[] $values() {
            return new CacheSource[]{Memory, Sp};
        }

        static {
            Memory = new CacheSource("Memory", 0);
            Sp = new CacheSource("Sp", 1);
            $VALUES = $values();
        }

        private CacheSource(String r1, int r2) {
            super(r1, r2);
        }

        public static CacheSource valueOf(String r1) {
            return (CacheSource) Enum.valueOf(CacheSource.class, r1);
        }

        public static CacheSource[] values() {
            return (CacheSource[]) $VALUES.clone();
        }
    }

    @Metadata
    @VisibleForTesting
    public static final class a {

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        public a(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "productId");
            Intrinsics.checkNotNullParameter(r3, "orderId");
            this.a = r2;
            this.b = r3;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            return "CacheKey(productId=" + this.a + ", orderId=" + this.b + ')';
        }
    }

    @Metadata
    public static final class b {

        @NotNull
        private final CacheSource a;

        @NotNull
        private final String b;

        @NotNull
        private final String c;

        @NotNull
        private final String d;

        public b(@NotNull CacheSource r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "source");
            Intrinsics.checkNotNullParameter(r3, "developerPayload");
            Intrinsics.checkNotNullParameter(r4, "chOrderId");
            Intrinsics.checkNotNullParameter(r5, "ext");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @NotNull
        public final String a() {
            return this.c;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        @NotNull
        public final String c() {
            return this.d;
        }

        @NotNull
        public final CacheSource d() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.d, r6.d) == true) goto L20;
            return false;
        L20:
            return true;
        }

        public int hashCode() {
            return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrderPayload(source=" + this.a + ", developerPayload=" + this.b + ", chOrderId=" + this.c + ", ext=" + this.d + ')';
        }
    }

    @Metadata
    public static final class c {

        @Nullable
        private final Context a;

        @Nullable
        private final String b;

        @Nullable
        private final String c;

        @Nullable
        private final String d;

        @Nullable
        private final Long e;

        @NotNull
        private final List<CacheSource> f;

        @Nullable
        private final String g;

        @Metadata
        public static final class a {

            @Nullable
            private Context a;

            @Nullable
            private String b;

            @Nullable
            private String c;

            @Nullable
            private Long d;

            @Nullable
            private String e;

            @NotNull
            private List<? extends CacheSource> f;

            @Nullable
            private String g;

            public a() {
                this.f = r.p(new CacheSource[]{CacheSource.Memory, CacheSource.Sp});
            }

            @NotNull
            public final c a() {
                return new c(this.a, this.b, this.e, this.c, this.d, this.f, this.g, null);
            }

            @NotNull
            public final a b(@NotNull List<? extends CacheSource> r2) {
                Intrinsics.checkNotNullParameter(r2, "cacheSource");
                this.f = r2;
                return this;
            }

            @NotNull
            public final a c(@Nullable Context r1) {
                this.a = r1;
                return this;
            }

            @NotNull
            public final a d(@Nullable String r1) {
                this.g = r1;
                return this;
            }

            @NotNull
            public final a e(@Nullable String r1) {
                this.c = r1;
                return this;
            }

            @NotNull
            public final a f(@Nullable String r1) {
                this.e = r1;
                return this;
            }

            @NotNull
            public final a g(@Nullable String r1) {
                this.b = r1;
                return this;
            }

            @NotNull
            public final a h(@Nullable Long r1) {
                this.d = r1;
                return this;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private c(Context r1, String r2, String r3, String r4, Long r5, List<? extends CacheSource> r6, String r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
        }

        public /* synthetic */ c(Context r1, String r2, String r3, String r4, Long r5, List r6, String r7, DefaultConstructorMarker r8) {
            this(r1, r2, r3, r4, r5, r6, r7);
        }

        @NotNull
        public final List<CacheSource> a() {
            return this.f;
        }

        @Nullable
        public final Context b() {
            return this.a;
        }

        @Nullable
        public final String c() {
            return this.g;
        }

        @Nullable
        public final String d() {
            return this.d;
        }

        @Nullable
        public final String e() {
            return this.c;
        }

        @Nullable
        public final String f() {
            return this.b;
        }
    }

    @Metadata
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[CacheSource.values().length];
            r0[CacheSource.Sp.ordinal()] = 1;
            r0[CacheSource.Memory.ordinal()] = 2;
            a = r0;
        }
    }

    static {
        a = new PayloadHelper();
        b = new LinkedHashMap();
    }

    private PayloadHelper() {
    }

    private final String b(String r4, String r5) {
        if (r5 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L12;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PayloadHelper", "Get payload from memory fail: orderId is null or empty");
        return null;
    L12:
        String r6 = b.get(new a(r4, r5));
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PayloadHelper", "getPayloadFromMemory from productId + orderId: result = " + r6);
        return r6;
    L4:
        if (r5.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    private final b c(Context r6, String r7, String r8) {
        if (r6 != null) goto L28;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PayloadHelper", "Get payload from sp fail: context is null");
        return null;
    L28:
        boolean r3 = false;
        SharedPreferences r9 = r6.getSharedPreferences("SP_NAME_TMP", 0);     // Catch: Exception -> L25
        if (r8 != null) goto L9;
    L12:
        boolean r4 = true;
    L13:
        if (r4 == true) goto L15;
        String r10 = r9.getString(d(r7, r8), null);     // Catch: Exception -> L25
    L16:
        if (r10 != null) goto L18;
    L19:
        r3 = true;
    L20:
        if (r3 == true) goto L24;
        return l(r10, CacheSource.Sp, "(gpOrderId)");
    L24:
        return l(r9.getString(e(this, r7, null, 2, null), null), CacheSource.Sp, "(productId)");
    L18:
        if (r10.length() != 0) goto L20;
    L15:
        r10 = null;
        goto L16
    L9:
        if (r8.length() == 0) goto L12;
        r4 = false;
    L25:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.PayloadHelper", "Get payload from sp fail: " + e.getMessage(), e);
        return null;
    }

    private final String d(String r3, String r4) {
        if (r4 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L13;
        return "SP_KEY_PL_" + r3;
    L13:
        return "SP_KEY_PL_" + r3 + '_' + r4;
    L4:
        if (r4.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    static /* synthetic */ String e(PayloadHelper r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        return r0.d(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final String f(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "payload");
    L11:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("Revenue.PayloadHelper", "Parse DeveloperPayload exception: " + e, new Object[0]);
        return "";
    L4:
        if (r4.length() != 0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L9;
        return "";
    L9:
        String r5 = new JSONObject(r4).optString("developerPayload", "");     // Catch: Exception -> L11
        Intrinsics.checkNotNullExpressionValue(r5, "json.optString(PurchaseU…ls.JSON_KEY_PALYLOAD, \"\")");     // Catch: Exception -> L11
        return r5;
    L6:
        r2 = false;
        goto L7
    }

    private final String h(String r7) {
        JSONObject r3 = new JSONObject(r7);     // Catch: JSONException -> L5
        JSONObject r4 = new JSONObject();     // Catch: JSONException -> L5
        r4.put("developerPayload", r3.optString("developerPayload", ""));     // Catch: JSONException -> L5
        r4.put("chOrderId", r3.optString("chOrderId", ""));     // Catch: JSONException -> L5
        String r0 = r4.toString();     // Catch: JSONException -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "result.toString()");     // Catch: JSONException -> L5
        return r0;
    L5:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.PayloadHelper", "Payload reduce err: " + e.getMessage(), e);
        return r7;
    }

    @SuppressLint({"ApplySharedPref"})
    private final void i(Context r4, String r5, String r6, String r7) {
        if (r4 != null) goto L18;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PayloadHelper", "Save payload to sp fail: context is null");
        return;
    L18:
        boolean r2 = false;
        SharedPreferences.Editor r8 = r4.getSharedPreferences("SP_NAME_TMP", 0).edit();     // Catch: Exception -> L15
        if (r6 != null) goto L9;
    L10:
        r2 = true;
    L11:
        if (r2 == true) goto L13;
        r8.putString(d(r5, r6), r7);     // Catch: Exception -> L15
    L13:
        r8.putString(e(this, r5, null, 2, null), r7);     // Catch: Exception -> L15
        r8.commit();     // Catch: Exception -> L15
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PayloadHelper", "Save payload to sp success");     // Catch: Exception -> L15
        return;
    L9:
        if (r6.length() != 0) goto L11;
    L15:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.PayloadHelper", "Sava payload to sp fail: " + e.getMessage(), e);
    }

    @JvmStatic
    public static final synchronized void j(@NotNull c r5) {
        monitor-enter(PayloadHelper.class);
        Intrinsics.checkNotNullParameter(r5, "request");     // Catch: Throwable -> L32
        String r1 = r5.e();     // Catch: Throwable -> L32
        boolean r2 = false;
        if (r1 != null) goto L7;
    L10:
        boolean r3 = true;
    L11:
        if (r3 == false) goto L15;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PayloadHelper", "Save payload fail: payload is empty");     // Catch: Throwable -> L32
        monitor-exit(PayloadHelper.class);
        return;
    L15:
        String r4 = r5.f();     // Catch: Throwable -> L32
        if (r4 != null) goto L18;
    L19:
        r2 = true;
    L20:
        if (r2 == false) goto L24;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PayloadHelper", "Save payload fail: productId is empty");     // Catch: Throwable -> L32
        monitor-exit(PayloadHelper.class);
        return;
    L24:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PayloadHelper", "Save payload read orderId is " + r5.d());     // Catch: Throwable -> L32
        PayloadHelper r6 = a;     // Catch: Throwable -> L32
        String r7 = r6.h(r5.e());     // Catch: Throwable -> L32
        if (r5.a().contains(CacheSource.Memory) == false) goto L28;
        r6.k(r5.f(), r5.d(), r7);     // Catch: Throwable -> L32
    L28:
        if (r5.a().contains(CacheSource.Sp) == false) goto L30;
        r6.i(r5.b(), r5.f(), r5.c(), r7);     // Catch: Throwable -> L32
    L30:
        monitor-exit(PayloadHelper.class);
        return;
    L18:
        if (r4.length() != 0) goto L20;
    L7:
        if (r1.length() == 0) goto L10;
        r3 = false;
    L32:
        th = move-exception;
        throw th;
    }

    private final void k(String r4, String r5, String r6) {
        if (r5 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L12;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PayloadHelper", "Sava payload to memory fail: orderId is null or empty");
        return;
    L12:
        b.put(new a(r4, r5), r6);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PayloadHelper", "Sava payload to memory success");
        return;
    L4:
        if (r5.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    private final b l(String r8, CacheSource r9, String r10) {
        boolean r4 = false;
        if (r8 != null) goto L30;
    L10:
        boolean r6 = true;
    L11:
        if (r6 == false) goto L13;
        return null;
    L13:
        JSONObject r7 = new JSONObject(r8);     // Catch: JSONException -> L8
        String r11 = r7.optString("developerPayload", "");     // Catch: JSONException -> L8
        String r1 = r7.optString("chOrderId", "");     // Catch: JSONException -> L8
        if (r11 != null) goto L16;
    L19:
        boolean r12 = true;
    L20:
        if (r12 == true) goto L29;
        if (r1 != null) goto L23;
    L24:
        r4 = true;
    L25:
        if (r4 == true) goto L29;
        Intrinsics.checkNotNullExpressionValue(r11, "developerPayload");     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r1, "chOrderId");     // Catch: JSONException -> L8
        return new b(r9, r11, r1, r10);
    L8:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.PayloadHelper", "Payload parse err: " + e.getMessage(), e);
        goto L29
    L23:
        if (r1.length() != 0) goto L25;
    L29:
        return null;
    L16:
        if (r11.length() == 0) goto L19;
        r12 = false;
        goto L20
    L30:
        if (r8.length() == 0) goto L10;
        r6 = false;
        goto L11
    }

    static /* synthetic */ b m(PayloadHelper r0, String r1, CacheSource r2, String r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r3 = "";
    L6:
        return r0.l(r1, r2, r3);
    }

    public final synchronized void a(@NotNull c r10, @NotNull Function1<? super b, Unit> r11) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r10, "request");     // Catch: Throwable -> L28
        Intrinsics.checkNotNullParameter(r11, "callback");     // Catch: Throwable -> L28
        String r0 = r10.f();     // Catch: Throwable -> L28
        if (r0 != null) goto L6;
    L9:
        boolean r1 = true;
    L10:
        b r2 = null;
        if (r1 == false) goto L15;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PayloadHelper", "Get payload fail: productId is empty");     // Catch: Throwable -> L28
        r11.invoke(null);     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L15:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PayloadHelper", "Get payload productId: " + r10.f() + ", orderId: " + r10.d());     // Catch: Throwable -> L28
        String r4 = b(r10.f(), r10.d());     // Catch: Throwable -> L28
        if (r4 == null) goto L18;
        r2 = m(this, r4, CacheSource.Memory, null, 2, null);     // Catch: Throwable -> L28
    L18:
        if (r2 == null) goto L22;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PayloadHelper", "Get payload from memory success: " + r2);     // Catch: Throwable -> L28
        r11.invoke(r2);     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L22:
        b r12 = c(r10.b(), r10.f(), r10.c());     // Catch: Throwable -> L28
        if (r12 == null) goto L25;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PayloadHelper", "Get payload from sp success: " + r12);     // Catch: Throwable -> L28
    L25:
        r11.invoke(r12);     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L6:
        if (r0.length() == 0) goto L9;
        r1 = false;
    L28:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final String g(@NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, "payload");
        CacheSource r0 = r3.d();
        int r1 = d.a[r0.ordinal()];
        if (r1 != 1) goto L5;
        StringBuilder r2 = new StringBuilder();
        String r4 = "Sp";
    L10:
        r2.append(r4);
        r2.append(r3.c());
        return r2.toString();
    L5:
        if (r1 != 2) goto L8;
        r2 = new StringBuilder();
        r4 = "Memory";
        goto L10
    L8:
        throw new NoWhenBranchMatchedException();
    }
}
