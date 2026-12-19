package net.ihago.base.api.subaccount;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum SAType extends Enum<SAType> implements WireEnum {
    private static final /* synthetic */ SAType[] $VALUES = null;
    public static final ProtoAdapter<SAType> ADAPTER = null;
    public static final SAType Activity = null;
    public static final SAType GAME = null;
    public static final SAType GAME_ALL = null;
    public static final SAType SATYPE_UNKNOWN = null;
    public static final SAType UNRECOGNIZED = null;
    private final int value;

    static {
        SAType r0 = new SAType("SATYPE_UNKNOWN", 0, 0);
        SATYPE_UNKNOWN = r0;
        SAType r1 = new SAType("GAME", 1, 1);
        GAME = r1;
        SAType r3 = new SAType("Activity", 2, 2);
        Activity = r3;
        SAType r5 = new SAType("GAME_ALL", 3, 3);
        GAME_ALL = r5;
        SAType r7 = new SAType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new SAType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(SAType.class);
    }

    private SAType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SAType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return GAME_ALL;
    L14:
        return Activity;
    L16:
        return GAME;
    L18:
        return SATYPE_UNKNOWN;
    }

    public static SAType valueOf(String r1) {
        return (SAType) Enum.valueOf(SAType.class, r1);
    }

    public static SAType[] values() {
        return (SAType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
