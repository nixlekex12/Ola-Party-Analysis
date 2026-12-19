package com.hiyo.webviewx.internal.error;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum BusinessErrorCode extends Enum<BusinessErrorCode> {
    private static final /* synthetic */ BusinessErrorCode[] $VALUES = null;
    public static final BusinessErrorCode FATAL_ERROR = null;
    public static final BusinessErrorCode INJECT_SCRIPT_FAILED = null;
    public static final BusinessErrorCode NOT_HIT_LIST = null;
    public static final BusinessErrorCode POST_BODY_INVALID = null;
    public static final BusinessErrorCode PRE_CHECK_FAILED = null;
    private final int value;

    private static final /* synthetic */ BusinessErrorCode[] $values() {
        return new BusinessErrorCode[]{NOT_HIT_LIST, FATAL_ERROR, PRE_CHECK_FAILED, INJECT_SCRIPT_FAILED, POST_BODY_INVALID};
    }

    static {
        NOT_HIT_LIST = new BusinessErrorCode("NOT_HIT_LIST", 0, 1);
        FATAL_ERROR = new BusinessErrorCode("FATAL_ERROR", 1, 2);
        PRE_CHECK_FAILED = new BusinessErrorCode("PRE_CHECK_FAILED", 2, 3);
        INJECT_SCRIPT_FAILED = new BusinessErrorCode("INJECT_SCRIPT_FAILED", 3, 4);
        POST_BODY_INVALID = new BusinessErrorCode("POST_BODY_INVALID", 4, 5);
        $VALUES = $values();
    }

    private BusinessErrorCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BusinessErrorCode valueOf(String r1) {
        return (BusinessErrorCode) Enum.valueOf(BusinessErrorCode.class, r1);
    }

    public static BusinessErrorCode[] values() {
        return (BusinessErrorCode[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
