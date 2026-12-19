package ikxd.cproxy;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum WsCode extends Enum<WsCode> implements WireEnum {
    private static final /* synthetic */ WsCode[] $VALUES = null;
    public static final ProtoAdapter<WsCode> ADAPTER = null;
    public static final WsCode UNRECOGNIZED = null;
    public static final WsCode kWsCloseBanned = null;
    public static final WsCode kWsCloseDisconnect = null;
    public static final WsCode kWsCloseForbiddenLoginTestenv = null;
    public static final WsCode kWsCloseKickOff = null;
    public static final WsCode kWsCloseMultiApp = null;
    public static final WsCode kWsCloseTokenInvalid = null;
    public static final WsCode kWsCloseTokenNotAuthorized = null;
    public static final WsCode kWsCloseVersionNS = null;
    public static final WsCode kWsCodeNone = null;
    private final int value;

    static {
        WsCode r0 = new WsCode("kWsCodeNone", 0, 0);
        kWsCodeNone = r0;
        WsCode r1 = new WsCode("kWsCloseKickOff", 1, 4000);
        kWsCloseKickOff = r1;
        WsCode r3 = new WsCode("kWsCloseDisconnect", 2, 4001);
        kWsCloseDisconnect = r3;
        WsCode r5 = new WsCode("kWsCloseBanned", 3, 4002);
        kWsCloseBanned = r5;
        WsCode r7 = new WsCode("kWsCloseVersionNS", 4, 4003);
        kWsCloseVersionNS = r7;
        WsCode r9 = new WsCode("kWsCloseMultiApp", 5, 4004);
        kWsCloseMultiApp = r9;
        WsCode r11 = new WsCode("kWsCloseForbiddenLoginTestenv", 6, 4010);
        kWsCloseForbiddenLoginTestenv = r11;
        WsCode r13 = new WsCode("kWsCloseTokenInvalid", 7, 4101);
        kWsCloseTokenInvalid = r13;
        WsCode r12 = new WsCode("kWsCloseTokenNotAuthorized", 8, 4102);
        kWsCloseTokenNotAuthorized = r12;
        WsCode r10 = new WsCode("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r10;
        $VALUES = new WsCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(WsCode.class);
    }

    private WsCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static WsCode fromValue(int r1) {
        if (r1 == 0) goto L29;
        if (r1 == 4010) goto L27;
        if (r1 == 4101) goto L25;
        if (r1 == 4102) goto L23;
        switch(r1) {
            case 4000: goto L21;
            case 4001: goto L19;
            case 4002: goto L17;
            case 4003: goto L15;
            case 4004: goto L13;
            default: goto L11;
        };
    L11:
        return UNRECOGNIZED;
    L13:
        return kWsCloseMultiApp;
    L15:
        return kWsCloseVersionNS;
    L17:
        return kWsCloseBanned;
    L19:
        return kWsCloseDisconnect;
    L21:
        return kWsCloseKickOff;
    L23:
        return kWsCloseTokenNotAuthorized;
    L25:
        return kWsCloseTokenInvalid;
    L27:
        return kWsCloseForbiddenLoginTestenv;
    L29:
        return kWsCodeNone;
    }

    public static WsCode valueOf(String r1) {
        return (WsCode) Enum.valueOf(WsCode.class, r1);
    }

    public static WsCode[] values() {
        return (WsCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
