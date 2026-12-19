package net.ihago.channel.srv.carousel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriAutoShow = null;
    public static final Uri UriAutoShowRemind = null;
    public static final Uri UriKickOff = null;
    public static final Uri UriNone = null;
    public static final Uri UriRoleUpdate = null;
    public static final Uri UriShowStart = null;
    public static final Uri UriStopShowRemind = null;
    public static final Uri UriTurn = null;
    public static final Uri UriWaitCount = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriTurn", 1, 10);
        UriTurn = r1;
        Uri r3 = new Uri("UriWaitCount", 2, 11);
        UriWaitCount = r3;
        Uri r6 = new Uri("UriRoleUpdate", 3, 12);
        UriRoleUpdate = r6;
        Uri r8 = new Uri("UriShowStart", 4, 13);
        UriShowStart = r8;
        Uri r10 = new Uri("UriKickOff", 5, 14);
        UriKickOff = r10;
        Uri r12 = new Uri("UriStopShowRemind", 6, 15);
        UriStopShowRemind = r12;
        Uri r13 = new Uri("UriAutoShowRemind", 7, 16);
        UriAutoShowRemind = r13;
        Uri r11 = new Uri("UriAutoShow", 8, 17);
        UriAutoShow = r11;
        Uri r9 = new Uri("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r9;
        $VALUES = new Uri[]{r0, r1, r3, r6, r8, r10, r12, r13, r11, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        if (r0 == 0) goto L23;
        switch(r0) {
            case 10: goto L21;
            case 11: goto L19;
            case 12: goto L17;
            case 13: goto L15;
            case 14: goto L13;
            case 15: goto L11;
            case 16: goto L9;
            case 17: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return UriAutoShow;
    L9:
        return UriAutoShowRemind;
    L11:
        return UriStopShowRemind;
    L13:
        return UriKickOff;
    L15:
        return UriShowStart;
    L17:
        return UriRoleUpdate;
    L19:
        return UriWaitCount;
    L21:
        return UriTurn;
    L23:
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
