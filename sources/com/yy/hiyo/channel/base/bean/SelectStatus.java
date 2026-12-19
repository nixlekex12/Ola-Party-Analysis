package com.yy.hiyo.channel.base.bean;

/* JADX INFO: loaded from: classes6.dex */
public final enum SelectStatus extends Enum<SelectStatus> {
    private static final /* synthetic */ SelectStatus[] $VALUES = null;
    public static final SelectStatus DISABLE = null;
    public static final SelectStatus SELETED = null;
    public static final SelectStatus UNSELECT = null;

    private static final /* synthetic */ SelectStatus[] $values() {
        return new SelectStatus[]{DISABLE, UNSELECT, SELETED};
    }

    static {
        DISABLE = new SelectStatus("DISABLE", 0);
        UNSELECT = new SelectStatus("UNSELECT", 1);
        SELETED = new SelectStatus("SELETED", 2);
        $VALUES = $values();
    }

    private SelectStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static SelectStatus valueOf(String r1) {
        return (SelectStatus) Enum.valueOf(SelectStatus.class, r1);
    }

    public static SelectStatus[] values() {
        return (SelectStatus[]) $VALUES.clone();
    }
}
