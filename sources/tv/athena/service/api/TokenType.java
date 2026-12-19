package tv.athena.service.api;

import kotlin.Metadata;
import tv.athena.annotation.ProguardKeepClass;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
@ProguardKeepClass
public final enum TokenType extends Enum<TokenType> {
    private static final /* synthetic */ TokenType[] $VALUES = null;
    public static final TokenType TYPE_NEW_UDB_TOKEN = null;
    public static final TokenType TYPE_THIRD_USER_TOKEN = null;
    public static final TokenType TYPE_YY_UDB_TOKEN = null;
    private final int value;

    static {
        TokenType r1 = new TokenType("TYPE_NEW_UDB_TOKEN", 0, 0);
        TYPE_NEW_UDB_TOKEN = r1;
        TokenType r2 = new TokenType("TYPE_THIRD_USER_TOKEN", 1, 1);
        TYPE_THIRD_USER_TOKEN = r2;
        TokenType r3 = new TokenType("TYPE_YY_UDB_TOKEN", 2, 2);
        TYPE_YY_UDB_TOKEN = r3;
        $VALUES = new TokenType[]{r1, r2, r3};
    }

    private TokenType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TokenType valueOf(String r1) {
        return (TokenType) Enum.valueOf(TokenType.class, r1);
    }

    public static TokenType[] values() {
        return (TokenType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
