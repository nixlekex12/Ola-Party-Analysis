package com.google.common.reflect;

import com.google.common.annotations.Beta;
import com.google.common.base.o;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@ElementTypesAreNonnullByDefault
public abstract class a<T, R> implements AnnotatedElement, Member {
    private final AccessibleObject a;
    private final Member b;

    /* JADX INFO: renamed from: com.google.common.reflect.a$a, reason: collision with other inner class name */
    static class C0377a<T> extends a<T, T> {
        final Constructor<?> c;

        C0377a(Constructor<?> r1) {
            super(r1);
            this.c = r1;
        }

        private boolean c() {
            Class<?> r0 = this.c.getDeclaringClass();
            if (r0.getEnclosingConstructor() == null) goto L5;
            return true;
        L5:
            Method r1 = r0.getEnclosingMethod();
            if (r1 == null) goto L10;
            return !Modifier.isStatic(r1.getModifiers());
        L10:
            if (r0.getEnclosingClass() != null) goto L12;
        L14:
            return false;
        L12:
            if (Modifier.isStatic(r0.getModifiers()) == true) goto L14;
            return true;
        }

        Type[] b() {
            Type[] r0 = this.c.getGenericParameterTypes();
            if (r0.length > 0) goto L5;
            return r0;
        L5:
            if (c() == false) goto L13;
            Class<?>[] r1 = this.c.getParameterTypes();
            if (r0.length == r1.length) goto L9;
            return r0;
        L9:
            if (r1[0] == getDeclaringClass().getEnclosingClass()) goto L11;
            return r0;
        L11:
            return (Type[]) Arrays.copyOfRange(r0, 1, r0.length);
        L13:
            return r0;
        }
    }

    static class b<T> extends a<T, Object> {
        final Method c;

        b(Method r1) {
            super(r1);
            this.c = r1;
        }
    }

    <M extends AccessibleObject & Member> a(M r1) {
        o.p(r1);
        this.a = r1;
        this.b = r1;
    }

    public TypeToken<T> a() {
        return TypeToken.of(getDeclaringClass());
    }

    public boolean equals(@CheckForNull Object r4) {
        if ((r4 instanceof a) == false) goto L10;
        a r5 = (a) r4;
        if (a().equals(r5.a()) == true) goto L7;
        return false;
    L7:
        if (this.b.equals(r5.b) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    @Override // java.lang.reflect.AnnotatedElement
    @CheckForNull
    public final <A extends Annotation> A getAnnotation(Class<A> r2) {
        return (A) this.a.getAnnotation(r2);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getDeclaredAnnotations() {
        return this.a.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.Member
    public final Class<? super T> getDeclaringClass() {
        return (Class<? super T>) this.b.getDeclaringClass();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.b.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final String getName() {
        return this.b.getName();
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(Class<? extends Annotation> r2) {
        return this.a.isAnnotationPresent(r2);
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.b.isSynthetic();
    }

    public String toString() {
        return this.b.toString();
    }
}
