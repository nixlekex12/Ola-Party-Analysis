package net.ihago.ymicro.srv.gamemall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SkinLabel extends Enum<SkinLabel> implements WireEnum {
    private static final /* synthetic */ SkinLabel[] $VALUES = null;
    public static final ProtoAdapter<SkinLabel> ADAPTER = null;
    public static final SkinLabel ESL_HOT = null;
    public static final SkinLabel ESL_NEW = null;
    public static final SkinLabel ESL_NONE = null;
    public static final SkinLabel UNRECOGNIZED = null;
    private final int value;

    static {
        SkinLabel r0 = new SkinLabel("ESL_NONE", 0, 0);
        ESL_NONE = r0;
        SkinLabel r1 = new SkinLabel("ESL_HOT", 1, 1);
        ESL_HOT = r1;
        SkinLabel r3 = new SkinLabel("ESL_NEW", 2, 2);
        ESL_NEW = r3;
        SkinLabel r5 = new SkinLabel("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new SkinLabel[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(SkinLabel.class);
    }

    private SkinLabel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SkinLabel fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ESL_NEW;
    L12:
        return ESL_HOT;
    L14:
        return ESL_NONE;
    }

    public static SkinLabel valueOf(String r1) {
        return (SkinLabel) Enum.valueOf(SkinLabel.class, r1);
    }

    public static SkinLabel[] values() {
        return (SkinLabel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
