package net.ihago.game.srv.result;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameInnerStatus extends Enum<GameInnerStatus> implements WireEnum {
    private static final /* synthetic */ GameInnerStatus[] $VALUES = null;
    public static final ProtoAdapter<GameInnerStatus> ADAPTER = null;
    public static final GameInnerStatus StatusGameingPing = null;
    public static final GameInnerStatus StatusNone = null;
    public static final GameInnerStatus StatusOver = null;
    public static final GameInnerStatus StatusStart = null;
    public static final GameInnerStatus UNRECOGNIZED = null;
    private final int value;

    static {
        GameInnerStatus r0 = new GameInnerStatus("StatusNone", 0, 0);
        StatusNone = r0;
        GameInnerStatus r1 = new GameInnerStatus("StatusStart", 1, 1);
        StatusStart = r1;
        GameInnerStatus r3 = new GameInnerStatus("StatusGameingPing", 2, 2);
        StatusGameingPing = r3;
        GameInnerStatus r5 = new GameInnerStatus("StatusOver", 3, 3);
        StatusOver = r5;
        GameInnerStatus r7 = new GameInnerStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GameInnerStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameInnerStatus.class);
    }

    private GameInnerStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameInnerStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return StatusOver;
    L14:
        return StatusGameingPing;
    L16:
        return StatusStart;
    L18:
        return StatusNone;
    }

    public static GameInnerStatus valueOf(String r1) {
        return (GameInnerStatus) Enum.valueOf(GameInnerStatus.class, r1);
    }

    public static GameInnerStatus[] values() {
        return (GameInnerStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
