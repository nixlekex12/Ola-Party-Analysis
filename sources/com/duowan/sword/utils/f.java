package com.duowan.sword.utils;

import android.util.Log;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class f<Type> {
    private Class<?> a;
    private String b;
    private boolean c;
    private Field d;

    public f(Class<?> r2, String r3) {
        if (r2 == null) goto L10;
        if (r3 == null) goto L10;
        if (r3.length() == 0) goto L10;
        this.a = r2;
        this.b = r3;
        return;
    L10:
        throw new IllegalArgumentException("Both of invoker and fieldName can not be null or nil.");
    }

    private synchronized void c() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.c == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Class<?> r0 = this.a;     // Catch: Throwable -> L16
    L9:
        if (r0 == null) goto L13;
        Field r2 = r0.getDeclaredField(this.b);     // Catch: Exception -> L12 Throwable -> L16
        r2.setAccessible(true);     // Catch: Exception -> L12 Throwable -> L16
        this.d = r2;     // Catch: Exception -> L12 Throwable -> L16
    L12:
        r0 = r0.getSuperclass();     // Catch: Throwable -> L16
    L13:
        this.c = true;     // Catch: Throwable -> L16
        monitor-exit(this);
    }

    public synchronized Type a(Object r2) throws NoSuchFieldException, IllegalAccessException {
        monitor-enter(this);
        Type r3 = b(false, r2);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized Type b(boolean r4, Object r5) throws NoSuchFieldException, IllegalAccessException, IllegalArgumentException {
        monitor-enter(this);
        c();     // Catch: Throwable -> L17
        Field r0 = this.d;     // Catch: Throwable -> L17
        if (r0 != null) goto L21;
        if (r4 == false) goto L11;
        Log.w("ReflectFiled", String.format("Field %s is no exists.", new Object[]{this.b}));     // Catch: Throwable -> L17
        monitor-exit(this);
        return null;
    L11:
        throw new NoSuchFieldException();     // Catch: Throwable -> L17
    L21:
        Type r6 = (Type) r0.get(r5);
        monitor-exit(this);
        return r6;
    L16:
        throw new IllegalArgumentException("unable to cast object");     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }
}
