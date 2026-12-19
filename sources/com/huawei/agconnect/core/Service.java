package com.huawei.agconnect.core;

import com.huawei.agconnect.annotation.AutoCreated;
import com.huawei.agconnect.annotation.SharedInstance;
import com.huawei.agconnect.annotation.Singleton;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes4.dex */
public class Service {
    private final Class<?> a;
    private final Class<?> b;
    private final Object c;
    private boolean d;
    private boolean e;
    private boolean f;

    /* JADX INFO: renamed from: com.huawei.agconnect.core.Service$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        Class<?> a;
        Class<?> b;
        Object c;
        private boolean d;
        private boolean e;
        private boolean f;

        public Builder() {
        }

        public Service build() {
            Class<?> r0 = this.a;
            if (r0 == null) goto L21;
            Class<?> r1 = this.b;
            AnonymousClass1 r2 = null;
            if (r1 != null) goto L7;
            Object r3 = this.c;
            if (r3 == null) goto L19;
            Service r4 = new Service(r0, r3, r2);
            Service.a(r4, this.d);
            return r4;
        L19:
            throw new IllegalArgumentException("the clazz or object parameter must set one");
        L7:
            if (r1.isInterface() == true) goto L13;
            if (Modifier.isPublic(this.b.getModifiers()) == false) goto L13;
            Service r5 = new Service(this.a, this.b, r2);
            Service.a(r5, this.d);
            Service.b(r5, this.e);
            Service.c(r5, this.f);
            return r5;
        L13:
            throw new IllegalArgumentException("the clazz parameter cant be interface type or not public");
        L21:
            throw new IllegalArgumentException("the interface parameter cannot be NULL");
        }

        public Builder isAutoCreated(boolean r1) {
            this.f = r1;
            return this;
        }

        public Builder isSharedInstance(boolean r1) {
            this.e = r1;
            return this;
        }

        public Builder isSingleton(boolean r1) {
            this.d = r1;
            return this;
        }

        public Builder setClass(Class<?> r1) {
            this.b = r1;
            return this;
        }

        public Builder setInterface(Class<?> r1) {
            this.a = r1;
            return this;
        }

        public Builder setObject(Object r1) {
            this.c = r1;
            return this;
        }
    }

    private Service(Class<?> r1, Class<?> r2) {
        this.a = r1;
        this.b = r2;
    }

    /* synthetic */ Service(Class r1, Class r2, AnonymousClass1 r3) {
        this(r1, r2);
    }

    private Service(Class<?> r1, Object r2) {
        this.a = r1;
        this.c = r2;
    }

    /* synthetic */ Service(Class r1, Object r2, AnonymousClass1 r3) {
        this(r1, r2);
    }

    static /* synthetic */ boolean a(Service r0, boolean r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ boolean b(Service r0, boolean r1) {
        r0.e = r1;
        return r1;
    }

    public static Builder builder(Class<?> r2) {
        return new Builder().setInterface(r2).setClass(r2).isSingleton(r2.isAnnotationPresent(Singleton.class)).isSharedInstance(r2.isAnnotationPresent(SharedInstance.class)).isAutoCreated(r2.isAnnotationPresent(AutoCreated.class));
    }

    public static Builder builder(Class<?> r1, Class<?> r2) {
        return new Builder().setInterface(r1).setClass(r2).isSingleton(r2.isAnnotationPresent(Singleton.class)).isSharedInstance(r2.isAnnotationPresent(SharedInstance.class)).isAutoCreated(r2.isAnnotationPresent(AutoCreated.class));
    }

    public static Builder builder(Class<?> r1, Object r2) {
        return new Builder().setInterface(r1).setObject(r2).isSingleton(true).isSharedInstance(r1.isAnnotationPresent(SharedInstance.class)).isAutoCreated(r1.isAnnotationPresent(AutoCreated.class));
    }

    static /* synthetic */ boolean c(Service r0, boolean r1) {
        r0.f = r1;
        return r1;
    }

    public Object getInstance() {
        return this.c;
    }

    public Class<?> getInterface() {
        return this.a;
    }

    public Class<?> getType() {
        return this.b;
    }

    public boolean isAutoCreated() {
        return this.f;
    }

    public boolean isSharedInstance() {
        return this.e;
    }

    public boolean isSingleton() {
        return this.d;
    }
}
