package com.yy.hago.media;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final enum MEBizCode extends Enum<MEBizCode> implements WireEnum {
    private static final /* synthetic */ MEBizCode[] $VALUES = null;
    public static final ProtoAdapter<MEBizCode> ADAPTER = null;
    public static final MEBizCode KArGift = null;
    public static final MEBizCode KAudienceLinkMic = null;
    public static final MEBizCode KKtvLyrics = null;
    public static final MEBizCode UNRECOGNIZED = null;
    public static final MEBizCode kNone = null;
    public static final MEBizCode kVideoPK = null;
    private final int value;

    static {
        MEBizCode r0 = new MEBizCode("kNone", 0, 0);
        kNone = r0;
        MEBizCode r1 = new MEBizCode("kVideoPK", 1, 1);
        kVideoPK = r1;
        MEBizCode r3 = new MEBizCode("KArGift", 2, 2);
        KArGift = r3;
        MEBizCode r5 = new MEBizCode("KAudienceLinkMic", 3, 3);
        KAudienceLinkMic = r5;
        MEBizCode r7 = new MEBizCode("KKtvLyrics", 4, 4);
        KKtvLyrics = r7;
        MEBizCode r9 = new MEBizCode("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new MEBizCode[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(MEBizCode.class);
    }

    private MEBizCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MEBizCode fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return KKtvLyrics;
    L16:
        return KAudienceLinkMic;
    L18:
        return KArGift;
    L20:
        return kVideoPK;
    L22:
        return kNone;
    }

    public static MEBizCode valueOf(String r1) {
        return (MEBizCode) Enum.valueOf(MEBizCode.class, r1);
    }

    public static MEBizCode[] values() {
        return (MEBizCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
