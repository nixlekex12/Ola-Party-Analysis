package net.ihago.room.api.calculator;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ESpinGame extends Enum<ESpinGame> implements WireEnum {
    private static final /* synthetic */ ESpinGame[] $VALUES = null;
    public static final ProtoAdapter<ESpinGame> ADAPTER = null;
    public static final ESpinGame SpinGameAnimalXXL = null;
    public static final ESpinGame SpinGameBingo = null;
    public static final ESpinGame SpinGameCrazyZoo = null;
    public static final ESpinGame SpinGameLuckyDiamond = null;
    public static final ESpinGame SpinGameNone = null;
    public static final ESpinGame UNRECOGNIZED = null;
    private final int value;

    static {
        ESpinGame r0 = new ESpinGame("SpinGameNone", 0, 0);
        SpinGameNone = r0;
        ESpinGame r1 = new ESpinGame("SpinGameLuckyDiamond", 1, 1);
        SpinGameLuckyDiamond = r1;
        ESpinGame r3 = new ESpinGame("SpinGameBingo", 2, 2);
        SpinGameBingo = r3;
        ESpinGame r5 = new ESpinGame("SpinGameCrazyZoo", 3, 3);
        SpinGameCrazyZoo = r5;
        ESpinGame r7 = new ESpinGame("SpinGameAnimalXXL", 4, 4);
        SpinGameAnimalXXL = r7;
        ESpinGame r9 = new ESpinGame("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ESpinGame[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ESpinGame.class);
    }

    private ESpinGame(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ESpinGame fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return SpinGameAnimalXXL;
    L16:
        return SpinGameCrazyZoo;
    L18:
        return SpinGameBingo;
    L20:
        return SpinGameLuckyDiamond;
    L22:
        return SpinGameNone;
    }

    public static ESpinGame valueOf(String r1) {
        return (ESpinGame) Enum.valueOf(ESpinGame.class, r1);
    }

    public static ESpinGame[] values() {
        return (ESpinGame[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
