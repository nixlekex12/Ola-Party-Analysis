package net.ihago.medal.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MedalLevel extends Enum<MedalLevel> implements WireEnum {
    private static final /* synthetic */ MedalLevel[] $VALUES = null;
    public static final ProtoAdapter<MedalLevel> ADAPTER = null;
    public static final MedalLevel MEDAL_LEVEL_DEFAULT = null;
    public static final MedalLevel MEDAL_LEVEL_ONE = null;
    public static final MedalLevel MEDAL_LEVEL_THREE = null;
    public static final MedalLevel MEDAL_LEVEL_TWO = null;
    public static final MedalLevel UNRECOGNIZED = null;
    private final int value;

    static {
        MedalLevel r0 = new MedalLevel("MEDAL_LEVEL_DEFAULT", 0, 0);
        MEDAL_LEVEL_DEFAULT = r0;
        MedalLevel r1 = new MedalLevel("MEDAL_LEVEL_ONE", 1, 1);
        MEDAL_LEVEL_ONE = r1;
        MedalLevel r3 = new MedalLevel("MEDAL_LEVEL_TWO", 2, 2);
        MEDAL_LEVEL_TWO = r3;
        MedalLevel r5 = new MedalLevel("MEDAL_LEVEL_THREE", 3, 3);
        MEDAL_LEVEL_THREE = r5;
        MedalLevel r7 = new MedalLevel("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new MedalLevel[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(MedalLevel.class);
    }

    private MedalLevel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MedalLevel fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return MEDAL_LEVEL_THREE;
    L14:
        return MEDAL_LEVEL_TWO;
    L16:
        return MEDAL_LEVEL_ONE;
    L18:
        return MEDAL_LEVEL_DEFAULT;
    }

    public static MedalLevel valueOf(String r1) {
        return (MedalLevel) Enum.valueOf(MedalLevel.class, r1);
    }

    public static MedalLevel[] values() {
        return (MedalLevel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
