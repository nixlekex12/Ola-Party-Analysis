package com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time;

/* JADX INFO: loaded from: classes7.dex */
public final enum SelectState extends Enum<SelectState> {
    private static final /* synthetic */ SelectState[] $VALUES = null;
    public static final SelectState DISABLE = null;
    public static final SelectState NONE = null;
    public static final SelectState SELECTED = null;

    private static final /* synthetic */ SelectState[] $values() {
        return new SelectState[]{NONE, SELECTED, DISABLE};
    }

    static {
        NONE = new SelectState("NONE", 0);
        SELECTED = new SelectState("SELECTED", 1);
        DISABLE = new SelectState("DISABLE", 2);
        $VALUES = $values();
    }

    private SelectState(String r1, int r2) {
        super(r1, r2);
    }

    public static SelectState valueOf(String r1) {
        return (SelectState) Enum.valueOf(SelectState.class, r1);
    }

    public static SelectState[] values() {
        return (SelectState[]) $VALUES.clone();
    }
}
