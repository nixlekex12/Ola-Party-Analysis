package com.yy.appbase.degrade;

/* JADX INFO: loaded from: classes5.dex */
public final enum DiscardResult extends Enum<DiscardResult> {
    private static final /* synthetic */ DiscardResult[] $VALUES = null;
    public static final DiscardResult DISCARD_ADD_NEW = null;
    public static final DiscardResult DISCARD_ALSO_NEW = null;
    public static final DiscardResult NONE = null;

    private static final /* synthetic */ DiscardResult[] $values() {
        return new DiscardResult[]{NONE, DISCARD_ALSO_NEW, DISCARD_ADD_NEW};
    }

    static {
        NONE = new DiscardResult("NONE", 0);
        DISCARD_ALSO_NEW = new DiscardResult("DISCARD_ALSO_NEW", 1);
        DISCARD_ADD_NEW = new DiscardResult("DISCARD_ADD_NEW", 2);
        $VALUES = $values();
    }

    private DiscardResult(String r1, int r2) {
        super(r1, r2);
    }

    public static DiscardResult valueOf(String r1) {
        return (DiscardResult) Enum.valueOf(DiscardResult.class, r1);
    }

    public static DiscardResult[] values() {
        return (DiscardResult[]) $VALUES.clone();
    }
}
