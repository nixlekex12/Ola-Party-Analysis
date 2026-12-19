package com.apm.insight.runtime;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.ICommonParams;
import com.apm.insight.l.v;
import java.util.HashMap;
import java.util.Map;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private Context a;
    private ICommonParams b;
    private ICommonParams c;

    public d(@NonNull Context r2, @NonNull ICommonParams r3) {
        this(r2, r3, null);
    }

    public d(@NonNull Context r1, @NonNull ICommonParams r2, d r3) {
        this.a = r1;
        this.b = r2;
        if (r3 != null) goto L5;
        ICommonParams r4 = null;
    L6:
        this.c = r4;
        return;
    L5:
        r4 = r3.b;
        goto L6
    }

    @Nullable
    public static String a(Map<String, Object> r0, String r1) {
        if (r0 == null) goto L7;
        Object r2 = r0.get(r1);
        if (r2 != null) goto L6;
        return null;
    L6:
        return String.valueOf(r2);
    L7:
        return null;
    }

    public static boolean a(Map<String, Object> r1) {
        if (r1 != null) goto L4;
    L15:
        return true;
    L4:
        if (r1.isEmpty() == true) goto L15;
        if (r1.containsKey("app_version") == true) goto L10;
        if (r1.containsKey("version_name") == false) goto L15;
    L10:
        if (r1.containsKey("version_code") == false) goto L15;
        if (r1.containsKey("update_version_code") == false) goto L15;
        return false;
    }

    public Map<String, Object> a() {
        Map<String, Object> r0 = b();
        if (a(r0, "aid") != null) goto L5;
        r0.put("aid", 4444);
    L5:
        return r0;
    }

    @NonNull
    public Map<String, Object> b() {
        Object r3 = null;
        ICommonParams r4 = this.c;     // Catch: Throwable -> L11
        if (r4 == null) goto L6;
        Map<String, Object> r5 = r4.getCommonParams();     // Catch: Throwable -> L11
    L41:
        r5.putAll(this.b.getCommonParams());     // Catch: Throwable -> L9
        Throwable r6 = null;
    L14:
        if (r5 != null) goto L21;
        r5 = new HashMap(4);
        if (r6 == null) goto L21;
        r5.put("err_info", v.a(r6));     // Catch: Throwable -> L19
    L21:
        if (a(r5) == false) goto L46;
        PackageInfo r7 = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Throwable -> L31
        r5.put("version_name", r7.versionName);     // Catch: Throwable -> L31
        r5.put("version_code", Integer.valueOf(r7.versionCode));     // Catch: Throwable -> L31
        if (r5.get("update_version_code") != null) goto L39;
        Bundle r8 = r7.applicationInfo.metaData;     // Catch: Throwable -> L31
        if (r8 == null) goto L27;
        r3 = r8.get("UPDATE_VERSION_CODE");     // Catch: Throwable -> L31
    L27:
        if (r3 != null) goto L29;
        r3 = r5.get("version_code");     // Catch: Throwable -> L31
    L29:
        r5.put("update_version_code", r3);     // Catch: Throwable -> L31
    L39:
        return r5;
    L31:
        r5.put("version_name", com.apm.insight.l.a.d(this.a));
        r5.put("version_code", Integer.valueOf(com.apm.insight.l.a.e(this.a)));
        if (r5.get("update_version_code") != null) goto L39;
        r5.put("update_version_code", r5.get("version_code"));
        goto L39
    L46:
        String r0 = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), TJ.FLAG_FORCESSE3).versionName;     // Catch: Throwable -> L40
        String r1 = (String) Class.forName(this.a.getPackageName() + ".BuildConfig").getDeclaredField("VERSION_NAME").get(null);     // Catch: Throwable -> L40
        if (r0 == null) goto L39;
        if (r0.equals(r1) == true) goto L39;
        r5.put("manifest_version", r0);     // Catch: Throwable -> L40
    L9:
        th = move-exception;
        Map<String, Object> r9 = r5;
        th = th;
    L13:
        Map<String, Object> r10 = r9;
        r6 = th;
        r5 = r10;
        goto L14
    L6:
        r5 = new HashMap();     // Catch: Throwable -> L11
    L11:
        th = th;
        r9 = null;
        goto L13
    }

    @NonNull
    public ICommonParams c() {
        return this.b;
    }

    public String d() {
        return this.b.getDeviceId();
    L4:
        return "";
    }

    public String e() {
        return String.valueOf(this.b.getCommonParams().get("aid"));
    L4:
        return "4444";
    }

    public long f() {
        return this.b.getUserId();
    L4:
        return 0;
    }
}
