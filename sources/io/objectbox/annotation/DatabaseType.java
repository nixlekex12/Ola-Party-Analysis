package io.objectbox.annotation;

/* JADX INFO: loaded from: classes10.dex */
public final enum DatabaseType extends Enum<DatabaseType> {
    private static final /* synthetic */ DatabaseType[] $VALUES = null;
    public static final DatabaseType DateNano = null;

    static {
        DatabaseType r0 = new DatabaseType("DateNano", 0);
        DateNano = r0;
        $VALUES = new DatabaseType[]{r0};
    }

    private DatabaseType(String r1, int r2) {
        super(r1, r2);
    }

    public static DatabaseType valueOf(String r1) {
        return (DatabaseType) Enum.valueOf(DatabaseType.class, r1);
    }

    public static DatabaseType[] values() {
        return (DatabaseType[]) $VALUES.clone();
    }
}
