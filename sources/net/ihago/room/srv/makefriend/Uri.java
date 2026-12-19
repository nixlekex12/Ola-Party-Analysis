package net.ihago.room.srv.makefriend;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriCPGiftStage = null;
    public static final Uri kUriCPGiftStageCPValueChange = null;
    public static final Uri kUriCPRoundOver = null;
    public static final Uri kUriCPShow = null;
    public static final Uri kUriGiftQueueChange = null;
    public static final Uri kUriNone = null;
    public static final Uri kUriOnSeatSwitchChange = null;
    public static final Uri kUriPublishResult = null;
    public static final Uri kUriQueueJoin = null;
    public static final Uri kUriQueueMemberDel = null;
    public static final Uri kUriQueueResort = null;
    public static final Uri kUriSelectFriend = null;
    public static final Uri kUriStartIntroduce = null;
    public static final Uri kUriStartPublishResult = null;
    public static final Uri kUriStartSelectFriend = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriNone", 0, 0);
        kUriNone = r0;
        Uri r1 = new Uri("kUriStartIntroduce", 1, 3000);
        kUriStartIntroduce = r1;
        Uri r3 = new Uri("kUriStartSelectFriend", 2, AdError.MEDIATION_ERROR_CODE);
        kUriStartSelectFriend = r3;
        Uri r5 = new Uri("kUriSelectFriend", 3, 3002);
        kUriSelectFriend = r5;
        Uri r7 = new Uri("kUriStartPublishResult", 4, 3003);
        kUriStartPublishResult = r7;
        Uri r9 = new Uri("kUriPublishResult", 5, 3004);
        kUriPublishResult = r9;
        Uri r11 = new Uri("kUriCPGiftStage", 6, 3006);
        kUriCPGiftStage = r11;
        Uri r13 = new Uri("kUriCPGiftStageCPValueChange", 7, 30061);
        kUriCPGiftStageCPValueChange = r13;
        Uri r12 = new Uri("kUriCPShow", 8, 3007);
        kUriCPShow = r12;
        Uri r10 = new Uri("kUriCPRoundOver", 9, 3008);
        kUriCPRoundOver = r10;
        Uri r8 = new Uri("kUriQueueJoin", 10, 4000);
        kUriQueueJoin = r8;
        Uri r6 = new Uri("kUriQueueMemberDel", 11, 4001);
        kUriQueueMemberDel = r6;
        Uri r4 = new Uri("kUriQueueResort", 12, 4002);
        kUriQueueResort = r4;
        Uri r2 = new Uri("kUriGiftQueueChange", 13, 5001);
        kUriGiftQueueChange = r2;
        Uri r14 = new Uri("kUriOnSeatSwitchChange", 14, 5100);
        kUriOnSeatSwitchChange = r14;
        Uri r15 = new Uri("UNRECOGNIZED", 15, -1);
        UNRECOGNIZED = r15;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r1) {
        if (r1 == 0) goto L43;
        if (r1 == 5001) goto L41;
        if (r1 == 5100) goto L39;
        if (r1 == 30061) goto L37;
        switch(r1) {
            case 3000: goto L35;
            case 3001: goto L33;
            case 3002: goto L31;
            case 3003: goto L29;
            case 3004: goto L27;
            default: goto L10;
        };
    L10:
        switch(r1) {
            case 3006: goto L25;
            case 3007: goto L23;
            case 3008: goto L21;
            default: goto L11;
        };
    L11:
        switch(r1) {
            case 4000: goto L19;
            case 4001: goto L17;
            case 4002: goto L15;
            default: goto L13;
        };
    L13:
        return UNRECOGNIZED;
    L15:
        return kUriQueueResort;
    L17:
        return kUriQueueMemberDel;
    L19:
        return kUriQueueJoin;
    L21:
        return kUriCPRoundOver;
    L23:
        return kUriCPShow;
    L25:
        return kUriCPGiftStage;
    L27:
        return kUriPublishResult;
    L29:
        return kUriStartPublishResult;
    L31:
        return kUriSelectFriend;
    L33:
        return kUriStartSelectFriend;
    L35:
        return kUriStartIntroduce;
    L37:
        return kUriCPGiftStageCPValueChange;
    L39:
        return kUriOnSeatSwitchChange;
    L41:
        return kUriGiftQueueChange;
    L43:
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
