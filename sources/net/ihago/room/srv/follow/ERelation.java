package net.ihago.room.srv.follow;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERelation extends Enum<ERelation> implements WireEnum {
    private static final /* synthetic */ ERelation[] $VALUES = null;
    public static final ProtoAdapter<ERelation> ADAPTER = null;
    public static final ERelation RELATION_BIFOLLOW = null;
    public static final ERelation RELATION_BLACK = null;
    public static final ERelation RELATION_FAN = null;
    public static final ERelation RELATION_FOLLOW = null;
    public static final ERelation RELATION_NONE = null;
    public static final ERelation RELATION_OTHER_BLACK = null;
    public static final ERelation UNRECOGNIZED = null;
    private final int value;

    static {
        ERelation r0 = new ERelation("RELATION_NONE", 0, 0);
        RELATION_NONE = r0;
        ERelation r1 = new ERelation("RELATION_FOLLOW", 1, 1);
        RELATION_FOLLOW = r1;
        ERelation r3 = new ERelation("RELATION_FAN", 2, 2);
        RELATION_FAN = r3;
        ERelation r5 = new ERelation("RELATION_BIFOLLOW", 3, 3);
        RELATION_BIFOLLOW = r5;
        ERelation r7 = new ERelation("RELATION_BLACK", 4, 4);
        RELATION_BLACK = r7;
        ERelation r9 = new ERelation("RELATION_OTHER_BLACK", 5, 5);
        RELATION_OTHER_BLACK = r9;
        ERelation r11 = new ERelation("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ERelation[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERelation.class);
    }

    private ERelation(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERelation fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return RELATION_OTHER_BLACK;
    L18:
        return RELATION_BLACK;
    L20:
        return RELATION_BIFOLLOW;
    L22:
        return RELATION_FAN;
    L24:
        return RELATION_FOLLOW;
    L26:
        return RELATION_NONE;
    }

    public static ERelation valueOf(String r1) {
        return (ERelation) Enum.valueOf(ERelation.class, r1);
    }

    public static ERelation[] values() {
        return (ERelation[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
