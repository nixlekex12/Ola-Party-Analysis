package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
final enum SequentialExecutor$WorkerRunningState extends Enum<SequentialExecutor$WorkerRunningState> {
    private static final /* synthetic */ SequentialExecutor$WorkerRunningState[] $VALUES = null;
    public static final SequentialExecutor$WorkerRunningState IDLE = null;
    public static final SequentialExecutor$WorkerRunningState QUEUED = null;
    public static final SequentialExecutor$WorkerRunningState QUEUING = null;
    public static final SequentialExecutor$WorkerRunningState RUNNING = null;

    private static /* synthetic */ SequentialExecutor$WorkerRunningState[] $values() {
        return new SequentialExecutor$WorkerRunningState[]{IDLE, QUEUING, QUEUED, RUNNING};
    }

    static {
        IDLE = new SequentialExecutor$WorkerRunningState("IDLE", 0);
        QUEUING = new SequentialExecutor$WorkerRunningState("QUEUING", 1);
        QUEUED = new SequentialExecutor$WorkerRunningState("QUEUED", 2);
        RUNNING = new SequentialExecutor$WorkerRunningState("RUNNING", 3);
        $VALUES = $values();
    }

    private SequentialExecutor$WorkerRunningState(String r1, int r2) {
        super(r1, r2);
    }

    public static SequentialExecutor$WorkerRunningState valueOf(String r1) {
        return (SequentialExecutor$WorkerRunningState) Enum.valueOf(SequentialExecutor$WorkerRunningState.class, r1);
    }

    public static SequentialExecutor$WorkerRunningState[] values() {
        return (SequentialExecutor$WorkerRunningState[]) $VALUES.clone();
    }
}
