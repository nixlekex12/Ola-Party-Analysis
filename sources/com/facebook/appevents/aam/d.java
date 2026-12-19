package com.facebook.appevents.aam;

import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class d {

    @NotNull
    public static final a d = null;

    @NotNull
    private static final Set<d> e = null;

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final List<String> c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final void a(JSONObject r13) {
            Iterator<String> r0 = r13.keys();
        L4:
            if (r0.hasNext() == false) goto L15;
            String r1 = r0.next();
            JSONObject r2 = r13.optJSONObject(r1);
            if (r2 == null) goto L4;
            String r4 = r2.optString("k");
            String r3 = r2.optString("v");
            Intrinsics.checkNotNullExpressionValue(r4, "k");
            if (r4.length() != 0) goto L11;
            boolean r5 = true;
        L12:
            if (r5 == true) goto L4;
            Set r6 = d.a();
            Intrinsics.checkNotNullExpressionValue(r1, "key");
            List r7 = h.J0(r4, new String[]{","}, false, 0, 6, null);
            Intrinsics.checkNotNullExpressionValue(r3, "v");
            r6.add(new d(r1, r7, r3, null));
            goto L4
        L11:
            r5 = false;
            goto L12
        }

        @JvmStatic
        @NotNull
        public final Set<String> b() {
            HashSet r0 = new HashSet();
            Iterator r1 = d.a().iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            r0.add(((d) r1.next()).c());
            goto L4
        L6:
            return r0;
        }

        @JvmStatic
        @NotNull
        public final Set<d> c() {
            return new HashSet(d.a());
        }

        @JvmStatic
        public final void d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "rulesFromServer");
            d.a().clear();     // Catch: JSONException -> L5
            a(new JSONObject(r2));     // Catch: JSONException -> L5
            return;
        }
    }

    static {
        d = new a(null);
        e = new CopyOnWriteArraySet();
    }

    private d(String r1, List<String> r2, String r3) {
        this.a = r1;
        this.b = r3;
        this.c = r2;
    }

    public /* synthetic */ d(String r1, List r2, String r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    public static final /* synthetic */ Set a() {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L10;
        return null;
    L10:
        return e;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
        return null;
    }

    @NotNull
    public final List<String> b() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        return new ArrayList(this.c);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @NotNull
    public final String c() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        return this.a;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @NotNull
    public final String d() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        return this.b;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }
}
