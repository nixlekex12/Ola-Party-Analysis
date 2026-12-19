package net.ihago.room.srv.makefriend;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ShowLevel extends Enum<ShowLevel> implements WireEnum {
    private static final /* synthetic */ ShowLevel[] $VALUES = null;
    public static final ProtoAdapter<ShowLevel> ADAPTER = null;
    public static final ShowLevel ShowLevelFour = null;
    public static final ShowLevel ShowLevelNone = null;
    public static final ShowLevel ShowLevelOne = null;
    public static final ShowLevel ShowLevelThree = null;
    public static final ShowLevel ShowLevelTwo = null;
    public static final ShowLevel UNRECOGNIZED = null;
    private final int value;

    static {
        ShowLevel r0 = new ShowLevel("ShowLevelNone", 0, 0);
        ShowLevelNone = r0;
        ShowLevel r1 = new ShowLevel("ShowLevelOne", 1, 1);
        ShowLevelOne = r1;
        ShowLevel r3 = new ShowLevel("ShowLevelTwo", 2, 2);
        ShowLevelTwo = r3;
        ShowLevel r5 = new ShowLevel("ShowLevelThree", 3, 3);
        ShowLevelThree = r5;
        ShowLevel r7 = new ShowLevel("ShowLevelFour", 4, 4);
        ShowLevelFour = r7;
        ShowLevel r9 = new ShowLevel("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ShowLevel[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ShowLevel.class);
    }

    private ShowLevel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ShowLevel fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return ShowLevelFour;
    L16:
        return ShowLevelThree;
    L18:
        return ShowLevelTwo;
    L20:
        return ShowLevelOne;
    L22:
        return ShowLevelNone;
    }

    public static ShowLevel valueOf(String r1) {
        return (ShowLevel) Enum.valueOf(ShowLevel.class, r1);
    }

    public static ShowLevel[] values() {
        return (ShowLevel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
