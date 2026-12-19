package org.apache.commons.lang3;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import org.apache.commons.lang3.builder.ToStringStyle;

/* JADX INFO: loaded from: classes10.dex */
public class AnnotationUtils {
    private static final ToStringStyle a = null;

    static {
        a = new AnonymousClass1();
    }

    public static String a(Annotation r8) {
        org.apache.commons.lang3.builder.d r0 = new org.apache.commons.lang3.builder.d(r8, a);
        Method[] r1 = r8.annotationType().getDeclaredMethods();
        int r2 = r1.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L15;
        Method r5 = r1[r4];
        if (r5.getParameterTypes().length > 0) goto L8;
        r0.a(r5.getName(), r5.invoke(r8, new Object[0]));     // Catch: Exception -> L9 RuntimeException -> L12
    L12:
        e = move-exception;
        throw e;
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    L8:
        r4 = r4 + 1;
        goto L3
    L15:
        return r0.b();
    }
}
