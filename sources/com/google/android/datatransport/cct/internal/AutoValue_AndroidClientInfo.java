package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_AndroidClientInfo extends AndroidClientInfo {
    private final String applicationBuild;
    private final String country;
    private final String device;
    private final String fingerprint;
    private final String hardware;
    private final String locale;
    private final String manufacturer;
    private final String mccMnc;
    private final String model;
    private final String osBuild;
    private final String product;
    private final Integer sdkVersion;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_AndroidClientInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends AndroidClientInfo.Builder {
        private String applicationBuild;
        private String country;
        private String device;
        private String fingerprint;
        private String hardware;
        private String locale;
        private String manufacturer;
        private String mccMnc;
        private String model;
        private String osBuild;
        private String product;
        private Integer sdkVersion;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo build() {
            return new AutoValue_AndroidClientInfo(this.sdkVersion, this.model, this.hardware, this.device, this.product, this.osBuild, this.manufacturer, this.fingerprint, this.locale, this.country, this.mccMnc, this.applicationBuild, null);
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder setApplicationBuild(@Nullable String r1) {
            this.applicationBuild = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder setCountry(@Nullable String r1) {
            this.country = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder setDevice(@Nullable String r1) {
            this.device = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder setFingerprint(@Nullable String r1) {
            this.fingerprint = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder setHardware(@Nullable String r1) {
            this.hardware = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder setLocale(@Nullable String r1) {
            this.locale = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder setManufacturer(@Nullable String r1) {
            this.manufacturer = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder setMccMnc(@Nullable String r1) {
            this.mccMnc = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder setModel(@Nullable String r1) {
            this.model = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder setOsBuild(@Nullable String r1) {
            this.osBuild = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder setProduct(@Nullable String r1) {
            this.product = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder setSdkVersion(@Nullable Integer r1) {
            this.sdkVersion = r1;
            return this;
        }
    }

    private AutoValue_AndroidClientInfo(@Nullable Integer r1, @Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, @Nullable String r12) {
        this.sdkVersion = r1;
        this.model = r2;
        this.hardware = r3;
        this.device = r4;
        this.product = r5;
        this.osBuild = r6;
        this.manufacturer = r7;
        this.fingerprint = r8;
        this.locale = r9;
        this.country = r10;
        this.mccMnc = r11;
        this.applicationBuild = r12;
    }

    /* synthetic */ AutoValue_AndroidClientInfo(Integer r1, String r2, String r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, AnonymousClass1 r13) {
        this(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AndroidClientInfo) == false) goto L93;
        AndroidClientInfo r6 = (AndroidClientInfo) r5;
        Integer r1 = this.sdkVersion;
        if (r1 != null) goto L13;
        if (r6.getSdkVersion() == null) goto L14;
    L91:
        return false;
    L14:
        String r2 = this.model;
        if (r2 != null) goto L20;
        if (r6.getModel() != null) goto L91;
    L21:
        String r3 = this.hardware;
        if (r3 != null) goto L27;
        if (r6.getHardware() != null) goto L91;
    L28:
        String r4 = this.device;
        if (r4 != null) goto L34;
        if (r6.getDevice() != null) goto L91;
    L35:
        String r7 = this.product;
        if (r7 != null) goto L41;
        if (r6.getProduct() != null) goto L91;
    L42:
        String r8 = this.osBuild;
        if (r8 != null) goto L48;
        if (r6.getOsBuild() != null) goto L91;
    L49:
        String r9 = this.manufacturer;
        if (r9 != null) goto L55;
        if (r6.getManufacturer() != null) goto L91;
    L56:
        String r10 = this.fingerprint;
        if (r10 != null) goto L62;
        if (r6.getFingerprint() != null) goto L91;
    L63:
        String r11 = this.locale;
        if (r11 != null) goto L69;
        if (r6.getLocale() != null) goto L91;
    L70:
        String r12 = this.country;
        if (r12 != null) goto L76;
        if (r6.getCountry() != null) goto L91;
    L77:
        String r13 = this.mccMnc;
        if (r13 != null) goto L83;
        if (r6.getMccMnc() != null) goto L91;
    L84:
        String r14 = this.applicationBuild;
        String r15 = r6.getApplicationBuild();
        if (r14 != null) goto L89;
        if (r15 != null) goto L91;
        return true;
    L89:
        if (r14.equals(r15) == false) goto L91;
        return true;
    L83:
        if (r13.equals(r6.getMccMnc()) == false) goto L91;
    L76:
        if (r12.equals(r6.getCountry()) == false) goto L91;
    L69:
        if (r11.equals(r6.getLocale()) == false) goto L91;
    L62:
        if (r10.equals(r6.getFingerprint()) == false) goto L91;
    L55:
        if (r9.equals(r6.getManufacturer()) == false) goto L91;
    L48:
        if (r8.equals(r6.getOsBuild()) == false) goto L91;
    L41:
        if (r7.equals(r6.getProduct()) == false) goto L91;
    L34:
        if (r4.equals(r6.getDevice()) == false) goto L91;
    L27:
        if (r3.equals(r6.getHardware()) == false) goto L91;
    L20:
        if (r2.equals(r6.getModel()) == false) goto L91;
    L13:
        if (r1.equals(r6.getSdkVersion()) == false) goto L91;
    L93:
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getApplicationBuild() {
        return this.applicationBuild;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getCountry() {
        return this.country;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getDevice() {
        return this.device;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getFingerprint() {
        return this.fingerprint;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getHardware() {
        return this.hardware;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getLocale() {
        return this.locale;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getManufacturer() {
        return this.manufacturer;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getMccMnc() {
        return this.mccMnc;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getModel() {
        return this.model;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getOsBuild() {
        return this.osBuild;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getProduct() {
        return this.product;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public Integer getSdkVersion() {
        return this.sdkVersion;
    }

    public int hashCode() {
        Integer r0 = this.sdkVersion;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = (r2 ^ 1000003) * 1000003;
        String r4 = this.model;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 ^ r5) * 1000003;
        String r7 = this.hardware;
        if (r7 != null) goto L13;
        int r8 = 0;
    L14:
        int r9 = (r6 ^ r8) * 1000003;
        String r10 = this.device;
        if (r10 != null) goto L17;
        int r11 = 0;
    L18:
        int r12 = (r9 ^ r11) * 1000003;
        String r13 = this.product;
        if (r13 != null) goto L21;
        int r14 = 0;
    L22:
        int r15 = (r12 ^ r14) * 1000003;
        String r16 = this.osBuild;
        if (r16 != null) goto L25;
        int r17 = 0;
    L26:
        int r18 = (r15 ^ r17) * 1000003;
        String r19 = this.manufacturer;
        if (r19 != null) goto L29;
        int r20 = 0;
    L30:
        int r21 = (r18 ^ r20) * 1000003;
        String r22 = this.fingerprint;
        if (r22 != null) goto L33;
        int r23 = 0;
    L34:
        int r24 = (r21 ^ r23) * 1000003;
        String r25 = this.locale;
        if (r25 != null) goto L37;
        int r26 = 0;
    L38:
        int r27 = (r24 ^ r26) * 1000003;
        String r28 = this.country;
        if (r28 != null) goto L41;
        int r29 = 0;
    L42:
        int r30 = (r27 ^ r29) * 1000003;
        String r31 = this.mccMnc;
        if (r31 != null) goto L45;
        int r32 = 0;
    L46:
        int r33 = (r30 ^ r32) * 1000003;
        String r34 = this.applicationBuild;
        if (r34 == null) goto L51;
        r1 = r34.hashCode();
    L51:
        return r33 ^ r1;
    L45:
        r32 = r31.hashCode();
        goto L46
    L41:
        r29 = r28.hashCode();
        goto L42
    L37:
        r26 = r25.hashCode();
        goto L38
    L33:
        r23 = r22.hashCode();
        goto L34
    L29:
        r20 = r19.hashCode();
        goto L30
    L25:
        r17 = r16.hashCode();
        goto L26
    L21:
        r14 = r13.hashCode();
        goto L22
    L17:
        r11 = r10.hashCode();
        goto L18
    L13:
        r8 = r7.hashCode();
        goto L14
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public String toString() {
        return "AndroidClientInfo{sdkVersion=" + this.sdkVersion + ", model=" + this.model + ", hardware=" + this.hardware + ", device=" + this.device + ", product=" + this.product + ", osBuild=" + this.osBuild + ", manufacturer=" + this.manufacturer + ", fingerprint=" + this.fingerprint + ", locale=" + this.locale + ", country=" + this.country + ", mccMnc=" + this.mccMnc + ", applicationBuild=" + this.applicationBuild + "}";
    }
}
