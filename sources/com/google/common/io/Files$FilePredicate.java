package com.google.common.io;

import com.google.common.base.p;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
abstract enum Files$FilePredicate extends Enum<Files$FilePredicate> implements p<File> {
    private static final /* synthetic */ Files$FilePredicate[] $VALUES = null;
    public static final Files$FilePredicate IS_DIRECTORY = null;
    public static final Files$FilePredicate IS_FILE = null;

    private static /* synthetic */ Files$FilePredicate[] $values() {
        return new Files$FilePredicate[]{IS_DIRECTORY, IS_FILE};
    }

    static {
        final String r1 = "IS_DIRECTORY";
        final int r2 = 0;
        IS_DIRECTORY = new AnonymousClass1(r1, r2);
        final String r3 = "IS_FILE";
        final int r4 = 1;
        IS_FILE = new AnonymousClass2(r3, r4);
        $VALUES = $values();
    }

    private Files$FilePredicate(String r1, int r2) {
        super(r1, r2);
    }

    /* synthetic */ Files$FilePredicate(String r1, int r2, a r3) {
        this(r1, r2);
    }

    public static Files$FilePredicate valueOf(String r1) {
        return (Files$FilePredicate) Enum.valueOf(Files$FilePredicate.class, r1);
    }

    public static Files$FilePredicate[] values() {
        return (Files$FilePredicate[]) $VALUES.clone();
    }

    @Override // com.google.common.base.p
    @CanIgnoreReturnValue
    public abstract /* synthetic */ boolean apply(@com.google.common.base.ParametricNullness File r1);
}
