package net.ihago.money.api.truthordare;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EPunishmentType extends Enum<EPunishmentType> implements WireEnum {
    private static final /* synthetic */ EPunishmentType[] $VALUES = null;
    public static final ProtoAdapter<EPunishmentType> ADAPTER = null;
    public static final EPunishmentType PT_DARE = null;
    public static final EPunishmentType PT_NONE = null;
    public static final EPunishmentType PT_TRUTH = null;
    public static final EPunishmentType UNRECOGNIZED = null;
    private final int value;

    static {
        EPunishmentType r0 = new EPunishmentType("PT_NONE", 0, 0);
        PT_NONE = r0;
        EPunishmentType r1 = new EPunishmentType("PT_TRUTH", 1, 1);
        PT_TRUTH = r1;
        EPunishmentType r3 = new EPunishmentType("PT_DARE", 2, 2);
        PT_DARE = r3;
        EPunishmentType r5 = new EPunishmentType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EPunishmentType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPunishmentType.class);
    }

    private EPunishmentType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPunishmentType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return PT_DARE;
    L12:
        return PT_TRUTH;
    L14:
        return PT_NONE;
    }

    public static EPunishmentType valueOf(String r1) {
        return (EPunishmentType) Enum.valueOf(EPunishmentType.class, r1);
    }

    public static EPunishmentType[] values() {
        return (EPunishmentType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
