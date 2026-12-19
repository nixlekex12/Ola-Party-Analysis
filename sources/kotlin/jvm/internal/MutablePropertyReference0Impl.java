package kotlin.jvm.internal;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
public class MutablePropertyReference0Impl extends MutablePropertyReference0 {
    @SinceKotlin
    public MutablePropertyReference0Impl(Class r7, String r8, String r9, int r10) {
        super(CallableReference.NO_RECEIVER, r7, r8, r9, r10);
    }

    @SinceKotlin
    public MutablePropertyReference0Impl(Object r1, Class r2, String r3, String r4, int r5) {
        super(r1, r2, r3, r4, r5);
    }

    public MutablePropertyReference0Impl(kotlin.reflect.f r7, String r8, String r9) {
        super(CallableReference.NO_RECEIVER, ((o) r7).e(), r8, r9, !(r7 instanceof kotlin.reflect.c) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference0
    public Object get() {
        return getGetter().call(new Object[0]);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference0
    public void set(Object r4) {
        getSetter().call(new Object[]{r4});
    }
}
