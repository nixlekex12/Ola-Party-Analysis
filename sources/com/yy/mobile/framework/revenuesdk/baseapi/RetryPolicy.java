package com.yy.mobile.framework.revenuesdk.baseapi;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes10.dex */
public interface RetryPolicy {

    public static final enum Status extends Enum<Status> {
        private static final /* synthetic */ Status[] $VALUES = null;
        public static final Status RETRY_CANCEL = null;
        public static final Status RETRY_COUNT_EXHAUST = null;
        public static final Status UNKNOWN = null;
        final int code;
        final String message;

        static {
            Status r0 = new Status("RETRY_COUNT_EXHAUST", 0, -1001, "重试次数用完了");
            RETRY_COUNT_EXHAUST = r0;
            Status r1 = new Status("RETRY_CANCEL", 1, -1002, "取消重试");
            RETRY_CANCEL = r1;
            Status r3 = new Status(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2, -1003, "未知状态");
            UNKNOWN = r3;
            $VALUES = new Status[]{r0, r1, r3};
        }

        private Status(String r1, int r2, int r3, String r4) {
            super(r1, r2);
            this.code = r3;
            this.message = r4;
        }

        public static Status valueOf(int r1) {
            if (r1 == (-1001)) goto L7;
            return UNKNOWN;
        L7:
            return RETRY_COUNT_EXHAUST;
        }

        public static Status valueOf(String r1) {
            return (Status) Enum.valueOf(Status.class, r1);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        public int getCode() {
            return this.code;
        }

        public String getMessage() {
            return this.message;
        }
    }

    void d();
}
