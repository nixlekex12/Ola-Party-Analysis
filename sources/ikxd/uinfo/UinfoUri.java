package ikxd.uinfo;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum UinfoUri extends Enum<UinfoUri> implements WireEnum {
    private static final /* synthetic */ UinfoUri[] $VALUES = null;
    public static final ProtoAdapter<UinfoUri> ADAPTER = null;
    public static final UinfoUri UNRECOGNIZED = null;
    public static final UinfoUri kUriUinfoGetBindAccountReq = null;
    public static final UinfoUri kUriUinfoGetBindAccountRes = null;
    public static final UinfoUri kUriUinfoGetImTitleReq = null;
    public static final UinfoUri kUriUinfoGetImTitleRes = null;
    public static final UinfoUri kUriUinfoGetPageTitleReq = null;
    public static final UinfoUri kUriUinfoGetPageTitleRes = null;
    public static final UinfoUri kUriUinfoGetTitleNotify = null;
    public static final UinfoUri kUriUinfoGetUinfoByAccountReq = null;
    public static final UinfoUri kUriUinfoGetUinfoByAccountRes = null;
    public static final UinfoUri kUriUinfoGetUinfoByUidReq = null;
    public static final UinfoUri kUriUinfoGetUinfoReq = null;
    public static final UinfoUri kUriUinfoGetUinfoRes = null;
    public static final UinfoUri kUriUinfoGetUserLoginInfoReq = null;
    public static final UinfoUri kUriUinfoGetUserLoginInfoRes = null;
    public static final UinfoUri kUriUinfoLoginReq = null;
    public static final UinfoUri kUriUinfoLoginRes = null;
    public static final UinfoUri kUriUinfoReportTitleTaskReq = null;
    public static final UinfoUri kUriUinfoReportTitleTaskRes = null;
    public static final UinfoUri kUriUinfoUpdateAvatarReq = null;
    public static final UinfoUri kUriUinfoUpdateAvatarRes = null;
    public static final UinfoUri kUriUinfoUpdateReq = null;
    public static final UinfoUri kUriUinfoUpdateRes = null;
    public static final UinfoUri kUriUinfoUriNone = null;
    private final int value;

    static {
        UinfoUri r0 = new UinfoUri("kUriUinfoUriNone", 0, 0);
        kUriUinfoUriNone = r0;
        UinfoUri r1 = new UinfoUri("kUriUinfoReportTitleTaskReq", 1, 1);
        kUriUinfoReportTitleTaskReq = r1;
        UinfoUri r3 = new UinfoUri("kUriUinfoReportTitleTaskRes", 2, 2);
        kUriUinfoReportTitleTaskRes = r3;
        UinfoUri r5 = new UinfoUri("kUriUinfoGetTitleNotify", 3, 3);
        kUriUinfoGetTitleNotify = r5;
        UinfoUri r7 = new UinfoUri("kUriUinfoGetImTitleReq", 4, 4);
        kUriUinfoGetImTitleReq = r7;
        UinfoUri r9 = new UinfoUri("kUriUinfoGetImTitleRes", 5, 5);
        kUriUinfoGetImTitleRes = r9;
        UinfoUri r11 = new UinfoUri("kUriUinfoGetPageTitleReq", 6, 6);
        kUriUinfoGetPageTitleReq = r11;
        UinfoUri r13 = new UinfoUri("kUriUinfoGetPageTitleRes", 7, 7);
        kUriUinfoGetPageTitleRes = r13;
        UinfoUri r15 = new UinfoUri("kUriUinfoLoginReq", 8, 1001);
        kUriUinfoLoginReq = r15;
        UinfoUri r10 = new UinfoUri("kUriUinfoLoginRes", 9, 1002);
        kUriUinfoLoginRes = r10;
        UinfoUri r8 = new UinfoUri("kUriUinfoUpdateReq", 10, 1003);
        kUriUinfoUpdateReq = r8;
        UinfoUri r6 = new UinfoUri("kUriUinfoUpdateRes", 11, 1004);
        kUriUinfoUpdateRes = r6;
        UinfoUri r4 = new UinfoUri("kUriUinfoUpdateAvatarReq", 12, 1005);
        kUriUinfoUpdateAvatarReq = r4;
        UinfoUri r2 = new UinfoUri("kUriUinfoUpdateAvatarRes", 13, 1006);
        kUriUinfoUpdateAvatarRes = r2;
        UinfoUri r12 = new UinfoUri("kUriUinfoGetUinfoReq", 14, 1007);
        kUriUinfoGetUinfoReq = r12;
        UinfoUri r14 = new UinfoUri("kUriUinfoGetUinfoRes", 15, 1008);
        kUriUinfoGetUinfoRes = r14;
        UinfoUri r16 = new UinfoUri("kUriUinfoGetUserLoginInfoReq", 16, 1009);
        kUriUinfoGetUserLoginInfoReq = r16;
        UinfoUri r17 = new UinfoUri("kUriUinfoGetUserLoginInfoRes", 17, 1010);
        kUriUinfoGetUserLoginInfoRes = r17;
        UinfoUri r18 = new UinfoUri("kUriUinfoGetBindAccountReq", 18, 1011);
        kUriUinfoGetBindAccountReq = r18;
        UinfoUri r19 = new UinfoUri("kUriUinfoGetBindAccountRes", 19, 1012);
        kUriUinfoGetBindAccountRes = r19;
        UinfoUri r20 = new UinfoUri("kUriUinfoGetUinfoByUidReq", 20, 1013);
        kUriUinfoGetUinfoByUidReq = r20;
        UinfoUri r21 = new UinfoUri("kUriUinfoGetUinfoByAccountReq", 21, 1014);
        kUriUinfoGetUinfoByAccountReq = r21;
        UinfoUri r22 = new UinfoUri("kUriUinfoGetUinfoByAccountRes", 22, 1015);
        kUriUinfoGetUinfoByAccountRes = r22;
        UinfoUri r23 = new UinfoUri("UNRECOGNIZED", 23, -1);
        UNRECOGNIZED = r23;
        $VALUES = new UinfoUri[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r10, r8, r6, r4, r2, r12, r14, r16, r17, r18, r19, r20, r21, r22, r23};
        ADAPTER = ProtoAdapter.newEnumAdapter(UinfoUri.class);
    }

    private UinfoUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UinfoUri fromValue(int r0) {
        switch(r0) {
            case 0: goto L51;
            case 1: goto L49;
            case 2: goto L47;
            case 3: goto L45;
            case 4: goto L43;
            case 5: goto L41;
            case 6: goto L39;
            case 7: goto L37;
            default: goto L3;
        };
    L3:
        switch(r0) {
            case 1001: goto L35;
            case 1002: goto L33;
            case 1003: goto L31;
            case 1004: goto L29;
            case 1005: goto L27;
            case 1006: goto L25;
            case 1007: goto L23;
            case 1008: goto L21;
            case 1009: goto L19;
            case 1010: goto L17;
            case 1011: goto L15;
            case 1012: goto L13;
            case 1013: goto L11;
            case 1014: goto L9;
            case 1015: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return kUriUinfoGetUinfoByAccountRes;
    L9:
        return kUriUinfoGetUinfoByAccountReq;
    L11:
        return kUriUinfoGetUinfoByUidReq;
    L13:
        return kUriUinfoGetBindAccountRes;
    L15:
        return kUriUinfoGetBindAccountReq;
    L17:
        return kUriUinfoGetUserLoginInfoRes;
    L19:
        return kUriUinfoGetUserLoginInfoReq;
    L21:
        return kUriUinfoGetUinfoRes;
    L23:
        return kUriUinfoGetUinfoReq;
    L25:
        return kUriUinfoUpdateAvatarRes;
    L27:
        return kUriUinfoUpdateAvatarReq;
    L29:
        return kUriUinfoUpdateRes;
    L31:
        return kUriUinfoUpdateReq;
    L33:
        return kUriUinfoLoginRes;
    L35:
        return kUriUinfoLoginReq;
    L37:
        return kUriUinfoGetPageTitleRes;
    L39:
        return kUriUinfoGetPageTitleReq;
    L41:
        return kUriUinfoGetImTitleRes;
    L43:
        return kUriUinfoGetImTitleReq;
    L45:
        return kUriUinfoGetTitleNotify;
    L47:
        return kUriUinfoReportTitleTaskRes;
    L49:
        return kUriUinfoReportTitleTaskReq;
    L51:
        return kUriUinfoUriNone;
    }

    public static UinfoUri valueOf(String r1) {
        return (UinfoUri) Enum.valueOf(UinfoUri.class, r1);
    }

    public static UinfoUri[] values() {
        return (UinfoUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
