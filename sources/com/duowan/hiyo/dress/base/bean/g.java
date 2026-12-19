package com.duowan.hiyo.dress.base.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class g {

    @NotNull
    public static final a n = null;
    private final int a;
    private final long b;
    private final long c;
    private final boolean d;
    private final long e;
    private final boolean f;
    private final boolean g;
    private final int h;

    @NotNull
    private final String i;

    @NotNull
    private final String j;
    private boolean k;
    private boolean l;

    @Nullable
    private Object m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final g a(@NotNull Map<String, Object> r21) {
            Intrinsics.checkNotNullParameter(r21, "params");
            Object r1 = r21.get("isWear");
            String r3 = null;
            if ((r1 instanceof Boolean) == false) goto L5;
            Boolean r2 = (Boolean) r1;
        L6:
            int r4 = 0;
            if (r2 == null) goto L9;
            boolean r5 = r2.booleanValue();
        L10:
            Object r6 = r21.get("suitList");
            if ((r6 instanceof String) == false) goto L13;
            String r7 = (String) r6;
        L15:
            if (r7 != null) goto L17;
            String r19 = "";
        L19:
            if (TextUtils.isEmpty(r19) == true) goto L21;
            boolean r16 = false;
        L22:
            Object r8 = r21.get("category");
            if ((r8 instanceof Integer) == false) goto L25;
            Integer r9 = (Integer) r8;
        L26:
            if (r9 == null) goto L28;
            int r10 = r9.intValue();
        L29:
            Object r11 = r21.get("tabId");
            if ((r11 instanceof Long) == false) goto L32;
            Long r12 = (Long) r11;
        L33:
            long r13 = 0;
            if (r12 == null) goto L36;
            long r14 = r12.longValue();
        L37:
            Object r15 = r21.get("secondTabId");
            if ((r15 instanceof Long) == false) goto L40;
            Long r17 = (Long) r15;
        L41:
            if (r17 == null) goto L43;
            long r18 = r17.longValue();
        L44:
            Object r20 = r21.get("isAllTab");
            if ((r20 instanceof Boolean) == false) goto L47;
            Boolean r22 = (Boolean) r20;
        L48:
            if (r22 == null) goto L50;
            boolean r23 = r22.booleanValue();
        L51:
            Object r24 = r21.get("dressId");
            if ((r24 instanceof Long) == false) goto L54;
            Long r25 = (Long) r24;
        L55:
            if (r25 == null) goto L57;
            r13 = r25.longValue();
        L57:
            long r110 = r13;
            Object r26 = r21.get("isMeTab");
            if ((r26 instanceof Boolean) == false) goto L60;
            Boolean r27 = (Boolean) r26;
        L61:
            if (r27 == null) goto L63;
            boolean r111 = r27.booleanValue();
        L64:
            Object r28 = r21.get("source");
            if ((r28 instanceof Integer) == false) goto L67;
            Integer r29 = (Integer) r28;
        L68:
            if (r29 == null) goto L70;
            r4 = r29.intValue();
        L70:
            Object r0 = r21.get("actId");
            if ((r0 instanceof String) == false) goto L73;
            r3 = (String) r0;
        L73:
            if (r3 != null) goto L75;
            String r112 = "";
        L77:
            return new g(r10, r14, r18, r23, r110, r111, r16, r4, r112, r19);
        L75:
            r112 = r3;
            goto L77
        L67:
            r29 = null;
            goto L68
        L63:
            r111 = false;
            goto L64
        L60:
            r27 = null;
            goto L61
        L54:
            r25 = null;
            goto L55
        L50:
            r23 = false;
            goto L51
        L47:
            r22 = null;
            goto L48
        L43:
            r18 = 0;
            goto L44
        L40:
            r17 = null;
            goto L41
        L36:
            r14 = 0;
            goto L37
        L32:
            r12 = null;
            goto L33
        L28:
            r10 = 0;
            goto L29
        L25:
            r9 = null;
            goto L26
        L21:
            r16 = r5;
            goto L22
        L17:
            r19 = r7;
            goto L19
        L13:
            r7 = null;
            goto L15
        L9:
            r5 = false;
            goto L10
        L5:
            r2 = null;
            goto L6
        }
    }

    private static final class b {

        @SerializedName("id")
        private long a;

        @SerializedName("category")
        private int b;

        @SerializedName(RemoteMessageConst.Notification.COLOR)
        @NotNull
        private String c;

        public b() {
            this.c = "";
        }

        public final int a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.c;
        }

        public final long c() {
            return this.a;
        }
    }

    static {
        n = new a(null);
    }

    public g(int r2, long r3, long r5, boolean r7, long r8, boolean r10, boolean r11, int r12, @NotNull String r13, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r13, "actId");
        Intrinsics.checkNotNullParameter(r14, "suitList");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r7;
        this.e = r8;
        this.f = r10;
        this.g = r11;
        this.h = r12;
        this.i = r13;
        this.j = r14;
    }

    public /* synthetic */ g(int r14, long r15, long r17, boolean r19, long r20, boolean r22, boolean r23, int r24, String r25, String r26, int r27, DefaultConstructorMarker r28) {
        long r2 = -1;
        if ((r27 & 2) == 0) goto L5;
        long r4 = -1;
    L7:
        if ((r27 & 4) != 0) goto L10;
        r2 = r17;
    L10:
        int r6 = 0;
        if ((r27 & 8) == 0) goto L13;
        boolean r1 = false;
    L15:
        if ((r27 & 16) == 0) goto L17;
        long r7 = 0;
    L19:
        if ((r27 & 32) == 0) goto L21;
        boolean r9 = false;
    L23:
        if ((r27 & 64) == 0) goto L25;
        boolean r10 = false;
    L27:
        if ((r27 & TJ.FLAG_FORCESSE3) != 0) goto L30;
        r6 = r24;
    L30:
        String r12 = "";
        if ((r27 & 256) == 0) goto L33;
        String r11 = "";
    L35:
        if ((r27 & 512) != 0) goto L38;
        r12 = r26;
    L38:
        this(r14, r4, r2, r1, r7, r9, r10, r6, r11, r12);
        return;
    L33:
        r11 = r25;
        goto L35
    L25:
        r10 = r23;
        goto L27
    L21:
        r9 = r22;
        goto L23
    L17:
        r7 = r20;
        goto L19
    L13:
        r1 = r19;
        goto L15
    L5:
        r4 = r15;
        goto L7
    }

    @NotNull
    public final String a() {
        return this.i;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        if (this.k == true) goto L6;
        this.k = true;
        return this.a;
    L6:
        return 0;
    }

    public final long d() {
        return this.e;
    }

    @Nullable
    public final Object e() {
        return this.m;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof g) == true) goto L8;
        return false;
    L8:
        g r9 = (g) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r9.i) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r9.j) == true) goto L38;
        return false;
    L38:
        return true;
    }

    public final boolean f() {
        return this.l;
    }

    public final long g() {
        return this.c;
    }

    public final int h() {
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((((this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31;
        boolean r1 = this.d;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (((r0 + r3) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31;
        boolean r5 = this.f;
        ?? r6 = r5;
        if (r5 == false) goto L8;
        r6 = 1;
    L8:
        int r7 = (r4 + r6) * 31;
        boolean r8 = this.g;
        if (r8 == true) goto L13;
        r2 = r8;
    L13:
        return ((((((r7 + r2) * 31) + this.h) * 31) + this.i.hashCode()) * 31) + this.j.hashCode();
    }

    @NotNull
    public final String i() {
        return this.j;
    }

    @Nullable
    public final List<DressUpItem> j() {
        if (TextUtils.isEmpty(this.j) == false) goto L14;
        return null;
    L14:
        List r0 = com.yy.base.utils.json.a.i(URLDecoder.decode(this.j, "UTF-8"), b.class);     // Catch: Exception -> L11
        Intrinsics.checkNotNullExpressionValue(r0, "list");     // Catch: Exception -> L11
        ArrayList r2 = new ArrayList(r.w(r0, 10));     // Catch: Exception -> L11
        Iterator r1 = r0.iterator();     // Catch: Exception -> L11
    L7:
        if (r1.hasNext() == false) goto L10;
        b r3 = (b) r1.next();     // Catch: Exception -> L11
        r2.add(new DressUpItem(r3.c(), r3.a(), r3.b()));     // Catch: Exception -> L11
        goto L7
    L10:
        return r2;
    L11:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public final long k() {
        return this.b;
    }

    public final boolean l() {
        return this.d;
    }

    public final boolean m() {
        return this.f;
    }

    public final boolean n() {
        return this.g;
    }

    public final void o(@Nullable Object r1) {
        this.m = r1;
    }

    public final void p(boolean r1) {
        this.l = r1;
    }

    @NotNull
    public String toString() {
        return "DressPageTabParams(category=" + this.a + ", tabId=" + this.b + ", secondTabId=" + this.c + ", isAllTab=" + this.d + ", dressId=" + this.e + ", isMeTab=" + this.f + ", isWear=" + this.g + ", source=" + this.h + ", actId=" + this.i + ", suitList=" + this.j + ')';
    }
}
