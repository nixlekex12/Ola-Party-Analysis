package kmm.com.hummer.im;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final enum State extends Enum<State> {
    private static final /* synthetic */ State[] $VALUES = null;
    public static final State Closed = null;
    public static final State Closing = null;
    public static final State Opened = null;
    public static final State Opening = null;
    public static final State Unavailable = null;

    private static final /* synthetic */ State[] $values() {
        return new State[]{Unavailable, Opening, Opened, Closing, Closed};
    }

    static {
        Unavailable = new State("Unavailable", 0);
        Opening = new State("Opening", 1);
        Opened = new State("Opened", 2);
        Closing = new State("Closing", 3);
        Closed = new State("Closed", 4);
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
