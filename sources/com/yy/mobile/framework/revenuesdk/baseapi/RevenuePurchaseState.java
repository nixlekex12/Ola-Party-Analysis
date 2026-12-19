package com.yy.mobile.framework.revenuesdk.baseapi;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final enum RevenuePurchaseState extends Enum<RevenuePurchaseState> {
    private static final /* synthetic */ RevenuePurchaseState[] $VALUES = null;
    public static final RevenuePurchaseState PENDING = null;
    public static final RevenuePurchaseState PURCHASED = null;
    public static final RevenuePurchaseState UNSPECIFIED_STATE = null;

    private static final /* synthetic */ RevenuePurchaseState[] $values() {
        return new RevenuePurchaseState[]{UNSPECIFIED_STATE, PURCHASED, PENDING};
    }

    static {
        UNSPECIFIED_STATE = new RevenuePurchaseState("UNSPECIFIED_STATE", 0);
        PURCHASED = new RevenuePurchaseState("PURCHASED", 1);
        PENDING = new RevenuePurchaseState("PENDING", 2);
        $VALUES = $values();
    }

    private RevenuePurchaseState(String r1, int r2) {
        super(r1, r2);
    }

    public static RevenuePurchaseState valueOf(String r1) {
        return (RevenuePurchaseState) Enum.valueOf(RevenuePurchaseState.class, r1);
    }

    public static RevenuePurchaseState[] values() {
        return (RevenuePurchaseState[]) $VALUES.clone();
    }
}
