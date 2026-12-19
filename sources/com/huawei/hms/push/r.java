package com.huawei.hms.push;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.huawei.hms.support.log.HMSLog;
import java.lang.reflect.Field;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class r {
    public static int a(Context r2, String r3) {
        ApplicationInfo r4 = r2.getPackageManager().getApplicationInfo(r2.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L8
        if (r4 == null) goto L13;
        Bundle r5 = r4.metaData;     // Catch: PackageManager.NameNotFoundException -> L8
        if (r5 == null) goto L14;
        return r5.getInt(r3);
    L14:
        return 0;
    L13:
        return 0;
    L8:
        HMSLog.w("ResourceLoader", "load meta data resource failed.");
        return 0;
    }

    public static int a(Context r4, String r5, String r6) {
        int r2 = r4.getResources().getIdentifier(r6, r5, r4.getPackageName());     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        if (r2 != 0) goto L14;
        StringBuilder r3 = new StringBuilder();     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        r3.append(r4.getPackageName());     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        r3.append(".R$");     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        r3.append(r5);     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        Field r7 = Class.forName(r3.toString()).getField(r6);     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        r2 = Integer.parseInt(r7.get(r7.getName()).toString());     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        if (r2 != 0) goto L14;
        StringBuilder r8 = new StringBuilder();     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        r8.append("Error-resourceType=");     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        r8.append(r5);     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        r8.append("--resourceName=");     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        r8.append(r6);     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        r8.append("--resourceId =");     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        r8.append(r2);     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
        HMSLog.i("ResourceLoader", r8.toString());     // Catch: IllegalArgumentException -> L15 IllegalAccessException -> L17 NumberFormatException -> L19 NoSuchFieldException -> L21 ClassNotFoundException -> L23
    L14:
        return r2;
    L23:
        e = e;
        StringBuilder r9 = new StringBuilder();
        String r10 = "!!!! ResourceLoader: ClassNotFoundException-resourceType=";
    L25:
        r9.append(r10);
        r9.append(r5);
        r9.append("--resourceName=");
        r9.append(r6);
        HMSLog.e("ResourceLoader", r9.toString(), e);
        return 0;
    L17:
        e = e;
        r9 = new StringBuilder();
        r10 = "!!!! ResourceLoader: IllegalAccessException-resourceType=";
    L21:
        e = e;
        r9 = new StringBuilder();
        r10 = "!!!! ResourceLoader: NoSuchFieldException-resourceType=";
    L19:
        e = e;
        r9 = new StringBuilder();
        r10 = "!!!! ResourceLoader: NumberFormatException-resourceType=";
    L15:
        e = e;
        r9 = new StringBuilder();
        r10 = "!!!! ResourceLoader: IllegalArgumentException-resourceType=";
        goto L25
    }
}
