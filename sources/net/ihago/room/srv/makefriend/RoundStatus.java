package net.ihago.room.srv.makefriend;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoundStatus extends Enum<RoundStatus> implements WireEnum {
    private static final /* synthetic */ RoundStatus[] $VALUES = null;
    public static final ProtoAdapter<RoundStatus> ADAPTER = null;
    public static final RoundStatus CPGiftStage = null;
    public static final RoundStatus CPShowStage = null;
    public static final RoundStatus GameOver = null;
    public static final RoundStatus Introduce = null;
    public static final RoundStatus NotStart = null;
    public static final RoundStatus PublishResult = null;
    public static final RoundStatus SelectFriend = null;
    public static final RoundStatus UNRECOGNIZED = null;
    private final int value;

    static {
        RoundStatus r0 = new RoundStatus("NotStart", 0, 0);
        NotStart = r0;
        RoundStatus r1 = new RoundStatus("SelectFriend", 1, 1);
        SelectFriend = r1;
        RoundStatus r3 = new RoundStatus("PublishResult", 2, 2);
        PublishResult = r3;
        RoundStatus r5 = new RoundStatus("GameOver", 3, 3);
        GameOver = r5;
        RoundStatus r7 = new RoundStatus("Introduce", 4, 4);
        Introduce = r7;
        RoundStatus r9 = new RoundStatus("CPGiftStage", 5, 5);
        CPGiftStage = r9;
        RoundStatus r11 = new RoundStatus("CPShowStage", 6, 6);
        CPShowStage = r11;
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
        return CPShowStage;
    L8:
        return CPGiftStage;
    L10:
        return Introduce;
    L12:
        return GameOver;
    L14:
        return PublishResult;
    L16:
        return SelectFriend;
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
