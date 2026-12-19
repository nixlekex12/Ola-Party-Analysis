package com.linecorp.linesdk.api.a;

import androidx.annotation.NonNull;
import com.linecorp.linesdk.LineAccessToken;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements InvocationHandler {

    @NonNull
    private final com.linecorp.linesdk.api.a a;

    @NonNull
    private final Map<Method, Boolean> b;

    private a(@NonNull com.linecorp.linesdk.api.a r2) {
        this.a = r2;
        this.b = new ConcurrentHashMap(0);
    }

    public /* synthetic */ a(com.linecorp.linesdk.api.a r1, byte r2) {
        this(r1);
    }

    private boolean a(@NonNull Method r6) {
        Boolean r0 = this.b.get(r6);
        if (r0 != null) goto L5;
        String r1 = r6.getName();
        Class<?>[] r2 = r6.getParameterTypes();
        Class<?> r3 = this.a.getClass();
    L7:
        if (r3 == null) goto L14;
        if (((c) r3.getDeclaredMethod(r1, r2).getAnnotation(c.class)) == null) goto L13;
        this.b.put(r6, Boolean.TRUE);     // Catch: NoSuchMethodException -> L16
        return true;
    L13:
        r3 = r3.getSuperclass();
        goto L7
    L14:
        this.b.put(r6, Boolean.FALSE);
        return false;
    L5:
        return r0.booleanValue();
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object r3, Method r4, Object[] r5) {
        Object r6 = r4.invoke(this.a, r5);     // Catch: InvocationTargetException -> L25
        if (a(r4) == true) goto L6;
    L24:
        return r6;
    L6:
        if ((r6 instanceof com.linecorp.linesdk.a) == true) goto L8;
    L10:
        boolean r0 = false;
    L11:
        if (r0 == false) goto L24;
        com.linecorp.linesdk.a<LineAccessToken> r1 = this.a.b();
        if (r1.g() == false) goto L16;
        return r4.invoke(this.a, r5);
    L21:
        e = move-exception;
        throw e.getTargetException();
    L16:
        if (r1.f() == false) goto L18;
        return r1;
    L18:
        return r6;
    L8:
        if (((com.linecorp.linesdk.a) r6).c().getHttpResponseCode() != 403) goto L10;
        r0 = true;
    L25:
        e = move-exception;
        throw e.getTargetException();
    }
}
