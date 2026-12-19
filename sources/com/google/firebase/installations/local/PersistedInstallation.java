package com.google.firebase.installations.local;

import androidx.annotation.NonNull;
import com.google.firebase.FirebaseApp;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PersistedInstallation {
    private File dataFile;

    @NonNull
    private final FirebaseApp firebaseApp;

    public static final enum RegistrationStatus extends Enum<RegistrationStatus> {
        private static final /* synthetic */ RegistrationStatus[] $VALUES = null;
        public static final RegistrationStatus ATTEMPT_MIGRATION = null;
        public static final RegistrationStatus NOT_GENERATED = null;
        public static final RegistrationStatus REGISTERED = null;
        public static final RegistrationStatus REGISTER_ERROR = null;
        public static final RegistrationStatus UNREGISTERED = null;

        static {
            RegistrationStatus r0 = new RegistrationStatus("ATTEMPT_MIGRATION", 0);
            ATTEMPT_MIGRATION = r0;
            RegistrationStatus r1 = new RegistrationStatus("NOT_GENERATED", 1);
            NOT_GENERATED = r1;
            RegistrationStatus r3 = new RegistrationStatus("UNREGISTERED", 2);
            UNREGISTERED = r3;
            RegistrationStatus r5 = new RegistrationStatus("REGISTERED", 3);
            REGISTERED = r5;
            RegistrationStatus r7 = new RegistrationStatus("REGISTER_ERROR", 4);
            REGISTER_ERROR = r7;
            $VALUES = new RegistrationStatus[]{r0, r1, r3, r5, r7};
        }

        private RegistrationStatus(String r1, int r2) {
            super(r1, r2);
        }

        public static RegistrationStatus valueOf(String r1) {
            return (RegistrationStatus) Enum.valueOf(RegistrationStatus.class, r1);
        }

        public static RegistrationStatus[] values() {
            return (RegistrationStatus[]) $VALUES.clone();
        }
    }

    public PersistedInstallation(@NonNull FirebaseApp r1) {
        this.firebaseApp = r1;
    }

    private File getDataFile() {
        if (this.dataFile != null) goto L14;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.dataFile != null) goto L8;
        this.dataFile = new File(this.firebaseApp.getApplicationContext().getFilesDir(), "PersistedInstallation." + this.firebaseApp.getPersistenceKey() + ".json");     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    L14:
        return this.dataFile;
    }

    private JSONObject readJSONFromFile() {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        byte[] r2 = new byte[16384];
        FileInputStream r3 = new FileInputStream(getDataFile());     // Catch: Throwable -> L18
    L20:
        int r5 = r3.read(r2, 0, 16384);     // Catch: Throwable -> L12
        if (r5 < 0) goto L7;
        r0.write(r2, 0, r5);     // Catch: Throwable -> L12
        goto L20
    L7:
        JSONObject r1 = new JSONObject(r0.toString());     // Catch: Throwable -> L12
        r3.close();     // Catch: Throwable -> L18 Throwable -> L18
        return r1;
    L12:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L15
    L17:
        throw th;     // Catch: Throwable -> L18 Throwable -> L18
    L15:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L18 Throwable -> L18
        goto L17
    L19:
        return new JSONObject();
    }

    public void clearForTesting() {
        getDataFile().delete();
    }

    @NonNull
    public PersistedInstallationEntry insertOrUpdatePersistedInstallationEntry(@NonNull PersistedInstallationEntry r5) {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L8
        r0.put("Fid", r5.getFirebaseInstallationId());     // Catch: Throwable -> L8
        r0.put("Status", r5.getRegistrationStatus().ordinal());     // Catch: Throwable -> L8
        r0.put("AuthToken", r5.getAuthToken());     // Catch: Throwable -> L8
        r0.put("RefreshToken", r5.getRefreshToken());     // Catch: Throwable -> L8
        r0.put("TokenCreationEpochInSecs", r5.getTokenCreationEpochInSecs());     // Catch: Throwable -> L8
        r0.put("ExpiresInSecs", r5.getExpiresInSecs());     // Catch: Throwable -> L8
        r0.put("FisError", r5.getFisError());     // Catch: Throwable -> L8
        File r1 = File.createTempFile("PersistedInstallation", "tmp", this.firebaseApp.getApplicationContext().getFilesDir());     // Catch: Throwable -> L8
        FileOutputStream r2 = new FileOutputStream(r1);     // Catch: Throwable -> L8
        r2.write(r0.toString().getBytes("UTF-8"));     // Catch: Throwable -> L8
        r2.close();     // Catch: Throwable -> L8
        if (r1.renameTo(getDataFile()) == true) goto L7;
        throw new IOException("unable to rename the tmpfile to PersistedInstallation");     // Catch: Throwable -> L8
    L7:
        return r5;
    }

    @NonNull
    public PersistedInstallationEntry readPersistedInstallationEntryValue() {
        JSONObject r0 = readJSONFromFile();
        String r1 = r0.optString("Fid", null);
        int r3 = r0.optInt("Status", RegistrationStatus.ATTEMPT_MIGRATION.ordinal());
        String r4 = r0.optString("AuthToken", null);
        String r5 = r0.optString("RefreshToken", null);
        long r9 = r0.optLong("TokenCreationEpochInSecs", 0);
        long r6 = r0.optLong("ExpiresInSecs", 0);
        String r2 = r0.optString("FisError", null);
        return PersistedInstallationEntry.builder().setFirebaseInstallationId(r1).setRegistrationStatus(RegistrationStatus.values()[r3]).setAuthToken(r4).setRefreshToken(r5).setTokenCreationEpochInSecs(r9).setExpiresInSecs(r6).setFisError(r2).build();
    }
}
