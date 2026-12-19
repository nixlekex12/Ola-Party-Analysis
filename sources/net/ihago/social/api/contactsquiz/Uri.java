package net.ihago.social.api.contactsquiz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriConnectReq = null;
    public static final Uri kUriConnectRes = null;
    public static final Uri kUriGetMessageRecordByRecordIDReq = null;
    public static final Uri kUriGetMessageRecordByRecordIDRes = null;
    public static final Uri kUriGetMessageRecordReq = null;
    public static final Uri kUriGetMessageRecordRes = null;
    public static final Uri kUriGetQuestionReq = null;
    public static final Uri kUriGetQuestionRes = null;
    public static final Uri kUriGetUserCountReq = null;
    public static final Uri kUriGetUserCountRes = null;
    public static final Uri kUriNone = null;
    public static final Uri kUriSendMessageReq = null;
    public static final Uri kUriSendMessageRes = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriNone", 0, 0);
        kUriNone = r0;
        Uri r1 = new Uri("kUriGetUserCountReq", 1, 1);
        kUriGetUserCountReq = r1;
        Uri r3 = new Uri("kUriGetUserCountRes", 2, 2);
        kUriGetUserCountRes = r3;
        Uri r5 = new Uri("kUriGetQuestionReq", 3, 3);
        kUriGetQuestionReq = r5;
        Uri r7 = new Uri("kUriGetQuestionRes", 4, 4);
        kUriGetQuestionRes = r7;
        Uri r9 = new Uri("kUriSendMessageReq", 5, 5);
        kUriSendMessageReq = r9;
        Uri r11 = new Uri("kUriSendMessageRes", 6, 6);
        kUriSendMessageRes = r11;
        Uri r13 = new Uri("kUriGetMessageRecordReq", 7, 7);
        kUriGetMessageRecordReq = r13;
        Uri r15 = new Uri("kUriGetMessageRecordRes", 8, 8);
        kUriGetMessageRecordRes = r15;
        Uri r14 = new Uri("kUriConnectReq", 9, 11);
        kUriConnectReq = r14;
        Uri r12 = new Uri("kUriConnectRes", 10, 12);
        kUriConnectRes = r12;
        Uri r10 = new Uri("kUriGetMessageRecordByRecordIDReq", 11, 13);
        kUriGetMessageRecordByRecordIDReq = r10;
        Uri r6 = new Uri("kUriGetMessageRecordByRecordIDRes", 12, 14);
        kUriGetMessageRecordByRecordIDRes = r6;
        Uri r8 = new Uri("UNRECOGNIZED", 13, -1);
        UNRECOGNIZED = r8;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r6, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        switch(r0) {
            case 0: goto L30;
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L18;
            case 7: goto L16;
            case 8: goto L14;
            case 9: goto L4;
            case 10: goto L4;
            case 11: goto L12;
            case 12: goto L10;
            case 13: goto L8;
            case 14: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kUriGetMessageRecordByRecordIDRes;
    L8:
        return kUriGetMessageRecordByRecordIDReq;
    L10:
        return kUriConnectRes;
    L12:
        return kUriConnectReq;
    L14:
        return kUriGetMessageRecordRes;
    L16:
        return kUriGetMessageRecordReq;
    L18:
        return kUriSendMessageRes;
    L20:
        return kUriSendMessageReq;
    L22:
        return kUriGetQuestionRes;
    L24:
        return kUriGetQuestionReq;
    L26:
        return kUriGetUserCountRes;
    L28:
        return kUriGetUserCountReq;
    L30:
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
