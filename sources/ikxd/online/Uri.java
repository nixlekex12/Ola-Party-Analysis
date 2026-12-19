package ikxd.online;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kOnlineUriNone = null;
    public static final Uri kUriGetUserStatusReq = null;
    public static final Uri kUriGetUserStatusRes = null;
    public static final Uri kUriHeartBeatReq = null;
    public static final Uri kUriHeartBeatRes = null;
    private final int value;

    static {
        Uri r0 = new Uri("kOnlineUriNone", 0, 0);
        kOnlineUriNone = r0;
        Uri r1 = new Uri("kUriGetUserStatusReq", 1, 1);
        kUriGetUserStatusReq = r1;
        Uri r3 = new Uri("kUriGetUserStatusRes", 2, 2);
        kUriGetUserStatusRes = r3;
        Uri r5 = new Uri("kUriHeartBeatReq", 3, 3);
        kUriHeartBeatReq = r5;
        Uri r7 = new Uri("kUriHeartBeatRes", 4, 4);
        kUriHeartBeatRes = r7;
        Uri r9 = new Uri("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kUriHeartBeatRes;
    L16:
        return kUriHeartBeatReq;
    L18:
        return kUriGetUserStatusRes;
    L20:
        return kUriGetUserStatusReq;
    L22:
        return kOnlineUriNone;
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
