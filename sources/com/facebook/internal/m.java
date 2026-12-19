package com.facebook.internal;

import com.facebook.FacebookRequestError;
import com.google.android.gms.location.LocationRequest;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class m {

    @NotNull
    public static final a g = null;

    @Nullable
    private static m h;

    @Nullable
    private final Map<Integer, Set<Integer>> a;

    @Nullable
    private final Map<Integer, Set<Integer>> b;

    @Nullable
    private final Map<Integer, Set<Integer>> c;

    @Nullable
    private final String d;

    @Nullable
    private final String e;

    @Nullable
    private final String f;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final m c() {
            return new m(null, kotlin.collections.j0.j(new Pair[]{kotlin.o.a(2, null), kotlin.o.a(4, null), kotlin.o.a(9, null), kotlin.o.a(17, null), kotlin.o.a(341, null)}), kotlin.collections.j0.j(new Pair[]{kotlin.o.a(Integer.valueOf(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY), null), kotlin.o.a(190, null), kotlin.o.a(412, null)}), null, null, null);
        }

        private final Map<Integer, Set<Integer>> d(JSONObject r12) {
            JSONArray r13 = r12.optJSONArray("items");
            if (r13 != null) goto L5;
        L35:
            return null;
        L5:
            if (r13.length() == 0) goto L35;
            HashMap r1 = new HashMap();
            int r2 = r13.length();
            if (r2 <= 0) goto L34;
            int r4 = 0;
        L10:
            int r5 = r4 + 1;
            JSONObject r6 = r13.optJSONObject(r4);
            if (r6 == null) goto L31;
            int r7 = r6.optInt("code");
            if (r7 == 0) goto L31;
            JSONArray r8 = r6.optJSONArray("subcodes");
            if (r8 != null) goto L19;
        L29:
            HashSet r9 = null;
        L30:
            r1.put(Integer.valueOf(r7), r9);
            goto L31
        L19:
            if (r8.length() <= 0) goto L29;
            r9 = new HashSet();
            int r10 = r8.length();
            if (r10 <= 0) goto L30;
            int r11 = 0;
        L23:
            int r14 = r11 + 1;
            int r15 = r8.optInt(r11);
            if (r15 == 0) goto L26;
            r9.add(Integer.valueOf(r15));
        L26:
            if (r14 >= r10) goto L30;
            r11 = r14;
        L31:
            if (r5 >= r2) goto L34;
            r4 = r5;
        L34:
            return r1;
        }

        @JvmStatic
        @Nullable
        public final m a(@Nullable JSONArray r20) {
            if (r20 != null) goto L5;
            return null;
        L5:
            int r3 = 0;
            int r4 = r20.length();
            if (r4 <= 0) goto L26;
            Map<Integer, Set<Integer>> r5 = null;
            Map<Integer, Set<Integer>> r6 = null;
            Map<Integer, Set<Integer>> r7 = null;
            String r8 = null;
            String r9 = null;
            String r10 = null;
        L8:
            int r11 = r3 + 1;
            JSONObject r12 = r20.optJSONObject(r3);
            if (r12 == null) goto L23;
            String r13 = r12.optString("name");
            if (r13 == null) goto L23;
            if (kotlin.text.h.z(r13, "other", true) == false) goto L18;
            r8 = r12.optString("recovery_message", null);
            r5 = d(r12);
            goto L23
        L18:
            if (kotlin.text.h.z(r13, "transient", true) == false) goto L21;
            r9 = r12.optString("recovery_message", null);
            r6 = d(r12);
            goto L23
        L21:
            if (kotlin.text.h.z(r13, "login_recoverable", true) == false) goto L23;
            r10 = r12.optString("recovery_message", null);
            r7 = d(r12);
        L23:
            if (r11 >= r4) goto L24;
            r3 = r11;
            goto L8
        L24:
            Map<Integer, Set<Integer>> r14 = r5;
            Map<Integer, Set<Integer>> r15 = r6;
            Map<Integer, Set<Integer>> r16 = r7;
            String r17 = r8;
            String r18 = r9;
            String r19 = r10;
        L28:
            return new m(r14, r15, r16, r17, r18, r19);
        L26:
            r14 = null;
            r15 = null;
            r16 = null;
            r17 = null;
            r18 = null;
            r19 = null;
            goto L28
        }

        @NotNull
        public final synchronized m b() {
            monitor-enter(this);
        L12:
            th = move-exception;
            throw th;
        L4:
            if (m.a() != null) goto L6;
            m.b(c());     // Catch: Throwable -> L12
        L6:
            m r0 = m.a();     // Catch: Throwable -> L12
            if (r0 == null) goto L11;
            monitor-exit(this);
            return r0;
        L11:
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.FacebookRequestErrorClassification");     // Catch: Throwable -> L12
        }
    }

    @Metadata
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FacebookRequestError.Category.values().length];
            r0[FacebookRequestError.Category.OTHER.ordinal()] = 1;
            r0[FacebookRequestError.Category.LOGIN_RECOVERABLE.ordinal()] = 2;
            r0[FacebookRequestError.Category.TRANSIENT.ordinal()] = 3;
            a = r0;
        }
    }

    static {
        g = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(@Nullable Map<Integer, ? extends Set<Integer>> r1, @Nullable Map<Integer, ? extends Set<Integer>> r2, @Nullable Map<Integer, ? extends Set<Integer>> r3, @Nullable String r4, @Nullable String r5, @Nullable String r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
    }

    public static final /* synthetic */ m a() {
        return h;
    }

    public static final /* synthetic */ void b(m r0) {
        h = r0;
    }

    @NotNull
    public final FacebookRequestError.Category c(int r2, int r3, boolean r4) {
        if (r4 == true) goto L4;
        Map<Integer, Set<Integer>> r5 = this.a;
        if (r5 != null) goto L8;
    L15:
        Map<Integer, Set<Integer>> r6 = this.c;
        if (r6 != null) goto L18;
    L25:
        Map<Integer, Set<Integer>> r7 = this.b;
        if (r7 == null) goto L36;
        if (r7.containsKey(Integer.valueOf(r2)) == false) goto L36;
        Set<Integer> r8 = this.b.get(Integer.valueOf(r2));
        if (r8 == null) goto L34;
        if (r8.contains(Integer.valueOf(r3)) == false) goto L36;
    L34:
        return FacebookRequestError.Category.TRANSIENT;
    L36:
        return FacebookRequestError.Category.OTHER;
    L18:
        if (r6.containsKey(Integer.valueOf(r2)) == false) goto L25;
        Set<Integer> r9 = this.c.get(Integer.valueOf(r2));
        if (r9 == null) goto L24;
        if (r9.contains(Integer.valueOf(r3)) == false) goto L25;
    L24:
        return FacebookRequestError.Category.LOGIN_RECOVERABLE;
    L8:
        if (r5.containsKey(Integer.valueOf(r2)) == false) goto L15;
        Set<Integer> r10 = this.a.get(Integer.valueOf(r2));
        if (r10 == null) goto L14;
        if (r10.contains(Integer.valueOf(r3)) == false) goto L15;
    L14:
        return FacebookRequestError.Category.OTHER;
    L4:
        return FacebookRequestError.Category.TRANSIENT;
    }

    @Nullable
    public final String d(@Nullable FacebookRequestError.Category r2) {
        if (r2 != null) goto L4;
        int r3 = -1;
    L6:
        if (r3 == 1) goto L15;
        if (r3 == 2) goto L18;
        if (r3 == 3) goto L17;
        return null;
    L17:
        return this.e;
    L18:
        return this.f;
    L15:
        return this.d;
    L4:
        r3 = b.a[r2.ordinal()];
        goto L6
    }
}
