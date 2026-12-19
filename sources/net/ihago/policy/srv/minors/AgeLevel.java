package net.ihago.policy.srv.minors;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AgeLevel extends Enum<AgeLevel> implements WireEnum {
    private static final /* synthetic */ AgeLevel[] $VALUES = null;
    public static final ProtoAdapter<AgeLevel> ADAPTER = null;
    public static final AgeLevel AGE_LEVEL_ADULT = null;
    public static final AgeLevel AGE_LEVEL_MINORS = null;
    public static final AgeLevel AGE_LEVEL_NONE = null;
    public static final AgeLevel UNRECOGNIZED = null;
    private final int value;

    static {
        AgeLevel r0 = new AgeLevel("AGE_LEVEL_NONE", 0, 0);
        AGE_LEVEL_NONE = r0;
        AgeLevel r1 = new AgeLevel("AGE_LEVEL_MINORS", 1, 10);
        AGE_LEVEL_MINORS = r1;
        AgeLevel r3 = new AgeLevel("AGE_LEVEL_ADULT", 2, 20);
        AGE_LEVEL_ADULT = r3;
        AgeLevel r5 = new AgeLevel("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new AgeLevel[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(AgeLevel.class);
    }

    private AgeLevel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AgeLevel fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 10) goto L12;
        if (r1 == 20) goto L10;
        return UNRECOGNIZED;
    L10:
        return AGE_LEVEL_ADULT;
    L12:
        return AGE_LEVEL_MINORS;
    L14:
        return AGE_LEVEL_NONE;
    }

    public static AgeLevel valueOf(String r1) {
        return (AgeLevel) Enum.valueOf(AgeLevel.class, r1);
    }

    public static AgeLevel[] values() {
        return (AgeLevel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
