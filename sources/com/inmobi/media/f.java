package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static final /* synthetic */ int m = 0;
    public final int a;

    @NotNull
    public final String b;

    @Nullable
    public final String c;
    public int d;
    public long e;
    public final long f;
    public final long g;
    public final long h;
    public boolean i;

    @Nullable
    public String j;
    public long k;
    public byte l;

    public static final class a {
        public int a;
        public int b;

        @Nullable
        public String c;

        @Nullable
        public String d;
        public long e;
        public long f;
        public long g;
        public long h;

        public a() {
            this.a = new Random().nextInt() & Integer.MAX_VALUE;
            this.e = System.currentTimeMillis();
            this.f = System.currentTimeMillis();
        }

        public final long a(String r5) {
            Date r6 = new SimpleDateFormat("EEE,dd MMM yyyy HH:mm:ss z", Locale.ENGLISH).parse(r5);     // Catch: ParseException -> L8
            if (r6 == null) goto L13;
            return r6.getTime();
        L13:
            return 0;
        L8:
            e = move-exception;
            w5.a.a(new g2(e));
            return 0;
        }

        @NotNull
        public final a a(@NotNull String r25, @NotNull String r26, @NotNull fa r27, int r28, long r29) {
            Intrinsics.checkNotNullParameter(r25, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r26, "locationOnDisk");
            Intrinsics.checkNotNullParameter(r27, "response");
            Map<String, ? extends List<String>> r3 = r27.e;
            long r4 = System.currentTimeMillis();
            if (r3 != null) goto L5;
            List<String> r7 = null;
        L6:
            int r10 = 1;
            if (r7 != null) goto L9;
        L11:
            long r12 = 0;
        L12:
            if (r3 != null) goto L14;
            List<String> r8 = null;
        L15:
            if (r8 != null) goto L17;
        L72:
            List<String> r15 = null;
            boolean r11 = false;
            long r16 = 0;
            boolean r18 = false;
            long r19 = 0;
        L73:
            if (r3 != null) goto L75;
            List<String> r6 = r15;
        L76:
            if (r6 == null) goto L82;
            if ((!r6.isEmpty()) == false) goto L82;
            long r9 = a(r6.get(0));
        L84:
            if (r11 == false) goto L90;
            long r2 = 1000;
            long r13 = r4 + (r16 * r2);
            if (r18 == false) goto L88;
            long r5 = r13;
        L98:
            this.c = r25;
            this.d = r26;
            this.b = r28;
            long r14 = r4 + (((long) 1000) * r29);
            this.g = r14;
            this.h = r13;
            this.g = Math.min(r14, r5);
            return this;
        L88:
            Long.signum(r19);
            r5 = r13 + (r19 * r2);
            goto L98
        L90:
            if (1 <= r12) goto L92;
        L94:
            boolean r17 = false;
        L95:
            if (r17 == false) goto L97;
            r5 = r4 + (r9 - r12);
            r13 = r5;
            goto L98
        L97:
            r5 = 0;
            r13 = 0;
            goto L98
        L92:
            if (r12 > r9) goto L94;
            r17 = true;
        L82:
            r9 = 0;
            goto L84
        L75:
            r6 = r3.get("Expires");
            goto L76
        L17:
            if ((!r8.isEmpty()) == false) goto L72;
            Object[] r20 = kotlin.text.h.J0(r8.get(0), new String[]{","}, false, 0, 6, null).toArray(new String[0]);
            if (r20 == null) goto L71;
            String[] r21 = (String[]) r20;
            int r110 = r21.length;
            int r111 = 0;
            r16 = 0;
            r18 = false;
            r19 = 0;
        L21:
            if (r111 >= r110) goto L69;
            String r22 = r21[r111];
            r111 = r111 + 1;
            int r23 = r22.length() - r10;
            int r112 = 0;
            boolean r24 = false;
        L23:
            if (r112 > r23) goto L39;
            if (r24 == true) goto L26;
            int r30 = r112;
        L28:
            if (Intrinsics.h(r22.charAt(r30), 32) > 0) goto L30;
            boolean r31 = true;
        L31:
            if (r24 == true) goto L35;
            if (r31 == false) goto L33;
            r112 = r112 + 1;
            goto L23
        L33:
            r24 = true;
            goto L23
        L35:
            if (r31 == false) goto L39;
            r23 = r23 - 1;
            goto L23
        L30:
            r31 = false;
            goto L31
        L26:
            r30 = r23;
        L39:
            String r32 = r22.subSequence(r112, r23 + 1).toString();
            if (Intrinsics.c("no-cache", r32) == true) goto L65;
            if (Intrinsics.c("no-store", r32) == true) goto L65;
            String[] r210 = r21;
            if (kotlin.text.h.P(r32, "max-age=", false, 2, null) == true) goto L47;
            int r211 = r110;
            int r212 = r111;
            if (kotlin.text.h.P(r32, "stale-while-revalidate=", false, 2, null) == true) goto L55;
            if (Intrinsics.c("must-revalidate", r32) == true) goto L64;
            if (Intrinsics.c("proxy-revalidate", r32) == true) goto L64;
        L67:
            r111 = r212;
            r21 = r210;
            r110 = r211;
        L68:
            r10 = 1;
        L64:
            r111 = r212;
            r21 = r210;
            r110 = r211;
            r10 = 1;
            r18 = true;
            goto L21
        L55:
            if (r32 == null) goto L58;
            String r33 = r32.substring(23);     // Catch: Exception -> L59
            Intrinsics.checkNotNullExpressionValue(r33, "(this as java.lang.String).substring(startIndex)");     // Catch: Exception -> L59
            r19 = Long.parseLong(r33);     // Catch: Exception -> L59
        L59:
            Intrinsics.checkNotNullExpressionValue("f", "TAG");
            goto L67
        L58:
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Exception -> L59
        L47:
            if (r32 == null) goto L50;
            String r34 = r32.substring(8);     // Catch: Exception -> L51
            Intrinsics.checkNotNullExpressionValue(r34, "(this as java.lang.String).substring(startIndex)");     // Catch: Exception -> L51
            r16 = Long.parseLong(r34);     // Catch: Exception -> L51
            r21 = r210;
        L51:
            Intrinsics.checkNotNullExpressionValue("f", "TAG");
        L66:
            r211 = r110;
            r212 = r111;
            goto L67
        L50:
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Exception -> L51
        L65:
            r210 = r21;
            goto L66
        L69:
            r15 = null;
            r11 = true;
            goto L73
        L71:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        L14:
            r8 = r3.get("Cache-Control");
            goto L15
        L9:
            if ((!r7.isEmpty()) == false) goto L11;
            r12 = a(r7.get(0));
            goto L12
        L5:
            r7 = r3.get("Date");
            goto L6
        }

        @NotNull
        public final f a() {
            int r1 = this.a;
            String r0 = this.c;
            if (r0 != null) goto L6;
            r0 = "";
        L6:
            return new f(r1, r0, this.d, this.b, this.e, this.f, this.g, this.h);
        }
    }

    public f(int r2, @NotNull String r3, @Nullable String r4, int r5, long r6, long r8, long r10, long r12) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
        this.g = r10;
        this.h = r12;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    public final void a(byte r1) {
        this.l = r1;
    }

    public final void a(int r1) {
        this.d = r1;
    }

    public final void a(long r1) {
        this.k = r1;
    }

    public final void a(@Nullable String r1) {
        this.j = r1;
    }

    public final boolean b() {
        if (r2.a(this.c) == true) goto L5;
    L7:
        return false;
    L5:
        if (new File(this.c).exists() == false) goto L7;
        return true;
    }

    public boolean equals(@Nullable Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof f) == true) goto L10;
        return false;
    L10:
        return Intrinsics.c(this.b, ((f) r2).b);
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdAsset{url='" + this.b + "'}";
    }
}
