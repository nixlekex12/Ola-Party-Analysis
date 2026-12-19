package com.yy.hiidostatis.inner.util.hdid;

import android.app.Application;
import android.content.Context;
import android.os.Environment;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.yy.hiidostatis.inner.util.l;
import java.io.File;
import java.io.FilenameFilter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final enum DeviceManagerV2 extends Enum<DeviceManagerV2> {
    private static final /* synthetic */ DeviceManagerV2[] $VALUES = null;
    private static final Object LOCK = null;
    public static final DeviceManagerV2 instance = null;
    private d mDi;

    static {
        DeviceManagerV2 r0 = new DeviceManagerV2("instance", 0);
        instance = r0;
        $VALUES = new DeviceManagerV2[]{r0};
        LOCK = FilenameFilter.class;
    }

    private DeviceManagerV2(String r1, int r2) {
        super(r1, r2);
    }

    public static /* synthetic */ void a(DeviceManagerV2 r0, Context r1, d r2) {
        r0.lambda$saveOuter$0(r1, r2);
    }

    private String d2s(d r5) {
        if (r5.f != null) goto L5;
        r5.f = new JSONObject();
    L5:
        putString(r5.f, "hdid", r5.a);
        putString(r5.f, "type", r5.d);
        putString(r5.f, "imei", r5.b);
        putString(r5.f, "mac", r5.c);
        putString(r5.f, "arid", r5.e);
        putString(r5.f, "key", key(r5.a + r5.b + r5.c));
        putLong(r5.f, "crtTime", r5.g);
        return r5.f.toString();
    }

    private d getInner(Context r3) {
        String r4 = com.yy.hiidostatis.inner.util.d.a(getInnerPath(r3));     // Catch: Throwable -> L6
        if (r4 == null) goto L12;
        return s2d(com.yy.hiidostatis.inner.util.cipher.c.d(r4, "!qazxsw@v2#edcvfr$v2"));
    L12:
        return null;
    L6:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "getInner exception = %s", new Object[]{th});
        return null;
    }

    private String getInnerPath(Context r3) {
        StringBuffer r0 = new StringBuffer();
        r0.append(r3.getFilesDir().getAbsolutePath());     // Catch: Throwable -> L6
        r0.append(File.separator);
        r0.append("hdid_v2");
        String r4 = r0.toString();
        r0.setLength(0);
        return r4;
    L6:
        return "";
    }

    private long getLong(JSONObject r2, String r3, long r4) {
        if (r2 != null) goto L4;
        return r4;
    L4:
        if (r2.has(r3) == false) goto L13;
        return r2.getLong(r3);
    L7:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, e.getMessage(), new Object[0]);
        return r4;
    L13:
        return r4;
    }

    private d getOuter() {
        d r0 = getOuter1();
        if (r0 == null) goto L7;
        int r1 = 5;
    L5:
        r0.h = r1;
        return r0;
    L7:
        r0 = getOuter2();
        if (r0 == null) goto L10;
        r1 = 7;
        goto L5
    L10:
        d r2 = getOuter3();
        if (r2 == null) goto L13;
        r2.h = 8;
    L13:
        return r2;
    }

    private d getOuter1() {
        String r0 = com.yy.hiidostatis.inner.util.d.a(getOuterPath1());     // Catch: Throwable -> L6
        if (r0 == null) goto L12;
        return s2d(com.yy.hiidostatis.inner.util.cipher.c.d(r0, "!qazxsw@v2#edcvfr$v2"));
    L12:
        return null;
    L6:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "getOuter1 exception = %s", new Object[]{th});
        return null;
    }

    private d getOuter2() {
        String r0 = com.yy.hiidostatis.inner.util.d.a(getOuterPath2());     // Catch: Throwable -> L6
        if (r0 == null) goto L12;
        return s2d(com.yy.hiidostatis.inner.util.cipher.c.d(r0, "!qazxsw@v2#edcvfr$v2"));
    L12:
        return null;
    L6:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "getOuter2 exception = %s", new Object[]{th});
        return null;
    }

    private d getOuter3() {
        String r0 = com.yy.hiidostatis.inner.util.d.a(getOuterPath3());     // Catch: Throwable -> L6
        if (r0 == null) goto L12;
        return s2d(com.yy.hiidostatis.inner.util.cipher.c.d(r0, "!qazxsw@v2#edcvfr$v2"));
    L12:
        return null;
    L6:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "getOuter3 exception = %s", new Object[]{th});
        return null;
    }

    private String getSdpm(Context r5) {
        boolean r0 = com.yy.hiidostatis.inner.util.a.a(r5, "android.permission.WRITE_SETTINGS");
        boolean r1 = com.yy.hiidostatis.inner.util.a.a(r5, "android.permission.WRITE_EXTERNAL_STORAGE");
        boolean r6 = com.yy.hiidostatis.inner.util.a.a(r5, "android.permission.READ_EXTERNAL_STORAGE");
        StringBuilder r2 = new StringBuilder();
        int r3 = 0;
        if (r0 == false) goto L5;
        int r4 = 4;
    L6:
        if (r6 == false) goto L8;
        r3 = 2;
    L8:
        r2.append((r4 | r3) | (r1 ? 1 : 0));
        r2.append("");
        return r2.toString();
    L5:
        r4 = 0;
        goto L6
    }

    private d getSetting(Context r3) {
    L10:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "getSetting exception = %s", new Object[]{th});
        return null;
    L3:
        if ((r3 instanceof Application) == true) goto L6;
        r3 = r3.getApplicationContext();     // Catch: Throwable -> L10
    L6:
        String r4 = Settings.System.getString(r3.getContentResolver(), "HdSdkBBAVip");     // Catch: Throwable -> L10
        if (r4 == null) goto L16;
        return s2d(com.yy.hiidostatis.inner.util.cipher.c.d(r4, "#edcvfr$v2"));
    L16:
        return null;
    }

    private String getString(JSONObject r2, String r3) {
        if (r2 != null) goto L4;
    L9:
        return null;
    L4:
        if (r2.has(r3) == false) goto L9;
        return r2.getString(r3);
    L7:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, e.getMessage(), new Object[0]);
        goto L9
    }

    private void handleInner(Context r4, d r5) {
        r5.h = 4;
        saveSetting(r4, r5);
        com.yy.hiidostatis.inner.util.log.c.b(this, "saveSetting", new Object[0]);
        saveOuter(r4, r5);
        com.yy.hiidostatis.inner.util.log.c.b(this, "saveOuter", new Object[0]);
        DeviceManager.instance.syncAll(r4, r5);
    }

    private void handleOuter(Context r2, d r3) {
        saveInner(r2, r3);
        saveSetting(r2, r3);
        DeviceManager.instance.syncAll(r2, r3);
        com.yy.hiidostatis.inner.util.log.c.b(this, "saveInner,saveSetting", new Object[0]);
    }

    private void handleSetting(Context r4, d r5) {
        r5.h = 6;
        saveInner(r4, r5);
        com.yy.hiidostatis.inner.util.log.c.b(this, "saveInner", new Object[0]);
        saveOuter(r4, r5);
        com.yy.hiidostatis.inner.util.log.c.b(this, "saveOuter", new Object[0]);
        DeviceManager.instance.syncAll(r4, r5);
    }

    private d initDevice(Context r6) {
        d r0 = getInner(r6);
        d r1 = getSetting(r6);
        if (r0 != null) goto L5;
    L8:
        if (r1 != null) goto L10;
    L13:
        d r3 = getOuter();
        if (r3 != null) goto L16;
    L19:
        if (r0 == null) goto L22;
        handleInner(r6, r0);
        return r0;
    L22:
        if (r1 == null) goto L25;
        handleSetting(r6, r1);
        return r1;
    L25:
        if (r3 == null) goto L28;
        handleOuter(r6, r3);
        return r3;
    L28:
        com.yy.hiidostatis.inner.util.log.c.b(this, "saveInner,saveOut,saveSetting", new Object[0]);
        d r2 = DeviceManager.instance.getDevice(r6);
        saveInner(r6, r2);
        saveSetting(r6, r2);
        saveOuter(r6, r2);
        return r2;
    L16:
        if (TextUtils.equals(r3.d, "0") == true) goto L19;
        handleOuter(r6, r3);
        return r3;
    L10:
        if (TextUtils.equals(r1.d, "0") == true) goto L13;
        handleSetting(r6, r1);
        return r1;
    L5:
        if (TextUtils.equals(r0.d, "0") == true) goto L8;
        handleInner(r6, r0);
        return r0;
    }

    private String key(String r2) {
        return com.yy.hiidostatis.inner.util.cipher.c.h(r2 + "!qazxsw@v2#edcvfr$v2");
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
        return "";
    }

    private /* synthetic */ void lambda$saveOuter$0(Context r2, d r3) {
        if (com.yy.hiidostatis.inner.util.a.a(r2, "android.permission.WRITE_EXTERNAL_STORAGE") == true) goto L5;
        return;
    L5:
        if (TextUtils.equals(Environment.getExternalStorageState(), "mounted") == false) goto L9;
        saveOuter1(r3);
        saveOuter2(r3);
        saveOuter3(r3);
        return;
    }

    private boolean putLong(JSONObject r1, String r2, long r3) {
        r1.put(r2, r3);     // Catch: JSONException -> L5
        return true;
    L5:
        return false;
    }

    private boolean putString(JSONObject r1, String r2, String r3) {
        r1.put(r2, r3);     // Catch: JSONException -> L5
        return true;
    L5:
        return false;
    }

    private d s2d(String r10) {
        if (r10 != null) goto L18;
        return null;
    L18:
        JSONObject r2 = new JSONObject(r10);     // Catch: JSONException -> L8
    L10:
        if (r2 != null) goto L12;
        return null;
    L12:
        String r3 = getString(r2, "hdid");
        String r4 = getString(r2, "type");
        String r5 = getString(r2, "imei");
        String r6 = getString(r2, "mac");
        if (key(r3 + r5 + r6).equals(getString(r2, "key")) == false) goto L16;
        d r11 = new d();
        r11.f = r2;
        r11.a = r3;
        r11.b = r5;
        r11.c = r6;
        r11.d = r4;
        r11.e = getString(r2, "arid");
        r11.g = getLong(r2, "crtTime", 0);
        return r11;
    L16:
        com.yy.hiidostatis.inner.util.log.c.y(f.class, "verify fail. %s", new Object[]{r10 + ""});
        return null;
    L8:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, e.getMessage(), new Object[0]);
        r2 = null;
        goto L10
    }

    private void saveInner(Context r2, d r3) {
        com.yy.hiidostatis.inner.util.d.b(getInnerPath(r2), com.yy.hiidostatis.inner.util.cipher.c.f(d2s(r3), "!qazxsw@v2#edcvfr$v2"));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "saveInner exception = %s", new Object[]{th});
    }

    private void saveOuter(final Context r3, final d r4) {
        l.d().a(new e(this, r3, r4));
    }

    private void saveOuter1(d r3) {
        com.yy.hiidostatis.inner.util.d.b(getOuterPath1(), com.yy.hiidostatis.inner.util.cipher.c.f(d2s(r3), "!qazxsw@v2#edcvfr$v2"));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "saveOuter1 exception = %s", new Object[]{th});
    }

    private void saveOuter2(d r3) {
        com.yy.hiidostatis.inner.util.d.b(getOuterPath2(), com.yy.hiidostatis.inner.util.cipher.c.f(d2s(r3), "!qazxsw@v2#edcvfr$v2"));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "saveOuter2 exception = %s", new Object[]{th});
    }

    private void saveOuter3(d r3) {
        com.yy.hiidostatis.inner.util.d.b(getOuterPath3(), com.yy.hiidostatis.inner.util.cipher.c.f(d2s(r3), "!qazxsw@v2#edcvfr$v2"));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "saveOuter3 exception = %s", new Object[]{th});
    }

    private void saveSetting(Context r3, d r4) {
        if (com.yy.hiidostatis.inner.util.a.a(r3, "android.permission.WRITE_SETTINGS") == false) goto L15;
    L10:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "saveSetting exception = %s", new Object[]{th});
        return;
    L5:
        if ((r3 instanceof Application) == true) goto L8;
        r3 = r3.getApplicationContext();     // Catch: Throwable -> L10
    L8:
        Settings.System.putString(r3.getContentResolver(), "HdSdkBBAVip", com.yy.hiidostatis.inner.util.cipher.c.f(d2s(r4), "#edcvfr$v2"));     // Catch: Throwable -> L10
        return;
    }

    public static DeviceManagerV2 valueOf(String r1) {
        return (DeviceManagerV2) Enum.valueOf(DeviceManagerV2.class, r1);
    }

    public static DeviceManagerV2[] values() {
        return (DeviceManagerV2[]) $VALUES.clone();
    }

    public d getDevice(Context r7) {
        d r0 = this.mDi;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Object r1 = LOCK;
        monitor-enter(r1);
        d r2 = this.mDi;     // Catch: Throwable -> L15
        if (r2 == null) goto L11;
        monitor-exit(r1);     // Catch: Throwable -> L15
        return r2;
    L11:
        long r3 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L15
        this.mDi = initDevice(r7);     // Catch: Throwable -> L15
        com.yy.hiidostatis.inner.util.log.c.m(this, "initDevice cost time = " + (SystemClock.elapsedRealtime() - r3) + "ms", new Object[0]);     // Catch: Throwable -> L15
        this.mDi.i = getSdpm(r7);     // Catch: Throwable -> L15
        monitor-exit(r1);     // Catch: Throwable -> L15
        return this.mDi;
    L15:
        th = move-exception;
        throw th;
    }

    public String getOuterPath1() {
        return new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "hdid_v2").getAbsolutePath();
    }

    public String getOuterPath2() {
        return new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "hdid_v2").getAbsolutePath();
    }

    public String getOuterPath3() {
        return new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "hdid_v2").getAbsolutePath();
    }
}
