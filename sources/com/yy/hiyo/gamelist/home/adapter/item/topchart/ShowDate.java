package com.yy.hiyo.gamelist.home.adapter.item.topchart;

/* JADX INFO: loaded from: classes8.dex */
public final enum ShowDate extends Enum<ShowDate> {
    private static final /* synthetic */ ShowDate[] $VALUES = null;
    public static final ShowDate GONE = null;
    public static final ShowDate INVISIBLE = null;
    public static final ShowDate VISIBLE = null;

    private static final /* synthetic */ ShowDate[] $values() {
        return new ShowDate[]{VISIBLE, INVISIBLE, GONE};
    }

    static {
        VISIBLE = new ShowDate("VISIBLE", 0);
        INVISIBLE = new ShowDate("INVISIBLE", 1);
        GONE = new ShowDate("GONE", 2);
        $VALUES = $values();
    }

    private ShowDate(String r1, int r2) {
        super(r1, r2);
    }

    public static ShowDate valueOf(String r1) {
        return (ShowDate) Enum.valueOf(ShowDate.class, r1);
    }

    public static ShowDate[] values() {
        return (ShowDate[]) $VALUES.clone();
    }
}
