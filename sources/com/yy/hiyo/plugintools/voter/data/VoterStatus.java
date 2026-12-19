package com.yy.hiyo.plugintools.voter.data;

/* JADX INFO: loaded from: classes9.dex */
public final enum VoterStatus extends Enum<VoterStatus> {
    private static final /* synthetic */ VoterStatus[] $VALUES = null;
    public static final VoterStatus CLOSED = null;
    public static final VoterStatus END = null;
    public static final VoterStatus NONE = null;
    public static final VoterStatus VOTING = null;
    private final int value;

    private static final /* synthetic */ VoterStatus[] $values() {
        return new VoterStatus[]{NONE, VOTING, END, CLOSED};
    }

    static {
        NONE = new VoterStatus("NONE", 0, 0);
        VOTING = new VoterStatus("VOTING", 1, 1);
        END = new VoterStatus("END", 2, 2);
        CLOSED = new VoterStatus("CLOSED", 3, 3);
        $VALUES = $values();
    }

    private VoterStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static VoterStatus valueOf(String r1) {
        return (VoterStatus) Enum.valueOf(VoterStatus.class, r1);
    }

    public static VoterStatus[] values() {
        return (VoterStatus[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
