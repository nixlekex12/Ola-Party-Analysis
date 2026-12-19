package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RLabel extends Enum<RLabel> implements WireEnum {
    private static final /* synthetic */ RLabel[] $VALUES = null;
    public static final ProtoAdapter<RLabel> ADAPTER = null;
    public static final RLabel HotLabel = null;
    public static final RLabel Mora = null;
    public static final RLabel New = null;
    public static final RLabel NoneLabel = null;
    public static final RLabel OfficialLabel = null;
    public static final RLabel RedPacket = null;
    public static final RLabel UNRECOGNIZED = null;
    private final int value;

    static {
        RLabel r0 = new RLabel("NoneLabel", 0, 0);
        NoneLabel = r0;
        RLabel r1 = new RLabel("HotLabel", 1, 1);
        HotLabel = r1;
        RLabel r3 = new RLabel("OfficialLabel", 2, 2);
        OfficialLabel = r3;
        RLabel r5 = new RLabel("RedPacket", 3, 3);
        RedPacket = r5;
        RLabel r7 = new RLabel("Mora", 4, 4);
        Mora = r7;
        RLabel r9 = new RLabel("New", 5, 5);
        New = r9;
        RLabel r11 = new RLabel("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new RLabel[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(RLabel.class);
    }

    private RLabel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RLabel fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return New;
    L18:
        return Mora;
    L20:
        return RedPacket;
    L22:
        return OfficialLabel;
    L24:
        return HotLabel;
    L26:
        return NoneLabel;
    }

    public static RLabel valueOf(String r1) {
        return (RLabel) Enum.valueOf(RLabel.class, r1);
    }

    public static RLabel[] values() {
        return (RLabel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
