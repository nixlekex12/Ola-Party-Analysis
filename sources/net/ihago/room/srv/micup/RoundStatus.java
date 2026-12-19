package net.ihago.room.srv.micup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoundStatus extends Enum<RoundStatus> implements WireEnum {
    private static final /* synthetic */ RoundStatus[] $VALUES = null;
    public static final ProtoAdapter<RoundStatus> ADAPTER = null;
    public static final RoundStatus GameOver = null;
    public static final RoundStatus NotStart = null;
    public static final RoundStatus Ready = null;
    public static final RoundStatus RoundOver = null;
    public static final RoundStatus UNRECOGNIZED = null;
    public static final RoundStatus WaitForCommit = null;
    public static final RoundStatus WaitForDetermination = null;
    public static final RoundStatus WaitForGetChance = null;
    private final int value;

    static {
        RoundStatus r0 = new RoundStatus("NotStart", 0, 0);
        NotStart = r0;
        RoundStatus r1 = new RoundStatus("Ready", 1, 1);
        Ready = r1;
        RoundStatus r3 = new RoundStatus("WaitForGetChance", 2, 2);
        WaitForGetChance = r3;
        RoundStatus r5 = new RoundStatus("WaitForCommit", 3, 3);
        WaitForCommit = r5;
        RoundStatus r7 = new RoundStatus("WaitForDetermination", 4, 4);
        WaitForDetermination = r7;
        RoundStatus r9 = new RoundStatus("RoundOver", 5, 5);
        RoundOver = r9;
        RoundStatus r11 = new RoundStatus("GameOver", 6, 6);
        GameOver = r11;
        RoundStatus r13 = new RoundStatus("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new RoundStatus[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoundStatus.class);
    }

    private RoundStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoundStatus fromValue(int r0) {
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
        return GameOver;
    L8:
        return RoundOver;
    L10:
        return WaitForDetermination;
    L12:
        return WaitForCommit;
    L14:
        return WaitForGetChance;
    L16:
        return Ready;
    L18:
        return NotStart;
    }

    public static RoundStatus valueOf(String r1) {
        return (RoundStatus) Enum.valueOf(RoundStatus.class, r1);
    }

    public static RoundStatus[] values() {
        return (RoundStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
