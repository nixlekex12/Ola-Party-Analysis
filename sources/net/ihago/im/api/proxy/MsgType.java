package net.ihago.im.api.proxy;

import com.huawei.hms.android.HwBuildEx;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MsgType extends Enum<MsgType> implements WireEnum {
    private static final /* synthetic */ MsgType[] $VALUES = null;
    public static final ProtoAdapter<MsgType> ADAPTER = null;
    public static final MsgType UNRECOGNIZED = null;
    public static final MsgType kAudio = null;
    public static final MsgType kCustomStart = null;
    public static final MsgType kHagoGroup = null;
    public static final MsgType kImage = null;
    public static final MsgType kText = null;
    public static final MsgType kUrl = null;
    private final int value;

    static {
        MsgType r0 = new MsgType("kText", 0, 0);
        kText = r0;
        MsgType r1 = new MsgType("kImage", 1, 1);
        kImage = r1;
        MsgType r3 = new MsgType("kUrl", 2, 2);
        kUrl = r3;
        MsgType r5 = new MsgType("kAudio", 3, 3);
        kAudio = r5;
        MsgType r7 = new MsgType("kCustomStart", 4, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        kCustomStart = r7;
        MsgType r9 = new MsgType("kHagoGroup", 5, 10001);
        kHagoGroup = r9;
        MsgType r11 = new MsgType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new MsgType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(MsgType.class);
    }

    private MsgType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MsgType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 10000) goto L18;
        if (r1 == 10001) goto L16;
        return UNRECOGNIZED;
    L16:
        return kHagoGroup;
    L18:
        return kCustomStart;
    L20:
        return kAudio;
    L22:
        return kUrl;
    L24:
        return kImage;
    L26:
        return kText;
    }

    public static MsgType valueOf(String r1) {
        return (MsgType) Enum.valueOf(MsgType.class, r1);
    }

    public static MsgType[] values() {
        return (MsgType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
