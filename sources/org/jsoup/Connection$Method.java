package org.jsoup;

/* JADX INFO: loaded from: classes12.dex */
public final enum Connection$Method extends Enum<Connection$Method> {
    private static final /* synthetic */ Connection$Method[] $VALUES = null;
    public static final Connection$Method DELETE = null;
    public static final Connection$Method GET = null;
    public static final Connection$Method HEAD = null;
    public static final Connection$Method OPTIONS = null;
    public static final Connection$Method PATCH = null;
    public static final Connection$Method POST = null;
    public static final Connection$Method PUT = null;
    public static final Connection$Method TRACE = null;
    private final boolean hasBody;

    static {
        Connection$Method r0 = new Connection$Method("GET", 0, false);
        GET = r0;
        Connection$Method r1 = new Connection$Method("POST", 1, true);
        POST = r1;
        Connection$Method r3 = new Connection$Method("PUT", 2, true);
        PUT = r3;
        Connection$Method r5 = new Connection$Method("DELETE", 3, false);
        DELETE = r5;
        Connection$Method r7 = new Connection$Method("PATCH", 4, true);
        PATCH = r7;
        Connection$Method r9 = new Connection$Method("HEAD", 5, false);
        HEAD = r9;
        Connection$Method r11 = new Connection$Method("OPTIONS", 6, false);
        OPTIONS = r11;
        Connection$Method r13 = new Connection$Method("TRACE", 7, false);
        TRACE = r13;
        $VALUES = new Connection$Method[]{r0, r1, r3, r5, r7, r9, r11, r13};
    }

    private Connection$Method(String r1, int r2, boolean r3) {
        super(r1, r2);
        this.hasBody = r3;
    }

    public static Connection$Method valueOf(String r1) {
        return (Connection$Method) Enum.valueOf(Connection$Method.class, r1);
    }

    public static Connection$Method[] values() {
        return (Connection$Method[]) $VALUES.clone();
    }

    public final boolean hasBody() {
        return this.hasBody;
    }
}
