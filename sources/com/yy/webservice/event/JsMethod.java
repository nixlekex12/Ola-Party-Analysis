package com.yy.webservice.event;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes10.dex */
public class JsMethod {
    private String method;
    private String module;

    /* JADX INFO: renamed from: com.yy.webservice.event.JsMethod$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private String module;

        private Builder(String r1) {
            this.module = r1;
        }

        /* synthetic */ Builder(String r1, AnonymousClass1 r2) {
            this(r1);
        }

        public JsMethod build(String r2) {
            return JsMethod.jsMethod(this.module, r2);
        }
    }

    private JsMethod() {
        this.module = "";
        this.method = "";
    }

    public static JsMethod jsMethod(@NonNull String r1, @NonNull String r2) {
        JsMethod r0 = new JsMethod();
        r0.module = r1;
        r0.method = r2;
        return r0;
    }

    public static Builder newBuilder(String r2) {
        return new Builder(r2, null);
    }

    public boolean equals(Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof JsMethod) == false) goto L15;
        JsMethod r5 = (JsMethod) r4;
        if (this.module.equals(r5.module) == true) goto L10;
    L12:
        return false;
    L10:
        if (this.method.equals(r5.method) == false) goto L12;
        return true;
    L15:
        return super.equals(r4);
    }

    public String getMethod() {
        return this.method;
    }

    public String getModule() {
        return this.module;
    }

    public int hashCode() {
        return ((527 + this.module.hashCode()) * 31) + this.method.hashCode();
    }

    public String toString() {
        return "JsMethod{module='" + this.module + "', method='" + this.method + "'}";
    }
}
