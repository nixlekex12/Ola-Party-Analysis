package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SpecialChannelEntType extends Enum<SpecialChannelEntType> implements WireEnum {
    private static final /* synthetic */ SpecialChannelEntType[] $VALUES = null;
    public static final ProtoAdapter<SpecialChannelEntType> ADAPTER = null;
    public static final SpecialChannelEntType SpecialChannelEntTypeNone = null;
    public static final SpecialChannelEntType SpecialChannelEntTypeShow = null;
    public static final SpecialChannelEntType SpecialChannelEntTypeSound = null;
    public static final SpecialChannelEntType UNRECOGNIZED = null;
    private final int value;

    static {
        SpecialChannelEntType r0 = new SpecialChannelEntType("SpecialChannelEntTypeNone", 0, 0);
        SpecialChannelEntTypeNone = r0;
        SpecialChannelEntType r1 = new SpecialChannelEntType("SpecialChannelEntTypeSound", 1, 1);
        SpecialChannelEntTypeSound = r1;
        SpecialChannelEntType r3 = new SpecialChannelEntType("SpecialChannelEntTypeShow", 2, 2);
        SpecialChannelEntTypeShow = r3;
        SpecialChannelEntType r5 = new SpecialChannelEntType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new SpecialChannelEntType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(SpecialChannelEntType.class);
    }

    private SpecialChannelEntType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SpecialChannelEntType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return SpecialChannelEntTypeShow;
    L12:
        return SpecialChannelEntTypeSound;
    L14:
        return SpecialChannelEntTypeNone;
    }

    public static SpecialChannelEntType valueOf(String r1) {
        return (SpecialChannelEntType) Enum.valueOf(SpecialChannelEntType.class, r1);
    }

    public static SpecialChannelEntType[] values() {
        return (SpecialChannelEntType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
