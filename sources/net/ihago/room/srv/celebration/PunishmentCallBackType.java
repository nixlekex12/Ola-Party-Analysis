package net.ihago.room.srv.celebration;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PunishmentCallBackType extends Enum<PunishmentCallBackType> implements WireEnum {
    private static final /* synthetic */ PunishmentCallBackType[] $VALUES = null;
    public static final ProtoAdapter<PunishmentCallBackType> ADAPTER = null;
    public static final PunishmentCallBackType PunishNone = null;
    public static final PunishmentCallBackType PunishPicture = null;
    public static final PunishmentCallBackType PunishWord = null;
    public static final PunishmentCallBackType UNRECOGNIZED = null;
    private final int value;

    static {
        PunishmentCallBackType r0 = new PunishmentCallBackType("PunishNone", 0, 0);
        PunishNone = r0;
        PunishmentCallBackType r1 = new PunishmentCallBackType("PunishWord", 1, 1);
        PunishWord = r1;
        PunishmentCallBackType r3 = new PunishmentCallBackType("PunishPicture", 2, 2);
        PunishPicture = r3;
        PunishmentCallBackType r5 = new PunishmentCallBackType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PunishmentCallBackType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PunishmentCallBackType.class);
    }

    private PunishmentCallBackType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PunishmentCallBackType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return PunishPicture;
    L12:
        return PunishWord;
    L14:
        return PunishNone;
    }

    public static PunishmentCallBackType valueOf(String r1) {
        return (PunishmentCallBackType) Enum.valueOf(PunishmentCallBackType.class, r1);
    }

    public static PunishmentCallBackType[] values() {
        return (PunishmentCallBackType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
