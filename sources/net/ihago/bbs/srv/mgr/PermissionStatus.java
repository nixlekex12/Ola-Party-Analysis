package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum PermissionStatus extends Enum<PermissionStatus> implements WireEnum {
    private static final /* synthetic */ PermissionStatus[] $VALUES = null;
    public static final ProtoAdapter<PermissionStatus> ADAPTER = null;
    public static final PermissionStatus PERMISSION_STATUS_FORBID = null;
    public static final PermissionStatus PERMISSION_STATUS_NO = null;
    public static final PermissionStatus PERMISSION_STATUS_NONE = null;
    public static final PermissionStatus PERMISSION_STATUS_OK = null;
    public static final PermissionStatus PERMISSION_STATUS_POLICY = null;
    public static final PermissionStatus UNRECOGNIZED = null;
    private final int value;

    static {
        PermissionStatus r0 = new PermissionStatus("PERMISSION_STATUS_NONE", 0, 0);
        PERMISSION_STATUS_NONE = r0;
        PermissionStatus r1 = new PermissionStatus("PERMISSION_STATUS_OK", 1, 1);
        PERMISSION_STATUS_OK = r1;
        PermissionStatus r3 = new PermissionStatus("PERMISSION_STATUS_NO", 2, 2);
        PERMISSION_STATUS_NO = r3;
        PermissionStatus r5 = new PermissionStatus("PERMISSION_STATUS_FORBID", 3, 3);
        PERMISSION_STATUS_FORBID = r5;
        PermissionStatus r7 = new PermissionStatus("PERMISSION_STATUS_POLICY", 4, 4);
        PERMISSION_STATUS_POLICY = r7;
        PermissionStatus r9 = new PermissionStatus("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new PermissionStatus[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(PermissionStatus.class);
    }

    private PermissionStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PermissionStatus fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return PERMISSION_STATUS_POLICY;
    L16:
        return PERMISSION_STATUS_FORBID;
    L18:
        return PERMISSION_STATUS_NO;
    L20:
        return PERMISSION_STATUS_OK;
    L22:
        return PERMISSION_STATUS_NONE;
    }

    public static PermissionStatus valueOf(String r1) {
        return (PermissionStatus) Enum.valueOf(PermissionStatus.class, r1);
    }

    public static PermissionStatus[] values() {
        return (PermissionStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
