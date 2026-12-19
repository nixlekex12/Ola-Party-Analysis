package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum QuickSwitchPath extends Enum<QuickSwitchPath> implements WireEnum {
    private static final /* synthetic */ QuickSwitchPath[] $VALUES = null;
    public static final ProtoAdapter<QuickSwitchPath> ADAPTER = null;
    public static final QuickSwitchPath QUICK_SWITCH_COMMON = null;
    public static final QuickSwitchPath QUICK_SWITCH_SPECIAL_FOLLOWER = null;
    public static final QuickSwitchPath QUICK_SWITCH_SPECIAL_QUICK_JOIN = null;
    public static final QuickSwitchPath QUICK_SWITCH_SPECIAL_TAB_CHAT = null;
    public static final QuickSwitchPath QUICK_SWITCH_SPECIAL_TAB_DATING = null;
    public static final QuickSwitchPath QUICK_SWITCH_SPECIAL_TAB_FAMILY = null;
    public static final QuickSwitchPath QUICK_SWITCH_SPECIAL_TAB_GAME = null;
    public static final QuickSwitchPath QUICK_SWITCH_SPECIAL_TAB_KTV = null;
    public static final QuickSwitchPath QUICK_SWITCH_UNSPECIFIED = null;
    public static final QuickSwitchPath UNRECOGNIZED = null;
    private final int value;

    static {
        QuickSwitchPath r0 = new QuickSwitchPath("QUICK_SWITCH_UNSPECIFIED", 0, 0);
        QUICK_SWITCH_UNSPECIFIED = r0;
        QuickSwitchPath r1 = new QuickSwitchPath("QUICK_SWITCH_COMMON", 1, 1);
        QUICK_SWITCH_COMMON = r1;
        QuickSwitchPath r3 = new QuickSwitchPath("QUICK_SWITCH_SPECIAL_FOLLOWER", 2, 2);
        QUICK_SWITCH_SPECIAL_FOLLOWER = r3;
        QuickSwitchPath r5 = new QuickSwitchPath("QUICK_SWITCH_SPECIAL_QUICK_JOIN", 3, 3);
        QUICK_SWITCH_SPECIAL_QUICK_JOIN = r5;
        QuickSwitchPath r7 = new QuickSwitchPath("QUICK_SWITCH_SPECIAL_TAB_KTV", 4, 10);
        QUICK_SWITCH_SPECIAL_TAB_KTV = r7;
        QuickSwitchPath r9 = new QuickSwitchPath("QUICK_SWITCH_SPECIAL_TAB_GAME", 5, 11);
        QUICK_SWITCH_SPECIAL_TAB_GAME = r9;
        QuickSwitchPath r12 = new QuickSwitchPath("QUICK_SWITCH_SPECIAL_TAB_FAMILY", 6, 12);
        QUICK_SWITCH_SPECIAL_TAB_FAMILY = r12;
        QuickSwitchPath r13 = new QuickSwitchPath("QUICK_SWITCH_SPECIAL_TAB_DATING", 7, 13);
        QUICK_SWITCH_SPECIAL_TAB_DATING = r13;
        QuickSwitchPath r10 = new QuickSwitchPath("QUICK_SWITCH_SPECIAL_TAB_CHAT", 8, 14);
        QUICK_SWITCH_SPECIAL_TAB_CHAT = r10;
        QuickSwitchPath r8 = new QuickSwitchPath("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r8;
        $VALUES = new QuickSwitchPath[]{r0, r1, r3, r5, r7, r9, r12, r13, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(QuickSwitchPath.class);
    }

    private QuickSwitchPath(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static QuickSwitchPath fromValue(int r1) {
        if (r1 == 0) goto L29;
        if (r1 == 1) goto L27;
        if (r1 == 2) goto L25;
        if (r1 == 3) goto L23;
        switch(r1) {
            case 10: goto L21;
            case 11: goto L19;
            case 12: goto L17;
            case 13: goto L15;
            case 14: goto L13;
            default: goto L11;
        };
    L11:
        return UNRECOGNIZED;
    L13:
        return QUICK_SWITCH_SPECIAL_TAB_CHAT;
    L15:
        return QUICK_SWITCH_SPECIAL_TAB_DATING;
    L17:
        return QUICK_SWITCH_SPECIAL_TAB_FAMILY;
    L19:
        return QUICK_SWITCH_SPECIAL_TAB_GAME;
    L21:
        return QUICK_SWITCH_SPECIAL_TAB_KTV;
    L23:
        return QUICK_SWITCH_SPECIAL_QUICK_JOIN;
    L25:
        return QUICK_SWITCH_SPECIAL_FOLLOWER;
    L27:
        return QUICK_SWITCH_COMMON;
    L29:
        return QUICK_SWITCH_UNSPECIFIED;
    }

    public static QuickSwitchPath valueOf(String r1) {
        return (QuickSwitchPath) Enum.valueOf(QuickSwitchPath.class, r1);
    }

    public static QuickSwitchPath[] values() {
        return (QuickSwitchPath[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
