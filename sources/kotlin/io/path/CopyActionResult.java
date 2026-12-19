package kotlin.io.path;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@ExperimentalPathApi
public final enum CopyActionResult extends Enum<CopyActionResult> {
    private static final /* synthetic */ CopyActionResult[] $VALUES = null;
    public static final CopyActionResult CONTINUE = null;
    public static final CopyActionResult SKIP_SUBTREE = null;
    public static final CopyActionResult TERMINATE = null;

    private static final /* synthetic */ CopyActionResult[] $values() {
        return new CopyActionResult[]{CONTINUE, SKIP_SUBTREE, TERMINATE};
    }

    static {
        CONTINUE = new CopyActionResult("CONTINUE", 0);
        SKIP_SUBTREE = new CopyActionResult("SKIP_SUBTREE", 1);
        TERMINATE = new CopyActionResult("TERMINATE", 2);
        $VALUES = $values();
    }

    private CopyActionResult(String r1, int r2) {
        super(r1, r2);
    }

    public static CopyActionResult valueOf(String r1) {
        return (CopyActionResult) Enum.valueOf(CopyActionResult.class, r1);
    }

    public static CopyActionResult[] values() {
        return (CopyActionResult[]) $VALUES.clone();
    }
}
