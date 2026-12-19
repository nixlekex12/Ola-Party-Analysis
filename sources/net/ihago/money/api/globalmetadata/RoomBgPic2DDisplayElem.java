package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoomBgPic2DDisplayElem extends Enum<RoomBgPic2DDisplayElem> implements WireEnum {
    private static final /* synthetic */ RoomBgPic2DDisplayElem[] $VALUES = null;
    public static final ProtoAdapter<RoomBgPic2DDisplayElem> ADAPTER = null;
    public static final RoomBgPic2DDisplayElem RoomBgPic2DDisplayElemAvatar = null;
    public static final RoomBgPic2DDisplayElem RoomBgPic2DDisplayElemNickname = null;
    public static final RoomBgPic2DDisplayElem RoomBgPic2DDisplayElemNone = null;
    public static final RoomBgPic2DDisplayElem RoomBgPic2DDisplayElemText = null;
    public static final RoomBgPic2DDisplayElem UNRECOGNIZED = null;
    private final int value;

    static {
        RoomBgPic2DDisplayElem r0 = new RoomBgPic2DDisplayElem("RoomBgPic2DDisplayElemNone", 0, 0);
        RoomBgPic2DDisplayElemNone = r0;
        RoomBgPic2DDisplayElem r1 = new RoomBgPic2DDisplayElem("RoomBgPic2DDisplayElemAvatar", 1, 1);
        RoomBgPic2DDisplayElemAvatar = r1;
        RoomBgPic2DDisplayElem r3 = new RoomBgPic2DDisplayElem("RoomBgPic2DDisplayElemNickname", 2, 2);
        RoomBgPic2DDisplayElemNickname = r3;
        RoomBgPic2DDisplayElem r5 = new RoomBgPic2DDisplayElem("RoomBgPic2DDisplayElemText", 3, 3);
        RoomBgPic2DDisplayElemText = r5;
        RoomBgPic2DDisplayElem r7 = new RoomBgPic2DDisplayElem("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new RoomBgPic2DDisplayElem[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomBgPic2DDisplayElem.class);
    }

    private RoomBgPic2DDisplayElem(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomBgPic2DDisplayElem fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return RoomBgPic2DDisplayElemText;
    L14:
        return RoomBgPic2DDisplayElemNickname;
    L16:
        return RoomBgPic2DDisplayElemAvatar;
    L18:
        return RoomBgPic2DDisplayElemNone;
    }

    public static RoomBgPic2DDisplayElem valueOf(String r1) {
        return (RoomBgPic2DDisplayElem) Enum.valueOf(RoomBgPic2DDisplayElem.class, r1);
    }

    public static RoomBgPic2DDisplayElem[] values() {
        return (RoomBgPic2DDisplayElem[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
