package net.ihago.channel.srv.callact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BookFlag extends Enum<BookFlag> implements WireEnum {
    private static final /* synthetic */ BookFlag[] $VALUES = null;
    public static final ProtoAdapter<BookFlag> ADAPTER = null;
    public static final BookFlag BF_NONE = null;
    public static final BookFlag BF_ONLY_BOOK = null;
    public static final BookFlag BF_ONLY_JOIN = null;
    public static final BookFlag UNRECOGNIZED = null;
    private final int value;

    static {
        BookFlag r0 = new BookFlag("BF_NONE", 0, 0);
        BF_NONE = r0;
        BookFlag r1 = new BookFlag("BF_ONLY_BOOK", 1, 1);
        BF_ONLY_BOOK = r1;
        BookFlag r3 = new BookFlag("BF_ONLY_JOIN", 2, 2);
        BF_ONLY_JOIN = r3;
        BookFlag r5 = new BookFlag("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new BookFlag[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(BookFlag.class);
    }

    private BookFlag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BookFlag fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return BF_ONLY_JOIN;
    L12:
        return BF_ONLY_BOOK;
    L14:
        return BF_NONE;
    }

    public static BookFlag valueOf(String r1) {
        return (BookFlag) Enum.valueOf(BookFlag.class, r1);
    }

    public static BookFlag[] values() {
        return (BookFlag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
