package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.qualityvalidation.ExcusesForDesignViolations;
import com.facebook.internal.z0;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.inmobi.commons.core.configs.CrashConfig;
import java.net.HttpURLConnection;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@ExcusesForDesignViolations
public final class FacebookRequestError implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<FacebookRequestError> CREATOR = null;

    @NotNull
    public static final b Companion = null;

    @NotNull
    private static final c HTTP_RANGE_SUCCESS = null;

    @Nullable
    private final Object batchRequestResult;

    @NotNull
    private final Category category;

    @Nullable
    private final HttpURLConnection connection;
    private final int errorCode;

    @Nullable
    private final String errorMessage;

    @Nullable
    private final String errorRecoveryMessage;

    @Nullable
    private final String errorType;

    @Nullable
    private final String errorUserMessage;

    @Nullable
    private final String errorUserTitle;

    @Nullable
    private FacebookException exception;

    @Nullable
    private final JSONObject requestResult;

    @Nullable
    private final JSONObject requestResultBody;
    private final int requestStatusCode;
    private final int subErrorCode;

    @Metadata
    public static final enum Category extends Enum<Category> {
        private static final /* synthetic */ Category[] $VALUES = null;
        public static final Category LOGIN_RECOVERABLE = null;
        public static final Category OTHER = null;
        public static final Category TRANSIENT = null;

        private static final /* synthetic */ Category[] $values() {
            return new Category[]{LOGIN_RECOVERABLE, OTHER, TRANSIENT};
        }

        static {
            LOGIN_RECOVERABLE = new Category("LOGIN_RECOVERABLE", 0);
            OTHER = new Category("OTHER", 1);
            TRANSIENT = new Category("TRANSIENT", 2);
            $VALUES = $values();
        }

        private Category(String r1, int r2) {
            super(r1, r2);
        }

        public static Category valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (Category) Enum.valueOf(Category.class, r1);
        }

        public static Category[] values() {
            Category[] r0 = $VALUES;
            return (Category[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static final class a implements Parcelable.Creator<FacebookRequestError> {
        a() {
        }

        @NotNull
        public FacebookRequestError a(@NotNull Parcel r3) {
            Intrinsics.checkNotNullParameter(r3, "parcel");
            return new FacebookRequestError(r3, null);
        }

        @NotNull
        public FacebookRequestError[] b(int r1) {
            return new FacebookRequestError[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ FacebookRequestError createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ FacebookRequestError[] newArray(int r1) {
            return b(r1);
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @Nullable
        public final FacebookRequestError a(@NotNull JSONObject r20, @Nullable Object r21, @Nullable HttpURLConnection r22) {
            Intrinsics.checkNotNullParameter(r20, "singleResult");
            if (r20.has("code") == false) goto L57;
            int r5 = r20.getInt("code");     // Catch: JSONException -> L58
            Object r6 = z0.P(r20, "body", "FACEBOOK_NON_JSON_RESULT");     // Catch: JSONException -> L58
            if (r6 == null) goto L50;
            if ((r6 instanceof JSONObject) == false) goto L50;
            boolean r11 = false;
            int r12 = -1;
            if (((JSONObject) r6).has("error") == false) goto L37;
            JSONObject r0 = (JSONObject) z0.P((JSONObject) r6, "error", null);     // Catch: JSONException -> L58
            if (r0 != null) goto L15;
            String r1 = null;
        L16:
            if (r0 != null) goto L18;
            String r7 = null;
        L19:
            if (r0 != null) goto L21;
            int r4 = -1;
        L22:
            if (r0 == null) goto L25;
            r12 = r0.optInt("error_subcode", -1);     // Catch: JSONException -> L58
        L25:
            if (r0 != null) goto L27;
            String r10 = null;
        L28:
            if (r0 != null) goto L30;
            String r13 = null;
        L31:
            if (r0 == null) goto L34;
            r11 = r0.optBoolean("is_transient", false);     // Catch: JSONException -> L58
        L34:
            String r8 = r7;
            boolean r14 = r11;
            int r9 = r12;
            r11 = true;
            r12 = r4;
        L45:
            String r15 = r1;
        L46:
            if (r11 == false) goto L50;
            return new FacebookRequestError(r5, r12, r9, r15, r8, r13, r10, (JSONObject) r6, r20, r21, r22, null, r14, null);
        L30:
            r13 = r0.optString("error_user_title", null);     // Catch: JSONException -> L58
            goto L31
        L27:
            r10 = r0.optString("error_user_msg", null);     // Catch: JSONException -> L58
            goto L28
        L21:
            r4 = r0.optInt("code", -1);     // Catch: JSONException -> L58
            goto L22
        L18:
            r7 = r0.optString(CrashHianalyticsData.MESSAGE, null);     // Catch: JSONException -> L58
            goto L19
        L15:
            r1 = r0.optString("type", null);     // Catch: JSONException -> L58
            goto L16
        L37:
            if (((JSONObject) r6).has("error_code") == false) goto L39;
        L44:
            r1 = ((JSONObject) r6).optString("error_reason", null);     // Catch: JSONException -> L58
            String r16 = ((JSONObject) r6).optString("error_msg", null);     // Catch: JSONException -> L58
            int r2 = ((JSONObject) r6).optInt("error_code", -1);     // Catch: JSONException -> L58
            r9 = ((JSONObject) r6).optInt("error_subcode", -1);     // Catch: JSONException -> L58
            r12 = r2;
            r8 = r16;
            r10 = null;
            r13 = null;
            r11 = true;
            r14 = false;
            goto L45
        L39:
            if (((JSONObject) r6).has("error_msg") == true) goto L44;
            if (((JSONObject) r6).has("error_reason") == true) goto L44;
            r15 = null;
            r8 = null;
            r10 = null;
            r13 = null;
            r9 = -1;
            r14 = false;
        L50:
            if (c().a(r5) == true) goto L57;
            int r17 = -1;
            int r18 = -1;
            String r19 = null;
            String r23 = null;
            String r110 = null;
            String r111 = null;
            if (r20.has("body") == false) goto L54;
            JSONObject r112 = (JSONObject) z0.P(r20, "body", "FACEBOOK_NON_JSON_RESULT");     // Catch: JSONException -> L58
        L56:
            return new FacebookRequestError(r5, r17, r18, r19, r23, r110, r111, r112, r20, r21, r22, null, false, null);
        L54:
            r112 = null;
        L57:
            return null;
        }

        @JvmStatic
        @NotNull
        public final synchronized com.facebook.internal.m b() {
            monitor-enter(this);
            FetchedAppSettingsManager r0 = FetchedAppSettingsManager.a;     // Catch: Throwable -> L11
            com.facebook.internal.t r1 = FetchedAppSettingsManager.f(w.m());     // Catch: Throwable -> L11
            if (r1 != null) goto L8;
            com.facebook.internal.m r2 = com.facebook.internal.m.g.b();     // Catch: Throwable -> L11
            monitor-exit(this);
            return r2;
        L8:
            com.facebook.internal.m r3 = r1.e();     // Catch: Throwable -> L11
            monitor-exit(this);
            return r3;
        L11:
            th = move-exception;
            throw th;
        }

        @NotNull
        public final c c() {
            return FacebookRequestError.access$getHTTP_RANGE_SUCCESS$cp();
        }
    }

    @Metadata
    public static final class c {
        private final int a;
        private final int b;

        public c(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public final boolean a(int r4) {
            int r0 = this.a;
            if (r4 > this.b) goto L7;
            if (r0 > r4) goto L8;
            return true;
        L8:
            return false;
        L7:
            return false;
        }
    }

    static {
        Companion = new b(null);
        HTTP_RANGE_SUCCESS = new c(CrashConfig.DEFAULT_MAX_NO_OF_LINES, 299);
        CREATOR = new a();
    }

    private FacebookRequestError(int r1, int r2, int r3, String r4, String r5, String r6, String r7, JSONObject r8, JSONObject r9, Object r10, HttpURLConnection r11, FacebookException r12, boolean r13) {
        this.requestStatusCode = r1;
        this.errorCode = r2;
        this.subErrorCode = r3;
        this.errorType = r4;
        this.errorUserTitle = r6;
        this.errorUserMessage = r7;
        this.requestResultBody = r8;
        this.requestResult = r9;
        this.batchRequestResult = r10;
        this.connection = r11;
        this.errorMessage = r5;
        if (r12 == null) goto L5;
        this.exception = r12;
        boolean r14 = true;
    L6:
        if (r14 == false) goto L8;
        Category r15 = Category.OTHER;
    L9:
        this.category = r15;
        this.errorRecoveryMessage = Companion.b().d(r15);
        return;
    L8:
        r15 = Companion.b().c(r2, r3, r13);
        goto L9
    L5:
        this.exception = new FacebookServiceException(this, getErrorMessage());
        r14 = false;
        goto L6
    }

    public /* synthetic */ FacebookRequestError(int r1, int r2, int r3, String r4, String r5, String r6, String r7, JSONObject r8, JSONObject r9, Object r10, HttpURLConnection r11, FacebookException r12, boolean r13, DefaultConstructorMarker r14) {
        this(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public FacebookRequestError(int r15, @Nullable String r16, @Nullable String r17) {
        this(-1, r15, -1, r16, r17, null, null, null, null, null, null, null, false);
    }

    private FacebookRequestError(Parcel r15) {
        this(r15.readInt(), r15.readInt(), r15.readInt(), r15.readString(), r15.readString(), r15.readString(), r15.readString(), null, null, null, null, null, false);
    }

    public /* synthetic */ FacebookRequestError(Parcel r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @VisibleForTesting
    public FacebookRequestError(@Nullable HttpURLConnection r17, @Nullable Exception r18) {
        if ((r18 instanceof FacebookException) == false) goto L5;
        FacebookException r14 = (FacebookException) r18;
    L6:
        this(-1, -1, -1, null, null, null, null, null, null, null, r17, r14, false);
        return;
    L5:
        r14 = new FacebookException(r18);
        goto L6
    }

    public static final /* synthetic */ c access$getHTTP_RANGE_SUCCESS$cp() {
        return HTTP_RANGE_SUCCESS;
    }

    @JvmStatic
    @Nullable
    public static final FacebookRequestError checkResponseAndCreateError(@NotNull JSONObject r1, @Nullable Object r2, @Nullable HttpURLConnection r3) {
        return Companion.a(r1, r2, r3);
    }

    @JvmStatic
    @NotNull
    public static final synchronized com.facebook.internal.m getErrorClassification() {
        monitor-enter(FacebookRequestError.class);
        com.facebook.internal.m r1 = Companion.b();     // Catch: Throwable -> L7
        monitor-exit(FacebookRequestError.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Object getBatchRequestResult() {
        return this.batchRequestResult;
    }

    @NotNull
    public final Category getCategory() {
        return this.category;
    }

    @Nullable
    public final HttpURLConnection getConnection() {
        return this.connection;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final String getErrorMessage() {
        String r0 = this.errorMessage;
        if (r0 != null) goto L9;
        FacebookException r1 = this.exception;
        if (r1 != null) goto L8;
        return null;
    L8:
        return r1.getLocalizedMessage();
    L9:
        return r0;
    }

    @Nullable
    public final String getErrorRecoveryMessage() {
        return this.errorRecoveryMessage;
    }

    @Nullable
    public final String getErrorType() {
        return this.errorType;
    }

    @Nullable
    public final String getErrorUserMessage() {
        return this.errorUserMessage;
    }

    @Nullable
    public final String getErrorUserTitle() {
        return this.errorUserTitle;
    }

    @Nullable
    public final FacebookException getException() {
        return this.exception;
    }

    @Nullable
    public final JSONObject getRequestResult() {
        return this.requestResult;
    }

    @Nullable
    public final JSONObject getRequestResultBody() {
        return this.requestResultBody;
    }

    public final int getRequestStatusCode() {
        return this.requestStatusCode;
    }

    public final int getSubErrorCode() {
        return this.subErrorCode;
    }

    @NotNull
    public String toString() {
        String r0 = "{HttpStatus: " + this.requestStatusCode + ", errorCode: " + this.errorCode + ", subErrorCode: " + this.subErrorCode + ", errorType: " + this.errorType + ", errorMessage: " + getErrorMessage() + "}";
        Intrinsics.checkNotNullExpressionValue(r0, "StringBuilder(\"{HttpStatus: \")\n        .append(requestStatusCode)\n        .append(\", errorCode: \")\n        .append(errorCode)\n        .append(\", subErrorCode: \")\n        .append(subErrorCode)\n        .append(\", errorType: \")\n        .append(errorType)\n        .append(\", errorMessage: \")\n        .append(errorMessage)\n        .append(\"}\")\n        .toString()");
        return r0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "out");
        r1.writeInt(this.requestStatusCode);
        r1.writeInt(this.errorCode);
        r1.writeInt(this.subErrorCode);
        r1.writeString(this.errorType);
        r1.writeString(getErrorMessage());
        r1.writeString(this.errorUserTitle);
        r1.writeString(this.errorUserMessage);
    }
}
