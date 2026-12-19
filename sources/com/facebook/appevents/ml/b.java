package com.facebook.appevents.ml;

import androidx.annotation.RestrictTo;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.s0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class b {

    @NotNull
    public static final a m = null;

    @NotNull
    private static final Map<String, String> n = null;

    @NotNull
    private final com.facebook.appevents.ml.a a;

    @NotNull
    private final com.facebook.appevents.ml.a b;

    @NotNull
    private final com.facebook.appevents.ml.a c;

    @NotNull
    private final com.facebook.appevents.ml.a d;

    @NotNull
    private final com.facebook.appevents.ml.a e;

    @NotNull
    private final com.facebook.appevents.ml.a f;

    @NotNull
    private final com.facebook.appevents.ml.a g;

    @NotNull
    private final com.facebook.appevents.ml.a h;

    @NotNull
    private final com.facebook.appevents.ml.a i;

    @NotNull
    private final com.facebook.appevents.ml.a j;

    @NotNull
    private final com.facebook.appevents.ml.a k;

    @NotNull
    private final Map<String, com.facebook.appevents.ml.a> l;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final Map<String, com.facebook.appevents.ml.a> b(File r7) {
            Map<String, com.facebook.appevents.ml.a> r8 = i.c(r7);
            if (r8 == null) goto L14;
            HashMap r1 = new HashMap();
            Map r2 = b.a();
            Iterator<Map.Entry<String, com.facebook.appevents.ml.a>> r9 = r8.entrySet().iterator();
        L6:
            if (r9.hasNext() == false) goto L13;
            Map.Entry<String, com.facebook.appevents.ml.a> r3 = r9.next();
            String r4 = r3.getKey();
            if (r2.containsKey(r3.getKey()) == false) goto L12;
            r4 = (String) r2.get(r3.getKey());
            if (r4 != null) goto L12;
            return null;
        L12:
            r1.put(r4, r3.getValue());
            goto L6
        L13:
            return r1;
        L14:
            return null;
        }

        @Nullable
        public final b a(@NotNull File r3) {
            Intrinsics.checkNotNullParameter(r3, "file");
            Map<String, com.facebook.appevents.ml.a> r4 = b(r3);
            DefaultConstructorMarker r0 = null;
            if (r4 != null) goto L8;
            return null;
        L8:
            return new b(r4, r0);
        L7:
            return null;
        }
    }

    static {
        m = new a(null);
        n = j0.j(new Pair[]{o.a("embedding.weight", "embed.weight"), o.a("dense1.weight", "fc1.weight"), o.a("dense2.weight", "fc2.weight"), o.a("dense3.weight", "fc3.weight"), o.a("dense1.bias", "fc1.bias"), o.a("dense2.bias", "fc2.bias"), o.a("dense3.bias", "fc3.bias")});
    }

    private b(Map<String, com.facebook.appevents.ml.a> r7) {
        com.facebook.appevents.ml.a r0 = r7.get("embed.weight");
        if (r0 == null) goto L54;
        this.a = r0;
        h r1 = h.a;
        com.facebook.appevents.ml.a r2 = r7.get("convs.0.weight");
        if (r2 == null) goto L52;
        this.b = h.l(r2);
        com.facebook.appevents.ml.a r3 = r7.get("convs.1.weight");
        if (r3 == null) goto L50;
        this.c = h.l(r3);
        com.facebook.appevents.ml.a r4 = r7.get("convs.2.weight");
        if (r4 == null) goto L48;
        this.d = h.l(r4);
        com.facebook.appevents.ml.a r5 = r7.get("convs.0.bias");
        if (r5 == null) goto L46;
        this.e = r5;
        com.facebook.appevents.ml.a r6 = r7.get("convs.1.bias");
        if (r6 == null) goto L44;
        this.f = r6;
        com.facebook.appevents.ml.a r8 = r7.get("convs.2.bias");
        if (r8 == null) goto L42;
        this.g = r8;
        com.facebook.appevents.ml.a r9 = r7.get("fc1.weight");
        if (r9 == null) goto L40;
        this.h = h.k(r9);
        com.facebook.appevents.ml.a r10 = r7.get("fc2.weight");
        if (r10 == null) goto L38;
        this.i = h.k(r10);
        com.facebook.appevents.ml.a r11 = r7.get("fc1.bias");
        if (r11 == null) goto L36;
        this.j = r11;
        com.facebook.appevents.ml.a r12 = r7.get("fc2.bias");
        if (r12 == null) goto L34;
        this.k = r12;
        this.l = new HashMap();
        Iterator r13 = s0.h(new String[]{ModelManager.Task.MTML_INTEGRITY_DETECT.toKey(), ModelManager.Task.MTML_APP_EVENT_PREDICTION.toKey()}).iterator();
    L26:
        if (r13.hasNext() == false) goto L32;
        String r14 = (String) r13.next();
        String r15 = Intrinsics.o(r14, ".weight");
        String r16 = Intrinsics.o(r14, ".bias");
        com.facebook.appevents.ml.a r17 = r7.get(r15);
        com.facebook.appevents.ml.a r18 = r7.get(r16);
        if (r17 == null) goto L30;
        this.l.put(r15, h.k(r17));
    L30:
        if (r18 == null) goto L26;
        this.l.put(r16, r18);
        goto L26
    L32:
        return;
    L34:
        throw new IllegalStateException("Required value was null.".toString());
    L36:
        throw new IllegalStateException("Required value was null.".toString());
    L38:
        throw new IllegalStateException("Required value was null.".toString());
    L40:
        throw new IllegalStateException("Required value was null.".toString());
    L42:
        throw new IllegalStateException("Required value was null.".toString());
    L44:
        throw new IllegalStateException("Required value was null.".toString());
    L46:
        throw new IllegalStateException("Required value was null.".toString());
    L48:
        throw new IllegalStateException("Required value was null.".toString());
    L50:
        throw new IllegalStateException("Required value was null.".toString());
    L52:
        throw new IllegalStateException("Required value was null.".toString());
    L54:
        throw new IllegalStateException("Required value was null.".toString());
    }

    public /* synthetic */ b(Map r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ Map a() {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L10;
        return null;
    L10:
        return n;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
        return null;
    }

    @Nullable
    public final com.facebook.appevents.ml.a b(@NotNull com.facebook.appevents.ml.a r8, @NotNull String[] r9, @NotNull String r10) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L15;
        return null;
    L15:
        Intrinsics.checkNotNullParameter(r8, "dense");     // Catch: Throwable -> L12
        Intrinsics.checkNotNullParameter(r9, "texts");     // Catch: Throwable -> L12
        Intrinsics.checkNotNullParameter(r10, "task");     // Catch: Throwable -> L12
        h r0 = h.a;     // Catch: Throwable -> L12
        com.facebook.appevents.ml.a r11 = h.c(h.e(r9, TJ.FLAG_FORCESSE3, this.a), this.b);     // Catch: Throwable -> L12
        h.a(r11, this.e);     // Catch: Throwable -> L12
        h.i(r11);     // Catch: Throwable -> L12
        com.facebook.appevents.ml.a r1 = h.c(r11, this.c);     // Catch: Throwable -> L12
        h.a(r1, this.f);     // Catch: Throwable -> L12
        h.i(r1);     // Catch: Throwable -> L12
        com.facebook.appevents.ml.a r2 = h.g(r1, 2);     // Catch: Throwable -> L12
        com.facebook.appevents.ml.a r3 = h.c(r2, this.d);     // Catch: Throwable -> L12
        h.a(r3, this.g);     // Catch: Throwable -> L12
        h.i(r3);     // Catch: Throwable -> L12
        com.facebook.appevents.ml.a r12 = h.g(r11, r11.b(1));     // Catch: Throwable -> L12
        com.facebook.appevents.ml.a r4 = h.g(r2, r2.b(1));     // Catch: Throwable -> L12
        com.facebook.appevents.ml.a r5 = h.g(r3, r3.b(1));     // Catch: Throwable -> L12
        h.f(r12, 1);     // Catch: Throwable -> L12
        h.f(r4, 1);     // Catch: Throwable -> L12
        h.f(r5, 1);     // Catch: Throwable -> L12
        com.facebook.appevents.ml.a r13 = h.d(h.b(new com.facebook.appevents.ml.a[]{r12, r4, r5, r8}), this.h, this.j);     // Catch: Throwable -> L12
        h.i(r13);     // Catch: Throwable -> L12
        com.facebook.appevents.ml.a r14 = h.d(r13, this.i, this.k);     // Catch: Throwable -> L12
        h.i(r14);     // Catch: Throwable -> L12
        com.facebook.appevents.ml.a r15 = this.l.get(Intrinsics.o(r10, ".weight"));     // Catch: Throwable -> L12
        com.facebook.appevents.ml.a r16 = this.l.get(Intrinsics.o(r10, ".bias"));     // Catch: Throwable -> L12
        if (r15 == null) goto L11;
        if (r16 == null) goto L11;
        com.facebook.appevents.ml.a r17 = h.d(r14, r15, r16);     // Catch: Throwable -> L12
        h.j(r17);     // Catch: Throwable -> L12
        return r17;
    L11:
        return null;
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }
}
