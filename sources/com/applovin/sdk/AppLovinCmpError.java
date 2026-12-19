package com.applovin.sdk;

/* JADX INFO: loaded from: classes.dex */
public interface AppLovinCmpError {

    public static final enum Code extends Enum<Code> {
        public static final Code FORM_NOT_REQUIRED = null;
        public static final Code FORM_UNAVAILABLE = null;
        public static final Code INTEGRATION_ERROR = null;
        public static final Code UNSPECIFIED = null;
        private static final /* synthetic */ Code[] b = null;
        private final int a;

        static {
            UNSPECIFIED = new Code("UNSPECIFIED", 0, -1);
            INTEGRATION_ERROR = new Code("INTEGRATION_ERROR", 1, 1);
            FORM_UNAVAILABLE = new Code("FORM_UNAVAILABLE", 2, 2);
            FORM_NOT_REQUIRED = new Code("FORM_NOT_REQUIRED", 3, 3);
            b = a();
        }

        private Code(String r1, int r2, int r3) {
            super(r1, r2);
            this.a = r3;
        }

        private static /* synthetic */ Code[] a() {
            return new Code[]{UNSPECIFIED, INTEGRATION_ERROR, FORM_UNAVAILABLE, FORM_NOT_REQUIRED};
        }

        public static Code valueOf(String r1) {
            return (Code) Enum.valueOf(Code.class, r1);
        }

        public static Code[] values() {
            return (Code[]) b.clone();
        }

        public int getValue() {
            return this.a;
        }
    }

    int getCmpCode();

    String getCmpMessage();

    Code getCode();

    String getMessage();
}
