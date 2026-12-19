package kotlin.jvm.internal;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
public abstract class PropertyReference2 extends PropertyReference implements kotlin.reflect.o {
    public PropertyReference2() {
    }

    @SinceKotlin
    public PropertyReference2(Class r7, String r8, String r9, int r10) {
        super(CallableReference.NO_RECEIVER, r7, r8, r9, r10);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected kotlin.reflect.b computeReflected() {
        return z.j(this);
    }

    public abstract /* synthetic */ Object get(Object r1, Object r2);

    @Override // kotlin.reflect.o
    @SinceKotlin
    public Object getDelegate(Object r2, Object r3) {
        return ((kotlin.reflect.o) getReflected()).getDelegate(r2, r3);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ kotlin.reflect.l.a getGetter() {
        return getGetter();
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public kotlin.reflect.o.a getGetter() {
        return ((kotlin.reflect.o) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object r1, Object r2) {
        return get(r1, r2);
    }
}
