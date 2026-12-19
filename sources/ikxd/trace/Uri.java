package ikxd.trace;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriTraceGetUploadNotifyHistroyReq = null;
    public static final Uri kUriTraceGetUploadNotifyHistroyRes = null;
    public static final Uri kUriTraceUploadNotify = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriTraceUploadNotify", 0, 0);
        kUriTraceUploadNotify = r0;
        Uri r1 = new Uri("kUriTraceGetUploadNotifyHistroyReq", 1, 1);
        kUriTraceGetUploadNotifyHistroyReq = r1;
        Uri r3 = new Uri("kUriTraceGetUploadNotifyHistroyRes", 2, 2);
        kUriTraceGetUploadNotifyHistroyRes = r3;
        Uri r5 = new Uri("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new Uri[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kUriTraceGetUploadNotifyHistroyRes;
    L12:
        return kUriTraceGetUploadNotifyHistroyReq;
    L14:
        return kUriTraceUploadNotify;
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
