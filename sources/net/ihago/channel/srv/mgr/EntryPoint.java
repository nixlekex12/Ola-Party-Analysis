package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EntryPoint extends Enum<EntryPoint> implements WireEnum {
    private static final /* synthetic */ EntryPoint[] $VALUES = null;
    public static final ProtoAdapter<EntryPoint> ADAPTER = null;
    public static final EntryPoint AMONGUS_MATCH = null;
    public static final EntryPoint AUTO_FAN_GROUP = null;
    public static final EntryPoint BOTTOM_LIST_CREATE = null;
    public static final EntryPoint BOTTOM_PLUS_CHANNEL_SWITCH_PANEL = null;
    public static final EntryPoint BOTTOM_PLUS_CREATE = null;
    public static final EntryPoint CHANNEL_CHOOSE_CREATE = null;
    public static final EntryPoint CHANNEL_FROM_AGGREGATION = null;
    public static final EntryPoint CHANNEL_FROM_BBS = null;
    public static final EntryPoint CHANNEL_FROM_H5 = null;
    public static final EntryPoint CHANNEL_FROM_IM = null;
    public static final EntryPoint CHANNEL_FROM_MY = null;
    public static final EntryPoint CHANNEL_FROM_SAME_CITY = null;
    public static final EntryPoint CHANNEL_FROM_SOCIAL = null;
    public static final EntryPoint CHOOSE_SHARE_PAGE = null;
    public static final EntryPoint CREATE_PARTY_FROM_CHANNEL_TEMPLATE = null;
    public static final EntryPoint DISCOVERY_GROUP = null;
    public static final EntryPoint FAMILY_DISCOVER_LIST = null;
    public static final EntryPoint HIIDO_BOTTOM_ADD = null;
    public static final EntryPoint HIIDO_CRAWLER = null;
    public static final EntryPoint HIIDO_PLAY_WITH_FRIENDS = null;
    public static final EntryPoint HIIDO_UPGRADE_AUTOCREATETOPONLYCHAT = null;
    public static final EntryPoint HIIDO_UPGRADE_CREATETOPBYGAME = null;
    public static final EntryPoint HIIDO_UPGRADE_CREATE_BY_CHANNELNEWTOP = null;
    public static final EntryPoint HIIDO_UPGRADE_CREATE_BY_CHANNELSHOW = null;
    public static final EntryPoint HIIDO_UPGRADE_CREATE_BY_MYSHOW = null;
    public static final EntryPoint IM_MORE_OPTION = null;
    public static final EntryPoint IM_SIDEBAR_CREATE = null;
    public static final EntryPoint None = null;
    public static final EntryPoint PARTY_CHANNEL_LIST = null;
    public static final EntryPoint SELECT_GROUP = null;
    public static final EntryPoint TOOL_CREATE_GROUP = null;
    public static final EntryPoint UNRECOGNIZED = null;
    private final int value;

    static {
        EntryPoint r0 = new EntryPoint("None", 0, 0);
        None = r0;
        EntryPoint r1 = new EntryPoint("CHANNEL_FROM_AGGREGATION", 1, 1);
        CHANNEL_FROM_AGGREGATION = r1;
        EntryPoint r3 = new EntryPoint("CHANNEL_FROM_SOCIAL", 2, 2);
        CHANNEL_FROM_SOCIAL = r3;
        EntryPoint r5 = new EntryPoint("CHANNEL_FROM_IM", 3, 3);
        CHANNEL_FROM_IM = r5;
        EntryPoint r7 = new EntryPoint("CHANNEL_FROM_MY", 4, 4);
        CHANNEL_FROM_MY = r7;
        EntryPoint r9 = new EntryPoint("CHANNEL_FROM_BBS", 5, 5);
        CHANNEL_FROM_BBS = r9;
        EntryPoint r11 = new EntryPoint("CHANNEL_FROM_SAME_CITY", 6, 6);
        CHANNEL_FROM_SAME_CITY = r11;
        EntryPoint r13 = new EntryPoint("CHANNEL_FROM_H5", 7, 7);
        CHANNEL_FROM_H5 = r13;
        EntryPoint r15 = new EntryPoint("CHOOSE_SHARE_PAGE", 8, 8);
        CHOOSE_SHARE_PAGE = r15;
        EntryPoint r14 = new EntryPoint("IM_MORE_OPTION", 9, 9);
        IM_MORE_OPTION = r14;
        EntryPoint r12 = new EntryPoint("DISCOVERY_GROUP", 10, 10);
        DISCOVERY_GROUP = r12;
        EntryPoint r10 = new EntryPoint("SELECT_GROUP", 11, 11);
        SELECT_GROUP = r10;
        EntryPoint r8 = new EntryPoint("PARTY_CHANNEL_LIST", 12, 12);
        PARTY_CHANNEL_LIST = r8;
        EntryPoint r6 = new EntryPoint("TOOL_CREATE_GROUP", 13, 13);
        TOOL_CREATE_GROUP = r6;
        EntryPoint r4 = new EntryPoint("HIIDO_UPGRADE_AUTOCREATETOPONLYCHAT", 14, 14);
        HIIDO_UPGRADE_AUTOCREATETOPONLYCHAT = r4;
        EntryPoint r2 = new EntryPoint("HIIDO_UPGRADE_CREATETOPBYGAME", 15, 15);
        HIIDO_UPGRADE_CREATETOPBYGAME = r2;
        EntryPoint r16 = new EntryPoint("HIIDO_UPGRADE_CREATE_BY_MYSHOW", 16, 16);
        HIIDO_UPGRADE_CREATE_BY_MYSHOW = r16;
        EntryPoint r17 = new EntryPoint("HIIDO_UPGRADE_CREATE_BY_CHANNELSHOW", 17, 17);
        HIIDO_UPGRADE_CREATE_BY_CHANNELSHOW = r17;
        EntryPoint r18 = new EntryPoint("HIIDO_UPGRADE_CREATE_BY_CHANNELNEWTOP", 18, 18);
        HIIDO_UPGRADE_CREATE_BY_CHANNELNEWTOP = r18;
        EntryPoint r19 = new EntryPoint("HIIDO_CRAWLER", 19, 19);
        HIIDO_CRAWLER = r19;
        EntryPoint r20 = new EntryPoint("HIIDO_BOTTOM_ADD", 20, 20);
        HIIDO_BOTTOM_ADD = r20;
        EntryPoint r21 = new EntryPoint("HIIDO_PLAY_WITH_FRIENDS", 21, 21);
        HIIDO_PLAY_WITH_FRIENDS = r21;
        EntryPoint r22 = new EntryPoint("AUTO_FAN_GROUP", 22, 22);
        AUTO_FAN_GROUP = r22;
        EntryPoint r23 = new EntryPoint("AMONGUS_MATCH", 23, 30);
        AMONGUS_MATCH = r23;
        EntryPoint r24 = new EntryPoint("BOTTOM_PLUS_CREATE", 24, 31);
        BOTTOM_PLUS_CREATE = r24;
        EntryPoint r25 = new EntryPoint("BOTTOM_LIST_CREATE", 25, 32);
        BOTTOM_LIST_CREATE = r25;
        EntryPoint r26 = new EntryPoint("CHANNEL_CHOOSE_CREATE", 26, 33);
        CHANNEL_CHOOSE_CREATE = r26;
        EntryPoint r27 = new EntryPoint("IM_SIDEBAR_CREATE", 27, 34);
        IM_SIDEBAR_CREATE = r27;
        EntryPoint r28 = new EntryPoint("CREATE_PARTY_FROM_CHANNEL_TEMPLATE", 28, 35);
        CREATE_PARTY_FROM_CHANNEL_TEMPLATE = r28;
        EntryPoint r29 = new EntryPoint("BOTTOM_PLUS_CHANNEL_SWITCH_PANEL", 29, 36);
        BOTTOM_PLUS_CHANNEL_SWITCH_PANEL = r29;
        EntryPoint r30 = new EntryPoint("FAMILY_DISCOVER_LIST", 30, 37);
        FAMILY_DISCOVER_LIST = r30;
        EntryPoint r31 = new EntryPoint("UNRECOGNIZED", 31, -1);
        UNRECOGNIZED = r31;
        $VALUES = new EntryPoint[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31};
        ADAPTER = ProtoAdapter.newEnumAdapter(EntryPoint.class);
    }

    private EntryPoint(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EntryPoint fromValue(int r0) {
        switch(r0) {
            case 0: goto L67;
            case 1: goto L65;
            case 2: goto L63;
            case 3: goto L61;
            case 4: goto L59;
            case 5: goto L57;
            case 6: goto L55;
            case 7: goto L53;
            case 8: goto L51;
            case 9: goto L49;
            case 10: goto L47;
            case 11: goto L45;
            case 12: goto L43;
            case 13: goto L41;
            case 14: goto L39;
            case 15: goto L37;
            case 16: goto L35;
            case 17: goto L33;
            case 18: goto L31;
            case 19: goto L29;
            case 20: goto L27;
            case 21: goto L25;
            case 22: goto L23;
            default: goto L3;
        };
    L3:
        switch(r0) {
            case 30: goto L21;
            case 31: goto L19;
            case 32: goto L17;
            case 33: goto L15;
            case 34: goto L13;
            case 35: goto L11;
            case 36: goto L9;
            case 37: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return FAMILY_DISCOVER_LIST;
    L9:
        return BOTTOM_PLUS_CHANNEL_SWITCH_PANEL;
    L11:
        return CREATE_PARTY_FROM_CHANNEL_TEMPLATE;
    L13:
        return IM_SIDEBAR_CREATE;
    L15:
        return CHANNEL_CHOOSE_CREATE;
    L17:
        return BOTTOM_LIST_CREATE;
    L19:
        return BOTTOM_PLUS_CREATE;
    L21:
        return AMONGUS_MATCH;
    L23:
        return AUTO_FAN_GROUP;
    L25:
        return HIIDO_PLAY_WITH_FRIENDS;
    L27:
        return HIIDO_BOTTOM_ADD;
    L29:
        return HIIDO_CRAWLER;
    L31:
        return HIIDO_UPGRADE_CREATE_BY_CHANNELNEWTOP;
    L33:
        return HIIDO_UPGRADE_CREATE_BY_CHANNELSHOW;
    L35:
        return HIIDO_UPGRADE_CREATE_BY_MYSHOW;
    L37:
        return HIIDO_UPGRADE_CREATETOPBYGAME;
    L39:
        return HIIDO_UPGRADE_AUTOCREATETOPONLYCHAT;
    L41:
        return TOOL_CREATE_GROUP;
    L43:
        return PARTY_CHANNEL_LIST;
    L45:
        return SELECT_GROUP;
    L47:
        return DISCOVERY_GROUP;
    L49:
        return IM_MORE_OPTION;
    L51:
        return CHOOSE_SHARE_PAGE;
    L53:
        return CHANNEL_FROM_H5;
    L55:
        return CHANNEL_FROM_SAME_CITY;
    L57:
        return CHANNEL_FROM_BBS;
    L59:
        return CHANNEL_FROM_MY;
    L61:
        return CHANNEL_FROM_IM;
    L63:
        return CHANNEL_FROM_SOCIAL;
    L65:
        return CHANNEL_FROM_AGGREGATION;
    L67:
        return None;
    }

    public static EntryPoint valueOf(String r1) {
        return (EntryPoint) Enum.valueOf(EntryPoint.class, r1);
    }

    public static EntryPoint[] values() {
        return (EntryPoint[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
