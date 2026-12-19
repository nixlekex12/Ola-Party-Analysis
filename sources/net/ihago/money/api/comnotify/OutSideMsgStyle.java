package net.ihago.money.api.comnotify;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum OutSideMsgStyle extends Enum<OutSideMsgStyle> implements WireEnum {
    private static final /* synthetic */ OutSideMsgStyle[] $VALUES = null;
    public static final ProtoAdapter<OutSideMsgStyle> ADAPTER = null;
    public static final OutSideMsgStyle UNRECOGNIZED = null;
    public static final OutSideMsgStyle kOutSideStyleNone = null;
    public static final OutSideMsgStyle kOutSideStyleNormal = null;
    private final int value;

    static {
        OutSideMsgStyle r0 = new OutSideMsgStyle("kOutSideStyleNone", 0, 0);
        kOutSideStyleNone = r0;
        OutSideMsgStyle r1 = new OutSideMsgStyle("kOutSideStyleNormal", 1, 1);
        kOutSideStyleNormal = r1;
        OutSideMsgStyle r3 = new OutSideMsgStyle("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new OutSideMsgStyle[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(OutSideMsgStyle.class);
    }

    private OutSideMsgStyle(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static OutSideMsgStyle fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kOutSideStyleNormal;
    L10:
        return kOutSideStyleNone;
    }

    public static OutSideMsgStyle valueOf(String r1) {
        return (OutSideMsgStyle) Enum.valueOf(OutSideMsgStyle.class, r1);
    }

    public static OutSideMsgStyle[] values() {
        return (OutSideMsgStyle[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
