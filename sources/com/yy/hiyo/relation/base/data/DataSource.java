package com.yy.hiyo.relation.base.data;

/* JADX INFO: loaded from: classes9.dex */
public final enum DataSource extends Enum<DataSource> {
    private static final /* synthetic */ DataSource[] $VALUES = null;
    public static final DataSource LOCAL = null;
    public static final DataSource NET = null;
    public static final DataSource NONE = null;

    private static final /* synthetic */ DataSource[] $values() {
        return new DataSource[]{NONE, LOCAL, NET};
    }

    static {
        NONE = new DataSource("NONE", 0);
        LOCAL = new DataSource("LOCAL", 1);
        NET = new DataSource("NET", 2);
        $VALUES = $values();
    }

    private DataSource(String r1, int r2) {
        super(r1, r2);
    }

    public static DataSource valueOf(String r1) {
        return (DataSource) Enum.valueOf(DataSource.class, r1);
    }

    public static DataSource[] values() {
        return (DataSource[]) $VALUES.clone();
    }
}
