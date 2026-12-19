package net.ihago.channel.srv.innerpk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum State extends Enum<State> implements WireEnum {
    private static final /* synthetic */ State[] $VALUES = null;
    public static final ProtoAdapter<State> ADAPTER = null;
    public static final State STATE_FINISH = null;
    public static final State STATE_NONE = null;
    public static final State STATE_PK = null;
    public static final State STATE_PK_PUNISHMENT = null;
    public static final State STATE_PK_RESULT = null;
    public static final State STATE_READY = null;
    public static final State UNRECOGNIZED = null;
    private final int value;

    static {
        State r0 = new State("STATE_NONE", 0, 0);
        STATE_NONE = r0;
        State r1 = new State("STATE_READY", 1, 1);
        STATE_READY = r1;
        State r3 = new State("STATE_PK", 2, 2);
        STATE_PK = r3;
        State r5 = new State("STATE_PK_RESULT", 3, 3);
        STATE_PK_RESULT = r5;
        State r7 = new State("STATE_PK_PUNISHMENT", 4, 4);
        STATE_PK_PUNISHMENT = r7;
        State r9 = new State("STATE_FINISH", 5, 5);
        STATE_FINISH = r9;
        State r11 = new State("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new State[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(State.class);
    }

    private State(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static State fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return STATE_FINISH;
    L18:
        return STATE_PK_PUNISHMENT;
    L20:
        return STATE_PK_RESULT;
    L22:
        return STATE_PK;
    L24:
        return STATE_READY;
    L26:
        return STATE_NONE;
    }

    public static State valueOf(String r1) {
        return (State) Enum.valueOf(State.class, r1);
    }

    public static State[] values() {
        return (State[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
