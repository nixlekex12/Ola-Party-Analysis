package net.ihago.room.srv.follow;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ESecondaryRelationType extends Enum<ESecondaryRelationType> implements WireEnum {
    private static final /* synthetic */ ESecondaryRelationType[] $VALUES = null;
    public static final ProtoAdapter<ESecondaryRelationType> ADAPTER = null;
    public static final ESecondaryRelationType SecondaryRelationAddr = null;
    public static final ESecondaryRelationType SecondaryRelationBothFollow = null;
    public static final ESecondaryRelationType SecondaryRelationFB = null;
    public static final ESecondaryRelationType SecondaryRelationFans = null;
    public static final ESecondaryRelationType SecondaryRelationFollowedFollow = null;
    public static final ESecondaryRelationType SecondaryRelationInOthersAddr = null;
    public static final ESecondaryRelationType SecondaryRelationNone = null;
    public static final ESecondaryRelationType UNRECOGNIZED = null;
    private final int value;

    static {
        ESecondaryRelationType r0 = new ESecondaryRelationType("SecondaryRelationNone", 0, 0);
        SecondaryRelationNone = r0;
        ESecondaryRelationType r1 = new ESecondaryRelationType("SecondaryRelationAddr", 1, 1);
        SecondaryRelationAddr = r1;
        ESecondaryRelationType r3 = new ESecondaryRelationType("SecondaryRelationFB", 2, 2);
        SecondaryRelationFB = r3;
        ESecondaryRelationType r5 = new ESecondaryRelationType("SecondaryRelationFans", 3, 3);
        SecondaryRelationFans = r5;
        ESecondaryRelationType r7 = new ESecondaryRelationType("SecondaryRelationBothFollow", 4, 4);
        SecondaryRelationBothFollow = r7;
        ESecondaryRelationType r9 = new ESecondaryRelationType("SecondaryRelationFollowedFollow", 5, 5);
        SecondaryRelationFollowedFollow = r9;
        ESecondaryRelationType r11 = new ESecondaryRelationType("SecondaryRelationInOthersAddr", 6, 6);
        SecondaryRelationInOthersAddr = r11;
        ESecondaryRelationType r13 = new ESecondaryRelationType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ESecondaryRelationType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ESecondaryRelationType.class);
    }

    private ESecondaryRelationType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ESecondaryRelationType fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return SecondaryRelationInOthersAddr;
    L8:
        return SecondaryRelationFollowedFollow;
    L10:
        return SecondaryRelationBothFollow;
    L12:
        return SecondaryRelationFans;
    L14:
        return SecondaryRelationFB;
    L16:
        return SecondaryRelationAddr;
    L18:
        return SecondaryRelationNone;
    }

    public static ESecondaryRelationType valueOf(String r1) {
        return (ESecondaryRelationType) Enum.valueOf(ESecondaryRelationType.class, r1);
    }

    public static ESecondaryRelationType[] values() {
        return (ESecondaryRelationType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
