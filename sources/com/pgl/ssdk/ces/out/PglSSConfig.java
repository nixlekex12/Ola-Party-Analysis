package com.pgl.ssdk.ces.out;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class PglSSConfig {
    private String a;
    private final int b;
    private final int c;
    private final int d;
    private Map<String, Object> e;
    private String f;
    private String g;

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.out.PglSSConfig$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private String a;
        private int b;
        private int c;
        private int d;

        public Builder() {
            this.b = -1;
            this.c = 0;
        }

        public PglSSConfig build() {
            if (TextUtils.isEmpty(this.a) == true) goto L13;
            int r3 = this.b;
            if (r3 == 2) goto L8;
            if (r3 == 1) goto L8;
            if (r3 == 0) goto L8;
            return null;
        L8:
            int r4 = this.c;
            if (r4 == 0) goto L12;
            if (r4 == 1) goto L12;
            return null;
        L12:
            return new PglSSConfig(this.a, r3, r4, this.d, null);
        L13:
            return null;
        }

        public Builder setAdsdkVersionCode(int r1) {
            this.d = r1;
            return this;
        }

        public Builder setAppId(String r1) {
            this.a = r1;
            return this;
        }

        public Builder setCollectMode(int r1) {
            this.c = r1;
            return this;
        }

        public Builder setOVRegionType(int r1) {
            this.b = r1;
            return this;
        }
    }

    private PglSSConfig(String r1, int r2, int r3, int r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    /* synthetic */ PglSSConfig(String r1, int r2, int r3, int r4, AnonymousClass1 r5) {
        this(r1, r2, r3, r4);
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getAdSdkVersionCode() {
        return this.d;
    }

    public String getAppId() {
        return this.a;
    }

    public String getCnReportUrl() {
        return this.f;
    }

    public String getCnTokenUrl() {
        return this.g;
    }

    public int getCollectMode() {
        return this.c;
    }

    public Map<String, Object> getCustomInfo() {
        return this.e;
    }

    public int getOVRegionType() {
        return this.b;
    }

    public void setCnReportUrl(String r1) {
        this.f = r1;
    }

    public void setCnTokenUrl(String r1) {
        this.g = r1;
    }

    public void setCustomInfo(Map<String, Object> r1) {
        this.e = r1;
    }
}
