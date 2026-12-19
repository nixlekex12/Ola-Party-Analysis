package com.huawei.agconnect.core.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.huawei.agconnect.core.Service;
import com.huawei.agconnect.core.ServiceDiscovery;
import com.huawei.agconnect.core.ServiceRegistrar;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private final Context a;

    /* JADX INFO: renamed from: com.huawei.agconnect.core.a.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class a implements Serializable, Comparator<Map.Entry<String, Integer>> {
        private a() {
        }

        /* synthetic */ a(AnonymousClass1 r1) {
            this();
        }

        public int a(Map.Entry<String, Integer> r1, Map.Entry<String, Integer> r2) {
            return r1.getValue().intValue() - r2.getValue().intValue();
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(Map.Entry<String, Integer> r1, Map.Entry<String, Integer> r2) {
            return a(r1, r2);
        }
    }

    c(Context r1) {
        this.a = r1;
    }

    private <T extends ServiceRegistrar> T a(String r6) {
        Class<?> r3 = Class.forName(r6);     // Catch: IllegalAccessException -> L9 InstantiationException -> L11 ClassNotFoundException -> L14
        if (ServiceRegistrar.class.isAssignableFrom(r3) == true) goto L8;
        Log.e("ServiceRegistrarParser", r3 + " must extends from ServiceRegistrar.");     // Catch: IllegalAccessException -> L9 InstantiationException -> L11 ClassNotFoundException -> L14
        return null;
    L8:
        return (T) Class.forName(r6).newInstance();
    L14:
        e = move-exception;
        String r7 = "Can not found service class, " + e.getMessage();
    L16:
        Log.e("ServiceRegistrarParser", r7);
        return null;
    L9:
        e = e;
        StringBuilder r4 = new StringBuilder();
    L13:
        r4.append("instantiate service class exception ");
        r4.append(e.getLocalizedMessage());
        r7 = r4.toString();
    L11:
        e = e;
        r4 = new StringBuilder();
        goto L13
    }

    private List<String> b() {
        ArrayList r0 = new ArrayList();
        Bundle r1 = c();
        if (r1 != null) goto L5;
        return r0;
    L5:
        HashMap r2 = new HashMap(10);
        Iterator<String> r3 = r1.keySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L21;
        String r4 = r3.next();
        if ("com.huawei.agconnect.core.ServiceRegistrar".equals(r1.getString(r4)) == false) goto L7;
        String[] r5 = r4.split(":");
        if (r5.length != 2) goto L17;
        r2.put(r5[0], Integer.valueOf(r5[1]));     // Catch: NumberFormatException -> L14
    L14:
        e = move-exception;
        StringBuilder r6 = new StringBuilder();
        r6.append("registrar configuration format error:");
        r4 = e.getMessage();
    L20:
        r6.append(r4);
        Log.e("ServiceRegistrarParser", r6.toString());
        goto L7
    L17:
        if (r5.length == 1) goto L18;
        r6 = new StringBuilder();
        r6.append("registrar configuration error, ");
        goto L20
    L18:
        r2.put(r5[0], 1000);
        goto L7
    L21:
        ArrayList r7 = new ArrayList(r2.entrySet());
        Collections.sort(r7, new a(null));
        Iterator r8 = r7.iterator();
    L23:
        if (r8.hasNext() == false) goto L25;
        r0.add(((Map.Entry) r8.next()).getKey());
        goto L23
    L25:
        return r0;
    }

    private Bundle c() {
        PackageManager r1 = this.a.getPackageManager();
        if (r1 != null) goto L13;
        return null;
    L13:
        ServiceInfo r2 = r1.getServiceInfo(new ComponentName(this.a, ServiceDiscovery.class), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L10
        if (r2 != null) goto L9;
        Log.e("ServiceRegistrarParser", "Can not found ServiceDiscovery service.");     // Catch: PackageManager.NameNotFoundException -> L10
    L12:
        return null;
    L9:
        return r2.metaData;
    L10:
        e = move-exception;
        Log.e("ServiceRegistrarParser", "get ServiceDiscovery exception." + e.getLocalizedMessage());
        goto L12
    }

    public List<Service> a() {
        Log.i("ServiceRegistrarParser", "getServices");
        List<String> r1 = b();
        ArrayList r2 = new ArrayList();
        Iterator<String> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        ServiceRegistrar r4 = a(r3.next());
        if (r4 == null) goto L4;
        r4.initialize(this.a);
        List<Service> r5 = r4.getServices(this.a);
        if (r5 == null) goto L4;
        r2.addAll(r5);
        goto L4
    L10:
        Log.i("ServiceRegistrarParser", "services:" + Integer.valueOf(r2.size()));
        return r2;
    }
}
