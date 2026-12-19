package com.appsflyer.deeplink;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DeepLinkResult {

    @Nullable
    private final DeepLink deepLink;

    @Nullable
    private final Error error;

    @NonNull
    private final Status status;

    public static final enum Error extends Enum<Error> {
        private static final /* synthetic */ Error[] AFInAppEventType = null;
        public static final Error DEVELOPER_ERROR = null;
        public static final Error HTTP_STATUS_CODE = null;
        public static final Error NETWORK = null;
        public static final Error TIMEOUT = null;
        public static final Error UNEXPECTED = null;

        static {
            Error r0 = new Error("TIMEOUT", 0);
            TIMEOUT = r0;
            Error r1 = new Error("NETWORK", 1);
            NETWORK = r1;
            Error r3 = new Error("HTTP_STATUS_CODE", 2);
            HTTP_STATUS_CODE = r3;
            Error r5 = new Error("UNEXPECTED", 3);
            UNEXPECTED = r5;
            Error r7 = new Error("DEVELOPER_ERROR", 4);
            DEVELOPER_ERROR = r7;
            AFInAppEventType = new Error[]{r0, r1, r3, r5, r7};
        }

        private Error(String r1, int r2) {
            super(r1, r2);
        }

        public static Error valueOf(String r1) {
            return (Error) Enum.valueOf(Error.class, r1);
        }

        public static Error[] values() {
            return (Error[]) AFInAppEventType.clone();
        }
    }

    public static final enum Status extends Enum<Status> {
        private static final /* synthetic */ Status[] AFKeystoreWrapper = null;
        public static final Status ERROR = null;
        public static final Status FOUND = null;
        public static final Status NOT_FOUND = null;

        static {
            Status r0 = new Status("FOUND", 0);
            FOUND = r0;
            Status r1 = new Status("NOT_FOUND", 1);
            NOT_FOUND = r1;
            Status r3 = new Status("ERROR", 2);
            ERROR = r3;
            AFKeystoreWrapper = new Status[]{r0, r1, r3};
        }

        private Status(String r1, int r2) {
            super(r1, r2);
        }

        public static Status valueOf(String r1) {
            return (Status) Enum.valueOf(Status.class, r1);
        }

        public static Status[] values() {
            return (Status[]) AFKeystoreWrapper.clone();
        }
    }

    public DeepLinkResult(@Nullable DeepLink r1, @Nullable Error r2) {
        this.deepLink = r1;
        this.error = r2;
        if (r2 == null) goto L6;
        Status r3 = Status.ERROR;
    L5:
        this.status = r3;
        return;
    L6:
        if (r1 == null) goto L8;
        r3 = Status.FOUND;
        goto L5
    L8:
        r3 = Status.NOT_FOUND;
        goto L5
    }

    public DeepLink getDeepLink() {
        return this.deepLink;
    }

    public Error getError() {
        return this.error;
    }

    @NonNull
    public Status getStatus() {
        return this.status;
    }

    public String toString() {
        JSONObject r0 = new JSONObject();
        r0.put("deepLink", this.deepLink);     // Catch: JSONException -> L5
        r0.put("error", this.error);     // Catch: JSONException -> L5
        r0.put("status", this.status);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("error while creating deep link json", e);
        goto L8
    }
}
