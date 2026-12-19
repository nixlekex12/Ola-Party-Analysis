package net.ihago.achievement.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum MedalID extends Enum<MedalID> implements WireEnum {
    private static final /* synthetic */ MedalID[] $VALUES = null;
    public static final ProtoAdapter<MedalID> ADAPTER = null;
    public static final MedalID FLASH_SPONSOR = null;
    public static final MedalID FORE_RUNNER = null;
    public static final MedalID FRESH_MAN = null;
    public static final MedalID GAME_HACKER = null;
    public static final MedalID HEADER_PLAYER = null;
    public static final MedalID HEART_THROB = null;
    public static final MedalID NEW_PLAYER = null;
    public static final MedalID NONE = null;
    public static final MedalID PARTY_TALENT = null;
    public static final MedalID PLAY_SUPERIOR = null;
    public static final MedalID UNRECOGNIZED = null;
    public static final MedalID VIP_LEVEL = null;
    private final int value;

    static {
        MedalID r0 = new MedalID("NONE", 0, 0);
        NONE = r0;
        MedalID r1 = new MedalID("FRESH_MAN", 1, 1);
        FRESH_MAN = r1;
        MedalID r3 = new MedalID("FORE_RUNNER", 2, 100);
        FORE_RUNNER = r3;
        MedalID r5 = new MedalID("HEART_THROB", 3, 300);
        HEART_THROB = r5;
        MedalID r7 = new MedalID("HEADER_PLAYER", 4, 400);
        HEADER_PLAYER = r7;
        MedalID r9 = new MedalID("NEW_PLAYER", 5, 500);
        NEW_PLAYER = r9;
        MedalID r11 = new MedalID("PLAY_SUPERIOR", 6, 600);
        PLAY_SUPERIOR = r11;
        MedalID r13 = new MedalID("FLASH_SPONSOR", 7, 700);
        FLASH_SPONSOR = r13;
        MedalID r12 = new MedalID("PARTY_TALENT", 8, 800);
        PARTY_TALENT = r12;
        MedalID r10 = new MedalID("GAME_HACKER", 9, 900);
        GAME_HACKER = r10;
        MedalID r8 = new MedalID("VIP_LEVEL", 10, 1000);
        VIP_LEVEL = r8;
        MedalID r6 = new MedalID("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r6;
        $VALUES = new MedalID[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(MedalID.class);
    }

    private MedalID(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MedalID fromValue(int r1) {
        if (r1 == 0) goto L46;
        if (r1 == 1) goto L44;
        if (r1 == 100) goto L42;
        if (r1 == 300) goto L40;
        if (r1 == 400) goto L38;
        if (r1 == 500) goto L36;
        if (r1 == 600) goto L34;
        if (r1 == 700) goto L32;
        if (r1 == 800) goto L30;
        if (r1 == 900) goto L28;
        if (r1 == 1000) goto L26;
        return UNRECOGNIZED;
    L26:
        return VIP_LEVEL;
    L28:
        return GAME_HACKER;
    L30:
        return PARTY_TALENT;
    L32:
        return FLASH_SPONSOR;
    L34:
        return PLAY_SUPERIOR;
    L36:
        return NEW_PLAYER;
    L38:
        return HEADER_PLAYER;
    L40:
        return HEART_THROB;
    L42:
        return FORE_RUNNER;
    L44:
        return FRESH_MAN;
    L46:
        return NONE;
    }

    public static MedalID valueOf(String r1) {
        return (MedalID) Enum.valueOf(MedalID.class, r1);
    }

    public static MedalID[] values() {
        return (MedalID[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
