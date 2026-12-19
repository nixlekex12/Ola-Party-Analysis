package com.yy.base.taskexecutor.threadpool;

/* JADX INFO: loaded from: classes5.dex */
public final enum QueueTypeEnum extends Enum<QueueTypeEnum> {
    private static final /* synthetic */ QueueTypeEnum[] $VALUES = null;
    public static final QueueTypeEnum ARRAY_BLOCKING_QUEUE = null;
    public static final QueueTypeEnum DELAY_QUEUE = null;
    public static final QueueTypeEnum LINKED_BLOCKING_DEQUE = null;
    public static final QueueTypeEnum LINKED_BLOCKING_QUEUE = null;
    public static final QueueTypeEnum LINKED_TRANSFER_DEQUE = null;
    public static final QueueTypeEnum PRIORITY_BLOCKING_QUEUE = null;
    public static final QueueTypeEnum SYNCHRONOUS_QUEUE = null;
    private String type;

    static {
        QueueTypeEnum r0 = new QueueTypeEnum("LINKED_BLOCKING_QUEUE", 0, "LinkedBlockingQueue");
        LINKED_BLOCKING_QUEUE = r0;
        QueueTypeEnum r1 = new QueueTypeEnum("SYNCHRONOUS_QUEUE", 1, "SynchronousQueue");
        SYNCHRONOUS_QUEUE = r1;
        QueueTypeEnum r3 = new QueueTypeEnum("ARRAY_BLOCKING_QUEUE", 2, "ArrayBlockingQueue");
        ARRAY_BLOCKING_QUEUE = r3;
        QueueTypeEnum r5 = new QueueTypeEnum("DELAY_QUEUE", 3, "DelayQueue");
        DELAY_QUEUE = r5;
        QueueTypeEnum r7 = new QueueTypeEnum("LINKED_TRANSFER_DEQUE", 4, "LinkedTransferQueue");
        LINKED_TRANSFER_DEQUE = r7;
        QueueTypeEnum r9 = new QueueTypeEnum("LINKED_BLOCKING_DEQUE", 5, "LinkedBlockingDeque");
        LINKED_BLOCKING_DEQUE = r9;
        QueueTypeEnum r11 = new QueueTypeEnum("PRIORITY_BLOCKING_QUEUE", 6, "PriorityBlockingQueue");
        PRIORITY_BLOCKING_QUEUE = r11;
        $VALUES = new QueueTypeEnum[]{r0, r1, r3, r5, r7, r9, r11};
    }

    private QueueTypeEnum(String r1, int r2, String r3) {
        super(r1, r2);
        this.type = r3;
    }

    public static boolean exists(String r5) {
        QueueTypeEnum[] r0 = values();
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r0[r3].getType().equals(r5) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static QueueTypeEnum valueOf(String r1) {
        return (QueueTypeEnum) Enum.valueOf(QueueTypeEnum.class, r1);
    }

    public static QueueTypeEnum[] values() {
        return (QueueTypeEnum[]) $VALUES.clone();
    }

    public String getType() {
        return this.type;
    }
}
