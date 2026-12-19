package net.ihago.room.srv.navigationbar;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EIconType extends Enum<EIconType> implements WireEnum {
    private static final /* synthetic */ EIconType[] $VALUES = null;
    public static final ProtoAdapter<EIconType> ADAPTER = null;
    public static final EIconType EIT_CHAT = null;
    public static final EIconType EIT_DISCOVER = null;
    public static final EIconType EIT_FRIENDS = null;
    public static final EIconType EIT_GAME = null;
    public static final EIconType EIT_ME = null;
    public static final EIconType EIT_MESSAGE = null;
    public static final EIconType EIT_NONE = null;
    public static final EIconType EIT_PARTY = null;
    public static final EIconType EIT_PLAY = null;
    public static final EIconType UNRECOGNIZED = null;
    private final int value;

    static {
        EIconType r0 = new EIconType("EIT_NONE", 0, 0);
        EIT_NONE = r0;
        EIconType r1 = new EIconType("EIT_PLAY", 1, 1);
        EIT_PLAY = r1;
        EIconType r3 = new EIconType("EIT_FRIENDS", 2, 2);
        EIT_FRIENDS = r3;
        EIconType r5 = new EIconType("EIT_CHAT", 3, 3);
        EIT_CHAT = r5;
        EIconType r7 = new EIconType("EIT_ME", 4, 4);
        EIT_ME = r7;
        EIconType r9 = new EIconType("EIT_DISCOVER", 5, 5);
        EIT_DISCOVER = r9;
        EIconType r11 = new EIconType("EIT_GAME", 6, 6);
        EIT_GAME = r11;
        EIconType r13 = new EIconType("EIT_MESSAGE", 7, 7);
        EIT_MESSAGE = r13;
        EIconType r15 = new EIconType("EIT_PARTY", 8, 8);
        EIT_PARTY = r15;
        EIconType r14 = new EIconType("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r14;
        $VALUES = new EIconType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(EIconType.class);
    }

    private EIconType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EIconType fromValue(int r0) {
        switch(r0) {
            case 0: goto L22;
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return EIT_PARTY;
    L8:
        return EIT_MESSAGE;
    L10:
        return EIT_GAME;
    L12:
        return EIT_DISCOVER;
    L14:
        return EIT_ME;
    L16:
        return EIT_CHAT;
    L18:
        return EIT_FRIENDS;
    L20:
        return EIT_PLAY;
    L22:
        return EIT_NONE;
    }

    public static EIconType valueOf(String r1) {
        return (EIconType) Enum.valueOf(EIconType.class, r1);
    }

    public static EIconType[] values() {
        return (EIconType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
