package ikxd.appweb;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriGetGameKVReq = null;
    public static final Uri kUriGetGameKVRes = null;
    public static final Uri kUriNewGameKVNotify = null;
    public static final Uri kUriNone = null;
    public static final Uri kUriTransMsgToServerReq = null;
    public static final Uri kUriTransMsgToServerRes = null;
    public static final Uri kUriTransMsgToWebNotify = null;
    public static final Uri kUriTransMsgToWebReq = null;
    public static final Uri kUriTransMsgToWebRes = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriNone", 0, 0);
        kUriNone = r0;
        Uri r1 = new Uri("kUriGetGameKVReq", 1, 23);
        kUriGetGameKVReq = r1;
        Uri r3 = new Uri("kUriGetGameKVRes", 2, 24);
        kUriGetGameKVRes = r3;
        Uri r5 = new Uri("kUriTransMsgToWebReq", 3, 25);
        kUriTransMsgToWebReq = r5;
        Uri r7 = new Uri("kUriTransMsgToWebRes", 4, 26);
        kUriTransMsgToWebRes = r7;
        Uri r9 = new Uri("kUriTransMsgToServerReq", 5, 27);
        kUriTransMsgToServerReq = r9;
        Uri r11 = new Uri("kUriTransMsgToServerRes", 6, 28);
        kUriTransMsgToServerRes = r11;
        Uri r13 = new Uri("kUriNewGameKVNotify", 7, 29);
        kUriNewGameKVNotify = r13;
        Uri r12 = new Uri("kUriTransMsgToWebNotify", 8, 30);
        kUriTransMsgToWebNotify = r12;
        Uri r10 = new Uri("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r10;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        if (r0 == 0) goto L23;
        switch(r0) {
            case 23: goto L21;
            case 24: goto L19;
            case 25: goto L17;
            case 26: goto L15;
            case 27: goto L13;
            case 28: goto L11;
            case 29: goto L9;
            case 30: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return kUriTransMsgToWebNotify;
    L9:
        return kUriNewGameKVNotify;
    L11:
        return kUriTransMsgToServerRes;
    L13:
        return kUriTransMsgToServerReq;
    L15:
        return kUriTransMsgToWebRes;
    L17:
        return kUriTransMsgToWebReq;
    L19:
        return kUriGetGameKVRes;
    L21:
        return kUriGetGameKVReq;
    L23:
        return kUriNone;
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
