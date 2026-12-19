package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final enum ConcatAdapter$Config$StableIdMode extends Enum<ConcatAdapter$Config$StableIdMode> {
    private static final /* synthetic */ ConcatAdapter$Config$StableIdMode[] $VALUES = null;
    public static final ConcatAdapter$Config$StableIdMode ISOLATED_STABLE_IDS = null;
    public static final ConcatAdapter$Config$StableIdMode NO_STABLE_IDS = null;
    public static final ConcatAdapter$Config$StableIdMode SHARED_STABLE_IDS = null;

    static {
        ConcatAdapter$Config$StableIdMode r0 = new ConcatAdapter$Config$StableIdMode("NO_STABLE_IDS", 0);
        NO_STABLE_IDS = r0;
        ConcatAdapter$Config$StableIdMode r1 = new ConcatAdapter$Config$StableIdMode("ISOLATED_STABLE_IDS", 1);
        ISOLATED_STABLE_IDS = r1;
        ConcatAdapter$Config$StableIdMode r3 = new ConcatAdapter$Config$StableIdMode("SHARED_STABLE_IDS", 2);
        SHARED_STABLE_IDS = r3;
        $VALUES = new ConcatAdapter$Config$StableIdMode[]{r0, r1, r3};
    }

    private ConcatAdapter$Config$StableIdMode(String r1, int r2) {
        super(r1, r2);
    }

    public static ConcatAdapter$Config$StableIdMode valueOf(String r1) {
        return (ConcatAdapter$Config$StableIdMode) Enum.valueOf(ConcatAdapter$Config$StableIdMode.class, r1);
    }

    public static ConcatAdapter$Config$StableIdMode[] values() {
        return (ConcatAdapter$Config$StableIdMode[]) $VALUES.clone();
    }
}
