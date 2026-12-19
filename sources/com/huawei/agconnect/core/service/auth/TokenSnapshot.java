package com.huawei.agconnect.core.service.auth;

/* JADX INFO: loaded from: classes4.dex */
public interface TokenSnapshot {

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State SIGNED_IN = null;
        public static final State SIGNED_OUT = null;
        public static final State TOKEN_INVALID = null;
        public static final State TOKEN_UPDATED = null;

        static {
            State r0 = new State("SIGNED_IN", 0);
            SIGNED_IN = r0;
            State r1 = new State("TOKEN_UPDATED", 1);
            TOKEN_UPDATED = r1;
            State r3 = new State("TOKEN_INVALID", 2);
            TOKEN_INVALID = r3;
            State r5 = new State("SIGNED_OUT", 3);
            SIGNED_OUT = r5;
            $VALUES = new State[]{r0, r1, r3, r5};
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

    State getState();

    String getToken();
}
