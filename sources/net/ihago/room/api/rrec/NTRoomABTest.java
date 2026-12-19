package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NTRoomABTest extends Enum<NTRoomABTest> implements WireEnum {
    private static final /* synthetic */ NTRoomABTest[] $VALUES = null;
    public static final ProtoAdapter<NTRoomABTest> ADAPTER = null;
    public static final NTRoomABTest NO_AB = null;
    public static final NTRoomABTest NO_ICON_LIST = null;
    public static final NTRoomABTest NO_ICON_NO_NICK = null;
    public static final NTRoomABTest NO_NICK_NO_ICON_LIST = null;
    public static final NTRoomABTest UNRECOGNIZED = null;
    private final int value;

    static {
        NTRoomABTest r0 = new NTRoomABTest("NO_AB", 0, 0);
        NO_AB = r0;
        NTRoomABTest r1 = new NTRoomABTest("NO_ICON_LIST", 1, 1);
        NO_ICON_LIST = r1;
        NTRoomABTest r3 = new NTRoomABTest("NO_NICK_NO_ICON_LIST", 2, 2);
        NO_NICK_NO_ICON_LIST = r3;
        NTRoomABTest r5 = new NTRoomABTest("NO_ICON_NO_NICK", 3, 3);
        NO_ICON_NO_NICK = r5;
        NTRoomABTest r7 = new NTRoomABTest("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new NTRoomABTest[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(NTRoomABTest.class);
    }

    private NTRoomABTest(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NTRoomABTest fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return NO_ICON_NO_NICK;
    L14:
        return NO_NICK_NO_ICON_LIST;
    L16:
        return NO_ICON_LIST;
    L18:
        return NO_AB;
    }

    public static NTRoomABTest valueOf(String r1) {
        return (NTRoomABTest) Enum.valueOf(NTRoomABTest.class, r1);
    }

    public static NTRoomABTest[] values() {
        return (NTRoomABTest[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
