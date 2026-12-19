package net.ihago.ymicro.api.hmmatch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MatchCategory extends Enum<MatchCategory> implements WireEnum {
    private static final /* synthetic */ MatchCategory[] $VALUES = null;
    public static final ProtoAdapter<MatchCategory> ADAPTER = null;
    public static final MatchCategory MATCH_CATEGORY_ALL = null;
    public static final MatchCategory MATCH_CATEGORY_UNSPECIFIED = null;
    public static final MatchCategory MATCH_RECOMMENDED = null;
    public static final MatchCategory UNRECOGNIZED = null;
    private final int value;

    static {
        MatchCategory r0 = new MatchCategory("MATCH_CATEGORY_UNSPECIFIED", 0, 0);
        MATCH_CATEGORY_UNSPECIFIED = r0;
        MatchCategory r1 = new MatchCategory("MATCH_CATEGORY_ALL", 1, 1);
        MATCH_CATEGORY_ALL = r1;
        MatchCategory r3 = new MatchCategory("MATCH_RECOMMENDED", 2, 2);
        MATCH_RECOMMENDED = r3;
        MatchCategory r5 = new MatchCategory("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MatchCategory[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MatchCategory.class);
    }

    private MatchCategory(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MatchCategory fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return MATCH_RECOMMENDED;
    L12:
        return MATCH_CATEGORY_ALL;
    L14:
        return MATCH_CATEGORY_UNSPECIFIED;
    }

    public static MatchCategory valueOf(String r1) {
        return (MatchCategory) Enum.valueOf(MatchCategory.class, r1);
    }

    public static MatchCategory[] values() {
        return (MatchCategory[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
