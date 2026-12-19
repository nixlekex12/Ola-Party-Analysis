package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes.dex */
public interface RequestCoordinator {

    public static final enum RequestState extends Enum<RequestState> {
        private static final /* synthetic */ RequestState[] $VALUES = null;
        public static final RequestState CLEARED = null;
        public static final RequestState FAILED = null;
        public static final RequestState PAUSED = null;
        public static final RequestState RUNNING = null;
        public static final RequestState SUCCESS = null;
        private final boolean isComplete;

        static {
            RequestState r0 = new RequestState("RUNNING", 0, false);
            RUNNING = r0;
            RequestState r1 = new RequestState("PAUSED", 1, false);
            PAUSED = r1;
            RequestState r3 = new RequestState("CLEARED", 2, false);
            CLEARED = r3;
            RequestState r5 = new RequestState("SUCCESS", 3, true);
            SUCCESS = r5;
            RequestState r7 = new RequestState("FAILED", 4, true);
            FAILED = r7;
            $VALUES = new RequestState[]{r0, r1, r3, r5, r7};
        }

        private RequestState(String r1, int r2, boolean r3) {
            super(r1, r2);
            this.isComplete = r3;
        }

        public static RequestState valueOf(String r1) {
            return (RequestState) Enum.valueOf(RequestState.class, r1);
        }

        public static RequestState[] values() {
            return (RequestState[]) $VALUES.clone();
        }

        boolean isComplete() {
            return this.isComplete;
        }
    }

    boolean a();

    void c(e r1);

    boolean d(e r1);

    boolean f(e r1);

    RequestCoordinator getRoot();

    void i(e r1);

    boolean j(e r1);
}
