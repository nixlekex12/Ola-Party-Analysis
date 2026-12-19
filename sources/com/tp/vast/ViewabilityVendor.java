package com.tp.vast;

import android.text.TextUtils;
import com.tp.adx.sdk.util.InnerLog;
import java.io.Serializable;
import java.net.URL;
import java.security.InvalidParameterException;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ViewabilityVendor implements Serializable {
    public final String a;
    public final URL b;
    public final String c;
    public String d;

    public static class Builder {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;

        public Builder(String r2) {
            this.a = "omid";
            this.c = r2;
        }

        public static /* synthetic */ String a(Builder r0) {
            return r0.a;
        }

        public static /* synthetic */ String b(Builder r0) {
            return r0.c;
        }

        public static /* synthetic */ String c(Builder r0) {
            return r0.b;
        }

        public static /* synthetic */ String d(Builder r0) {
            return r0.d;
        }

        public static /* synthetic */ String e(Builder r0) {
            return r0.e;
        }

        public ViewabilityVendor build() {
            return new ViewabilityVendor(this);
        L4:
            e = move-exception;
            StringBuilder r1 = com.tp.ads.b.a("Warning: ");
            r1.append(e.getLocalizedMessage());
            InnerLog.v(r1.toString());
            return null;
        }

        public Builder withApiFramework(String r1) {
            this.a = r1;
            return this;
        }

        public Builder withVendorKey(String r1) {
            this.b = r1;
            return this;
        }

        public Builder withVerificationNotExecuted(String r1) {
            this.e = r1;
            return this;
        }

        public Builder withVerificationParameters(String r1) {
            this.d = r1;
            return this;
        }
    }

    public ViewabilityVendor(Builder r3) {
        if ("omid".equalsIgnoreCase(Builder.a(r3)) == false) goto L9;
        if (TextUtils.isEmpty(Builder.b(r3)) == true) goto L9;
        this.a = Builder.c(r3);
        this.b = new URL(Builder.b(r3));
        this.c = Builder.d(r3);
        this.d = Builder.e(r3);
        return;
    L9:
        throw new InvalidParameterException("ViewabilityVendor cannot be created.");
    }

    public static Set<ViewabilityVendor> createFromJsonArray(JSONArray r7) {
        HashSet r0 = new HashSet();
        if (r7 == null) goto L11;
        int r1 = 0;
    L6:
        if (r1 >= r7.length()) goto L11;
        JSONObject r2 = r7.optJSONObject(r1);
        Builder r3 = new Builder(r2.optString("javascriptResourceUrl"));
        r3.withApiFramework(r2.optString("apiFramework", "")).withVendorKey(r2.optString("vendorKey", "")).withVerificationParameters(r2.optString("verificationParameters", ""));
        ViewabilityVendor r4 = r3.build();
        if (r4 == null) goto L10;
        r0.add(r4);
    L10:
        r1 = r1 + 1;
    L11:
        return r0;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ViewabilityVendor) == true) goto L8;
        return false;
    L8:
        ViewabilityVendor r5 = (ViewabilityVendor) r4;
        if (Objects.equals(this.a, r5.a) == true) goto L12;
        return false;
    L12:
        if (Objects.equals(this.b, r5.b) == true) goto L15;
        return false;
    L15:
        if (Objects.equals(this.c, r5.c) == true) goto L18;
        return false;
    L18:
        return Objects.equals(this.d, r5.d);
    }

    public URL getJavascriptResourceUrl() {
        return this.b;
    }

    public String getVendorKey() {
        return this.a;
    }

    public String getVerificationNotExecuted() {
        return this.d;
    }

    public String getVerificationParameters() {
        return this.c;
    }

    public int hashCode() {
        String r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = this.b.hashCode();
        int r4 = (r3 + (r2 * 31)) * 31;
        String r5 = this.c;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (r4 + r6) * 31;
        String r8 = this.d;
        if (r8 == null) goto L14;
        r1 = r8.hashCode();
    L14:
        return r7 + r1;
    L9:
        r6 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public String toString() {
        return this.a + "\n" + this.b + "\n" + this.c + "\n";
    }
}
