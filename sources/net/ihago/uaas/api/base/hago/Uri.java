package net.ihago.uaas.api.base.hago;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kSendAuthorizeMsg = null;
    private final int value;

    static {
        Uri r0 = new Uri("kSendAuthorizeMsg", 0, 0);
        kSendAuthorizeMsg = r0;
        Uri r1 = new Uri("UNRECOGNIZED", 1, -1);
        UNRECOGNIZED = r1;
        $VALUES = new Uri[]{r0, r1};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        if (r0 == 0) goto L6;
        return UNRECOGNIZED;
    L6:
        return kSendAuthorizeMsg;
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
