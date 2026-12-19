package com.apm.insight;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.l.l;
import com.apm.insight.l.v;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class h {
    protected static MonitorCrash b;
    protected static volatile ConcurrentHashMap<String, h> c;
    protected MonitorCrash a;

    static {
        c = new ConcurrentHashMap();
    }

    private h(MonitorCrash r1) {
        this.a = r1;
        com.apm.insight.entity.b.a(this);
        com.apm.insight.j.b.d();
        com.apm.insight.k.k.e();
    }

    static h a(String r1) {
        return c.get(r1);
    }

    public static Object a() {
        return b;
    }

    static /* synthetic */ JSONObject a(h r0) {
        return r0.e();
    }

    static void a(Context r3, final MonitorCrash r4) {
        b = r4;
        final h r0 = new h(r4);
        final com.apm.insight.runtime.d r1 = i.a();
        Npth.init(r3, new AnonymousClass1(r0, r4, r1));
    }

    static void a(MonitorCrash r2) {
        h r0 = new h(r2);
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.mConfig == null) goto L9;
        c.put(r2.mConfig.mAid, r0);
        return;
    }

    @Nullable
    private JSONObject b(CrashType r3) {
        AttachUserData r0 = this.a.mCustomData;
        if (r0 == null) goto L9;
        Map<? extends String, ? extends String> r4 = r0.getUserData(r3);
        if (r4 != null) goto L8;
        return null;
    L8:
        return new JSONObject(r4);
    L9:
        return null;
    }

    @NonNull
    private JSONObject c(CrashType r2) {
        return new JSONObject(this.a.mTagMap);
    }

    @Nullable
    private JSONObject e() {
        JSONObject r0 = new JSONObject();
        if (this.a.mConfig.mPackageName != null) goto L16;
        Context r1 = i.g();     // Catch: Throwable -> L14
        PackageInfo r2 = r1.getPackageManager().getPackageInfo(r1.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Throwable -> L14
        if (r2 == null) goto L16;
        MonitorCrash.Config r3 = this.a.mConfig;     // Catch: Throwable -> L14
        if (r3.mVersionInt != (-1)) goto L11;
        r3.mVersionInt = r2.versionCode;     // Catch: Throwable -> L14
    L11:
        if (r3.mVersionStr != null) goto L16;
        r3.mVersionStr = r2.versionName;     // Catch: Throwable -> L14
    L16:
        if (TextUtils.isEmpty(this.a.mConfig.mDeviceId) == false) goto L18;
    L19:
        this.a.mConfig.mDeviceId = i.c().a();
    L27:
        r0.put("aid", String.valueOf(this.a.mConfig.mAid));     // Catch: JSONException -> L26
        r0.put("update_version_code", this.a.mConfig.mVersionInt);     // Catch: JSONException -> L26
        r0.put("version_code", this.a.mConfig.mVersionInt);     // Catch: JSONException -> L26
        r0.put("app_version", this.a.mConfig.mVersionStr);     // Catch: JSONException -> L26
        r0.put("channel", this.a.mConfig.mChannel);     // Catch: JSONException -> L26
        r0.put("package", l.a(this.a.mConfig.mPackageName));     // Catch: JSONException -> L26
        r0.put("device_id", this.a.mConfig.mDeviceId);     // Catch: JSONException -> L26
        r0.put("user_id", this.a.mConfig.mUID);     // Catch: JSONException -> L26
        r0.put("ssid", this.a.mConfig.mSSID);     // Catch: JSONException -> L26
        r0.put("os", "Android");     // Catch: JSONException -> L26
        r0.put("so_list", l.a(this.a.mConfig.mSoList));     // Catch: JSONException -> L26
        r0.put("thread_list", l.a(this.a.mConfig.mThreadList));     // Catch: JSONException -> L26
        if (d() == false) goto L23;
        int r4 = 1;
    L24:
        r0.put("single_upload", r4);     // Catch: JSONException -> L26
        goto L25
    L23:
        r4 = 0;
    L25:
        return r0;
    L18:
        if ("0".equals(this.a.mConfig.mDeviceId) == false) goto L27;
        goto L19
    }

    @Nullable
    public JSONArray a(StackTraceElement[] r2, Throwable r3) {
        return a(r2, r3, null);
    }

    @Nullable
    public JSONArray a(StackTraceElement[] r7, Throwable r8, String r9) {
        String[] r0 = this.a.mConfig.mPackageName;
        if (r0 == null) goto L5;
        if (r8 == null) goto L22;
        if (r7 == null) goto L27;
        JSONArray r10 = v.a(r7, r0);
        if (r9 != null) goto L12;
    L21:
        return r10;
    L12:
        if (this.a.mConfig.mThreadList == null) goto L21;
        if (l.a(r10) == false) goto L21;
        String[] r1 = this.a.mConfig.mThreadList;
        int r2 = r1.length;
        int r3 = 0;
    L16:
        if (r3 >= r2) goto L21;
        if (TextUtils.equals(r1[r3], r9) == false) goto L20;
        r10.put(new v.a(0, r7.length).a());
    L20:
        r3 = r3 + 1;
        goto L16
    L27:
        return null;
    L22:
        return null;
    L5:
        return new JSONArray().put(new v.a(0, r7.length).a());
    }

    public JSONArray a(String[] r4) {
        if (this.a.config().mPackageName != null) goto L7;
        return new JSONArray().put(new v.a(0, r4.length).a());
    L7:
        return v.a(r4, this.a.mConfig.mPackageName);
    }

    public JSONObject a(CrashType r2) {
        return a(r2, null);
    }

    public JSONObject a(CrashType r4, JSONArray r5) {
        JSONObject r0 = new JSONObject();
        r0.put("header", e());     // Catch: Throwable -> L8
        if (r4 == null) goto L6;
        r0.put("custom", b(r4));     // Catch: Throwable -> L8
        r0.put("filters", c(r4));     // Catch: Throwable -> L8
    L6:
        r0.put("line_num", r5);     // Catch: Throwable -> L8
    L7:
        return r0;
    }

    public boolean a(Object r2) {
        if (this.a != r2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean a(String r3, String r4) {
        if (this.a.config().mPackageName != null) goto L7;
        return true;
    L7:
        return com.apm.insight.entity.b.a(r3, l.a(this.a.mConfig.mSoList), r4, l.a(this.a.mConfig.mThreadList));
    }

    public String b() {
        return this.a.mConfig.mAid;
    }

    public JSONObject c() {
        return e();
    }

    public boolean d() {
        return false;
    }
}
