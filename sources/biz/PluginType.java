package biz;

import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum PluginType extends Enum<PluginType> implements WireEnum {
    private static final /* synthetic */ PluginType[] $VALUES = null;
    public static final ProtoAdapter<PluginType> ADAPTER = null;
    public static final PluginType PLUGIN_TYPE_NONE = null;
    public static final PluginType PT_25D_PARTY = null;
    public static final PluginType PT_25D_TEAM_UP = null;
    public static final PluginType PT_3D_PARTY = null;
    public static final PluginType PT_BASE = null;
    public static final PluginType PT_CELEBRATE = null;
    public static final PluginType PT_CHAT = null;
    public static final PluginType PT_CHESS = null;
    public static final PluginType PT_CLOUD_GAME = null;
    public static final PluginType PT_COUPLE = null;
    public static final PluginType PT_GAMBLING = null;
    public static final PluginType PT_INNERPK = null;
    public static final PluginType PT_INTERACTIVE = null;
    public static final PluginType PT_KTV = null;
    public static final PluginType PT_LOTTERY = null;
    public static final PluginType PT_LUA_GAMES = null;
    public static final PluginType PT_MAKEFRIENDS = null;
    public static final PluginType PT_MICUP = null;
    public static final PluginType PT_MULTIVIDEO = null;
    public static final PluginType PT_RADIO = null;
    public static final PluginType PT_ROOMPK = null;
    public static final PluginType PT_SHARE_SCREEN = null;
    public static final PluginType PT_TEAM_UP = null;
    public static final PluginType PT_ZHU_LI = null;
    public static final PluginType UNRECOGNIZED = null;
    private final int value;

    static {
        PluginType r0 = new PluginType("PLUGIN_TYPE_NONE", 0, 0);
        PLUGIN_TYPE_NONE = r0;
        PluginType r1 = new PluginType("PT_BASE", 1, 1);
        PT_BASE = r1;
        PluginType r3 = new PluginType("PT_CHAT", 2, 10);
        PT_CHAT = r3;
        PluginType r5 = new PluginType("PT_KTV", 3, 11);
        PT_KTV = r5;
        PluginType r8 = new PluginType("PT_MICUP", 4, 12);
        PT_MICUP = r8;
        PluginType r11 = new PluginType("PT_MAKEFRIENDS", 5, 13);
        PT_MAKEFRIENDS = r11;
        PluginType r14 = new PluginType("PT_RADIO", 6, 14);
        PT_RADIO = r14;
        PluginType r15 = new PluginType("PT_MULTIVIDEO", 7, 15);
        PT_MULTIVIDEO = r15;
        PluginType r9 = new PluginType("PT_ROOMPK", 8, 16);
        PT_ROOMPK = r9;
        PluginType r4 = new PluginType("PT_INNERPK", 9, 17);
        PT_INNERPK = r4;
        PluginType r2 = new PluginType("PT_SHARE_SCREEN", 10, 18);
        PT_SHARE_SCREEN = r2;
        PluginType r6 = new PluginType("PT_3D_PARTY", 11, 19);
        PT_3D_PARTY = r6;
        PluginType r7 = new PluginType("PT_25D_PARTY", 12, 20);
        PT_25D_PARTY = r7;
        PluginType r10 = new PluginType("PT_COUPLE", 13, 21);
        PT_COUPLE = r10;
        PluginType r12 = new PluginType("PT_CELEBRATE", 14, 22);
        PT_CELEBRATE = r12;
        PluginType r13 = new PluginType("PT_CHESS", 15, 100);
        PT_CHESS = r13;
        PluginType r16 = new PluginType("PT_LOTTERY", 16, 101);
        PT_LOTTERY = r16;
        PluginType r17 = new PluginType("PT_GAMBLING", 17, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        PT_GAMBLING = r17;
        PluginType r18 = new PluginType("PT_INTERACTIVE", 18, 103);
        PT_INTERACTIVE = r18;
        PluginType r19 = new PluginType("PT_CLOUD_GAME", 19, LocationRequest.PRIORITY_LOW_POWER);
        PT_CLOUD_GAME = r19;
        PluginType r20 = new PluginType("PT_LUA_GAMES", 20, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        PT_LUA_GAMES = r20;
        PluginType r110 = new PluginType("PT_ZHU_LI", 21, 300);
        PT_ZHU_LI = r110;
        PluginType r21 = new PluginType("PT_TEAM_UP", 22, 400);
        PT_TEAM_UP = r21;
        PluginType r111 = new PluginType("PT_25D_TEAM_UP", 23, 500);
        PT_25D_TEAM_UP = r111;
        PluginType r22 = new PluginType("UNRECOGNIZED", 24, -1);
        UNRECOGNIZED = r22;
        $VALUES = new PluginType[]{r0, r1, r3, r5, r8, r11, r14, r15, r9, r4, r2, r6, r7, r10, r12, r13, r16, r17, r18, r19, r20, r110, r21, r111, r22};
        ADAPTER = ProtoAdapter.newEnumAdapter(PluginType.class);
    }

    private PluginType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PluginType fromValue(int r1) {
        if (r1 == 0) goto L64;
        if (r1 == 1) goto L62;
        if (r1 == 200) goto L60;
        if (r1 == 300) goto L58;
        if (r1 == 400) goto L56;
        if (r1 == 500) goto L54;
        switch(r1) {
            case 10: goto L52;
            case 11: goto L50;
            case 12: goto L48;
            case 13: goto L46;
            case 14: goto L44;
            case 15: goto L42;
            case 16: goto L40;
            case 17: goto L38;
            case 18: goto L36;
            case 19: goto L34;
            case 20: goto L32;
            case 21: goto L30;
            case 22: goto L28;
            default: goto L14;
        };
    L14:
        switch(r1) {
            case 100: goto L26;
            case 101: goto L24;
            case 102: goto L22;
            case 103: goto L20;
            case 104: goto L18;
            default: goto L16;
        };
    L16:
        return UNRECOGNIZED;
    L18:
        return PT_CLOUD_GAME;
    L20:
        return PT_INTERACTIVE;
    L22:
        return PT_GAMBLING;
    L24:
        return PT_LOTTERY;
    L26:
        return PT_CHESS;
    L28:
        return PT_CELEBRATE;
    L30:
        return PT_COUPLE;
    L32:
        return PT_25D_PARTY;
    L34:
        return PT_3D_PARTY;
    L36:
        return PT_SHARE_SCREEN;
    L38:
        return PT_INNERPK;
    L40:
        return PT_ROOMPK;
    L42:
        return PT_MULTIVIDEO;
    L44:
        return PT_RADIO;
    L46:
        return PT_MAKEFRIENDS;
    L48:
        return PT_MICUP;
    L50:
        return PT_KTV;
    L52:
        return PT_CHAT;
    L54:
        return PT_25D_TEAM_UP;
    L56:
        return PT_TEAM_UP;
    L58:
        return PT_ZHU_LI;
    L60:
        return PT_LUA_GAMES;
    L62:
        return PT_BASE;
    L64:
        return PLUGIN_TYPE_NONE;
    }

    public static PluginType valueOf(String r1) {
        return (PluginType) Enum.valueOf(PluginType.class, r1);
    }

    public static PluginType[] values() {
        return (PluginType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
