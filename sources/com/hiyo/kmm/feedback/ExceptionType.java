package com.hiyo.kmm.feedback;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum ExceptionType extends Enum<ExceptionType> {
    private static final /* synthetic */ ExceptionType[] $VALUES = null;
    public static final ExceptionType PostError = null;
    public static final ExceptionType UncaughtException = null;
    public static final ExceptionType Uninitialized = null;

    private static final /* synthetic */ ExceptionType[] $values() {
        return new ExceptionType[]{Uninitialized, PostError, UncaughtException};
    }

    static {
        Uninitialized = new ExceptionType("Uninitialized", 0);
        PostError = new ExceptionType("PostError", 1);
        UncaughtException = new ExceptionType("UncaughtException", 2);
        $VALUES = $values();
    }

    private ExceptionType(String r1, int r2) {
        super(r1, r2);
    }

    public static ExceptionType valueOf(String r1) {
        return (ExceptionType) Enum.valueOf(ExceptionType.class, r1);
    }

    public static ExceptionType[] values() {
        return (ExceptionType[]) $VALUES.clone();
    }
}
