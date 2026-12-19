package kotlin.contracts;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.SinceKotlin;
import kotlin.internal.ContractsDsl;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@ContractsDsl
@ExperimentalContracts
public final enum InvocationKind extends Enum<InvocationKind> {
    private static final /* synthetic */ InvocationKind[] $VALUES = null;

    @ContractsDsl
    public static final InvocationKind AT_LEAST_ONCE = null;

    @ContractsDsl
    public static final InvocationKind AT_MOST_ONCE = null;

    @ContractsDsl
    public static final InvocationKind EXACTLY_ONCE = null;

    @ContractsDsl
    public static final InvocationKind UNKNOWN = null;

    private static final /* synthetic */ InvocationKind[] $values() {
        return new InvocationKind[]{AT_MOST_ONCE, AT_LEAST_ONCE, EXACTLY_ONCE, UNKNOWN};
    }

    static {
        AT_MOST_ONCE = new InvocationKind("AT_MOST_ONCE", 0);
        AT_LEAST_ONCE = new InvocationKind("AT_LEAST_ONCE", 1);
        EXACTLY_ONCE = new InvocationKind("EXACTLY_ONCE", 2);
        UNKNOWN = new InvocationKind(GrsBaseInfo.CountryCodeSource.UNKNOWN, 3);
        $VALUES = $values();
    }

    private InvocationKind(String r1, int r2) {
        super(r1, r2);
    }

    public static InvocationKind valueOf(String r1) {
        return (InvocationKind) Enum.valueOf(InvocationKind.class, r1);
    }

    public static InvocationKind[] values() {
        return (InvocationKind[]) $VALUES.clone();
    }
}
