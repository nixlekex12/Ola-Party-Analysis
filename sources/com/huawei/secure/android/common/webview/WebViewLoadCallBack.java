package com.huawei.secure.android.common.webview;

/* JADX INFO: loaded from: classes4.dex */
public interface WebViewLoadCallBack {

    public static final enum ErrorCode extends Enum<ErrorCode> {
        private static final /* synthetic */ ErrorCode[] $VALUES = null;
        public static final ErrorCode HTTP_URL = null;
        public static final ErrorCode OTHER = null;
        public static final ErrorCode URL_NOT_IN_WHITE_LIST = null;

        static {
            ErrorCode r0 = new ErrorCode("HTTP_URL", 0);
            HTTP_URL = r0;
            ErrorCode r1 = new ErrorCode("URL_NOT_IN_WHITE_LIST", 1);
            URL_NOT_IN_WHITE_LIST = r1;
            ErrorCode r3 = new ErrorCode("OTHER", 2);
            OTHER = r3;
            $VALUES = new ErrorCode[]{r0, r1, r3};
        }

        private ErrorCode(String r1, int r2) {
            super(r1, r2);
        }

        public static ErrorCode valueOf(String r1) {
            return (ErrorCode) Enum.valueOf(ErrorCode.class, r1);
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) $VALUES.clone();
        }
    }

    void onCheckError(String r1, ErrorCode r2);
}
