package com.yy.hiyo.voice.base.mediav1.protocal;

/* JADX INFO: loaded from: classes9.dex */
public final enum ParseFail extends Enum<ParseFail> {
    private static final /* synthetic */ ParseFail[] $VALUES = null;
    public static final ParseFail ERR_INPUT_ERROR = null;
    public static final ParseFail ERR_NO_CDN = null;

    private static final /* synthetic */ ParseFail[] $values() {
        return new ParseFail[]{ERR_INPUT_ERROR, ERR_NO_CDN};
    }

    static {
        ERR_INPUT_ERROR = new ParseFail("ERR_INPUT_ERROR", 0);
        ERR_NO_CDN = new ParseFail("ERR_NO_CDN", 1);
        $VALUES = $values();
    }

    private ParseFail(String r1, int r2) {
        super(r1, r2);
    }

    public static ParseFail valueOf(String r1) {
        return (ParseFail) Enum.valueOf(ParseFail.class, r1);
    }

    public static ParseFail[] values() {
        return (ParseFail[]) $VALUES.clone();
    }
}
