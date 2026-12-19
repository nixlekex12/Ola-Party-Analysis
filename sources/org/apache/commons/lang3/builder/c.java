package org.apache.commons.lang3.builder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public class c extends d {
    private boolean e;
    private boolean f;
    protected String[] g;
    private Class<?> h;

    public <T> c(T r1, ToStringStyle r2, StringBuffer r3, Class<? super T> r4, boolean r5, boolean r6) {
        super(r1, r2, r3);
        p(r4);
        o(r5);
        n(r6);
    }

    public static String q(Object r2, ToStringStyle r3) {
        return r(r2, r3, false, false, null);
    }

    public static <T> String r(T r8, ToStringStyle r9, boolean r10, boolean r11, Class<? super T> r12) {
        return new c(r8, r9, null, r12, r10, r11).toString();
    }

    protected boolean g(Field r4) {
        if (r4.getName().indexOf(36) == (-1)) goto L6;
        return false;
    L6:
        if (Modifier.isTransient(r4.getModifiers()) == false) goto L11;
        if (l() == true) goto L11;
        return false;
    L11:
        if (Modifier.isStatic(r4.getModifiers()) == true) goto L13;
    L15:
        String[] r0 = this.g;
        if (r0 != null) goto L18;
        return true;
    L18:
        if (Arrays.binarySearch(r0, r4.getName()) < 0) goto L22;
        return false;
    L22:
        return true;
    L13:
        if (k() == true) goto L15;
        return false;
    }

    protected void h(Class<?> r6) {
        if (r6.isArray() == false) goto L6;
        m(d());
        return;
    L6:
        Field[] r7 = r6.getDeclaredFields();
        AccessibleObject.setAccessible(r7, true);
        int r0 = r7.length;
        int r1 = 0;
    L7:
        if (r1 >= r0) goto L16;
        Field r2 = r7[r1];
        String r3 = r2.getName();
        if (g(r2) == false) goto L15;
        a(r3, j(r2));     // Catch: IllegalAccessException -> L12
    L12:
        e = move-exception;
        throw new InternalError("Unexpected IllegalAccessException: " + e.getMessage());
    L15:
        r1 = r1 + 1;
        goto L7
    }

    public Class<?> i() {
        return this.h;
    }

    protected Object j(Field r2) throws IllegalArgumentException, IllegalAccessException {
        return r2.get(d());
    }

    public boolean k() {
        return this.e;
    }

    public boolean l() {
        return this.f;
    }

    public c m(Object r4) {
        f().reflectionAppendArrayDetail(e(), null, r4);
        return this;
    }

    public void n(boolean r1) {
        this.e = r1;
    }

    public void o(boolean r1) {
        this.f = r1;
    }

    public void p(Class<?> r2) {
        if (r2 == null) goto L10;
        Object r0 = d();
        if (r0 == null) goto L10;
        if (r2.isInstance(r0) == true) goto L10;
        throw new IllegalArgumentException("Specified class is not a superclass of the object");
    L10:
        this.h = r2;
    }

    @Override // org.apache.commons.lang3.builder.d
    public String toString() {
        if (d() == null) goto L5;
        Class<?> r0 = d().getClass();
    L7:
        h(r0);
        if (r0.getSuperclass() == null) goto L13;
        if (r0 == i()) goto L13;
        r0 = r0.getSuperclass();
    L13:
        return super.toString();
    L5:
        return f().getNullText();
    }
}
