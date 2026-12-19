package kotlin.collections;

/* JADX INFO: loaded from: classes10.dex */
final enum State extends Enum<State> {
    private static final /* synthetic */ State[] $VALUES = null;
    public static final State Done = null;
    public static final State Failed = null;
    public static final State NotReady = null;
    public static final State Ready = null;

    private static final /* synthetic */ State[] $values() {
        return new State[]{Ready, NotReady, Done, Failed};
    }

    static {
        Ready = new State("Ready", 0);
        NotReady = new State("NotReady", 1);
        Done = new State("Done", 2);
        Failed = new State("Failed", 3);
        $VALUES = $values();
    }

    private State(String r1, int r2) {
        super(r1, r2);
    }

    public static State valueOf(String r1) {
        return (State) Enum.valueOf(State.class, r1);
    }

    public static State[] values() {
        return (State[]) $VALUES.clone();
    }
}
