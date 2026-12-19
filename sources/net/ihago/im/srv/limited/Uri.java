package net.ihago.im.srv.limited;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri URI_MSGS = null;
    public static final Uri URI_NONE = null;
    private final int value;

    static {
        Uri r0 = new Uri("URI_NONE", 0, 0);
        URI_NONE = r0;
        Uri r1 = new Uri("URI_MSGS", 1, 11);
        URI_MSGS = r1;
        Uri r3 = new Uri("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new Uri[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 11) goto L8;
        return UNRECOGNIZED;
    L8:
        return URI_MSGS;
    L10:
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
