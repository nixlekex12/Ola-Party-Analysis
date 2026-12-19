package com.facebook.login;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum CodeChallengeMethod extends Enum<CodeChallengeMethod> {
    private static final /* synthetic */ CodeChallengeMethod[] $VALUES = null;
    public static final CodeChallengeMethod PLAIN = null;
    public static final CodeChallengeMethod S256 = null;

    private static final /* synthetic */ CodeChallengeMethod[] $values() {
        return new CodeChallengeMethod[]{S256, PLAIN};
    }

    static {
        S256 = new CodeChallengeMethod("S256", 0, "S256");
        PLAIN = new CodeChallengeMethod("PLAIN", 1, "plain");
        $VALUES = $values();
    }

    private CodeChallengeMethod(String r1, int r2, String r3) {
        super(r1, r2);
    }

    /* synthetic */ CodeChallengeMethod(String r1, int r2, String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = "S256";
    L5:
        this(r1, r2, r3);
    }

    public static CodeChallengeMethod valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (CodeChallengeMethod) Enum.valueOf(CodeChallengeMethod.class, r1);
    }

    public static CodeChallengeMethod[] values() {
        CodeChallengeMethod[] r0 = $VALUES;
        return (CodeChallengeMethod[]) Arrays.copyOf(r0, r0.length);
    }
}
