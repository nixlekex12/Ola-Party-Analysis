package org.conscrypt.ct;

/* JADX INFO: loaded from: classes12.dex */
public final class VerifiedSCT {
    public final SignedCertificateTimestamp sct;
    public final Status status;

    public static final enum Status extends Enum<Status> {
        private static final /* synthetic */ Status[] $VALUES = null;
        public static final Status INVALID_SCT = null;
        public static final Status INVALID_SIGNATURE = null;
        public static final Status UNKNOWN_LOG = null;
        public static final Status VALID = null;

        static {
            Status r0 = new Status("VALID", 0);
            VALID = r0;
            Status r1 = new Status("INVALID_SIGNATURE", 1);
            INVALID_SIGNATURE = r1;
            Status r3 = new Status("UNKNOWN_LOG", 2);
            UNKNOWN_LOG = r3;
            Status r5 = new Status("INVALID_SCT", 3);
            INVALID_SCT = r5;
            $VALUES = new Status[]{r0, r1, r3, r5};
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

    public VerifiedSCT(SignedCertificateTimestamp r1, Status r2) {
        this.sct = r1;
        this.status = r2;
    }
}
