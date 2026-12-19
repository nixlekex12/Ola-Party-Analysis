package net.ihago.money.api.throwthunder;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EUri extends Enum<EUri> implements WireEnum {
    private static final /* synthetic */ EUri[] $VALUES = null;
    public static final ProtoAdapter<EUri> ADAPTER = null;
    public static final EUri UNRECOGNIZED = null;
    public static final EUri Uri_Force_End = null;
    public static final EUri Uri_Mic_Thunder = null;
    public static final EUri Uri_None = null;
    public static final EUri Uri_Pop_Guide = null;
    public static final EUri Uri_Ready_Game = null;
    public static final EUri Uri_Refresh_Time = null;
    public static final EUri Uri_Thunder_Res = null;
    private final int value;

    static {
        EUri r0 = new EUri("Uri_None", 0, 0);
        Uri_None = r0;
        EUri r1 = new EUri("Uri_Mic_Thunder", 1, 1);
        Uri_Mic_Thunder = r1;
        EUri r3 = new EUri("Uri_Thunder_Res", 2, 2);
        Uri_Thunder_Res = r3;
        EUri r5 = new EUri("Uri_Pop_Guide", 3, 3);
        Uri_Pop_Guide = r5;
        EUri r7 = new EUri("Uri_Force_End", 4, 4);
        Uri_Force_End = r7;
        EUri r9 = new EUri("Uri_Refresh_Time", 5, 5);
        Uri_Refresh_Time = r9;
        EUri r11 = new EUri("Uri_Ready_Game", 6, 6);
        Uri_Ready_Game = r11;
        EUri r13 = new EUri("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new EUri[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(EUri.class);
    }

    private EUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EUri fromValue(int r0) {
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
        return Uri_Ready_Game;
    L8:
        return Uri_Refresh_Time;
    L10:
        return Uri_Force_End;
    L12:
        return Uri_Pop_Guide;
    L14:
        return Uri_Thunder_Res;
    L16:
        return Uri_Mic_Thunder;
    L18:
        return Uri_None;
    }

    public static EUri valueOf(String r1) {
        return (EUri) Enum.valueOf(EUri.class, r1);
    }

    public static EUri[] values() {
        return (EUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
