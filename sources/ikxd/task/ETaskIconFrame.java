package ikxd.task;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ETaskIconFrame extends Enum<ETaskIconFrame> implements WireEnum {
    private static final /* synthetic */ ETaskIconFrame[] $VALUES = null;
    public static final ProtoAdapter<ETaskIconFrame> ADAPTER = null;
    public static final ETaskIconFrame ETaskIconFrameCopper = null;
    public static final ETaskIconFrame ETaskIconFrameGoldJunior = null;
    public static final ETaskIconFrame ETaskIconFrameGoldMiddleg = null;
    public static final ETaskIconFrame ETaskIconFrameGoldSuperior = null;
    public static final ETaskIconFrame ETaskIconFrameSilver = null;
    public static final ETaskIconFrame ETaskIconFrameUnknown = null;
    public static final ETaskIconFrame UNRECOGNIZED = null;
    private final int value;

    static {
        ETaskIconFrame r0 = new ETaskIconFrame("ETaskIconFrameUnknown", 0, 0);
        ETaskIconFrameUnknown = r0;
        ETaskIconFrame r1 = new ETaskIconFrame("ETaskIconFrameCopper", 1, 1);
        ETaskIconFrameCopper = r1;
        ETaskIconFrame r3 = new ETaskIconFrame("ETaskIconFrameSilver", 2, 2);
        ETaskIconFrameSilver = r3;
        ETaskIconFrame r5 = new ETaskIconFrame("ETaskIconFrameGoldJunior", 3, 3);
        ETaskIconFrameGoldJunior = r5;
        ETaskIconFrame r7 = new ETaskIconFrame("ETaskIconFrameGoldMiddleg", 4, 4);
        ETaskIconFrameGoldMiddleg = r7;
        ETaskIconFrame r9 = new ETaskIconFrame("ETaskIconFrameGoldSuperior", 5, 5);
        ETaskIconFrameGoldSuperior = r9;
        ETaskIconFrame r11 = new ETaskIconFrame("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ETaskIconFrame[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ETaskIconFrame.class);
    }

    private ETaskIconFrame(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ETaskIconFrame fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return ETaskIconFrameGoldSuperior;
    L18:
        return ETaskIconFrameGoldMiddleg;
    L20:
        return ETaskIconFrameGoldJunior;
    L22:
        return ETaskIconFrameSilver;
    L24:
        return ETaskIconFrameCopper;
    L26:
        return ETaskIconFrameUnknown;
    }

    public static ETaskIconFrame valueOf(String r1) {
        return (ETaskIconFrame) Enum.valueOf(ETaskIconFrame.class, r1);
    }

    public static ETaskIconFrame[] values() {
        return (ETaskIconFrame[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
