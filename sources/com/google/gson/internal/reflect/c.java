package com.google.gson.internal.reflect;

import com.google.gson.JsonIOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
final class c extends b {
    private static Class d;
    private final Object b;
    private final Field c;

    c() {
        this.b = d();
        this.c = c();
    }

    private static Field c() {
        return AccessibleObject.class.getDeclaredField("override");
    L4:
        return null;
    }

    private static Object d() {
        Class<?> r1 = Class.forName("sun.misc.Unsafe");     // Catch: Exception -> L5
        d = r1;     // Catch: Exception -> L5
        Field r2 = r1.getDeclaredField("theUnsafe");     // Catch: Exception -> L5
        r2.setAccessible(true);     // Catch: Exception -> L5
        return r2.get(null);
    L8:
        return null;
    }

    @Override // com.google.gson.internal.reflect.b
    public void b(AccessibleObject r5) {
        if (e(r5) == false) goto L11;
        return;
    L11:
        r5.setAccessible(true);     // Catch: SecurityException -> L7
        return;
    L7:
        e = move-exception;
        throw new JsonIOException("Gson couldn't modify fields for " + r5 + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
    }

    boolean e(AccessibleObject r11) {
        if (this.b != null) goto L5;
    L8:
        return false;
    L5:
        if (this.c == null) goto L8;
        long r4 = ((Long) d.getMethod("objectFieldOffset", new Class[]{Field.class}).invoke(this.b, new Object[]{this.c})).longValue();     // Catch: Exception -> L9
        d.getMethod("putBoolean", new Class[]{Object.class, Long.TYPE, Boolean.TYPE}).invoke(this.b, new Object[]{r11, Long.valueOf(r4), Boolean.TRUE});     // Catch: Exception -> L9
        return true;
    }
}
