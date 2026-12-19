package kotlin.io.path;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@ExperimentalPathApi
public final enum OnErrorResult extends Enum<OnErrorResult> {
    private static final /* synthetic */ OnErrorResult[] $VALUES = null;
    public static final OnErrorResult SKIP_SUBTREE = null;
    public static final OnErrorResult TERMINATE = null;

    private static final /* synthetic */ OnErrorResult[] $values() {
        return new OnErrorResult[]{SKIP_SUBTREE, TERMINATE};
    }

    static {
        SKIP_SUBTREE = new OnErrorResult("SKIP_SUBTREE", 0);
        TERMINATE = new OnErrorResult("TERMINATE", 1);
        $VALUES = $values();
    }

    private OnErrorResult(String r1, int r2) {
        super(r1, r2);
    }

    public static OnErrorResult valueOf(String r1) {
        return (OnErrorResult) Enum.valueOf(OnErrorResult.class, r1);
    }

    public static OnErrorResult[] values() {
        return (OnErrorResult[]) $VALUES.clone();
    }
}
