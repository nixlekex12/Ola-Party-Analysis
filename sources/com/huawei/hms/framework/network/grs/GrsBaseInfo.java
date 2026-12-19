package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class GrsBaseInfo implements Cloneable {
    private static final String TAG = null;
    private String androidVersion;
    private String appName;
    private String countrySource;
    private String deviceModel;
    private String issueCountry;
    private String regCountry;
    private String romVersion;
    private String serCountry;
    private String uid;
    private String versionName;

    public @interface CountryCodeSource {
        public static final String APP = "APP";
        public static final String LOCALE_INFO = "LOCALE_INFO";
        public static final String NETWORK_COUNTRY = "NETWORK_COUNTRY";
        public static final String SIM_COUNTRY = "SIM_COUNTRY";
        public static final String UNKNOWN = "UNKNOWN";
        public static final String VENDOR_COUNTRY = "VENDOR_COUNTRY";
    }

    static {
        TAG = GrsBaseInfo.class.getSimpleName();
    }

    public GrsBaseInfo() {
    }

    public GrsBaseInfo(Context r2) {
        this.issueCountry = GrsApp.getInstance().getIssueCountryCode(r2);
    }

    private StringBuffer getStringBuffer(StringBuffer r4, boolean r5, Context r6) {
        String r7 = getAndroidVersion();
        if (TextUtils.isEmpty(r7) == false) goto L5;
    L8:
        String r8 = getRomVersion();
        if (TextUtils.isEmpty(r8) == false) goto L11;
    L14:
        String r9 = getDeviceModel();
        if (TextUtils.isEmpty(r9) == false) goto L17;
    L20:
        String r10 = getCountrySource();
        if (TextUtils.isEmpty(r10) == true) goto L27;
        if (TextUtils.isEmpty(r4.toString()) == true) goto L25;
        r4.append(ContainerUtils.FIELD_DELIMITER);
    L25:
        r4.append("country_source");
        r4.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r4.append(r10);
    L27:
        if (TextUtils.isEmpty(r4.toString()) == true) goto L29;
        r4.append(ContainerUtils.FIELD_DELIMITER);
    L29:
        r4.append("package_name");
        r4.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r4.append(r6.getPackageName());
        return r4;
    L17:
        if (TextUtils.isEmpty(r4.toString()) == true) goto L19;
        r4.append(ContainerUtils.FIELD_DELIMITER);
    L19:
        r4.append("device_model");
        r4.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r4.append(r9);
        goto L20
    L11:
        if (TextUtils.isEmpty(r4.toString()) == true) goto L13;
        r4.append(ContainerUtils.FIELD_DELIMITER);
    L13:
        r4.append("rom_version");
        r4.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r4.append(r8);
        goto L14
    L5:
        if (TextUtils.isEmpty(r4.toString()) == true) goto L7;
        r4.append(ContainerUtils.FIELD_DELIMITER);
    L7:
        r4.append("android_version");
        r4.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r4.append(r7);
        goto L8
    }

    private boolean isEqual(String r1, String r2) {
        if (r1 != null) goto L6;
        if (r2 != null) goto L6;
        return true;
    L6:
        if (r1 == null) goto L11;
        if (r2 != null) goto L10;
        return false;
    L10:
        return r1.equals(r2);
    L11:
        return false;
    }

    public GrsBaseInfo clone() {
        return (GrsBaseInfo) super.clone();
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m31clone() {
        return clone();
    }

    public boolean compare(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L35:
        return false;
    L8:
        if (GrsBaseInfo.class != r5.getClass()) goto L35;
        if ((r5 instanceof GrsBaseInfo) == false) goto L35;
        GrsBaseInfo r6 = (GrsBaseInfo) r5;
        if (isEqual(this.serCountry, r6.serCountry) == true) goto L15;
    L33:
        return false;
    L15:
        if (isEqual(this.versionName, r6.versionName) == false) goto L33;
        if (isEqual(this.appName, r6.appName) == false) goto L33;
        if (isEqual(this.uid, r6.uid) == false) goto L33;
        if (isEqual(this.regCountry, r6.regCountry) == false) goto L33;
        if (isEqual(this.issueCountry, r6.issueCountry) == false) goto L33;
        if (isEqual(this.androidVersion, r6.androidVersion) == false) goto L33;
        if (isEqual(this.romVersion, r6.romVersion) == false) goto L33;
        if (isEqual(this.deviceModel, r6.deviceModel) == false) goto L33;
        if (isEqual(this.countrySource, r6.countrySource) == false) goto L33;
        return true;
    }

    public GrsBaseInfo copy() {
        GrsBaseInfo r0 = new GrsBaseInfo();
        r0.setAppName(this.appName);
        r0.setSerCountry(this.serCountry);
        r0.setRegCountry(this.regCountry);
        r0.setIssueCountry(this.issueCountry);
        r0.setCountrySource(this.countrySource);
        r0.setAndroidVersion(this.androidVersion);
        r0.setDeviceModel(this.deviceModel);
        r0.setRomVersion(this.romVersion);
        r0.setUid(this.uid);
        r0.setVersionName(this.versionName);
        return r0;
    }

    public String getAndroidVersion() {
        return this.androidVersion;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getCountrySource() {
        return this.countrySource;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getGrsParasKey(boolean r3, boolean r4, Context r5) {
        StringBuffer r0 = new StringBuffer();
        com.huawei.hms.framework.network.grs.f.b r1 = com.huawei.hms.framework.network.grs.f.b.a(r5.getPackageName(), this);
        if (r1 == null) goto L5;
        com.huawei.hms.framework.network.grs.local.model.a r2 = r1.a();
    L6:
        if (r2 == null) goto L8;
        String r6 = r2.b();
    L9:
        String r7 = getGrsReqParamJoint(r3, r4, r6, r5);
        if (TextUtils.isEmpty(r7) == true) goto L16;
        if (TextUtils.isEmpty(r0.toString()) == true) goto L14;
        r0.append(ContainerUtils.FIELD_DELIMITER);
    L14:
        r0.append(r7);
    L16:
        return r0.toString();
    L8:
        r6 = "";
        goto L9
    L5:
        r2 = null;
        goto L6
    }

    public String getGrsReqParamJoint(boolean r5, boolean r6, String r7, Context r8) {
        StringBuffer r0 = new StringBuffer();
        if ("1.0".equals(r7) == false) goto L6;
        Logger.v(TAG, "1.0 interface has no query param appname");
    L12:
        String r9 = getVersionName();
        if (TextUtils.isEmpty(r9) == false) goto L15;
    L18:
        String r10 = getUid();
        if (TextUtils.isEmpty(r10) == false) goto L21;
    L30:
        String r11 = getRegCountry();
        if (TextUtils.isEmpty(r11) == false) goto L33;
    L38:
        String r12 = getSerCountry();
        if (TextUtils.isEmpty(r12) == false) goto L41;
    L46:
        String r13 = getIssueCountry();
        if (TextUtils.isEmpty(r13) == true) goto L55;
        if (CountryCodeSource.UNKNOWN.equals(r13) == true) goto L55;
        if (TextUtils.isEmpty(r0.toString()) == true) goto L53;
        r0.append(ContainerUtils.FIELD_DELIMITER);
    L53:
        r0.append("issue_country");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r13);
    L55:
        return getStringBuffer(r0, r6, r8).toString();
    L41:
        if (CountryCodeSource.UNKNOWN.equals(r12) == true) goto L46;
        if (TextUtils.isEmpty(r0.toString()) == true) goto L45;
        r0.append(ContainerUtils.FIELD_DELIMITER);
    L45:
        r0.append("ser_country");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r12);
        goto L46
    L33:
        if (CountryCodeSource.UNKNOWN.equals(r11) == true) goto L38;
        if (TextUtils.isEmpty(r0.toString()) == true) goto L37;
        r0.append(ContainerUtils.FIELD_DELIMITER);
    L37:
        r0.append("reg_country");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r11);
        goto L38
    L21:
        if (TextUtils.isEmpty(r0.toString()) == true) goto L23;
        r0.append(ContainerUtils.FIELD_DELIMITER);
    L23:
        r0.append("uid");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        if (r5 == false) goto L27;
        String r14 = com.huawei.hms.framework.network.grs.h.b.b(r10);
    L26:
        r0.append(r14);
        goto L30
    L27:
        if (r6 == false) goto L29;
        r14 = com.huawei.hms.framework.network.grs.h.b.a(r10);
        goto L26
    L29:
        r0.append(r10);
        goto L30
    L15:
        if (TextUtils.isEmpty(r0.toString()) == true) goto L17;
        r0.append(ContainerUtils.FIELD_DELIMITER);
    L17:
        r0.append("app_version");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r9);
        goto L18
    L6:
        if (TextUtils.isEmpty(r7) == true) goto L10;
        r0.append("app_name");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
    L8:
        r0.append(r7);
        goto L12
    L10:
        if (TextUtils.isEmpty(getAppName()) == true) goto L12;
        r0.append("app_name");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r7 = getAppName();
        goto L8
    }

    public String getIssueCountry() {
        return this.issueCountry;
    }

    public String getRegCountry() {
        return this.regCountry;
    }

    public String getRomVersion() {
        return this.romVersion;
    }

    public String getSerCountry() {
        return this.serCountry;
    }

    public String getUid() {
        return this.uid;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public void setAndroidVersion(String r1) {
        this.androidVersion = r1;
    }

    public void setAppName(String r1) {
        this.appName = r1;
    }

    public void setCountrySource(String r1) {
        this.countrySource = r1;
    }

    public void setDeviceModel(String r1) {
        this.deviceModel = r1;
    }

    @Deprecated
    public void setIssueCountry(String r2) {
        if (r2 == null) goto L4;
        String r3 = r2.toUpperCase(Locale.ENGLISH);
    L5:
        this.issueCountry = r3;
        return;
    L4:
        r3 = "";
        goto L5
    }

    public void setRegCountry(String r2) {
        if (r2 == null) goto L4;
        String r3 = r2.toUpperCase(Locale.ENGLISH);
    L5:
        this.regCountry = r3;
        return;
    L4:
        r3 = "";
        goto L5
    }

    public void setRomVersion(String r1) {
        this.romVersion = r1;
    }

    public void setSerCountry(String r2) {
        if (r2 == null) goto L4;
        String r3 = r2.toUpperCase(Locale.ENGLISH);
    L5:
        this.serCountry = r3;
        return;
    L4:
        r3 = "";
        goto L5
    }

    @Deprecated
    public void setUid(String r1) {
        this.uid = r1;
    }

    public void setVersionName(String r1) {
        this.versionName = r1;
    }

    public int uniqueCode() {
        return (this.appName + "#" + this.serCountry + "#" + this.regCountry + "#" + this.issueCountry).hashCode();
    }
}
