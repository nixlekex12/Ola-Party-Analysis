package org.jacoco.core.runtime;

/* JADX INFO: loaded from: classes12.dex */
public final enum AgentOptions$OutputMode extends Enum<AgentOptions$OutputMode> {
    private static final /* synthetic */ AgentOptions$OutputMode[] $VALUES = null;
    public static final AgentOptions$OutputMode file = null;
    public static final AgentOptions$OutputMode none = null;
    public static final AgentOptions$OutputMode tcpclient = null;
    public static final AgentOptions$OutputMode tcpserver = null;

    static {
        AgentOptions$OutputMode r0 = new AgentOptions$OutputMode("file", 0);
        file = r0;
        AgentOptions$OutputMode r1 = new AgentOptions$OutputMode("tcpserver", 1);
        tcpserver = r1;
        AgentOptions$OutputMode r3 = new AgentOptions$OutputMode("tcpclient", 2);
        tcpclient = r3;
        AgentOptions$OutputMode r5 = new AgentOptions$OutputMode("none", 3);
        none = r5;
        $VALUES = new AgentOptions$OutputMode[]{r0, r1, r3, r5};
    }

    private AgentOptions$OutputMode(String r1, int r2) {
        super(r1, r2);
    }

    public static AgentOptions$OutputMode valueOf(String r1) {
        return (AgentOptions$OutputMode) Enum.valueOf(AgentOptions$OutputMode.class, r1);
    }

    public static final AgentOptions$OutputMode[] values() {
        return (AgentOptions$OutputMode[]) $VALUES.clone();
    }
}
