package net.ihago.base.srv.splash;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum RedirectTargetType extends Enum<RedirectTargetType> implements WireEnum {
    private static final /* synthetic */ RedirectTargetType[] $VALUES = null;
    public static final ProtoAdapter<RedirectTargetType> ADAPTER = null;
    public static final RedirectTargetType TargetAdvertise = null;
    public static final RedirectTargetType TargetBBSPost = null;
    public static final RedirectTargetType TargetBBSSquare = null;
    public static final RedirectTargetType TargetBBSTag = null;
    public static final RedirectTargetType TargetChannel = null;
    public static final RedirectTargetType TargetGetLink = null;
    public static final RedirectTargetType TargetRank = null;
    public static final RedirectTargetType TargetTypeGame = null;
    public static final RedirectTargetType TargetTypeNone = null;
    public static final RedirectTargetType UNRECOGNIZED = null;
    private final int value;

    static {
        RedirectTargetType r0 = new RedirectTargetType("TargetTypeNone", 0, 0);
        TargetTypeNone = r0;
        RedirectTargetType r1 = new RedirectTargetType("TargetTypeGame", 1, 1);
        TargetTypeGame = r1;
        RedirectTargetType r3 = new RedirectTargetType("TargetGetLink", 2, 2);
        TargetGetLink = r3;
        RedirectTargetType r5 = new RedirectTargetType("TargetBBSSquare", 3, 3);
        TargetBBSSquare = r5;
        RedirectTargetType r7 = new RedirectTargetType("TargetBBSTag", 4, 4);
        TargetBBSTag = r7;
        RedirectTargetType r9 = new RedirectTargetType("TargetBBSPost", 5, 5);
        TargetBBSPost = r9;
        RedirectTargetType r11 = new RedirectTargetType("TargetChannel", 6, 6);
        TargetChannel = r11;
        RedirectTargetType r13 = new RedirectTargetType("TargetRank", 7, 7);
        TargetRank = r13;
        RedirectTargetType r15 = new RedirectTargetType("TargetAdvertise", 8, 8);
        TargetAdvertise = r15;
        RedirectTargetType r14 = new RedirectTargetType("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r14;
        $VALUES = new RedirectTargetType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(RedirectTargetType.class);
    }

    private RedirectTargetType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RedirectTargetType fromValue(int r0) {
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
        return TargetAdvertise;
    L8:
        return TargetRank;
    L10:
        return TargetChannel;
    L12:
        return TargetBBSPost;
    L14:
        return TargetBBSTag;
    L16:
        return TargetBBSSquare;
    L18:
        return TargetGetLink;
    L20:
        return TargetTypeGame;
    L22:
        return TargetTypeNone;
    }

    public static RedirectTargetType valueOf(String r1) {
        return (RedirectTargetType) Enum.valueOf(RedirectTargetType.class, r1);
    }

    public static RedirectTargetType[] values() {
        return (RedirectTargetType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
