package io.objectbox.sync;

/* JADX INFO: loaded from: classes10.dex */
public final enum SyncCredentials$CredentialsType extends Enum<SyncCredentials$CredentialsType> {
    private static final /* synthetic */ SyncCredentials$CredentialsType[] $VALUES = null;
    public static final SyncCredentials$CredentialsType GOOGLE = null;
    public static final SyncCredentials$CredentialsType NONE = null;
    public static final SyncCredentials$CredentialsType SHARED_SECRET = null;
    public final long id;

    static {
        SyncCredentials$CredentialsType r0 = new SyncCredentials$CredentialsType("NONE", 0, 1);
        NONE = r0;
        SyncCredentials$CredentialsType r1 = new SyncCredentials$CredentialsType("SHARED_SECRET", 1, 2);
        SHARED_SECRET = r1;
        SyncCredentials$CredentialsType r3 = new SyncCredentials$CredentialsType("GOOGLE", 2, 3);
        GOOGLE = r3;
        $VALUES = new SyncCredentials$CredentialsType[]{r0, r1, r3};
    }

    private SyncCredentials$CredentialsType(String r1, int r2, long r3) {
        super(r1, r2);
        this.id = r3;
    }

    public static SyncCredentials$CredentialsType valueOf(String r1) {
        return (SyncCredentials$CredentialsType) Enum.valueOf(SyncCredentials$CredentialsType.class, r1);
    }

    public static SyncCredentials$CredentialsType[] values() {
        return (SyncCredentials$CredentialsType[]) $VALUES.clone();
    }
}
