package com.google.android.play.core.splitinstall.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbk {
    public static zzbi zza(Object r1, String r2, Class r3) {
        return new zzbi(r1, zzh(r1, r2), r3);
    }

    public static zzbj zzb(Object r1, String r2, Class r3) {
        return new zzbj(r1, zzh(r1, r2), r3);
    }

    public static Object zzc(Class r4) {
        Constructor r2 = r4.getDeclaredConstructor(new Class[0]);     // Catch: Exception -> L8
        if (r2.isAccessible() == true) goto L6;
        r2.setAccessible(true);     // Catch: Exception -> L8
    L6:
        return r2.newInstance(new Object[0]);
    L8:
        e = move-exception;
        throw new zzbl(String.format("Failed to invoke default constructor on class %s", new Object[]{r4.getName()}), e);
    }

    public static Object zzd(Object r3, String r4, Class r5, Class r6, Object r7) {
        return r5.cast(zzi(r3.getClass(), r4, new Class[]{r6}).invoke(r3, new Object[]{r7}));
    L5:
        e = move-exception;
        throw new zzbl(String.format("Failed to invoke method %s on an object of type %s", new Object[]{r4, r3.getClass()}), e);
    }

    public static Object zze(Object r3, String r4, Class r5, Class r6, Object r7, Class r8, Object r9, Class r10, Object r11) {
        return r5.cast(zzi(r3.getClass(), r4, new Class[]{r6, r8, r10}).invoke(r3, new Object[]{r7, r9, r11}));
    L5:
        e = move-exception;
        throw new zzbl(String.format("Failed to invoke method %s on an object of type %s", new Object[]{r4, r3.getClass()}), e);
    }

    public static Object zzf(Class r4, String r5, Class r6, Class r7, Object r8) {
        return r6.cast(zzi(r4, "isDexOptNeeded", new Class[]{r7}).invoke(null, new Object[]{r8}));
    L5:
        e = move-exception;
        throw new zzbl(String.format("Failed to invoke static method %s on type %s", new Object[]{"isDexOptNeeded", r4}), e);
    }

    public static Object zzg(Class r4, String r5, Class r6, Class r7, Object r8, Class r9, Object r10) {
        return r6.cast(zzi(r4, "optimizedPathFor", new Class[]{r7, r9}).invoke(null, new Object[]{r8, r10}));
    L5:
        e = move-exception;
        throw new zzbl(String.format("Failed to invoke static method %s on type %s", new Object[]{"optimizedPathFor", r4}), e);
    }

    private static Field zzh(Object r4, String r5) {
        Class<?> r0 = r4.getClass();
    L4:
        if (r0 == null) goto L11;
        Field r2 = r0.getDeclaredField(r5);     // Catch: NoSuchFieldException -> L9
        if (r2.isAccessible() == true) goto L8;
        r2.setAccessible(true);     // Catch: NoSuchFieldException -> L9
    L8:
        return r2;
    L9:
        r0 = r0.getSuperclass();
        goto L4
    L11:
        throw new zzbl(String.format("Failed to find a field named %s on an object of instance %s", new Object[]{r5, r4.getClass().getName()}));
    }

    private static Method zzi(Class r4, String r5, Class... r6) {
        Class r0 = r4;
    L4:
        if (r0 == null) goto L11;
        Method r2 = r0.getDeclaredMethod(r5, r6);     // Catch: NoSuchMethodException -> L9
        if (r2.isAccessible() == true) goto L8;
        r2.setAccessible(true);     // Catch: NoSuchMethodException -> L9
    L8:
        return r2;
    L9:
        r0 = r0.getSuperclass();
        goto L4
    L11:
        throw new zzbl(String.format("Could not find a method named %s with parameters %s in type %s", new Object[]{r5, Arrays.asList(r6), r4}));
    }
}
