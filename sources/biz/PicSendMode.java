package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum PicSendMode extends Enum<PicSendMode> implements WireEnum {
    private static final /* synthetic */ PicSendMode[] $VALUES = null;
    public static final ProtoAdapter<PicSendMode> ADAPTER = null;
    public static final PicSendMode PSM_DISABLE = null;
    public static final PicSendMode PSM_ENABLE = null;
    public static final PicSendMode UNRECOGNIZED = null;
    private final int value;

    static {
        PicSendMode r0 = new PicSendMode("PSM_ENABLE", 0, 0);
        PSM_ENABLE = r0;
        PicSendMode r1 = new PicSendMode("PSM_DISABLE", 1, 1);
        PSM_DISABLE = r1;
        PicSendMode r3 = new PicSendMode("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new PicSendMode[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(PicSendMode.class);
    }

    private PicSendMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PicSendMode fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return PSM_DISABLE;
    L10:
        return PSM_ENABLE;
    }

    public static PicSendMode valueOf(String r1) {
        return (PicSendMode) Enum.valueOf(PicSendMode.class, r1);
    }

    public static PicSendMode[] values() {
        return (PicSendMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
