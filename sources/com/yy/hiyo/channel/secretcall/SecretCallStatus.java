package com.yy.hiyo.channel.secretcall;

/* JADX INFO: loaded from: classes7.dex */
public final enum SecretCallStatus extends Enum<SecretCallStatus> {
    private static final /* synthetic */ SecretCallStatus[] $VALUES = null;
    public static final SecretCallStatus END = null;
    public static final SecretCallStatus MATCH = null;
    public static final SecretCallStatus NONE = null;
    public static final SecretCallStatus PUBLIC_ID = null;
    public static final SecretCallStatus TIMEOUT = null;

    private static final /* synthetic */ SecretCallStatus[] $values() {
        return new SecretCallStatus[]{NONE, MATCH, PUBLIC_ID, END, TIMEOUT};
    }

    static {
        NONE = new SecretCallStatus("NONE", 0);
        MATCH = new SecretCallStatus("MATCH", 1);
        PUBLIC_ID = new SecretCallStatus("PUBLIC_ID", 2);
        END = new SecretCallStatus("END", 3);
        TIMEOUT = new SecretCallStatus("TIMEOUT", 4);
        $VALUES = $values();
    }

    private SecretCallStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static SecretCallStatus valueOf(String r1) {
        return (SecretCallStatus) Enum.valueOf(SecretCallStatus.class, r1);
    }

    public static SecretCallStatus[] values() {
        return (SecretCallStatus[]) $VALUES.clone();
    }
}
