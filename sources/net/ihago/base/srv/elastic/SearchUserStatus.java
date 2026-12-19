package net.ihago.base.srv.elastic;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum SearchUserStatus extends Enum<SearchUserStatus> implements WireEnum {
    private static final /* synthetic */ SearchUserStatus[] $VALUES = null;
    public static final ProtoAdapter<SearchUserStatus> ADAPTER = null;
    public static final SearchUserStatus SEARCH_USER_STATUS_NONE = null;
    public static final SearchUserStatus SUS_OFFLINE = null;
    public static final SearchUserStatus SUS_ONLINE = null;
    public static final SearchUserStatus SUS_ROOM_NOT_RADIO = null;
    public static final SearchUserStatus SUS_ROOM_RADIO = null;
    public static final SearchUserStatus UNRECOGNIZED = null;
    private final int value;

    static {
        SearchUserStatus r0 = new SearchUserStatus("SEARCH_USER_STATUS_NONE", 0, 0);
        SEARCH_USER_STATUS_NONE = r0;
        SearchUserStatus r1 = new SearchUserStatus("SUS_OFFLINE", 1, 1);
        SUS_OFFLINE = r1;
        SearchUserStatus r3 = new SearchUserStatus("SUS_ONLINE", 2, 2);
        SUS_ONLINE = r3;
        SearchUserStatus r5 = new SearchUserStatus("SUS_ROOM_NOT_RADIO", 3, 3);
        SUS_ROOM_NOT_RADIO = r5;
        SearchUserStatus r7 = new SearchUserStatus("SUS_ROOM_RADIO", 4, 4);
        SUS_ROOM_RADIO = r7;
        SearchUserStatus r9 = new SearchUserStatus("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new SearchUserStatus[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(SearchUserStatus.class);
    }

    private SearchUserStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SearchUserStatus fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return SUS_ROOM_RADIO;
    L16:
        return SUS_ROOM_NOT_RADIO;
    L18:
        return SUS_ONLINE;
    L20:
        return SUS_OFFLINE;
    L22:
        return SEARCH_USER_STATUS_NONE;
    }

    public static SearchUserStatus valueOf(String r1) {
        return (SearchUserStatus) Enum.valueOf(SearchUserStatus.class, r1);
    }

    public static SearchUserStatus[] values() {
        return (SearchUserStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
