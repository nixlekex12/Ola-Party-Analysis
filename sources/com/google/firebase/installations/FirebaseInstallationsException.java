package com.google.firebase.installations;

import androidx.annotation.NonNull;
import com.google.firebase.FirebaseException;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseInstallationsException extends FirebaseException {

    @NonNull
    private final Status status;

    public static final enum Status extends Enum<Status> {
        private static final /* synthetic */ Status[] $VALUES = null;
        public static final Status BAD_CONFIG = null;
        public static final Status TOO_MANY_REQUESTS = null;
        public static final Status UNAVAILABLE = null;

        static {
            Status r0 = new Status("BAD_CONFIG", 0);
            BAD_CONFIG = r0;
            Status r1 = new Status("UNAVAILABLE", 1);
            UNAVAILABLE = r1;
            Status r3 = new Status("TOO_MANY_REQUESTS", 2);
            TOO_MANY_REQUESTS = r3;
            $VALUES = new Status[]{r0, r1, r3};
        }

        private Status(String r1, int r2) {
            super(r1, r2);
        }

        public static Status valueOf(String r1) {
            return (Status) Enum.valueOf(Status.class, r1);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    public FirebaseInstallationsException(@NonNull Status r1) {
        this.status = r1;
    }

    public FirebaseInstallationsException(@NonNull String r1, @NonNull Status r2) {
        super(r1);
        this.status = r2;
    }

    public FirebaseInstallationsException(@NonNull String r1, @NonNull Status r2, @NonNull Throwable r3) {
        super(r1, r3);
        this.status = r2;
    }

    @NonNull
    public Status getStatus() {
        return this.status;
    }
}
