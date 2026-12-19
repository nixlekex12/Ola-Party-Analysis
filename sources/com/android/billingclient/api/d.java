package com.android.billingclient.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzd
public final class d {
    private final String a;
    private final JSONObject b;
    private final List c;

    @zzd
    public static class a {
        private final String a;
        private final String b;

        @Nullable
        private final String c;

        /* synthetic */ a(JSONObject r2, g1 r3) {
            this.a = r2.optString("productId");
            this.b = r2.optString("productType");
            String r4 = r2.optString("offerToken");
            if (true != r4.isEmpty()) goto L5;
            r4 = null;
        L5:
            this.c = r4;
        }

        @NonNull
        @zzd
        public String a() {
            return this.a;
        }

        @Nullable
        @zzd
        public String b() {
            return this.c;
        }

        @NonNull
        @zzd
        public String c() {
            return this.b;
        }

        public final boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (this.a.equals(r6.a()) == true) goto L11;
        L18:
            return false;
        L11:
            if (this.b.equals(r6.c()) == false) goto L18;
            String r1 = this.c;
            String r7 = r6.b();
            if (r1 == r7) goto L17;
            if (r1 == null) goto L18;
            if (r1.equals(r7) == false) goto L18;
        L17:
            return true;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
        }

        @NonNull
        public final String toString() {
            return String.format("{id: %s, type: %s, offer token: %s}", new Object[]{this.a, this.b, this.c});
        }
    }

    d(String r6) throws JSONException {
        this.a = r6;
        JSONObject r0 = new JSONObject(r6);
        this.b = r0;
        JSONArray r7 = r0.optJSONArray("products");
        ArrayList r1 = new ArrayList();
        if (r7 == null) goto L11;
        int r2 = 0;
    L6:
        if (r2 >= r7.length()) goto L11;
        JSONObject r3 = r7.optJSONObject(r2);
        if (r3 == null) goto L10;
        r1.add(new a(r3, null));
    L10:
        r2 = r2 + 1;
    L11:
        this.c = r1;
    }
}
