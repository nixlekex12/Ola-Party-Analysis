package net.ihago.bbs.srv.entity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum SourceType extends Enum<SourceType> implements WireEnum {
    private static final /* synthetic */ SourceType[] $VALUES = null;
    public static final ProtoAdapter<SourceType> ADAPTER = null;
    public static final SourceType Activity = null;
    public static final SourceType Album = null;
    public static final SourceType BBS = null;
    public static final SourceType Channel_Share = null;
    public static final SourceType Cover = null;
    public static final SourceType GoldCoid_Activity = null;
    public static final SourceType GroupSpace = null;
    public static final SourceType KTV = null;
    public static final SourceType MTV = null;
    public static final SourceType MTV_EXPORT = null;
    public static final SourceType NewUser = null;
    public static final SourceType Operation = null;
    public static final SourceType Spider = null;
    public static final SourceType SpiderFunny = null;
    public static final SourceType UNRECOGNIZED = null;
    public static final SourceType VIDEO_EXPORT = null;
    private final int value;

    static {
        SourceType r0 = new SourceType("BBS", 0, 0);
        BBS = r0;
        SourceType r1 = new SourceType("Album", 1, 1);
        Album = r1;
        SourceType r3 = new SourceType("KTV", 2, 2);
        KTV = r3;
        SourceType r5 = new SourceType("Operation", 3, 3);
        Operation = r5;
        SourceType r7 = new SourceType("Cover", 4, 4);
        Cover = r7;
        SourceType r9 = new SourceType("GroupSpace", 5, 5);
        GroupSpace = r9;
        SourceType r11 = new SourceType("Spider", 6, 6);
        Spider = r11;
        SourceType r13 = new SourceType("MTV", 7, 7);
        MTV = r13;
        SourceType r15 = new SourceType("NewUser", 8, 8);
        NewUser = r15;
        SourceType r14 = new SourceType("SpiderFunny", 9, 9);
        SpiderFunny = r14;
        SourceType r12 = new SourceType("MTV_EXPORT", 10, 10);
        MTV_EXPORT = r12;
        SourceType r10 = new SourceType("VIDEO_EXPORT", 11, 11);
        VIDEO_EXPORT = r10;
        SourceType r8 = new SourceType("Activity", 12, 12);
        Activity = r8;
        SourceType r6 = new SourceType("GoldCoid_Activity", 13, 13);
        GoldCoid_Activity = r6;
        SourceType r4 = new SourceType("Channel_Share", 14, 14);
        Channel_Share = r4;
        SourceType r2 = new SourceType("UNRECOGNIZED", 15, -1);
        UNRECOGNIZED = r2;
        $VALUES = new SourceType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2};
        ADAPTER = ProtoAdapter.newEnumAdapter(SourceType.class);
    }

    private SourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SourceType fromValue(int r0) {
        switch(r0) {
            case 0: goto L34;
            case 1: goto L32;
            case 2: goto L30;
            case 3: goto L28;
            case 4: goto L26;
            case 5: goto L24;
            case 6: goto L22;
            case 7: goto L20;
            case 8: goto L18;
            case 9: goto L16;
            case 10: goto L14;
            case 11: goto L12;
            case 12: goto L10;
            case 13: goto L8;
            case 14: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return Channel_Share;
    L8:
        return GoldCoid_Activity;
    L10:
        return Activity;
    L12:
        return VIDEO_EXPORT;
    L14:
        return MTV_EXPORT;
    L16:
        return SpiderFunny;
    L18:
        return NewUser;
    L20:
        return MTV;
    L22:
        return Spider;
    L24:
        return GroupSpace;
    L26:
        return Cover;
    L28:
        return Operation;
    L30:
        return KTV;
    L32:
        return Album;
    L34:
        return BBS;
    }

    public static SourceType valueOf(String r1) {
        return (SourceType) Enum.valueOf(SourceType.class, r1);
    }

    public static SourceType[] values() {
        return (SourceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
