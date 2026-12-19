package ikxd.informAgainst;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriReportPKAudio = null;
    public static final Uri kUriAudioAIPornNotify = null;
    public static final Uri kUriBannedNotify = null;
    public static final Uri kUriFeedbackDoneReq = null;
    public static final Uri kUriFeedbackDoneRes = null;
    public static final Uri kUriFeedbackNotify = null;
    public static final Uri kUriNone = null;
    public static final Uri kUriRoomDynamicPunishNotify = null;
    public static final Uri kUriVideoWarnNotify = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriNone", 0, 0);
        kUriNone = r0;
        Uri r1 = new Uri("kUriBannedNotify", 1, 1);
        kUriBannedNotify = r1;
        Uri r3 = new Uri("kUriFeedbackNotify", 2, 11);
        kUriFeedbackNotify = r3;
        Uri r5 = new Uri("kUriFeedbackDoneReq", 3, 12);
        kUriFeedbackDoneReq = r5;
        Uri r7 = new Uri("kUriFeedbackDoneRes", 4, 13);
        kUriFeedbackDoneRes = r7;
        Uri r9 = new Uri("kUriVideoWarnNotify", 5, 14);
        kUriVideoWarnNotify = r9;
        Uri r11 = new Uri("UriReportPKAudio", 6, 15);
        UriReportPKAudio = r11;
        Uri r13 = new Uri("kUriAudioAIPornNotify", 7, 16);
        kUriAudioAIPornNotify = r13;
        Uri r12 = new Uri("kUriRoomDynamicPunishNotify", 8, 17);
        kUriRoomDynamicPunishNotify = r12;
        Uri r10 = new Uri("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r10;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r1) {
        if (r1 == 0) goto L25;
        if (r1 == 1) goto L23;
        switch(r1) {
            case 11: goto L21;
            case 12: goto L19;
            case 13: goto L17;
            case 14: goto L15;
            case 15: goto L13;
            case 16: goto L11;
            case 17: goto L9;
            default: goto L7;
        };
    L7:
        return UNRECOGNIZED;
    L9:
        return kUriRoomDynamicPunishNotify;
    L11:
        return kUriAudioAIPornNotify;
    L13:
        return UriReportPKAudio;
    L15:
        return kUriVideoWarnNotify;
    L17:
        return kUriFeedbackDoneRes;
    L19:
        return kUriFeedbackDoneReq;
    L21:
        return kUriFeedbackNotify;
    L23:
        return kUriBannedNotify;
    L25:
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
