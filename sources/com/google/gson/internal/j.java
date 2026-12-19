package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {

    class a extends j {
        final /* synthetic */ Method a;
        final /* synthetic */ Object b;

        a(Method r1, Object r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.google.gson.internal.j
        public <T> T c(Class<T> r5) throws Exception {
            j.a(r5);
            return (T) this.a.invoke(this.b, new Object[]{r5});
        }
    }

    class b extends j {
        final /* synthetic */ Method a;
        final /* synthetic */ int b;

        b(Method r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.google.gson.internal.j
        public <T> T c(Class<T> r4) throws Exception {
            j.a(r4);
            return (T) this.a.invoke(null, new Object[]{r4, Integer.valueOf(this.b)});
        }
    }

    class c extends j {
        final /* synthetic */ Method a;

        c(Method r1) {
            this.a = r1;
        }

        @Override // com.google.gson.internal.j
        public <T> T c(Class<T> r4) throws Exception {
            j.a(r4);
            return (T) this.a.invoke(null, new Object[]{r4, Object.class});
        }
    }

    class d extends j {
        d() {
        }

        @Override // com.google.gson.internal.j
        public <T> T c(Class<T> r4) {
            throw new UnsupportedOperationException("Cannot allocate " + r4);
        }
    }

    public j() {
    }

    static void a(Class<?> r3) {
        int r0 = r3.getModifiers();
        if (Modifier.isInterface(r0) == true) goto L10;
        if (Modifier.isAbstract(r0) == true) goto L8;
        return;
    L8:
        throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + r3.getName());
    L10:
        throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + r3.getName());
    }

    public static j b() {
        Class<?> r4 = Class.forName("sun.misc.Unsafe");     // Catch: Exception -> L5
        Field r5 = r4.getDeclaredField("theUnsafe");     // Catch: Exception -> L5
        r5.setAccessible(true);     // Catch: Exception -> L5
        return new a(r4.getMethod("allocateInstance", new Class[]{Class.class}), r5.get(null));
    L14:
        Method r6 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", new Class[]{Class.class});     // Catch: Exception -> L8
        r6.setAccessible(true);     // Catch: Exception -> L8
        int r1 = ((Integer) r6.invoke(null, new Object[]{Object.class})).intValue();     // Catch: Exception -> L8
        Method r7 = ObjectStreamClass.class.getDeclaredMethod("newInstance", new Class[]{Class.class, Integer.TYPE});     // Catch: Exception -> L8
        r7.setAccessible(true);     // Catch: Exception -> L8
        return new b(r7, r1);
    L8:
        Method r0 = ObjectInputStream.class.getDeclaredMethod("newInstance", new Class[]{Class.class, Class.class});     // Catch: Exception -> L10
        r0.setAccessible(true);     // Catch: Exception -> L10
        return new c(r0);
    L11:
        return new d();
    }

    public abstract <T> T c(Class<T> r1) throws Exception;
}
