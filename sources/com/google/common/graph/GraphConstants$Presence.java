package com.google.common.graph;

/* JADX INFO: loaded from: classes2.dex */
final enum GraphConstants$Presence extends Enum<GraphConstants$Presence> {
    private static final /* synthetic */ GraphConstants$Presence[] $VALUES = null;
    public static final GraphConstants$Presence EDGE_EXISTS = null;

    private static /* synthetic */ GraphConstants$Presence[] $values() {
        return new GraphConstants$Presence[]{EDGE_EXISTS};
    }

    static {
        EDGE_EXISTS = new GraphConstants$Presence("EDGE_EXISTS", 0);
        $VALUES = $values();
    }

    private GraphConstants$Presence(String r1, int r2) {
        super(r1, r2);
    }

    public static GraphConstants$Presence valueOf(String r1) {
        return (GraphConstants$Presence) Enum.valueOf(GraphConstants$Presence.class, r1);
    }

    public static GraphConstants$Presence[] values() {
        return (GraphConstants$Presence[]) $VALUES.clone();
    }
}
