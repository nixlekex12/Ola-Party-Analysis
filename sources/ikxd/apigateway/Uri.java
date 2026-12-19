package ikxd.apigateway;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriGetDiscoverPeopleReq = null;
    public static final Uri kUriGetDiscoverPeopleRes = null;
    public static final Uri kUriGetFriendListReq = null;
    public static final Uri kUriGetFriendListRes = null;
    public static final Uri kUriGetHFAFriendsReq = null;
    public static final Uri kUriGetHFAFriendsRes = null;
    public static final Uri kUriGetSuggestFriendsReq = null;
    public static final Uri kUriGetSuggestFriendsRes = null;
    public static final Uri kUriNone = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriNone", 0, 0);
        kUriNone = r0;
        Uri r1 = new Uri("kUriGetFriendListReq", 1, 1);
        kUriGetFriendListReq = r1;
        Uri r3 = new Uri("kUriGetFriendListRes", 2, 2);
        kUriGetFriendListRes = r3;
        Uri r5 = new Uri("kUriGetDiscoverPeopleReq", 3, 3);
        kUriGetDiscoverPeopleReq = r5;
        Uri r7 = new Uri("kUriGetDiscoverPeopleRes", 4, 4);
        kUriGetDiscoverPeopleRes = r7;
        Uri r9 = new Uri("kUriGetSuggestFriendsReq", 5, 5);
        kUriGetSuggestFriendsReq = r9;
        Uri r11 = new Uri("kUriGetSuggestFriendsRes", 6, 6);
        kUriGetSuggestFriendsRes = r11;
        Uri r13 = new Uri("kUriGetHFAFriendsReq", 7, 7);
        kUriGetHFAFriendsReq = r13;
        Uri r15 = new Uri("kUriGetHFAFriendsRes", 8, 8);
        kUriGetHFAFriendsRes = r15;
        Uri r14 = new Uri("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r14;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        switch(r0) {
            case 0: goto L22;
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kUriGetHFAFriendsRes;
    L8:
        return kUriGetHFAFriendsReq;
    L10:
        return kUriGetSuggestFriendsRes;
    L12:
        return kUriGetSuggestFriendsReq;
    L14:
        return kUriGetDiscoverPeopleRes;
    L16:
        return kUriGetDiscoverPeopleReq;
    L18:
        return kUriGetFriendListRes;
    L20:
        return kUriGetFriendListReq;
    L22:
        return kUriNone;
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
