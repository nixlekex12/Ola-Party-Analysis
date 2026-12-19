package kotlin.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final enum RegexOption extends Enum<RegexOption> implements d {
    private static final /* synthetic */ RegexOption[] $VALUES = null;
    public static final RegexOption CANON_EQ = null;
    public static final RegexOption COMMENTS = null;
    public static final RegexOption DOT_MATCHES_ALL = null;
    public static final RegexOption IGNORE_CASE = null;
    public static final RegexOption LITERAL = null;
    public static final RegexOption MULTILINE = null;
    public static final RegexOption UNIX_LINES = null;
    private final int mask;
    private final int value;

    private static final /* synthetic */ RegexOption[] $values() {
        return new RegexOption[]{IGNORE_CASE, MULTILINE, LITERAL, UNIX_LINES, COMMENTS, DOT_MATCHES_ALL, CANON_EQ};
    }

    static {
        int r3 = 2;
        IGNORE_CASE = new RegexOption("IGNORE_CASE", 0, r3, 0, 2, null);
        int r12 = 0;
        int r13 = 2;
        DefaultConstructorMarker r14 = null;
        MULTILINE = new RegexOption("MULTILINE", 1, 8, r12, r13, r14);
        int r5 = 0;
        int r6 = 2;
        DefaultConstructorMarker r7 = null;
        LITERAL = new RegexOption("LITERAL", r3, 16, r5, r6, r7);
        UNIX_LINES = new RegexOption("UNIX_LINES", 3, 1, r12, r13, r14);
        COMMENTS = new RegexOption("COMMENTS", 4, 4, r5, r6, r7);
        DOT_MATCHES_ALL = new RegexOption("DOT_MATCHES_ALL", 5, 32, r12, r13, r14);
        CANON_EQ = new RegexOption("CANON_EQ", 6, TJ.FLAG_FORCESSE3, r5, r6, r7);
        $VALUES = $values();
    }

    private RegexOption(String r1, int r2, int r3, int r4) {
        super(r1, r2);
        this.value = r3;
        this.mask = r4;
    }

    /* synthetic */ RegexOption(String r1, int r2, int r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L5;
        r4 = r3;
    L5:
        this(r1, r2, r3, r4);
    }

    public static RegexOption valueOf(String r1) {
        return (RegexOption) Enum.valueOf(RegexOption.class, r1);
    }

    public static RegexOption[] values() {
        return (RegexOption[]) $VALUES.clone();
    }

    @Override // kotlin.text.d
    public int getMask() {
        return this.mask;
    }

    @Override // kotlin.text.d
    public int getValue() {
        return this.value;
    }
}
