package net.ihago.show.api.pk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriConnect = null;
    public static final Uri UriMatchResult = null;
    public static final Uri UriNone = null;
    public static final Uri UriPKActivityEntry = null;
    public static final Uri UriPKAnchorEntrance = null;
    public static final Uri UriPKChange = null;
    public static final Uri UriPKInvite = null;
    public static final Uri UriToggleMute = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriPKInvite", 1, 1);
        UriPKInvite = r1;
        Uri r3 = new Uri("UriPKChange", 2, 2);
        UriPKChange = r3;
        Uri r5 = new Uri("UriPKActivityEntry", 3, 3);
        UriPKActivityEntry = r5;
        Uri r7 = new Uri("UriConnect", 4, 4);
        UriConnect = r7;
        Uri r9 = new Uri("UriMatchResult", 5, 5);
        UriMatchResult = r9;
        Uri r11 = new Uri("UriPKAnchorEntrance", 6, 6);
        UriPKAnchorEntrance = r11;
        Uri r13 = new Uri("UriToggleMute", 7, 7);
        UriToggleMute = r13;
        Uri r15 = new Uri("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r15;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        switch(r0) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return UriToggleMute;
    L8:
        return UriPKAnchorEntrance;
    L10:
        return UriMatchResult;
    L12:
        return UriConnect;
    L14:
        return UriPKActivityEntry;
    L16:
        return UriPKChange;
    L18:
        return UriPKInvite;
    L20:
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
