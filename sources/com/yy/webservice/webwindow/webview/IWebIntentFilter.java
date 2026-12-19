package com.yy.webservice.webwindow.webview;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes10.dex */
public interface IWebIntentFilter {

    public static final enum Result extends Enum<Result> {
        private static final /* synthetic */ Result[] $VALUES = null;
        public static final Result FALSE = null;
        public static final Result NO = null;
        public static final Result TRUE = null;

        static {
            Result r0 = new Result("TRUE", 0);
            TRUE = r0;
            Result r1 = new Result("FALSE", 1);
            FALSE = r1;
            Result r3 = new Result("NO", 2);
            NO = r3;
            $VALUES = new Result[]{r0, r1, r3};
        }

        private Result(String r1, int r2) {
            super(r1, r2);
        }

        public static Result valueOf(String r1) {
            return (Result) Enum.valueOf(Result.class, r1);
        }

        public static Result[] values() {
            return (Result[]) $VALUES.clone();
        }
    }

    Result shouldOverrideUrlLoading(WebView r1, String r2);
}
