package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PageSource extends Enum<PageSource> implements WireEnum {
    private static final /* synthetic */ PageSource[] $VALUES = null;
    public static final ProtoAdapter<PageSource> ADAPTER = null;
    public static final PageSource Game = null;
    public static final PageSource Origin = null;
    public static final PageSource Today = null;
    public static final PageSource UNRECOGNIZED = null;
    private final int value;

    static {
        PageSource r0 = new PageSource("Origin", 0, 0);
        Origin = r0;
        PageSource r1 = new PageSource("Game", 1, 1);
        Game = r1;
        PageSource r3 = new PageSource("Today", 2, 2);
        Today = r3;
        PageSource r5 = new PageSource("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PageSource[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PageSource.class);
    }

    private PageSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PageSource fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return Today;
    L12:
        return Game;
    L14:
        return Origin;
    }

    public static PageSource valueOf(String r1) {
        return (PageSource) Enum.valueOf(PageSource.class, r1);
    }

    public static PageSource[] values() {
        return (PageSource[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
