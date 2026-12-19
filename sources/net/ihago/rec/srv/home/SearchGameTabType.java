package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SearchGameTabType extends Enum<SearchGameTabType> implements WireEnum {
    private static final /* synthetic */ SearchGameTabType[] $VALUES = null;
    public static final ProtoAdapter<SearchGameTabType> ADAPTER = null;
    public static final SearchGameTabType SEARCH_GAME_GAME = null;
    public static final SearchGameTabType SEARCH_GAME_PARTY = null;
    public static final SearchGameTabType SEARCH_GAME_TYPE = null;
    public static final SearchGameTabType UNRECOGNIZED = null;
    private final int value;

    static {
        SearchGameTabType r0 = new SearchGameTabType("SEARCH_GAME_TYPE", 0, 0);
        SEARCH_GAME_TYPE = r0;
        SearchGameTabType r1 = new SearchGameTabType("SEARCH_GAME_GAME", 1, 1);
        SEARCH_GAME_GAME = r1;
        SearchGameTabType r3 = new SearchGameTabType("SEARCH_GAME_PARTY", 2, 2);
        SEARCH_GAME_PARTY = r3;
        SearchGameTabType r5 = new SearchGameTabType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new SearchGameTabType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(SearchGameTabType.class);
    }

    private SearchGameTabType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SearchGameTabType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return SEARCH_GAME_PARTY;
    L12:
        return SEARCH_GAME_GAME;
    L14:
        return SEARCH_GAME_TYPE;
    }

    public static SearchGameTabType valueOf(String r1) {
        return (SearchGameTabType) Enum.valueOf(SearchGameTabType.class, r1);
    }

    public static SearchGameTabType[] values() {
        return (SearchGameTabType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
