package net.ihago.recommend.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERecommendLabel extends Enum<ERecommendLabel> implements WireEnum {
    private static final /* synthetic */ ERecommendLabel[] $VALUES = null;
    public static final ProtoAdapter<ERecommendLabel> ADAPTER = null;
    public static final ERecommendLabel DO_NOT_USE = null;
    public static final ERecommendLabel HOT = null;
    public static final ERecommendLabel NEW = null;
    public static final ERecommendLabel UNRECOGNIZED = null;
    private final int value;

    static {
        ERecommendLabel r0 = new ERecommendLabel("DO_NOT_USE", 0, 0);
        DO_NOT_USE = r0;
        ERecommendLabel r1 = new ERecommendLabel("HOT", 1, 1);
        HOT = r1;
        ERecommendLabel r3 = new ERecommendLabel("NEW", 2, 2);
        NEW = r3;
        ERecommendLabel r5 = new ERecommendLabel("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ERecommendLabel[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERecommendLabel.class);
    }

    private ERecommendLabel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERecommendLabel fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return NEW;
    L12:
        return HOT;
    L14:
        return DO_NOT_USE;
    }

    public static ERecommendLabel valueOf(String r1) {
        return (ERecommendLabel) Enum.valueOf(ERecommendLabel.class, r1);
    }

    public static ERecommendLabel[] values() {
        return (ERecommendLabel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
