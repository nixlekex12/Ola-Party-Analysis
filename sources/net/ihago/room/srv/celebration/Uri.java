package net.ihago.room.srv.celebration;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriCustomizedBGChang = null;
    public static final Uri UriGrantedFreeEasyGiftToUser = null;
    public static final Uri UriNone = null;
    public static final Uri UriPrivilegeExpired = null;
    public static final Uri UriRoomConfChange = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriGrantedFreeEasyGiftToUser", 1, 11);
        UriGrantedFreeEasyGiftToUser = r1;
        Uri r3 = new Uri("UriRoomConfChange", 2, 21);
        UriRoomConfChange = r3;
        Uri r5 = new Uri("UriCustomizedBGChang", 3, 22);
        UriCustomizedBGChang = r5;
        Uri r7 = new Uri("UriPrivilegeExpired", 4, 23);
        UriPrivilegeExpired = r7;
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
        if (r1 == 0) goto L17;
        if (r1 == 11) goto L15;
        switch(r1) {
            case 21: goto L13;
            case 22: goto L11;
            case 23: goto L9;
            default: goto L7;
        };
    L7:
        return UNRECOGNIZED;
    L9:
        return UriPrivilegeExpired;
    L11:
        return UriCustomizedBGChang;
    L13:
        return UriRoomConfChange;
    L15:
        return UriGrantedFreeEasyGiftToUser;
    L17:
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
