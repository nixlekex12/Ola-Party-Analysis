package net.ihago.channel.srv.themeroom;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MicType extends Enum<MicType> implements WireEnum {
    private static final /* synthetic */ MicType[] $VALUES = null;
    public static final ProtoAdapter<MicType> ADAPTER = null;
    public static final MicType MIC_TYPE_LEFT_RIGHT = null;
    public static final MicType MIC_TYPE_NONE = null;
    public static final MicType MIC_TYPE_NORMAL = null;
    public static final MicType UNRECOGNIZED = null;
    private final int value;

    static {
        MicType r0 = new MicType("MIC_TYPE_NONE", 0, 0);
        MIC_TYPE_NONE = r0;
        MicType r1 = new MicType("MIC_TYPE_NORMAL", 1, 1);
        MIC_TYPE_NORMAL = r1;
        MicType r3 = new MicType("MIC_TYPE_LEFT_RIGHT", 2, 2);
        MIC_TYPE_LEFT_RIGHT = r3;
        MicType r5 = new MicType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MicType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MicType.class);
    }

    private MicType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MicType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return MIC_TYPE_LEFT_RIGHT;
    L12:
        return MIC_TYPE_NORMAL;
    L14:
        return MIC_TYPE_NONE;
    }

    public static MicType valueOf(String r1) {
        return (MicType) Enum.valueOf(MicType.class, r1);
    }

    public static MicType[] values() {
        return (MicType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
