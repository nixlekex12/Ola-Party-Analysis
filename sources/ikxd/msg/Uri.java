package ikxd.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriAckMsgReq = null;
    public static final Uri kUriAckMsgRes = null;
    public static final Uri kUriBanInfoReq = null;
    public static final Uri kUriBanInfoRes = null;
    public static final Uri kUriBanPushNotifyReq = null;
    public static final Uri kUriBanPushNotifyRes = null;
    public static final Uri kUriInvalidProtocol = null;
    public static final Uri kUriNotifyPullMsg = null;
    public static final Uri kUriPullMsgReq = null;
    public static final Uri kUriPullMsgRes = null;
    public static final Uri kUriRegTokenReq = null;
    public static final Uri kUriRegTokenRes = null;
    public static final Uri kUriSendMsgReq = null;
    public static final Uri kUriSendMsgRes = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriInvalidProtocol", 0, 0);
        kUriInvalidProtocol = r0;
        Uri r1 = new Uri("kUriSendMsgReq", 1, 1);
        kUriSendMsgReq = r1;
        Uri r3 = new Uri("kUriSendMsgRes", 2, 2);
        kUriSendMsgRes = r3;
        Uri r5 = new Uri("kUriNotifyPullMsg", 3, 3);
        kUriNotifyPullMsg = r5;
        Uri r7 = new Uri("kUriPullMsgReq", 4, 4);
        kUriPullMsgReq = r7;
        Uri r9 = new Uri("kUriPullMsgRes", 5, 5);
        kUriPullMsgRes = r9;
        Uri r11 = new Uri("kUriAckMsgReq", 6, 6);
        kUriAckMsgReq = r11;
        Uri r13 = new Uri("kUriAckMsgRes", 7, 7);
        kUriAckMsgRes = r13;
        Uri r15 = new Uri("kUriRegTokenReq", 8, 8);
        kUriRegTokenReq = r15;
        Uri r14 = new Uri("kUriRegTokenRes", 9, 9);
        kUriRegTokenRes = r14;
        Uri r12 = new Uri("kUriBanPushNotifyReq", 10, 10);
        kUriBanPushNotifyReq = r12;
        Uri r10 = new Uri("kUriBanPushNotifyRes", 11, 11);
        kUriBanPushNotifyRes = r10;
        Uri r8 = new Uri("kUriBanInfoReq", 12, 12);
        kUriBanInfoReq = r8;
        Uri r6 = new Uri("kUriBanInfoRes", 13, 13);
        kUriBanInfoRes = r6;
        Uri r4 = new Uri("UNRECOGNIZED", 14, -1);
        UNRECOGNIZED = r4;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        switch(r0) {
            case 0: goto L32;
            case 1: goto L30;
            case 2: goto L28;
            case 3: goto L26;
            case 4: goto L24;
            case 5: goto L22;
            case 6: goto L20;
            case 7: goto L18;
            case 8: goto L16;
            case 9: goto L14;
            case 10: goto L12;
            case 11: goto L10;
            case 12: goto L8;
            case 13: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kUriBanInfoRes;
    L8:
        return kUriBanInfoReq;
    L10:
        return kUriBanPushNotifyRes;
    L12:
        return kUriBanPushNotifyReq;
    L14:
        return kUriRegTokenRes;
    L16:
        return kUriRegTokenReq;
    L18:
        return kUriAckMsgRes;
    L20:
        return kUriAckMsgReq;
    L22:
        return kUriPullMsgRes;
    L24:
        return kUriPullMsgReq;
    L26:
        return kUriNotifyPullMsg;
    L28:
        return kUriSendMsgRes;
    L30:
        return kUriSendMsgReq;
    L32:
        return kUriInvalidProtocol;
    }

    public static Uri valueOf(String r1) {
        return (Uri) Enum.valueOf(Uri.class, r1);
    }

    public static Uri[] values() {
        return (Uri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
