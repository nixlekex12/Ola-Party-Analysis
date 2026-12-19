package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ImportPostUserSpecType extends Enum<ImportPostUserSpecType> implements WireEnum {
    private static final /* synthetic */ ImportPostUserSpecType[] $VALUES = null;
    public static final ProtoAdapter<ImportPostUserSpecType> ADAPTER = null;
    public static final ImportPostUserSpecType IMPORT_POST_USER_SPEC_TYPE_BOT = null;
    public static final ImportPostUserSpecType IMPORT_POST_USER_SPEC_TYPE_DEFAULT = null;
    public static final ImportPostUserSpecType IMPORT_POST_USER_SPEC_TYPE_NONE = null;
    public static final ImportPostUserSpecType IMPORT_POST_USER_SPEC_TYPE_UID_LIST = null;
    public static final ImportPostUserSpecType UNRECOGNIZED = null;
    private final int value;

    static {
        ImportPostUserSpecType r0 = new ImportPostUserSpecType("IMPORT_POST_USER_SPEC_TYPE_NONE", 0, 0);
        IMPORT_POST_USER_SPEC_TYPE_NONE = r0;
        ImportPostUserSpecType r1 = new ImportPostUserSpecType("IMPORT_POST_USER_SPEC_TYPE_UID_LIST", 1, 1);
        IMPORT_POST_USER_SPEC_TYPE_UID_LIST = r1;
        ImportPostUserSpecType r3 = new ImportPostUserSpecType("IMPORT_POST_USER_SPEC_TYPE_BOT", 2, 2);
        IMPORT_POST_USER_SPEC_TYPE_BOT = r3;
        ImportPostUserSpecType r5 = new ImportPostUserSpecType("IMPORT_POST_USER_SPEC_TYPE_DEFAULT", 3, 4);
        IMPORT_POST_USER_SPEC_TYPE_DEFAULT = r5;
        ImportPostUserSpecType r7 = new ImportPostUserSpecType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ImportPostUserSpecType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ImportPostUserSpecType.class);
    }

    private ImportPostUserSpecType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ImportPostUserSpecType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 4) goto L12;
        return UNRECOGNIZED;
    L12:
        return IMPORT_POST_USER_SPEC_TYPE_DEFAULT;
    L14:
        return IMPORT_POST_USER_SPEC_TYPE_BOT;
    L16:
        return IMPORT_POST_USER_SPEC_TYPE_UID_LIST;
    L18:
        return IMPORT_POST_USER_SPEC_TYPE_NONE;
    }

    public static ImportPostUserSpecType valueOf(String r1) {
        return (ImportPostUserSpecType) Enum.valueOf(ImportPostUserSpecType.class, r1);
    }

    public static ImportPostUserSpecType[] values() {
        return (ImportPostUserSpecType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
