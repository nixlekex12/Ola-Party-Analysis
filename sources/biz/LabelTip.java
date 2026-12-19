package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum LabelTip extends Enum<LabelTip> implements WireEnum {
    private static final /* synthetic */ LabelTip[] $VALUES = null;
    public static final ProtoAdapter<LabelTip> ADAPTER = null;
    public static final LabelTip GET_CLG = null;
    public static final LabelTip NONGet_CLG = null;
    public static final LabelTip UNRECOGNIZED = null;
    public static final LabelTip WIN_CLG = null;
    private final int value;

    static {
        LabelTip r0 = new LabelTip("GET_CLG", 0, 0);
        GET_CLG = r0;
        LabelTip r1 = new LabelTip("NONGet_CLG", 1, 1);
        NONGet_CLG = r1;
        LabelTip r3 = new LabelTip("WIN_CLG", 2, 2);
        WIN_CLG = r3;
        LabelTip r5 = new LabelTip("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new LabelTip[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(LabelTip.class);
    }

    private LabelTip(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static LabelTip fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return WIN_CLG;
    L12:
        return NONGet_CLG;
    L14:
        return GET_CLG;
    }

    public static LabelTip valueOf(String r1) {
        return (LabelTip) Enum.valueOf(LabelTip.class, r1);
    }

    public static LabelTip[] values() {
        return (LabelTip[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
