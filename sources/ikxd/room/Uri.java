package ikxd.room;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriChangeToBackgroundReq = null;
    public static final Uri kUriChangeToBackgroundRes = null;
    public static final Uri kUriHeartbeatReq = null;
    public static final Uri kUriHeartbeatRes = null;
    public static final Uri kUriJoinRoomReq = null;
    public static final Uri kUriJoinRoomRes = null;
    public static final Uri kUriLeaveRoomReq = null;
    public static final Uri kUriLeaveRoomRes = null;
    public static final Uri kUriMicOperateReq = null;
    public static final Uri kUriMicOperateRes = null;
    public static final Uri kUriNone = null;
    public static final Uri kUriStatusNotify = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriNone", 0, 0);
        kUriNone = r0;
        Uri r1 = new Uri("kUriHeartbeatReq", 1, 11);
        kUriHeartbeatReq = r1;
        Uri r3 = new Uri("kUriHeartbeatRes", 2, 12);
        kUriHeartbeatRes = r3;
        Uri r6 = new Uri("kUriMicOperateReq", 3, 13);
        kUriMicOperateReq = r6;
        Uri r9 = new Uri("kUriMicOperateRes", 4, 14);
        kUriMicOperateRes = r9;
        Uri r12 = new Uri("kUriJoinRoomReq", 5, 15);
        kUriJoinRoomReq = r12;
        Uri r13 = new Uri("kUriJoinRoomRes", 6, 16);
        kUriJoinRoomRes = r13;
        Uri r10 = new Uri("kUriLeaveRoomReq", 7, 17);
        kUriLeaveRoomReq = r10;
        Uri r7 = new Uri("kUriLeaveRoomRes", 8, 18);
        kUriLeaveRoomRes = r7;
        Uri r4 = new Uri("kUriStatusNotify", 9, 19);
        kUriStatusNotify = r4;
        Uri r2 = new Uri("kUriChangeToBackgroundReq", 10, 20);
        kUriChangeToBackgroundReq = r2;
        Uri r11 = new Uri("kUriChangeToBackgroundRes", 11, 21);
        kUriChangeToBackgroundRes = r11;
        Uri r14 = new Uri("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r14;
        $VALUES = new Uri[]{r0, r1, r3, r6, r9, r12, r13, r10, r7, r4, r2, r11, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        if (r0 == 0) goto L29;
        switch(r0) {
            case 11: goto L27;
            case 12: goto L25;
            case 13: goto L23;
            case 14: goto L21;
            case 15: goto L19;
            case 16: goto L17;
            case 17: goto L15;
            case 18: goto L13;
            case 19: goto L11;
            case 20: goto L9;
            case 21: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return kUriChangeToBackgroundRes;
    L9:
        return kUriChangeToBackgroundReq;
    L11:
        return kUriStatusNotify;
    L13:
        return kUriLeaveRoomRes;
    L15:
        return kUriLeaveRoomReq;
    L17:
        return kUriJoinRoomRes;
    L19:
        return kUriJoinRoomReq;
    L21:
        return kUriMicOperateRes;
    L23:
        return kUriMicOperateReq;
    L25:
        return kUriHeartbeatRes;
    L27:
        return kUriHeartbeatReq;
    L29:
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
