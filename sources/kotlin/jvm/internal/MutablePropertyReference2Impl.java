package kotlin.jvm.internal;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
public class MutablePropertyReference2Impl extends MutablePropertyReference2 {
    @SinceKotlin
    public MutablePropertyReference2Impl(Class r1, String r2, String r3, int r4) {
        super(r1, r2, r3, r4);
    }

    public MutablePropertyReference2Impl(kotlin.reflect.f r2, String r3, String r4) {
        super(((o) r2).e(), r3, r4, !(r2 instanceof kotlin.reflect.c) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference2
    public Object get(Object r4, Object r5) {
        return getGetter().call(new Object[]{r4, r5});
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference2
    public void set(Object r4, Object r5, Object r6) {
        getSetter().call(new Object[]{r4, r5, r6});
    }
}
