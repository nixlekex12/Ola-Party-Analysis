package com.google.common.graph;

/* JADX INFO: loaded from: classes2.dex */
final enum Graphs$NodeVisitState extends Enum<Graphs$NodeVisitState> {
    private static final /* synthetic */ Graphs$NodeVisitState[] $VALUES = null;
    public static final Graphs$NodeVisitState COMPLETE = null;
    public static final Graphs$NodeVisitState PENDING = null;

    private static /* synthetic */ Graphs$NodeVisitState[] $values() {
        return new Graphs$NodeVisitState[]{PENDING, COMPLETE};
    }

    static {
        PENDING = new Graphs$NodeVisitState("PENDING", 0);
        COMPLETE = new Graphs$NodeVisitState("COMPLETE", 1);
        $VALUES = $values();
    }

    private Graphs$NodeVisitState(String r1, int r2) {
        super(r1, r2);
    }

    public static Graphs$NodeVisitState valueOf(String r1) {
        return (Graphs$NodeVisitState) Enum.valueOf(Graphs$NodeVisitState.class, r1);
    }

    public static Graphs$NodeVisitState[] values() {
        return (Graphs$NodeVisitState[]) $VALUES.clone();
    }
}
