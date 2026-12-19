package com.yy.hiyo.im.base.data;

/* JADX INFO: loaded from: classes8.dex */
public final enum ListDataState extends Enum<ListDataState> {
    private static final /* synthetic */ ListDataState[] $VALUES = null;
    public static final ListDataState ADD = null;
    public static final ListDataState CLEAR = null;
    public static final ListDataState DEL = null;
    public static final ListDataState INSERT = null;
    public static final ListDataState UPDATE = null;

    private static final /* synthetic */ ListDataState[] $values() {
        return new ListDataState[]{ADD, DEL, CLEAR, INSERT, UPDATE};
    }

    static {
        ADD = new ListDataState("ADD", 0);
        DEL = new ListDataState("DEL", 1);
        CLEAR = new ListDataState("CLEAR", 2);
        INSERT = new ListDataState("INSERT", 3);
        UPDATE = new ListDataState("UPDATE", 4);
        $VALUES = $values();
    }

    private ListDataState(String r1, int r2) {
        super(r1, r2);
    }

    public static ListDataState valueOf(String r1) {
        return (ListDataState) Enum.valueOf(ListDataState.class, r1);
    }

    public static ListDataState[] values() {
        return (ListDataState[]) $VALUES.clone();
    }
}
