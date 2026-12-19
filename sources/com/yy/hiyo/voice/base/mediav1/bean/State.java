package com.yy.hiyo.voice.base.mediav1.bean;

/* JADX INFO: loaded from: classes9.dex */
public final enum State extends Enum<State> {
    private static final /* synthetic */ State[] $VALUES = null;
    public static final State END = null;
    public static final State FAIL = null;
    public static final State LOADING = null;
    public static final State NONE = null;
    public static final State PLAYING = null;

    private static final /* synthetic */ State[] $values() {
        return new State[]{NONE, LOADING, PLAYING, FAIL, END};
    }

    static {
        NONE = new State("NONE", 0);
        LOADING = new State("LOADING", 1);
        PLAYING = new State("PLAYING", 2);
        FAIL = new State("FAIL", 3);
        END = new State("END", 4);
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
