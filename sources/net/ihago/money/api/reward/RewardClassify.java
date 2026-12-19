package net.ihago.money.api.reward;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RewardClassify extends Enum<RewardClassify> implements WireEnum {
    private static final /* synthetic */ RewardClassify[] $VALUES = null;
    public static final ProtoAdapter<RewardClassify> ADAPTER = null;
    public static final RewardClassify RewardClassify2D = null;
    public static final RewardClassify RewardClassify3D = null;
    public static final RewardClassify RewardClassifyNone = null;
    public static final RewardClassify UNRECOGNIZED = null;
    private final int value;

    static {
        RewardClassify r0 = new RewardClassify("RewardClassifyNone", 0, 0);
        RewardClassifyNone = r0;
        RewardClassify r1 = new RewardClassify("RewardClassify2D", 1, 1);
        RewardClassify2D = r1;
        RewardClassify r3 = new RewardClassify("RewardClassify3D", 2, 2);
        RewardClassify3D = r3;
        RewardClassify r5 = new RewardClassify("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RewardClassify[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RewardClassify.class);
    }

    private RewardClassify(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RewardClassify fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return RewardClassify3D;
    L12:
        return RewardClassify2D;
    L14:
        return RewardClassifyNone;
    }

    public static RewardClassify valueOf(String r1) {
        return (RewardClassify) Enum.valueOf(RewardClassify.class, r1);
    }

    public static RewardClassify[] values() {
        return (RewardClassify[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
