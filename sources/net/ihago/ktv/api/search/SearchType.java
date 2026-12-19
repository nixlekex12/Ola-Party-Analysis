package net.ihago.ktv.api.search;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SearchType extends Enum<SearchType> implements WireEnum {
    private static final /* synthetic */ SearchType[] $VALUES = null;
    public static final ProtoAdapter<SearchType> ADAPTER = null;
    public static final SearchType UNRECOGNIZED = null;
    public static final SearchType kSearchBoth = null;
    public static final SearchType kSearchBoth_3D = null;
    public static final SearchType kSearchDefault = null;
    public static final SearchType kSearchSinger = null;
    public static final SearchType kSearchSinger_3D = null;
    public static final SearchType kSearchSong = null;
    public static final SearchType kSearchSong_3D = null;
    public static final SearchType kSearchSuggested = null;
    public static final SearchType kSearchSuggested_3D = null;
    private final int value;

    static {
        SearchType r0 = new SearchType("kSearchDefault", 0, 0);
        kSearchDefault = r0;
        SearchType r1 = new SearchType("kSearchBoth_3D", 1, -4);
        kSearchBoth_3D = r1;
        SearchType r3 = new SearchType("kSearchSuggested_3D", 2, -3);
        kSearchSuggested_3D = r3;
        SearchType r5 = new SearchType("kSearchBoth", 3, -2);
        kSearchBoth = r5;
        SearchType r7 = new SearchType("kSearchSuggested", 4, -1);
        kSearchSuggested = r7;
        SearchType r9 = new SearchType("kSearchSinger", 5, 1);
        kSearchSinger = r9;
        SearchType r12 = new SearchType("kSearchSong", 6, 2);
        kSearchSong = r12;
        SearchType r14 = new SearchType("kSearchSinger_3D", 7, 3);
        kSearchSinger_3D = r14;
        SearchType r15 = new SearchType("kSearchSong_3D", 8, 4);
        kSearchSong_3D = r15;
        SearchType r13 = new SearchType("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r13;
        $VALUES = new SearchType[]{r0, r1, r3, r5, r7, r9, r12, r14, r15, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(SearchType.class);
    }

    private SearchType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SearchType fromValue(int r0) {
        switch(r0) {
            case -4: goto L22;
            case -3: goto L20;
            case -2: goto L18;
            case -1: goto L16;
            case 0: goto L14;
            case 1: goto L12;
            case 2: goto L10;
            case 3: goto L8;
            case 4: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kSearchSong_3D;
    L8:
        return kSearchSinger_3D;
    L10:
        return kSearchSong;
    L12:
        return kSearchSinger;
    L14:
        return kSearchDefault;
    L16:
        return kSearchSuggested;
    L18:
        return kSearchBoth;
    L20:
        return kSearchSuggested_3D;
    L22:
        return kSearchBoth_3D;
    }

    public static SearchType valueOf(String r1) {
        return (SearchType) Enum.valueOf(SearchType.class, r1);
    }

    public static SearchType[] values() {
        return (SearchType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
