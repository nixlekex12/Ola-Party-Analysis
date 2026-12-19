package ikxd.pkgame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ShowType extends Enum<ShowType> implements WireEnum {
    private static final /* synthetic */ ShowType[] $VALUES = null;
    public static final ProtoAdapter<ShowType> ADAPTER = null;
    public static final ShowType UNRECOGNIZED = null;
    public static final ShowType k_show_type_game = null;
    public static final ShowType k_show_type_h5_entrance = null;
    public static final ShowType k_show_type_none = null;
    public static final ShowType k_show_type_play_with_friend = null;
    public static final ShowType k_show_type_recommend_user_entrance = null;
    public static final ShowType k_show_type_same_screen_game = null;
    public static final ShowType k_show_type_single_game = null;
    private final int value;

    static {
        ShowType r0 = new ShowType("k_show_type_none", 0, 0);
        k_show_type_none = r0;
        ShowType r1 = new ShowType("k_show_type_game", 1, 1);
        k_show_type_game = r1;
        ShowType r3 = new ShowType("k_show_type_h5_entrance", 2, 2);
        k_show_type_h5_entrance = r3;
        ShowType r5 = new ShowType("k_show_type_recommend_user_entrance", 3, 3);
        k_show_type_recommend_user_entrance = r5;
        ShowType r7 = new ShowType("k_show_type_same_screen_game", 4, 4);
        k_show_type_same_screen_game = r7;
        ShowType r9 = new ShowType("k_show_type_single_game", 5, 5);
        k_show_type_single_game = r9;
        ShowType r11 = new ShowType("k_show_type_play_with_friend", 6, 6);
        k_show_type_play_with_friend = r11;
        ShowType r13 = new ShowType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ShowType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ShowType.class);
    }

    private ShowType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ShowType fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return k_show_type_play_with_friend;
    L8:
        return k_show_type_single_game;
    L10:
        return k_show_type_same_screen_game;
    L12:
        return k_show_type_recommend_user_entrance;
    L14:
        return k_show_type_h5_entrance;
    L16:
        return k_show_type_game;
    L18:
        return k_show_type_none;
    }

    public static ShowType valueOf(String r1) {
        return (ShowType) Enum.valueOf(ShowType.class, r1);
    }

    public static ShowType[] values() {
        return (ShowType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
