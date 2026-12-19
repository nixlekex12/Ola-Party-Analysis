package com.hago.kmmbase;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final enum Base64Mode extends Enum<Base64Mode> {
    private static final /* synthetic */ Base64Mode[] $VALUES = null;
    public static final Base64Mode DEFAULT = null;
    public static final Base64Mode NO_WRAP = null;

    private static final /* synthetic */ Base64Mode[] $values() {
        return new Base64Mode[]{DEFAULT, NO_WRAP};
    }

    static {
        DEFAULT = new Base64Mode("DEFAULT", 0);
        NO_WRAP = new Base64Mode("NO_WRAP", 1);
        $VALUES = $values();
    }

    private Base64Mode(String r1, int r2) {
        super(r1, r2);
    }

    public static Base64Mode valueOf(String r1) {
        return (Base64Mode) Enum.valueOf(Base64Mode.class, r1);
    }

    public static Base64Mode[] values() {
        return (Base64Mode[]) $VALUES.clone();
    }
}
