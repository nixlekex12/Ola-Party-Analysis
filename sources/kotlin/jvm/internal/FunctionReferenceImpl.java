package kotlin.jvm.internal;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
public class FunctionReferenceImpl extends FunctionReference {
    @SinceKotlin
    public FunctionReferenceImpl(int r8, Class r9, String r10, String r11, int r12) {
        super(r8, CallableReference.NO_RECEIVER, r9, r10, r11, r12);
    }

    @SinceKotlin
    public FunctionReferenceImpl(int r1, Object r2, Class r3, String r4, String r5, int r6) {
        super(r1, r2, r3, r4, r5, r6);
    }

    public FunctionReferenceImpl(int r8, kotlin.reflect.f r9, String r10, String r11) {
        super(r8, CallableReference.NO_RECEIVER, ((o) r9).e(), r10, r11, !(r9 instanceof kotlin.reflect.c) ? 1 : 0);
    }
}
