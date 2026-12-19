package com.tradplus.ads.common.util;

import com.tradplus.ads.common.Preconditions;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class Reflection {

    public static class MethodBuilder {
        private Class<?> mClass;
        private final Object mInstance;
        private boolean mIsAccessible;
        private boolean mIsStatic;
        private final String mMethodName;
        private List<Class<?>> mParameterClasses;
        private List<Object> mParameters;

        public MethodBuilder(Object r1, String r2) {
            this.mInstance = r1;
            this.mMethodName = r2;
            this.mParameterClasses = new ArrayList();
            this.mParameters = new ArrayList();
            if (r1 == null) goto L5;
            Class<?> r3 = r1.getClass();
        L6:
            this.mClass = r3;
            return;
        L5:
            r3 = null;
            goto L6
        }

        public <T> MethodBuilder addParam(Class<T> r2, T r3) {
            this.mParameterClasses.add(r2);
            this.mParameters.add(r3);
            return this;
        }

        public Object execute() {
            Class[] r0 = new Class[this.mParameterClasses.size()];
            Class[] r1 = (Class[]) this.mParameterClasses.toArray(r0);
            Method r2 = Reflection.getDeclaredMethodWithTraversal(this.mClass, this.mMethodName, r1);
            if (this.mIsAccessible == false) goto L5;
            r2.setAccessible(true);
        L5:
            Object[] r3 = this.mParameters.toArray();
            if (this.mIsStatic == false) goto L10;
            Object r4 = null;
        L9:
            return r2.invoke(r4, r3);
        L10:
            r4 = this.mInstance;
            goto L9
        }

        public MethodBuilder setAccessible() {
            this.mIsAccessible = true;
            return this;
        }

        public MethodBuilder setStatic(Class<?> r2) {
            this.mIsStatic = true;
            this.mClass = r2;
            return this;
        }
    }

    public Reflection() {
    }

    public static boolean classFound(String r0) {
        Class.forName(r0);     // Catch: ClassNotFoundException -> L5
        return true;
    L5:
        return false;
    }

    public static Method getDeclaredMethodWithTraversal(Class<?> r0, String r1, Class<?>... r2) {
    L2:
        if (r0 == null) goto L7;
        return r0.getDeclaredMethod(r1, r2);
    L5:
        r0 = r0.getSuperclass();
        goto L2
    L7:
        throw new NoSuchMethodException();
    }

    public static <T> T instantiateClassWithConstructor(String r0, Class<? extends T> r1, Class[] r2, Object[] r3) {
        Preconditions.checkNotNull(r0);
        Preconditions.checkNotNull(r1);
        Preconditions.checkNotNull(r2);
        Preconditions.checkNotNull(r3);
        Constructor r4 = Class.forName(r0).asSubclass(r1).getDeclaredConstructor(r2);
        r4.setAccessible(true);
        return (T) r4.newInstance(r3);
    }

    public static <T> T instantiateClassWithEmptyConstructor(String r0, Class<? extends T> r1) {
        Preconditions.checkNotNull(r0);
        Constructor r2 = Class.forName(r0).asSubclass(r1).getDeclaredConstructor(null);
        r2.setAccessible(true);
        return (T) r2.newInstance(new Object[0]);
    }
}
