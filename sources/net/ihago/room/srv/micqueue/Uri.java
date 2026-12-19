package net.ihago.room.srv.micqueue;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriGiftQueueChange = null;
    public static final Uri kUriNone = null;
    public static final Uri kUriOnSeatSwitchChange = null;
    public static final Uri kUriQueueClear = null;
    public static final Uri kUriQueueJoin = null;
    public static final Uri kUriQueueMemberDel = null;
    public static final Uri kUriQueueResort = null;
    public static final Uri kUriRoomMicQueueOnOff = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriNone", 0, 0);
        kUriNone = r0;
        Uri r1 = new Uri("kUriQueueJoin", 1, 4000);
        kUriQueueJoin = r1;
        Uri r3 = new Uri("kUriQueueMemberDel", 2, 4001);
        kUriQueueMemberDel = r3;
        Uri r5 = new Uri("kUriQueueResort", 3, 4002);
        kUriQueueResort = r5;
        Uri r7 = new Uri("kUriQueueClear", 4, 4003);
        kUriQueueClear = r7;
        Uri r9 = new Uri("kUriGiftQueueChange", 5, 5001);
        kUriGiftQueueChange = r9;
        Uri r11 = new Uri("kUriOnSeatSwitchChange", 6, 5100);
        kUriOnSeatSwitchChange = r11;
        Uri r13 = new Uri("kUriRoomMicQueueOnOff", 7, 5101);
        kUriRoomMicQueueOnOff = r13;
        Uri r12 = new Uri("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r12;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r1) {
        if (r1 == 0) goto L27;
        if (r1 == 5001) goto L25;
        if (r1 == 5100) goto L23;
        if (r1 == 5101) goto L21;
        switch(r1) {
            case 4000: goto L19;
            case 4001: goto L17;
            case 4002: goto L15;
            case 4003: goto L13;
            default: goto L11;
        };
    L11:
        return UNRECOGNIZED;
    L13:
        return kUriQueueClear;
    L15:
        return kUriQueueResort;
    L17:
        return kUriQueueMemberDel;
    L19:
        return kUriQueueJoin;
    L21:
        return kUriRoomMicQueueOnOff;
    L23:
        return kUriOnSeatSwitchChange;
    L25:
        return kUriGiftQueueChange;
    L27:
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
