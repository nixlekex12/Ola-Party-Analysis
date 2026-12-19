package net.ihago.money.api.familyparty;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriNone = null;
    public static final Uri UriPartyBegin = null;
    public static final Uri UriPartyCancel = null;
    public static final Uri UriPartyCreate = null;
    public static final Uri UriPartyEnd = null;
    public static final Uri UriPartyPrepare = null;
    public static final Uri UriRebateLvChange = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriPartyCreate", 1, 1);
        UriPartyCreate = r1;
        Uri r3 = new Uri("UriPartyCancel", 2, 2);
        UriPartyCancel = r3;
        Uri r5 = new Uri("UriPartyBegin", 3, 3);
        UriPartyBegin = r5;
        Uri r7 = new Uri("UriPartyEnd", 4, 4);
        UriPartyEnd = r7;
        Uri r9 = new Uri("UriPartyPrepare", 5, 5);
        UriPartyPrepare = r9;
        Uri r11 = new Uri("UriRebateLvChange", 6, 6);
        UriRebateLvChange = r11;
        Uri r13 = new Uri("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return UriRebateLvChange;
    L8:
        return UriPartyPrepare;
    L10:
        return UriPartyEnd;
    L12:
        return UriPartyBegin;
    L14:
        return UriPartyCancel;
    L16:
        return UriPartyCreate;
    L18:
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
