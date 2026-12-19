package net.ihago.act.api.lowactive;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EStrategy extends Enum<EStrategy> implements WireEnum {
    private static final /* synthetic */ EStrategy[] $VALUES = null;
    public static final ProtoAdapter<EStrategy> ADAPTER = null;
    public static final EStrategy EStrategy_Game = null;
    public static final EStrategy EStrategy_Social = null;
    public static final EStrategy EStrategy_Unknown = null;
    public static final EStrategy EStrategy_VoiceRoom = null;
    public static final EStrategy UNRECOGNIZED = null;
    private final int value;

    static {
        EStrategy r0 = new EStrategy("EStrategy_Unknown", 0, 0);
        EStrategy_Unknown = r0;
        EStrategy r1 = new EStrategy("EStrategy_Game", 1, 1);
        EStrategy_Game = r1;
        EStrategy r3 = new EStrategy("EStrategy_VoiceRoom", 2, 2);
        EStrategy_VoiceRoom = r3;
        EStrategy r5 = new EStrategy("EStrategy_Social", 3, 3);
        EStrategy_Social = r5;
        EStrategy r7 = new EStrategy("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EStrategy[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EStrategy.class);
    }

    private EStrategy(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EStrategy fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return EStrategy_Social;
    L14:
        return EStrategy_VoiceRoom;
    L16:
        return EStrategy_Game;
    L18:
        return EStrategy_Unknown;
    }

    public static EStrategy valueOf(String r1) {
        return (EStrategy) Enum.valueOf(EStrategy.class, r1);
    }

    public static EStrategy[] values() {
        return (EStrategy[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
