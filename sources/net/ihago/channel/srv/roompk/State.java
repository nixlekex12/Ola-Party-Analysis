package net.ihago.channel.srv.roompk;

import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum State extends Enum<State> implements WireEnum {
    private static final /* synthetic */ State[] $VALUES = null;
    public static final ProtoAdapter<State> ADAPTER = null;
    public static final State STATE_FINISH = null;
    public static final State STATE_INVITE = null;
    public static final State STATE_MATCH = null;
    public static final State STATE_NONE = null;
    public static final State STATE_PK = null;
    public static final State STATE_PK_CATCHUP = null;
    public static final State STATE_PK_GAME = null;
    public static final State STATE_PK_PUNISHMENT = null;
    public static final State STATE_PK_RESULT = null;
    public static final State STATE_READY = null;
    public static final State UNRECOGNIZED = null;
    private final int value;

    static {
        State r0 = new State("STATE_NONE", 0, 0);
        STATE_NONE = r0;
        State r1 = new State("STATE_MATCH", 1, 1);
        STATE_MATCH = r1;
        State r3 = new State("STATE_INVITE", 2, 2);
        STATE_INVITE = r3;
        State r5 = new State("STATE_READY", 3, 99);
        STATE_READY = r5;
        State r7 = new State("STATE_PK", 4, 100);
        STATE_PK = r7;
        State r9 = new State("STATE_PK_GAME", 5, 101);
        STATE_PK_GAME = r9;
        State r11 = new State("STATE_PK_CATCHUP", 6, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        STATE_PK_CATCHUP = r11;
        State r13 = new State("STATE_PK_RESULT", 7, 300);
        STATE_PK_RESULT = r13;
        State r12 = new State("STATE_PK_PUNISHMENT", 8, 301);
        STATE_PK_PUNISHMENT = r12;
        State r10 = new State("STATE_FINISH", 9, 500);
        STATE_FINISH = r10;
        State r8 = new State("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r8;
        $VALUES = new State[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(State.class);
    }

    private State(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static State fromValue(int r1) {
        if (r1 == 0) goto L35;
        if (r1 == 1) goto L33;
        if (r1 == 2) goto L31;
        if (r1 == 300) goto L29;
        if (r1 == 301) goto L27;
        if (r1 == 500) goto L25;
        switch(r1) {
            case 99: goto L23;
            case 100: goto L21;
            case 101: goto L19;
            case 102: goto L17;
            default: goto L15;
        };
    L15:
        return UNRECOGNIZED;
    L17:
        return STATE_PK_CATCHUP;
    L19:
        return STATE_PK_GAME;
    L21:
        return STATE_PK;
    L23:
        return STATE_READY;
    L25:
        return STATE_FINISH;
    L27:
        return STATE_PK_PUNISHMENT;
    L29:
        return STATE_PK_RESULT;
    L31:
        return STATE_INVITE;
    L33:
        return STATE_MATCH;
    L35:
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
