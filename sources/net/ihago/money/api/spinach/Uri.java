package net.ihago.money.api.spinach;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriAutoStart = null;
    public static final Uri UriCancel = null;
    public static final Uri UriClose = null;
    public static final Uri UriJoin = null;
    public static final Uri UriNone = null;
    public static final Uri UriNotPaid = null;
    public static final Uri UriOpen = null;
    public static final Uri UriResult = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriOpen", 1, 10);
        UriOpen = r1;
        Uri r3 = new Uri("UriClose", 2, 11);
        UriClose = r3;
        Uri r5 = new Uri("UriJoin", 3, 12);
        UriJoin = r5;
        Uri r7 = new Uri("UriCancel", 4, 13);
        UriCancel = r7;
        Uri r9 = new Uri("UriResult", 5, 14);
        UriResult = r9;
        Uri r11 = new Uri("UriAutoStart", 6, 15);
        UriAutoStart = r11;
        Uri r13 = new Uri("UriNotPaid", 7, 16);
        UriNotPaid = r13;
        Uri r12 = new Uri("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r12;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        if (r0 == 0) goto L21;
        switch(r0) {
            case 10: goto L19;
            case 11: goto L17;
            case 12: goto L15;
            case 13: goto L13;
            case 14: goto L11;
            case 15: goto L9;
            case 16: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return UriNotPaid;
    L9:
        return UriAutoStart;
    L11:
        return UriResult;
    L13:
        return UriCancel;
    L15:
        return UriJoin;
    L17:
        return UriClose;
    L19:
        return UriOpen;
    L21:
        return UriNone;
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
