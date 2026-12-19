package net.ihago.channel.srv.secretcall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri URI_MAKE_PUBLIC_INFO_NOTIFY = null;
    public static final Uri URI_MATCH_NOTIFY = null;
    public static final Uri URI_NONE = null;
    public static final Uri URI_OP_END_CALL_NOTIFY = null;
    public static final Uri URI_OP_TALKING_TIMEOUT_NOTIFY = null;
    public static final Uri URI_SECRET_TALKING_INVITE = null;
    private final int value;

    static {
        Uri r0 = new Uri("URI_NONE", 0, 0);
        URI_NONE = r0;
        Uri r1 = new Uri("URI_MATCH_NOTIFY", 1, 1);
        URI_MATCH_NOTIFY = r1;
        Uri r3 = new Uri("URI_MAKE_PUBLIC_INFO_NOTIFY", 2, 2);
        URI_MAKE_PUBLIC_INFO_NOTIFY = r3;
        Uri r5 = new Uri("URI_OP_END_CALL_NOTIFY", 3, 3);
        URI_OP_END_CALL_NOTIFY = r5;
        Uri r7 = new Uri("URI_OP_TALKING_TIMEOUT_NOTIFY", 4, 4);
        URI_OP_TALKING_TIMEOUT_NOTIFY = r7;
        Uri r9 = new Uri("URI_SECRET_TALKING_INVITE", 5, 5);
        URI_SECRET_TALKING_INVITE = r9;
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
        return URI_SECRET_TALKING_INVITE;
    L18:
        return URI_OP_TALKING_TIMEOUT_NOTIFY;
    L20:
        return URI_OP_END_CALL_NOTIFY;
    L22:
        return URI_MAKE_PUBLIC_INFO_NOTIFY;
    L24:
        return URI_MATCH_NOTIFY;
    L26:
        return URI_NONE;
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
