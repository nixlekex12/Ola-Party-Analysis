package com.google.android.gms.ads.initialization;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public interface AdapterStatus {

    public static final enum State extends Enum<State> {

        @NonNull
        public static final State NOT_READY = null;

        @NonNull
        public static final State READY = null;
        private static final /* synthetic */ State[] zza = null;

        static {
            State r0 = new State("NOT_READY", 0);
            NOT_READY = r0;
            State r1 = new State("READY", 1);
            READY = r1;
            zza = new State[]{r0, r1};
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        @NonNull
        public static State valueOf(@NonNull String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        @NonNull
        public static State[] values() {
            return (State[]) zza.clone();
        }
    }

    @NonNull
    String getDescription();

    @NonNull
    State getInitializationState();

    int getLatency();
}
