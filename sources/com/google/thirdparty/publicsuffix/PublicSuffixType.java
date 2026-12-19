package com.google.thirdparty.publicsuffix;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@GwtCompatible
public final enum PublicSuffixType extends Enum<PublicSuffixType> {
    private static final /* synthetic */ PublicSuffixType[] $VALUES = null;
    public static final PublicSuffixType PRIVATE = null;
    public static final PublicSuffixType REGISTRY = null;
    private final char innerNodeCode;
    private final char leafNodeCode;

    private static /* synthetic */ PublicSuffixType[] $values() {
        return new PublicSuffixType[]{PRIVATE, REGISTRY};
    }

    static {
        PRIVATE = new PublicSuffixType("PRIVATE", 0, ':', ',');
        REGISTRY = new PublicSuffixType("REGISTRY", 1, '!', '?');
        $VALUES = $values();
    }

    private PublicSuffixType(String r1, int r2, char r3, char r4) {
        super(r1, r2);
        this.innerNodeCode = r3;
        this.leafNodeCode = r4;
    }

    static PublicSuffixType fromCode(char r5) {
        PublicSuffixType[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L11;
        PublicSuffixType r3 = r0[r2];
        if (r3.getInnerNodeCode() == r5) goto L10;
        if (r3.getLeafNodeCode() == r5) goto L10;
        r2 = r2 + 1;
    L10:
        return r3;
    L11:
        StringBuilder r4 = new StringBuilder(38);
        r4.append("No enum corresponding to given code: ");
        r4.append(r5);
        throw new IllegalArgumentException(r4.toString());
    }

    public static PublicSuffixType valueOf(String r1) {
        return (PublicSuffixType) Enum.valueOf(PublicSuffixType.class, r1);
    }

    public static PublicSuffixType[] values() {
        return (PublicSuffixType[]) $VALUES.clone();
    }

    char getInnerNodeCode() {
        return this.innerNodeCode;
    }

    char getLeafNodeCode() {
        return this.leafNodeCode;
    }
}
