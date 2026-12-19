package ikxd.through;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriSendMessageNotify = null;
    public static final Uri kUriSendMessageReq = null;
    public static final Uri kUriSendMessageRes = null;
    public static final Uri kUriWebMessageNotify = null;
    public static final Uri kUriWebMessageReq = null;
    public static final Uri kUriWebMessageRes = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriSendMessageReq", 0, 0);
        kUriSendMessageReq = r0;
        Uri r1 = new Uri("kUriSendMessageRes", 1, 1);
        kUriSendMessageRes = r1;
        Uri r3 = new Uri("kUriSendMessageNotify", 2, 2);
        kUriSendMessageNotify = r3;
        Uri r5 = new Uri("kUriWebMessageReq", 3, 3);
        kUriWebMessageReq = r5;
        Uri r7 = new Uri("kUriWebMessageRes", 4, 4);
        kUriWebMessageRes = r7;
        Uri r9 = new Uri("kUriWebMessageNotify", 5, 5);
        kUriWebMessageNotify = r9;
        Uri r11 = new Uri("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return kUriWebMessageNotify;
    L18:
        return kUriWebMessageRes;
    L20:
        return kUriWebMessageReq;
    L22:
        return kUriSendMessageNotify;
    L24:
        return kUriSendMessageRes;
    L26:
        return kUriSendMessageReq;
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
