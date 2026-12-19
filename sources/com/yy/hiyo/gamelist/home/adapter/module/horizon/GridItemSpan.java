package com.yy.hiyo.gamelist.home.adapter.module.horizon;

/* JADX INFO: loaded from: classes8.dex */
public final enum GridItemSpan extends Enum<GridItemSpan> {
    private static final /* synthetic */ GridItemSpan[] $VALUES = null;
    public static final GridItemSpan NORMAL = null;
    public static final GridItemSpan OVERSPREAD = null;

    private static final /* synthetic */ GridItemSpan[] $values() {
        return new GridItemSpan[]{NORMAL, OVERSPREAD};
    }

    static {
        NORMAL = new GridItemSpan("NORMAL", 0);
        OVERSPREAD = new GridItemSpan("OVERSPREAD", 1);
        $VALUES = $values();
    }

    private GridItemSpan(String r1, int r2) {
        super(r1, r2);
    }

    public static GridItemSpan valueOf(String r1) {
        return (GridItemSpan) Enum.valueOf(GridItemSpan.class, r1);
    }

    public static GridItemSpan[] values() {
        return (GridItemSpan[]) $VALUES.clone();
    }
}
