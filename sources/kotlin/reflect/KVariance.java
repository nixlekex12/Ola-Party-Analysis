package kotlin.reflect;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public final enum KVariance extends Enum<KVariance> {
    private static final /* synthetic */ KVariance[] $VALUES = null;
    public static final KVariance IN = null;
    public static final KVariance INVARIANT = null;
    public static final KVariance OUT = null;

    private static final /* synthetic */ KVariance[] $values() {
        return new KVariance[]{INVARIANT, IN, OUT};
    }

    static {
        INVARIANT = new KVariance("INVARIANT", 0);
        IN = new KVariance("IN", 1);
        OUT = new KVariance("OUT", 2);
        $VALUES = $values();
    }

    private KVariance(String r1, int r2) {
        super(r1, r2);
    }

    public static KVariance valueOf(String r1) {
        return (KVariance) Enum.valueOf(KVariance.class, r1);
    }

    public static KVariance[] values() {
        return (KVariance[]) $VALUES.clone();
    }
}
