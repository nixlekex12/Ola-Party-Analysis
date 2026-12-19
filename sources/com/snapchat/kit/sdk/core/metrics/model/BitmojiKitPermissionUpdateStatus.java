package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final enum BitmojiKitPermissionUpdateStatus extends Enum<BitmojiKitPermissionUpdateStatus> implements WireEnum {
    private static final /* synthetic */ BitmojiKitPermissionUpdateStatus[] $VALUES = null;
    public static final ProtoAdapter<BitmojiKitPermissionUpdateStatus> ADAPTER = null;
    public static final BitmojiKitPermissionUpdateStatus BITMOJI_PERMISSION_OFF = null;
    public static final BitmojiKitPermissionUpdateStatus BITMOJI_PERMISSION_ON = null;
    public static final BitmojiKitPermissionUpdateStatus BITMOJI_REAUTH_ERROR = null;
    public static final BitmojiKitPermissionUpdateStatus UNKNOWN_BITMOJI_KIT_PERMISSION_UPDATE_STATUS = null;
    private final int value;

    static {
        BitmojiKitPermissionUpdateStatus r0 = new BitmojiKitPermissionUpdateStatus("UNKNOWN_BITMOJI_KIT_PERMISSION_UPDATE_STATUS", 0, 0);
        UNKNOWN_BITMOJI_KIT_PERMISSION_UPDATE_STATUS = r0;
        BitmojiKitPermissionUpdateStatus r1 = new BitmojiKitPermissionUpdateStatus("BITMOJI_PERMISSION_ON", 1, 1);
        BITMOJI_PERMISSION_ON = r1;
        BitmojiKitPermissionUpdateStatus r3 = new BitmojiKitPermissionUpdateStatus("BITMOJI_PERMISSION_OFF", 2, 2);
        BITMOJI_PERMISSION_OFF = r3;
        BitmojiKitPermissionUpdateStatus r5 = new BitmojiKitPermissionUpdateStatus("BITMOJI_REAUTH_ERROR", 3, 3);
        BITMOJI_REAUTH_ERROR = r5;
        $VALUES = new BitmojiKitPermissionUpdateStatus[]{r0, r1, r3, r5};
        ADAPTER = new ProtoAdapter_BitmojiKitPermissionUpdateStatus();
    }

    private BitmojiKitPermissionUpdateStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BitmojiKitPermissionUpdateStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return null;
    L12:
        return BITMOJI_REAUTH_ERROR;
    L14:
        return BITMOJI_PERMISSION_OFF;
    L16:
        return BITMOJI_PERMISSION_ON;
    L18:
        return UNKNOWN_BITMOJI_KIT_PERMISSION_UPDATE_STATUS;
    }

    public static BitmojiKitPermissionUpdateStatus valueOf(String r1) {
        return (BitmojiKitPermissionUpdateStatus) Enum.valueOf(BitmojiKitPermissionUpdateStatus.class, r1);
    }

    public static BitmojiKitPermissionUpdateStatus[] values() {
        return (BitmojiKitPermissionUpdateStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
