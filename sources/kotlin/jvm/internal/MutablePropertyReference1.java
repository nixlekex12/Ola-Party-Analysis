package kotlin.jvm.internal;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements kotlin.reflect.j {
    public MutablePropertyReference1() {
    }

    @SinceKotlin
    public MutablePropertyReference1(Object r1) {
        super(r1);
    }

    @SinceKotlin
    public MutablePropertyReference1(Object r1, Class r2, String r3, String r4, int r5) {
        super(r1, r2, r3, r4, r5);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected kotlin.reflect.b computeReflected() {
        return z.e(this);
    }

    public abstract /* synthetic */ Object get(Object r1);

    @Override // kotlin.reflect.n
    @SinceKotlin
    public Object getDelegate(Object r2) {
        return ((kotlin.reflect.j) getReflected()).getDelegate(r2);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ kotlin.reflect.l.a getGetter() {
        return getGetter();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference
    public kotlin.reflect.n.a getGetter() {
        return ((kotlin.reflect.j) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference
    public /* bridge */ /* synthetic */ kotlin.reflect.h getSetter() {
        return getSetter();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference
    public kotlin.reflect.j.a getSetter() {
        return ((kotlin.reflect.j) getReflected()).getSetter();
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object r1) {
        return get(r1);
    }

    public abstract /* synthetic */ void set(Object r1, Object r2);
}
