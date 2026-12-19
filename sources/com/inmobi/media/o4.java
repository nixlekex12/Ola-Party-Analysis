package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class o4 {

    @NotNull
    public static final a e = null;
    public boolean a;

    @NotNull
    public String b;
    public boolean c;
    public boolean d;

    public static final class a {
        public a() {
        }

        @NotNull
        public final o4 a(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "json");
            o4 r1 = new o4();
            r1.b = r5;
            JSONObject r2 = new JSONObject(r5);     // Catch: JSONException -> L8
            r1.a = true;     // Catch: JSONException -> L8
            if (r2.has("useCustomClose") == false) goto L6;
            r1.d = true;     // Catch: JSONException -> L8
        L6:
            r1.c = r2.optBoolean("useCustomClose", false);     // Catch: JSONException -> L8
        L9:
            return r1;
        L8:
            a r6 = o4.e;
            goto L9
        }
    }

    static {
        e = new a();
    }

    public o4() {
        this.a = true;
        JSONObject r0 = new JSONObject();
        x3 r1 = w3.a.d();     // Catch: JSONException -> L5
        r0.put("width", r1.c());     // Catch: JSONException -> L5
        r0.put("height", r1.b());     // Catch: JSONException -> L5
        r0.put("useCustomClose", a());     // Catch: JSONException -> L5
        r0.put("isModal", this.a);     // Catch: JSONException -> L5
    L7:
        String r2 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "jsonObject.toString()");
        this.b = r2;
        return;
    L5:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("o4", "TAG");
        Intrinsics.o("Exception in composing ExpandProperties: ", e.getMessage());
        goto L7
    }

    public final boolean a() {
        return this.c;
    }
}
