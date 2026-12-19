package kotlin.jvm.internal;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
public class PropertyReference2Impl extends PropertyReference2 {
    @SinceKotlin
    public PropertyReference2Impl(Class r1, String r2, String r3, int r4) {
        super(r1, r2, r3, r4);
    }

    public PropertyReference2Impl(kotlin.reflect.f r2, String r3, String r4) {
        super(((o) r2).e(), r3, r4, !(r2 instanceof kotlin.reflect.c) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference2
    public Object get(Object r4, Object r5) {
        return getGetter().call(new Object[]{r4, r5});
    }
}
