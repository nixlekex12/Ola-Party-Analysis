package kotlin.jvm.internal;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
public abstract class PropertyReference1 extends PropertyReference implements kotlin.reflect.n {
    public PropertyReference1() {
    }

    @SinceKotlin
    public PropertyReference1(Object r1) {
        super(r1);
    }

    @SinceKotlin
    public PropertyReference1(Object r1, Class r2, String r3, String r4, int r5) {
        super(r1, r2, r3, r4, r5);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected kotlin.reflect.b computeReflected() {
        return z.i(this);
    }

    public abstract /* synthetic */ Object get(Object r1);

    @Override // kotlin.reflect.n
    @SinceKotlin
    public Object getDelegate(Object r2) {
        return ((kotlin.reflect.n) getReflected()).getDelegate(r2);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ kotlin.reflect.l.a getGetter() {
        return getGetter();
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public kotlin.reflect.n.a getGetter() {
        return ((kotlin.reflect.n) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object r1) {
        return get(r1);
    }
}
