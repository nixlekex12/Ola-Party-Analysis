package kotlin.jvm.internal;

import java.util.List;
import kotlin.SinceKotlin;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: loaded from: classes10.dex */
public class a0 {
    public a0() {
    }

    public kotlin.reflect.g a(FunctionReference r1) {
        return r1;
    }

    public kotlin.reflect.c b(Class r2) {
        return new p(r2);
    }

    public kotlin.reflect.f c(Class r2, String r3) {
        return new y(r2, r3);
    }

    public kotlin.reflect.i d(MutablePropertyReference0 r1) {
        return r1;
    }

    public kotlin.reflect.j e(MutablePropertyReference1 r1) {
        return r1;
    }

    public kotlin.reflect.k f(MutablePropertyReference2 r1) {
        return r1;
    }

    public kotlin.reflect.m g(PropertyReference0 r1) {
        return r1;
    }

    public kotlin.reflect.n h(PropertyReference1 r1) {
        return r1;
    }

    public kotlin.reflect.o i(PropertyReference2 r1) {
        return r1;
    }

    @SinceKotlin
    public String j(t r2) {
        String r3 = r2.getClass().getGenericInterfaces()[0].toString();
        if (r3.startsWith("kotlin.jvm.functions.") == true) goto L5;
        return r3;
    L5:
        return r3.substring(21);
    }

    @SinceKotlin
    public String k(Lambda r1) {
        return j(r1);
    }

    @SinceKotlin
    public kotlin.reflect.p l(kotlin.reflect.e r2, List<KTypeProjection> r3, boolean r4) {
        return new TypeReference(r2, r3, r4);
    }
}
