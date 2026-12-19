package ikxd.cproxy;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriHeartbeatReq = null;
    public static final Uri kUriHeartbeatRes = null;
    public static final Uri kUriJoinRoomReq = null;
    public static final Uri kUriJoinRoomRes = null;
    public static final Uri kUriLeaveRoomReq = null;
    public static final Uri kUriLeaveRoomRes = null;
    public static final Uri kUriNone = null;
    public static final Uri kUriProbeNotify = null;
    public static final Uri kUriToastNotify = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriNone", 0, 0);
        kUriNone = r0;
        Uri r1 = new Uri("kUriToastNotify", 1, 11);
        kUriToastNotify = r1;
        Uri r3 = new Uri("kUriJoinRoomReq", 2, 12);
        kUriJoinRoomReq = r3;
        Uri r5 = new Uri("kUriJoinRoomRes", 3, 13);
        kUriJoinRoomRes = r5;
        Uri r7 = new Uri("kUriLeaveRoomReq", 4, 14);
        kUriLeaveRoomReq = r7;
        Uri r9 = new Uri("kUriLeaveRoomRes", 5, 15);
        kUriLeaveRoomRes = r9;
        Uri r11 = new Uri("kUriHeartbeatReq", 6, 16);
        kUriHeartbeatReq = r11;
        Uri r13 = new Uri("kUriHeartbeatRes", 7, 17);
        kUriHeartbeatRes = r13;
        Uri r12 = new Uri("kUriProbeNotify", 8, 18);
        kUriProbeNotify = r12;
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
            case 11: goto L21;
            case 12: goto L19;
            case 13: goto L17;
            case 14: goto L15;
            case 15: goto L13;
            case 16: goto L11;
            case 17: goto L9;
            case 18: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return kUriProbeNotify;
    L9:
        return kUriHeartbeatRes;
    L11:
        return kUriHeartbeatReq;
    L13:
        return kUriLeaveRoomRes;
    L15:
        return kUriLeaveRoomReq;
    L17:
        return kUriJoinRoomRes;
    L19:
        return kUriJoinRoomReq;
    L21:
        return kUriToastNotify;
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
