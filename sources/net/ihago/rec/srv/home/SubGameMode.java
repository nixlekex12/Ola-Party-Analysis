package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SubGameMode extends Enum<SubGameMode> implements WireEnum {
    private static final /* synthetic */ SubGameMode[] $VALUES = null;
    public static final ProtoAdapter<SubGameMode> ADAPTER = null;
    public static final SubGameMode SubGameModeChannelHelper = null;
    public static final SubGameMode SubGameModeChess = null;
    public static final SubGameMode SubGameModeNone = null;
    public static final SubGameMode UNRECOGNIZED = null;
    private final int value;

    static {
        SubGameMode r0 = new SubGameMode("SubGameModeNone", 0, 0);
        SubGameModeNone = r0;
        SubGameMode r1 = new SubGameMode("SubGameModeChess", 1, 1);
        SubGameModeChess = r1;
        SubGameMode r3 = new SubGameMode("SubGameModeChannelHelper", 2, 2);
        SubGameModeChannelHelper = r3;
        SubGameMode r5 = new SubGameMode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new SubGameMode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(SubGameMode.class);
    }

    private SubGameMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SubGameMode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return SubGameModeChannelHelper;
    L12:
        return SubGameModeChess;
    L14:
        return SubGameModeNone;
    }

    public static SubGameMode valueOf(String r1) {
        return (SubGameMode) Enum.valueOf(SubGameMode.class, r1);
    }

    public static SubGameMode[] values() {
        return (SubGameMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
