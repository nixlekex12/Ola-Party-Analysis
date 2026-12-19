package ikxd.relation;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriAddBlackListReq = null;
    public static final Uri kUriAddBlackListRes = null;
    public static final Uri kUriAddFriendNotify = null;
    public static final Uri kUriAddFriendReq = null;
    public static final Uri kUriAddFriendRes = null;
    public static final Uri kUriBatchSetVerifyReq = null;
    public static final Uri kUriBatchSetVerifyRes = null;
    public static final Uri kUriCheckRelationReq = null;
    public static final Uri kUriCheckRelationRes = null;
    public static final Uri kUriGetBlackListReq = null;
    public static final Uri kUriGetBlackListRes = null;
    public static final Uri kUriGetFriendListReq = null;
    public static final Uri kUriGetFriendListRes = null;
    public static final Uri kUriGetFriendMsgsReq = null;
    public static final Uri kUriGetFriendMsgsRes = null;
    public static final Uri kUriRemoveBlackListReq = null;
    public static final Uri kUriRemoveBlackListRes = null;
    public static final Uri kUriRemoveFriendNotify = null;
    public static final Uri kUriRemoveFriendReq = null;
    public static final Uri kUriRemoveFriendRes = null;
    public static final Uri kUriSetFriendVerifyNotify = null;
    public static final Uri kUriSetFriendVerifyReq = null;
    public static final Uri kUriSetFriendVerifyRes = null;
    public static final Uri kUriUploadFacebookFriendReq = null;
    public static final Uri kUriUploadFacebookFriendRes = null;
    public static final Uri kUriUriNone = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriUriNone", 0, 0);
        kUriUriNone = r0;
        Uri r1 = new Uri("kUriAddFriendReq", 1, 1);
        kUriAddFriendReq = r1;
        Uri r3 = new Uri("kUriAddFriendRes", 2, 2);
        kUriAddFriendRes = r3;
        Uri r5 = new Uri("kUriAddFriendNotify", 3, 3);
        kUriAddFriendNotify = r5;
        Uri r7 = new Uri("kUriSetFriendVerifyReq", 4, 4);
        kUriSetFriendVerifyReq = r7;
        Uri r9 = new Uri("kUriSetFriendVerifyRes", 5, 5);
        kUriSetFriendVerifyRes = r9;
        Uri r11 = new Uri("kUriSetFriendVerifyNotify", 6, 6);
        kUriSetFriendVerifyNotify = r11;
        Uri r13 = new Uri("kUriBatchSetVerifyReq", 7, 7);
        kUriBatchSetVerifyReq = r13;
        Uri r15 = new Uri("kUriBatchSetVerifyRes", 8, 8);
        kUriBatchSetVerifyRes = r15;
        Uri r14 = new Uri("kUriGetFriendListReq", 9, 9);
        kUriGetFriendListReq = r14;
        Uri r12 = new Uri("kUriGetFriendListRes", 10, 10);
        kUriGetFriendListRes = r12;
        Uri r10 = new Uri("kUriGetFriendMsgsReq", 11, 11);
        kUriGetFriendMsgsReq = r10;
        Uri r8 = new Uri("kUriGetFriendMsgsRes", 12, 12);
        kUriGetFriendMsgsRes = r8;
        Uri r6 = new Uri("kUriRemoveFriendReq", 13, 13);
        kUriRemoveFriendReq = r6;
        Uri r4 = new Uri("kUriRemoveFriendRes", 14, 14);
        kUriRemoveFriendRes = r4;
        Uri r2 = new Uri("kUriRemoveFriendNotify", 15, 15);
        kUriRemoveFriendNotify = r2;
        Uri r16 = new Uri("kUriAddBlackListReq", 16, 16);
        kUriAddBlackListReq = r16;
        Uri r17 = new Uri("kUriAddBlackListRes", 17, 17);
        kUriAddBlackListRes = r17;
        Uri r18 = new Uri("kUriGetBlackListReq", 18, 18);
        kUriGetBlackListReq = r18;
        Uri r19 = new Uri("kUriGetBlackListRes", 19, 19);
        kUriGetBlackListRes = r19;
        Uri r20 = new Uri("kUriRemoveBlackListReq", 20, 20);
        kUriRemoveBlackListReq = r20;
        Uri r21 = new Uri("kUriRemoveBlackListRes", 21, 21);
        kUriRemoveBlackListRes = r21;
        Uri r22 = new Uri("kUriCheckRelationReq", 22, 22);
        kUriCheckRelationReq = r22;
        Uri r23 = new Uri("kUriCheckRelationRes", 23, 23);
        kUriCheckRelationRes = r23;
        Uri r24 = new Uri("kUriUploadFacebookFriendReq", 24, 24);
        kUriUploadFacebookFriendReq = r24;
        Uri r25 = new Uri("kUriUploadFacebookFriendRes", 25, 25);
        kUriUploadFacebookFriendRes = r25;
        Uri r26 = new Uri("UNRECOGNIZED", 26, -1);
        UNRECOGNIZED = r26;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        switch(r0) {
            case 0: goto L56;
            case 1: goto L54;
            case 2: goto L52;
            case 3: goto L50;
            case 4: goto L48;
            case 5: goto L46;
            case 6: goto L44;
            case 7: goto L42;
            case 8: goto L40;
            case 9: goto L38;
            case 10: goto L36;
            case 11: goto L34;
            case 12: goto L32;
            case 13: goto L30;
            case 14: goto L28;
            case 15: goto L26;
            case 16: goto L24;
            case 17: goto L22;
            case 18: goto L20;
            case 19: goto L18;
            case 20: goto L16;
            case 21: goto L14;
            case 22: goto L12;
            case 23: goto L10;
            case 24: goto L8;
            case 25: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kUriUploadFacebookFriendRes;
    L8:
        return kUriUploadFacebookFriendReq;
    L10:
        return kUriCheckRelationRes;
    L12:
        return kUriCheckRelationReq;
    L14:
        return kUriRemoveBlackListRes;
    L16:
        return kUriRemoveBlackListReq;
    L18:
        return kUriGetBlackListRes;
    L20:
        return kUriGetBlackListReq;
    L22:
        return kUriAddBlackListRes;
    L24:
        return kUriAddBlackListReq;
    L26:
        return kUriRemoveFriendNotify;
    L28:
        return kUriRemoveFriendRes;
    L30:
        return kUriRemoveFriendReq;
    L32:
        return kUriGetFriendMsgsRes;
    L34:
        return kUriGetFriendMsgsReq;
    L36:
        return kUriGetFriendListRes;
    L38:
        return kUriGetFriendListReq;
    L40:
        return kUriBatchSetVerifyRes;
    L42:
        return kUriBatchSetVerifyReq;
    L44:
        return kUriSetFriendVerifyNotify;
    L46:
        return kUriSetFriendVerifyRes;
    L48:
        return kUriSetFriendVerifyReq;
    L50:
        return kUriAddFriendNotify;
    L52:
        return kUriAddFriendRes;
    L54:
        return kUriAddFriendReq;
    L56:
        return kUriUriNone;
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
