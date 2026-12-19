package com.bykv.vk.openvk.preload.a.b.b;

import com.bykv.vk.openvk.preload.a.l;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
final class c extends b {
    private static Class a;
    private final Object b;
    private final Field c;

    c() {
        this.b = b();
        this.c = c();
    }

    private static Object b() {
        Class<?> r1 = Class.forName("sun.misc.Unsafe");     // Catch: Exception -> L5
        a = r1;     // Catch: Exception -> L5
        Field r2 = r1.getDeclaredField("theUnsafe");     // Catch: Exception -> L5
        r2.setAccessible(true);     // Catch: Exception -> L5
        return r2.get(null);
    L8:
        return null;
    }

    private boolean b(AccessibleObject r11) {
        if (this.b != null) goto L5;
    L8:
        return false;
    L5:
        if (this.c == null) goto L8;
        long r4 = ((Long) a.getMethod("objectFieldOffset", new Class[]{Field.class}).invoke(this.b, new Object[]{this.c})).longValue();     // Catch: Exception -> L9
        a.getMethod("putBoolean", new Class[]{Object.class, Long.TYPE, Boolean.TYPE}).invoke(this.b, new Object[]{r11, Long.valueOf(r4), Boolean.TRUE});     // Catch: Exception -> L9
        return true;
    }

    private static Field c() {
        return AccessibleObject.class.getDeclaredField("override");
    L4:
        return null;
    }

    @Override // com.bykv.vk.openvk.preload.a.b.b.b
    public final void a(AccessibleObject r5) {
        if (b(r5) == false) goto L11;
        return;
    L11:
        r5.setAccessible(true);     // Catch: SecurityException -> L7
        return;
    L7:
        e = move-exception;
        throw new l("Gson couldn't modify fields for " + r5 + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
    }
}
