package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum InfoCode extends Enum<InfoCode> implements WireEnum {
    private static final /* synthetic */ InfoCode[] $VALUES = null;
    public static final ProtoAdapter<InfoCode> ADAPTER = null;
    public static final InfoCode CommonNone = null;
    public static final InfoCode Has = null;
    public static final InfoCode NotRoomActive = null;
    public static final InfoCode NotTargetRoom = null;
    public static final InfoCode Recharged = null;
    public static final InfoCode UNRECOGNIZED = null;
    private final int value;

    static {
        InfoCode r0 = new InfoCode("CommonNone", 0, 0);
        CommonNone = r0;
        InfoCode r1 = new InfoCode("Has", 1, 1);
        Has = r1;
        InfoCode r3 = new InfoCode("Recharged", 2, 2);
        Recharged = r3;
        InfoCode r5 = new InfoCode("NotRoomActive", 3, 3);
        NotRoomActive = r5;
        InfoCode r7 = new InfoCode("NotTargetRoom", 4, 4);
        NotTargetRoom = r7;
        InfoCode r9 = new InfoCode("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new InfoCode[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(InfoCode.class);
    }

    private InfoCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static InfoCode fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return NotTargetRoom;
    L16:
        return NotRoomActive;
    L18:
        return Recharged;
    L20:
        return Has;
    L22:
        return CommonNone;
    }

    public static InfoCode valueOf(String r1) {
        return (InfoCode) Enum.valueOf(InfoCode.class, r1);
    }

    public static InfoCode[] values() {
        return (InfoCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
