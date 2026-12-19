package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum SchemeStatus extends Enum<SchemeStatus> implements WireEnum {
    private static final /* synthetic */ SchemeStatus[] $VALUES = null;
    public static final ProtoAdapter<SchemeStatus> ADAPTER = null;
    public static final SchemeStatus SCHEME_STATUS_NONE = null;
    public static final SchemeStatus SCHEME_STATUS_OFFLINE = null;
    public static final SchemeStatus SCHEME_STATUS_RELEASED = null;
    public static final SchemeStatus SCHEME_STATUS_TOBERELEASE = null;
    public static final SchemeStatus UNRECOGNIZED = null;
    private final int value;

    static {
        SchemeStatus r0 = new SchemeStatus("SCHEME_STATUS_NONE", 0, 0);
        SCHEME_STATUS_NONE = r0;
        SchemeStatus r1 = new SchemeStatus("SCHEME_STATUS_TOBERELEASE", 1, 2);
        SCHEME_STATUS_TOBERELEASE = r1;
        SchemeStatus r3 = new SchemeStatus("SCHEME_STATUS_RELEASED", 2, 3);
        SCHEME_STATUS_RELEASED = r3;
        SchemeStatus r6 = new SchemeStatus("SCHEME_STATUS_OFFLINE", 3, 5);
        SCHEME_STATUS_OFFLINE = r6;
        SchemeStatus r8 = new SchemeStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r8;
        $VALUES = new SchemeStatus[]{r0, r1, r3, r6, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(SchemeStatus.class);
    }

    private SchemeStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SchemeStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 5) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return SCHEME_STATUS_RELEASED;
    L14:
        return SCHEME_STATUS_TOBERELEASE;
    L16:
        return SCHEME_STATUS_OFFLINE;
    L18:
        return SCHEME_STATUS_NONE;
    }

    public static SchemeStatus valueOf(String r1) {
        return (SchemeStatus) Enum.valueOf(SchemeStatus.class, r1);
    }

    public static SchemeStatus[] values() {
        return (SchemeStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
