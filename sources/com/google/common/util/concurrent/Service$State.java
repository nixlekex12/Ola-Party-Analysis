package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
public final enum Service$State extends Enum<Service$State> {
    private static final /* synthetic */ Service$State[] $VALUES = null;
    public static final Service$State FAILED = null;
    public static final Service$State NEW = null;
    public static final Service$State RUNNING = null;
    public static final Service$State STARTING = null;
    public static final Service$State STOPPING = null;
    public static final Service$State TERMINATED = null;

    private static /* synthetic */ Service$State[] $values() {
        return new Service$State[]{NEW, STARTING, RUNNING, STOPPING, TERMINATED, FAILED};
    }

    static {
        NEW = new Service$State("NEW", 0);
        STARTING = new Service$State("STARTING", 1);
        RUNNING = new Service$State("RUNNING", 2);
        STOPPING = new Service$State("STOPPING", 3);
        TERMINATED = new Service$State("TERMINATED", 4);
        FAILED = new Service$State("FAILED", 5);
        $VALUES = $values();
    }

    private Service$State(String r1, int r2) {
        super(r1, r2);
    }

    public static Service$State valueOf(String r1) {
        return (Service$State) Enum.valueOf(Service$State.class, r1);
    }

    public static Service$State[] values() {
        return (Service$State[]) $VALUES.clone();
    }
}
