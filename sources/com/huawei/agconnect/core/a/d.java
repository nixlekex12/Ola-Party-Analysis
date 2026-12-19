package com.huawei.agconnect.core.a;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.core.Service;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static Map<Class<?>, Service> a;
    private static Map<Class<?>, Object> b;
    private Map<Class<?>, Service> c;
    private Map<Class<?>, Object> d;

    static {
        a = new HashMap();
        b = new HashMap();
    }

    d(List<Service> r2, Context r3) {
        this.c = new HashMap();
        this.d = new HashMap();
        a(r2, r3);
    }

    private Object a(AGConnectInstance r9, Service r10) {
        if (r10.getInstance() != null) goto L5;
        Class<?> r11 = r10.getType();
        if (r11 != null) goto L28;
        return null;
    L28:
        Constructor r4 = a(r11, new Class[]{Context.class, AGConnectInstance.class});     // Catch: IllegalAccessException -> L20 InvocationTargetException -> L22 InstantiationException -> L24
        if (r4 != null) goto L13;
        Constructor r3 = a(r11, new Class[]{Context.class});     // Catch: IllegalAccessException -> L20 InvocationTargetException -> L22 InstantiationException -> L24
        if (r3 == null) goto L19;
        return r3.newInstance(new Object[]{r9.getContext()});
    L19:
        return r11.newInstance();
    L13:
        return r4.newInstance(new Object[]{r9.getContext(), r9});
    L20:
        e = e;
        StringBuilder r12 = new StringBuilder();
    L26:
        r12.append("Instantiate service exception ");
        r12.append(e.getLocalizedMessage());
        Log.e("ServiceRepository", r12.toString());
        return null;
    L24:
        e = e;
        r12 = new StringBuilder();
    L22:
        e = e;
        r12 = new StringBuilder();
        goto L26
    L5:
        return r10.getInstance();
    }

    private static Constructor a(Class r8, Class... r9) {
        Constructor<?>[] r10 = r8.getDeclaredConstructors();
        int r0 = r10.length;
        int r2 = 0;
        boolean r3 = false;
    L3:
        if (r2 >= r0) goto L17;
        Constructor<?> r4 = r10[r2];
        Class<?>[] r5 = r4.getParameterTypes();
        if (r5.length != r9.length) goto L16;
        int r6 = 0;
    L8:
        if (r6 >= r9.length) goto L14;
        if (r5[r6] != r9[r6]) goto L12;
        r3 = true;
    L13:
        r6 = r6 + 1;
        goto L8
    L12:
        r3 = false;
        goto L13
    L14:
        if (r3 == false) goto L16;
        return r4;
    L16:
        r2 = r2 + 1;
        goto L3
    L17:
        return null;
    }

    private void a(String r3, Exception r4) {
        Log.e("ServiceRepository", "Instantiate shared service " + r3 + r4.getLocalizedMessage());
        StringBuilder r5 = new StringBuilder();
        r5.append("cause message:");
        if (r4.getCause() == null) goto L5;
        String r6 = r4.getCause().getMessage();
    L6:
        r5.append(r6);
        Log.e("ServiceRepository", r5.toString());
        return;
    L5:
        r6 = "";
        goto L6
    }

    public <T> T a(AGConnectInstance r3, Class<?> r4) {
        Service r0 = this.c.get(r4);
        if (r0 != null) goto L8;
        r0 = a.get(r4);
        if (r0 == null) goto L8;
        return (T) b.get(r4);
    L8:
        if (r0 != null) goto L12;
        return null;
    L12:
        if (r0.isSingleton() == false) goto L16;
        T r1 = (T) this.d.get(r4);
        if (r1 == null) goto L16;
        return r1;
    L16:
        T r5 = (T) a(r3, r0);
        if (r5 != null) goto L19;
    L21:
        return r5;
    L19:
        if (r0.isSingleton() == false) goto L21;
        this.d.put(r4, r5);
        goto L21
    }

    public void a(List<Service> r7, Context r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        Iterator<Service> r9 = r7.iterator();
    L6:
        if (r9.hasNext() == false) goto L33;
        Service r0 = r9.next();
        if (r0.isSharedInstance() == true) goto L10;
        Map<Class<?>, Service> r1 = this.c;
    L13:
        r1.put(r0.getInterface(), r0);
    L15:
        if (r0.isAutoCreated() == false) goto L6;
        if (r0.getType() == null) goto L6;
        if (b.containsKey(r0.getInterface()) == true) goto L6;
        Constructor r2 = a(r0.getType(), new Class[]{Context.class});     // Catch: InvocationTargetException -> L26 InstantiationException -> L28 IllegalAccessException -> L30
    L21:
        if (r2 == null) goto L23;
        Object r3 = r2.newInstance(new Object[]{r8});     // Catch: InvocationTargetException -> L26 InstantiationException -> L28 IllegalAccessException -> L30
    L24:
        b.put(r0.getInterface(), r3);     // Catch: InvocationTargetException -> L26 InstantiationException -> L28 IllegalAccessException -> L30
        goto L6
    L23:
        r3 = r0.getType().newInstance();     // Catch: InvocationTargetException -> L26 InstantiationException -> L28 IllegalAccessException -> L30
    L30:
        e = e;
        String r4 = "AccessException";
    L32:
        a(r4, e);
    L28:
        e = e;
        r4 = "InstantiationException";
    L26:
        e = e;
        r4 = "TargetException";
        goto L32
    L10:
        if (a.containsKey(r0.getInterface()) == true) goto L15;
        r1 = a;
        goto L13
    }
}
