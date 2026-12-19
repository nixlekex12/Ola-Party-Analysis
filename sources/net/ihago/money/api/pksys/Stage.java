package net.ihago.money.api.pksys;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Stage extends Enum<Stage> implements WireEnum {
    private static final /* synthetic */ Stage[] $VALUES = null;
    public static final ProtoAdapter<Stage> ADAPTER = null;
    public static final Stage Bronze = null;
    public static final Stage Diamond = null;
    public static final Stage Gold = null;
    public static final Stage King = null;
    public static final Stage None = null;
    public static final Stage Silver = null;
    public static final Stage StarShine = null;
    public static final Stage UNRECOGNIZED = null;
    private final int value;

    static {
        Stage r0 = new Stage("None", 0, 0);
        None = r0;
        Stage r1 = new Stage("Bronze", 1, 1);
        Bronze = r1;
        Stage r3 = new Stage("Silver", 2, 2);
        Silver = r3;
        Stage r5 = new Stage("Gold", 3, 3);
        Gold = r5;
        Stage r7 = new Stage("Diamond", 4, 4);
        Diamond = r7;
        Stage r9 = new Stage("StarShine", 5, 5);
        StarShine = r9;
        Stage r11 = new Stage("King", 6, 6);
        King = r11;
        Stage r13 = new Stage("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new Stage[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(Stage.class);
    }

    private Stage(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Stage fromValue(int r0) {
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
        return King;
    L8:
        return StarShine;
    L10:
        return Diamond;
    L12:
        return Gold;
    L14:
        return Silver;
    L16:
        return Bronze;
    L18:
        return None;
    }

    public static Stage valueOf(String r1) {
        return (Stage) Enum.valueOf(Stage.class, r1);
    }

    public static Stage[] values() {
        return (Stage[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
