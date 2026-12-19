package ikxd.wemeet;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriBannerImagesReq = null;
    public static final Uri kUriBannerImagesRes = null;
    public static final Uri kUriGetLikeListReq = null;
    public static final Uri kUriGetLikeListRes = null;
    public static final Uri kUriLikeOrNotReq = null;
    public static final Uri kUriLikeOrNotRes = null;
    public static final Uri kUriNone = null;
    public static final Uri kUriSwitchGetReq = null;
    public static final Uri kUriSwitchGetRes = null;
    public static final Uri kUriSwitchSetReq = null;
    public static final Uri kUriSwitchSetRes = null;
    public static final Uri kUriUsersReq = null;
    public static final Uri kUriUsersRes = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriNone", 0, 0);
        kUriNone = r0;
        Uri r1 = new Uri("kUriBannerImagesReq", 1, 11);
        kUriBannerImagesReq = r1;
        Uri r3 = new Uri("kUriBannerImagesRes", 2, 12);
        kUriBannerImagesRes = r3;
        Uri r6 = new Uri("kUriUsersReq", 3, 13);
        kUriUsersReq = r6;
        Uri r9 = new Uri("kUriUsersRes", 4, 14);
        kUriUsersRes = r9;
        Uri r12 = new Uri("kUriLikeOrNotReq", 5, 15);
        kUriLikeOrNotReq = r12;
        Uri r10 = new Uri("kUriLikeOrNotRes", 6, 16);
        kUriLikeOrNotRes = r10;
        Uri r7 = new Uri("kUriGetLikeListReq", 7, 17);
        kUriGetLikeListReq = r7;
        Uri r4 = new Uri("kUriGetLikeListRes", 8, 18);
        kUriGetLikeListRes = r4;
        Uri r2 = new Uri("kUriSwitchSetReq", 9, 19);
        kUriSwitchSetReq = r2;
        Uri r14 = new Uri("kUriSwitchSetRes", 10, 20);
        kUriSwitchSetRes = r14;
        Uri r11 = new Uri("kUriSwitchGetReq", 11, 21);
        kUriSwitchGetReq = r11;
        Uri r13 = new Uri("kUriSwitchGetRes", 12, 22);
        kUriSwitchGetRes = r13;
        Uri r5 = new Uri("UNRECOGNIZED", 13, -1);
        UNRECOGNIZED = r5;
        $VALUES = new Uri[]{r0, r1, r3, r6, r9, r12, r10, r7, r4, r2, r14, r11, r13, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        if (r0 == 0) goto L31;
        switch(r0) {
            case 11: goto L29;
            case 12: goto L27;
            case 13: goto L25;
            case 14: goto L23;
            case 15: goto L21;
            case 16: goto L19;
            case 17: goto L17;
            case 18: goto L15;
            case 19: goto L13;
            case 20: goto L11;
            case 21: goto L9;
            case 22: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return kUriSwitchGetRes;
    L9:
        return kUriSwitchGetReq;
    L11:
        return kUriSwitchSetRes;
    L13:
        return kUriSwitchSetReq;
    L15:
        return kUriGetLikeListRes;
    L17:
        return kUriGetLikeListReq;
    L19:
        return kUriLikeOrNotRes;
    L21:
        return kUriLikeOrNotReq;
    L23:
        return kUriUsersRes;
    L25:
        return kUriUsersReq;
    L27:
        return kUriBannerImagesRes;
    L29:
        return kUriBannerImagesReq;
    L31:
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
