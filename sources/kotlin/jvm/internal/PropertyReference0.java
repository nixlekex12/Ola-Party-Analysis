package kotlin.jvm.internal;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
public abstract class PropertyReference0 extends PropertyReference implements kotlin.reflect.m {
    public PropertyReference0() {
    }

    @SinceKotlin
    public PropertyReference0(Object r1) {
        super(r1);
    }

    @SinceKotlin
    public PropertyReference0(Object r1, Class r2, String r3, String r4, int r5) {
        super(r1, r2, r3, r4, r5);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected kotlin.reflect.b computeReflected() {
        return z.h(this);
    }

    public abstract /* synthetic */ Object get();

    @Override // kotlin.reflect.m
    @SinceKotlin
    public Object getDelegate() {
        return ((kotlin.reflect.m) getReflected()).getDelegate();
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ kotlin.reflect.l.a getGetter() {
        return getGetter();
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public kotlin.reflect.m.a getGetter() {
        return ((kotlin.reflect.m) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return get();
    }
}
