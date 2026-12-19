package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookException;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.a1;
import com.facebook.internal.z0;
import com.live.party.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public class LoginClient implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<LoginClient> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private a backgroundProcessingListener;
    private boolean checkedInternetPermission;
    private int currentHandler;

    @Nullable
    private Map<String, String> extraData;

    @Nullable
    private Fragment fragment;

    @Nullable
    private LoginMethodHandler[] handlersToTry;

    @Nullable
    private Map<String, String> loggingExtras;

    @Nullable
    private p loginLogger;
    private int numActivitiesReturned;
    private int numTotalIntentsFired;

    @Nullable
    private d onCompletedListener;

    @Nullable
    private Request pendingRequest;

    @Metadata
    public static final class Request implements Parcelable {

        @JvmField
        @NotNull
        public static final Parcelable.Creator<Request> CREATOR = null;

        @NotNull
        public static final b Companion = null;

        @NotNull
        private final String applicationId;

        @NotNull
        private String authId;

        @NotNull
        private String authType;

        @Nullable
        private final String codeChallenge;

        @Nullable
        private final CodeChallengeMethod codeChallengeMethod;

        @Nullable
        private final String codeVerifier;

        @NotNull
        private final DefaultAudience defaultAudience;

        @Nullable
        private String deviceAuthTargetUserId;

        @Nullable
        private String deviceRedirectUriString;
        private boolean isFamilyLogin;
        private boolean isRerequest;

        @NotNull
        private final LoginBehavior loginBehavior;

        @NotNull
        private final LoginTargetApp loginTargetApp;

        @Nullable
        private String messengerPageId;

        @NotNull
        private final String nonce;

        @NotNull
        private Set<String> permissions;
        private boolean resetMessengerState;
        private boolean shouldSkipAccountDeduplication;

        @Metadata
        public static final class a implements Parcelable.Creator<Request> {
            a() {
            }

            @NotNull
            public Request a(@NotNull Parcel r3) {
                Intrinsics.checkNotNullParameter(r3, "source");
                return new Request(r3, null);
            }

            @NotNull
            public Request[] b(int r1) {
                return new Request[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Request createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Request[] newArray(int r1) {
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
        }

        static {
            Companion = new b(null);
            CREATOR = new a();
        }

        private Request(Parcel r5) {
            a1 r0 = a1.a;
            this.loginBehavior = LoginBehavior.valueOf(a1.n(r5.readString(), "loginBehavior"));
            ArrayList r1 = new ArrayList();
            r5.readStringList(r1);
            this.permissions = new HashSet(r1);
            String r2 = r5.readString();
            if (r2 == null) goto L5;
            DefaultAudience r3 = DefaultAudience.valueOf(r2);
        L6:
            this.defaultAudience = r3;
            this.applicationId = a1.n(r5.readString(), "applicationId");
            this.authId = a1.n(r5.readString(), "authId");
            boolean r4 = true;
            if (r5.readByte() == 0) goto L9;
            boolean r6 = true;
        L10:
            this.isRerequest = r6;
            this.deviceRedirectUriString = r5.readString();
            this.authType = a1.n(r5.readString(), "authType");
            this.deviceAuthTargetUserId = r5.readString();
            this.messengerPageId = r5.readString();
            if (r5.readByte() == 0) goto L13;
            boolean r7 = true;
        L14:
            this.resetMessengerState = r7;
            String r8 = r5.readString();
            if (r8 == null) goto L17;
            LoginTargetApp r9 = LoginTargetApp.valueOf(r8);
        L18:
            this.loginTargetApp = r9;
            if (r5.readByte() == 0) goto L21;
            boolean r10 = true;
        L22:
            this.isFamilyLogin = r10;
            if (r5.readByte() != 0) goto L26;
            r4 = false;
        L26:
            this.shouldSkipAccountDeduplication = r4;
            this.nonce = a1.n(r5.readString(), "nonce");
            this.codeVerifier = r5.readString();
            this.codeChallenge = r5.readString();
            String r11 = r5.readString();
            if (r11 != null) goto L29;
            CodeChallengeMethod r12 = null;
        L30:
            this.codeChallengeMethod = r12;
            return;
        L29:
            r12 = CodeChallengeMethod.valueOf(r11);
            goto L30
        L21:
            r10 = false;
            goto L22
        L17:
            r9 = LoginTargetApp.FACEBOOK;
            goto L18
        L13:
            r7 = false;
            goto L14
        L9:
            r6 = false;
            goto L10
        L5:
            r3 = DefaultAudience.NONE;
            goto L6
        }

        public /* synthetic */ Request(Parcel r1, DefaultConstructorMarker r2) {
            this(r1);
        }

        @JvmOverloads
        public Request(@NotNull LoginBehavior r16, @Nullable Set<String> r17, @NotNull DefaultAudience r18, @NotNull String r19, @NotNull String r20, @NotNull String r21) {
            Intrinsics.checkNotNullParameter(r16, "loginBehavior");
            Intrinsics.checkNotNullParameter(r18, "defaultAudience");
            Intrinsics.checkNotNullParameter(r19, "authType");
            Intrinsics.checkNotNullParameter(r20, "applicationId");
            Intrinsics.checkNotNullParameter(r21, "authId");
            this(r16, r17, r18, r19, r20, r21, null, null, null, null, null, 1984, null);
        }

        @JvmOverloads
        public Request(@NotNull LoginBehavior r16, @Nullable Set<String> r17, @NotNull DefaultAudience r18, @NotNull String r19, @NotNull String r20, @NotNull String r21, @Nullable LoginTargetApp r22) {
            Intrinsics.checkNotNullParameter(r16, "loginBehavior");
            Intrinsics.checkNotNullParameter(r18, "defaultAudience");
            Intrinsics.checkNotNullParameter(r19, "authType");
            Intrinsics.checkNotNullParameter(r20, "applicationId");
            Intrinsics.checkNotNullParameter(r21, "authId");
            this(r16, r17, r18, r19, r20, r21, r22, null, null, null, null, 1920, null);
        }

        @JvmOverloads
        public Request(@NotNull LoginBehavior r16, @Nullable Set<String> r17, @NotNull DefaultAudience r18, @NotNull String r19, @NotNull String r20, @NotNull String r21, @Nullable LoginTargetApp r22, @Nullable String r23) {
            Intrinsics.checkNotNullParameter(r16, "loginBehavior");
            Intrinsics.checkNotNullParameter(r18, "defaultAudience");
            Intrinsics.checkNotNullParameter(r19, "authType");
            Intrinsics.checkNotNullParameter(r20, "applicationId");
            Intrinsics.checkNotNullParameter(r21, "authId");
            this(r16, r17, r18, r19, r20, r21, r22, r23, null, null, null, 1792, null);
        }

        @JvmOverloads
        public Request(@NotNull LoginBehavior r16, @Nullable Set<String> r17, @NotNull DefaultAudience r18, @NotNull String r19, @NotNull String r20, @NotNull String r21, @Nullable LoginTargetApp r22, @Nullable String r23, @Nullable String r24) {
            Intrinsics.checkNotNullParameter(r16, "loginBehavior");
            Intrinsics.checkNotNullParameter(r18, "defaultAudience");
            Intrinsics.checkNotNullParameter(r19, "authType");
            Intrinsics.checkNotNullParameter(r20, "applicationId");
            Intrinsics.checkNotNullParameter(r21, "authId");
            this(r16, r17, r18, r19, r20, r21, r22, r23, r24, null, null, 1536, null);
        }

        @JvmOverloads
        public Request(@NotNull LoginBehavior r16, @Nullable Set<String> r17, @NotNull DefaultAudience r18, @NotNull String r19, @NotNull String r20, @NotNull String r21, @Nullable LoginTargetApp r22, @Nullable String r23, @Nullable String r24, @Nullable String r25) {
            Intrinsics.checkNotNullParameter(r16, "loginBehavior");
            Intrinsics.checkNotNullParameter(r18, "defaultAudience");
            Intrinsics.checkNotNullParameter(r19, "authType");
            Intrinsics.checkNotNullParameter(r20, "applicationId");
            Intrinsics.checkNotNullParameter(r21, "authId");
            this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, null, Segment.SHARE_MINIMUM, null);
        }

        @JvmOverloads
        public Request(@NotNull LoginBehavior r2, @Nullable Set<String> r3, @NotNull DefaultAudience r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @Nullable LoginTargetApp r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, @Nullable CodeChallengeMethod r12) {
            Intrinsics.checkNotNullParameter(r2, "loginBehavior");
            Intrinsics.checkNotNullParameter(r4, "defaultAudience");
            Intrinsics.checkNotNullParameter(r5, "authType");
            Intrinsics.checkNotNullParameter(r6, "applicationId");
            Intrinsics.checkNotNullParameter(r7, "authId");
            this.loginBehavior = r2;
            if (r3 != null) goto L5;
            r3 = new HashSet();
        L5:
            this.permissions = r3;
            this.defaultAudience = r4;
            this.authType = r5;
            this.applicationId = r6;
            this.authId = r7;
            if (r8 != null) goto L8;
            r8 = LoginTargetApp.FACEBOOK;
        L8:
            this.loginTargetApp = r8;
            if (r9 != null) goto L11;
        L17:
            String r13 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(r13, "randomUUID().toString()");
            this.nonce = r13;
        L18:
            this.codeVerifier = r10;
            this.codeChallenge = r11;
            this.codeChallengeMethod = r12;
            return;
        L11:
            if (r9.length() != 0) goto L13;
            boolean r14 = true;
        L14:
            if (r14 == true) goto L17;
            this.nonce = r9;
            goto L18
        L13:
            r14 = false;
            goto L14
        }

        public /* synthetic */ Request(LoginBehavior r15, Set r16, DefaultAudience r17, String r18, String r19, String r20, LoginTargetApp r21, String r22, String r23, String r24, CodeChallengeMethod r25, int r26, DefaultConstructorMarker r27) {
            if ((r26 & 64) == 0) goto L5;
            LoginTargetApp r9 = LoginTargetApp.FACEBOOK;
        L7:
            if ((r26 & TJ.FLAG_FORCESSE3) == 0) goto L9;
            String r10 = null;
        L11:
            if ((r26 & 256) == 0) goto L13;
            String r11 = null;
        L15:
            if ((r26 & 512) == 0) goto L17;
            String r12 = null;
        L19:
            if ((r26 & Segment.SHARE_MINIMUM) == 0) goto L21;
            CodeChallengeMethod r13 = null;
        L22:
            this(r15, r16, r17, r18, r19, r20, r9, r10, r11, r12, r13);
            return;
        L21:
            r13 = r25;
            goto L22
        L17:
            r12 = r24;
            goto L19
        L13:
            r11 = r23;
            goto L15
        L9:
            r10 = r22;
            goto L11
        L5:
            r9 = r21;
            goto L7
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @NotNull
        public final String getApplicationId() {
            return this.applicationId;
        }

        @NotNull
        public final String getAuthId() {
            return this.authId;
        }

        @NotNull
        public final String getAuthType() {
            return this.authType;
        }

        @Nullable
        public final String getCodeChallenge() {
            return this.codeChallenge;
        }

        @Nullable
        public final CodeChallengeMethod getCodeChallengeMethod() {
            return this.codeChallengeMethod;
        }

        @Nullable
        public final String getCodeVerifier() {
            return this.codeVerifier;
        }

        @NotNull
        public final DefaultAudience getDefaultAudience() {
            return this.defaultAudience;
        }

        @Nullable
        public final String getDeviceAuthTargetUserId() {
            return this.deviceAuthTargetUserId;
        }

        @Nullable
        public final String getDeviceRedirectUriString() {
            return this.deviceRedirectUriString;
        }

        @NotNull
        public final LoginBehavior getLoginBehavior() {
            return this.loginBehavior;
        }

        @NotNull
        public final LoginTargetApp getLoginTargetApp() {
            return this.loginTargetApp;
        }

        @Nullable
        public final String getMessengerPageId() {
            return this.messengerPageId;
        }

        @NotNull
        public final String getNonce() {
            return this.nonce;
        }

        @NotNull
        public final Set<String> getPermissions() {
            return this.permissions;
        }

        public final boolean getResetMessengerState() {
            return this.resetMessengerState;
        }

        public final boolean hasPublishPermission() {
            Iterator<String> r0 = this.permissions.iterator();
        L4:
            if (r0.hasNext() == false) goto L9;
            String r1 = r0.next();
            if (s.j.e(r1) == false) goto L4;
            return true;
        L9:
            return false;
        }

        public final boolean isFamilyLogin() {
            return this.isFamilyLogin;
        }

        public final boolean isInstagramLogin() {
            if (this.loginTargetApp != LoginTargetApp.INSTAGRAM) goto L5;
            return true;
        L5:
            return false;
        }

        public final boolean isRerequest() {
            return this.isRerequest;
        }

        public final void setAuthId(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.authId = r2;
        }

        public final void setAuthType(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.authType = r2;
        }

        public final void setDeviceAuthTargetUserId(@Nullable String r1) {
            this.deviceAuthTargetUserId = r1;
        }

        public final void setDeviceRedirectUriString(@Nullable String r1) {
            this.deviceRedirectUriString = r1;
        }

        public final void setFamilyLogin(boolean r1) {
            this.isFamilyLogin = r1;
        }

        public final void setMessengerPageId(@Nullable String r1) {
            this.messengerPageId = r1;
        }

        public final void setPermissions(@NotNull Set<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.permissions = r2;
        }

        public final void setRerequest(boolean r1) {
            this.isRerequest = r1;
        }

        public final void setResetMessengerState(boolean r1) {
            this.resetMessengerState = r1;
        }

        public final void setShouldSkipAccountDeduplication(boolean r1) {
            this.shouldSkipAccountDeduplication = r1;
        }

        public final boolean shouldSkipAccountDeduplication() {
            return this.shouldSkipAccountDeduplication;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "dest");
            r2.writeString(this.loginBehavior.name());
            r2.writeStringList(new ArrayList(this.permissions));
            r2.writeString(this.defaultAudience.name());
            r2.writeString(this.applicationId);
            r2.writeString(this.authId);
            r2.writeByte(this.isRerequest ? 1 : 0);
            r2.writeString(this.deviceRedirectUriString);
            r2.writeString(this.authType);
            r2.writeString(this.deviceAuthTargetUserId);
            r2.writeString(this.messengerPageId);
            r2.writeByte(this.resetMessengerState ? 1 : 0);
            r2.writeString(this.loginTargetApp.name());
            r2.writeByte(this.isFamilyLogin ? 1 : 0);
            r2.writeByte(this.shouldSkipAccountDeduplication ? 1 : 0);
            r2.writeString(this.nonce);
            r2.writeString(this.codeVerifier);
            r2.writeString(this.codeChallenge);
            CodeChallengeMethod r4 = this.codeChallengeMethod;
            if (r4 != null) goto L5;
            String r5 = null;
        L6:
            r2.writeString(r5);
            return;
        L5:
            r5 = r4.name();
            goto L6
        }
    }

    @Metadata
    public static final class Result implements Parcelable {

        @JvmField
        @NotNull
        public static final Parcelable.Creator<Result> CREATOR = null;

        @NotNull
        public static final b Companion = null;

        @JvmField
        @Nullable
        public final AuthenticationToken authenticationToken;

        @JvmField
        @NotNull
        public final Code code;

        @JvmField
        @Nullable
        public final String errorCode;

        @JvmField
        @Nullable
        public final String errorMessage;

        @JvmField
        @Nullable
        public Map<String, String> extraData;

        @JvmField
        @Nullable
        public Map<String, String> loggingExtras;

        @JvmField
        @Nullable
        public final Request request;

        @JvmField
        @Nullable
        public final AccessToken token;

        @Metadata
        public static final enum Code extends Enum<Code> {
            private static final /* synthetic */ Code[] $VALUES = null;
            public static final Code CANCEL = null;
            public static final Code ERROR = null;
            public static final Code SUCCESS = null;

            @NotNull
            private final String loggingValue;

            private static final /* synthetic */ Code[] $values() {
                return new Code[]{SUCCESS, CANCEL, ERROR};
            }

            static {
                SUCCESS = new Code("SUCCESS", 0, "success");
                CANCEL = new Code("CANCEL", 1, "cancel");
                ERROR = new Code("ERROR", 2, "error");
                $VALUES = $values();
            }

            private Code(String r1, int r2, String r3) {
                super(r1, r2);
                this.loggingValue = r3;
            }

            public static Code valueOf(String r1) {
                Intrinsics.checkNotNullParameter(r1, "value");
                return (Code) Enum.valueOf(Code.class, r1);
            }

            public static Code[] values() {
                Code[] r0 = $VALUES;
                return (Code[]) Arrays.copyOf(r0, r0.length);
            }

            @NotNull
            public final String getLoggingValue() {
                return this.loggingValue;
            }
        }

        @Metadata
        public static final class a implements Parcelable.Creator<Result> {
            a() {
            }

            @NotNull
            public Result a(@NotNull Parcel r3) {
                Intrinsics.checkNotNullParameter(r3, "source");
                return new Result(r3, null);
            }

            @NotNull
            public Result[] b(int r1) {
                return new Result[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Result createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Result[] newArray(int r1) {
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

            public static /* synthetic */ Result e(b r0, Request r1, String r2, String r3, String r4, int r5, Object r6) {
                if ((r5 & 8) == 0) goto L6;
                r4 = null;
            L6:
                return r0.d(r1, r2, r3, r4);
            }

            @JvmStatic
            @NotNull
            public final Result a(@Nullable Request r8, @Nullable String r9) {
                return new Result(r8, Code.CANCEL, null, r9, null);
            }

            @JvmStatic
            @NotNull
            public final Result b(@Nullable Request r9, @Nullable AccessToken r10, @Nullable AuthenticationToken r11) {
                return new Result(r9, Code.SUCCESS, r10, r11, null, null);
            }

            @JvmStatic
            @JvmOverloads
            @NotNull
            public final Result c(@Nullable Request r8, @Nullable String r9, @Nullable String r10) {
                return e(this, r8, r9, r10, null, 8, null);
            }

            @JvmStatic
            @JvmOverloads
            @NotNull
            public final Result d(@Nullable Request r8, @Nullable String r9, @Nullable String r10, @Nullable String r11) {
                ArrayList r0 = new ArrayList();
                if (r9 == null) goto L5;
                r0.add(r9);
            L5:
                if (r10 == null) goto L7;
                r0.add(r10);
            L7:
                String r5 = TextUtils.join(": ", r0);
                return new Result(r8, Code.ERROR, null, r5, r11);
            }

            @JvmStatic
            @NotNull
            public final Result f(@Nullable Request r8, @NotNull AccessToken r9) {
                Intrinsics.checkNotNullParameter(r9, "token");
                return new Result(r8, Code.SUCCESS, r9, null, null);
            }
        }

        static {
            Companion = new b(null);
            CREATOR = new a();
        }

        private Result(Parcel r2) {
            String r0 = r2.readString();
            if (r0 != null) goto L5;
            r0 = "error";
        L5:
            this.code = Code.valueOf(r0);
            this.token = (AccessToken) r2.readParcelable(AccessToken.class.getClassLoader());
            this.authenticationToken = (AuthenticationToken) r2.readParcelable(AuthenticationToken.class.getClassLoader());
            this.errorMessage = r2.readString();
            this.errorCode = r2.readString();
            this.request = (Request) r2.readParcelable(Request.class.getClassLoader());
            this.loggingExtras = z0.u0(r2);
            this.extraData = z0.u0(r2);
        }

        public /* synthetic */ Result(Parcel r1, DefaultConstructorMarker r2) {
            this(r1);
        }

        public Result(@Nullable Request r2, @NotNull Code r3, @Nullable AccessToken r4, @Nullable AuthenticationToken r5, @Nullable String r6, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r3, "code");
            this.request = r2;
            this.token = r4;
            this.authenticationToken = r5;
            this.errorMessage = r6;
            this.code = r3;
            this.errorCode = r7;
        }

        public Result(@Nullable Request r9, @NotNull Code r10, @Nullable AccessToken r11, @Nullable String r12, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "code");
            this(r9, r10, r11, null, r12, r13);
        }

        @JvmStatic
        @NotNull
        public static final Result createCancelResult(@Nullable Request r1, @Nullable String r2) {
            return Companion.a(r1, r2);
        }

        @JvmStatic
        @NotNull
        public static final Result createCompositeTokenResult(@Nullable Request r1, @Nullable AccessToken r2, @Nullable AuthenticationToken r3) {
            return Companion.b(r1, r2, r3);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public static final Result createErrorResult(@Nullable Request r1, @Nullable String r2, @Nullable String r3) {
            return Companion.c(r1, r2, r3);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public static final Result createErrorResult(@Nullable Request r1, @Nullable String r2, @Nullable String r3, @Nullable String r4) {
            return Companion.d(r1, r2, r3, r4);
        }

        @JvmStatic
        @NotNull
        public static final Result createTokenResult(@Nullable Request r1, @NotNull AccessToken r2) {
            return Companion.f(r1, r2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "dest");
            r2.writeString(this.code.name());
            r2.writeParcelable(this.token, r3);
            r2.writeParcelable(this.authenticationToken, r3);
            r2.writeString(this.errorMessage);
            r2.writeString(this.errorCode);
            r2.writeParcelable(this.request, r3);
            z0 r4 = z0.a;
            z0.J0(r2, this.loggingExtras);
            z0.J0(r2, this.extraData);
        }
    }

    @Metadata
    public interface a {
        void a();

        void b();
    }

    @Metadata
    public static final class b implements Parcelable.Creator<LoginClient> {
        b() {
        }

        @NotNull
        public LoginClient a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new LoginClient(r2);
        }

        @NotNull
        public LoginClient[] b(int r1) {
            return new LoginClient[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ LoginClient createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ LoginClient[] newArray(int r1) {
            return b(r1);
        }
    }

    @Metadata
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String a() {
            JSONObject r0 = new JSONObject();
            r0.put("init", System.currentTimeMillis());     // Catch: JSONException -> L6
        L4:
            String r1 = r0.toString();
            Intrinsics.checkNotNullExpressionValue(r1, "e2e.toString()");
            return r1;
        }

        @JvmStatic
        public final int b() {
            return CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode();
        }
    }

    @Metadata
    public interface d {
        void a(@NotNull Result r1);
    }

    static {
        Companion = new c(null);
        CREATOR = new b();
    }

    public LoginClient(@NotNull Parcel r9) {
        Intrinsics.checkNotNullParameter(r9, "source");
        this.currentHandler = -1;
        Parcelable[] r0 = r9.readParcelableArray(LoginMethodHandler.class.getClassLoader());
        if (r0 != null) goto L5;
        r0 = new Parcelable[0];
    L5:
        ArrayList r2 = new ArrayList();
        int r3 = r0.length;
        int r4 = 0;
    L6:
        Map<String, String> r5 = null;
        LoginMethodHandler r6 = null;
        if (r4 >= r3) goto L17;
        Parcelable r7 = r0[r4];
        if ((r7 instanceof LoginMethodHandler) == false) goto L11;
        r6 = (LoginMethodHandler) r7;
    L11:
        if (r6 == null) goto L14;
        r6.setLoginClient(this);
    L14:
        if (r6 == null) goto L16;
        r2.add(r6);
    L16:
        r4 = r4 + 1;
        goto L6
    L17:
        Object[] r1 = r2.toArray(new LoginMethodHandler[0]);
        if (r1 == null) goto L30;
        this.handlersToTry = (LoginMethodHandler[]) r1;
        this.currentHandler = r9.readInt();
        this.pendingRequest = (Request) r9.readParcelable(Request.class.getClassLoader());
        Map<String, String> r8 = z0.u0(r9);
        if (r8 != null) goto L22;
        Map<String, String> r10 = null;
    L23:
        this.loggingExtras = r10;
        Map<String, String> r11 = z0.u0(r9);
        if (r11 == null) goto L27;
        r5 = j0.A(r11);
    L27:
        this.extraData = r5;
        return;
    L22:
        r10 = j0.A(r8);
        goto L23
    L30:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public LoginClient(@NotNull Fragment r2) {
        Intrinsics.checkNotNullParameter(r2, "fragment");
        this.currentHandler = -1;
        setFragment(r2);
    }

    private final void addLoggingExtra(String r3, String r4, boolean r5) {
        Map<String, String> r0 = this.loggingExtras;
        if (r0 != null) goto L6;
        r0 = new HashMap();
    L6:
        if (this.loggingExtras != null) goto L9;
        this.loggingExtras = r0;
    L9:
        if (r0.containsKey(r3) == false) goto L12;
        if (r5 == false) goto L12;
        r4 = r0.get(r3) + ',' + r4;
    L12:
        r0.put(r3, r4);
    }

    private final void completeWithFailure() {
        complete(Result.b.e(Result.Companion, this.pendingRequest, "Login attempt failed.", null, null, 8, null));
    }

    @JvmStatic
    @NotNull
    public static final String getE2E() {
        return Companion.a();
    }

    private final p getLogger() {
        p r0 = this.loginLogger;
        if (r0 == null) goto L10;
        String r1 = r0.b();
        Request r2 = this.pendingRequest;
        if (r2 != null) goto L7;
        String r3 = null;
    L9:
        if (Intrinsics.c(r1, r3) == false) goto L10;
    L18:
        return r0;
    L7:
        r3 = r2.getApplicationId();
    L10:
        Context r4 = getActivity();
        if (r4 != null) goto L13;
        r4 = com.facebook.w.l();
    L13:
        Request r5 = this.pendingRequest;
        if (r5 != null) goto L16;
        String r6 = com.facebook.w.m();
    L17:
        r0 = new p(r4, r6);
        this.loginLogger = r0;
        goto L18
    L16:
        r6 = r5.getApplicationId();
        goto L17
    }

    @JvmStatic
    public static final int getLoginRequestCode() {
        return Companion.b();
    }

    private final void logAuthorizationMethodComplete(String r8, Result r9, Map<String, String> r10) {
        logAuthorizationMethodComplete(r8, r9.code.getLoggingValue(), r9.errorMessage, r9.errorCode, r10);
    }

    private final void logAuthorizationMethodComplete(String r11, String r12, String r13, String r14, Map<String, String> r15) {
        Request r0 = this.pendingRequest;
        String r1 = "fb_mobile_login_method_complete";
        if (r0 != null) goto L5;
        getLogger().j("fb_mobile_login_method_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", r11);
        return;
    L5:
        p r2 = getLogger();
        String r3 = r0.getAuthId();
        if (r0.isFamilyLogin() == false) goto L8;
        r1 = "foa_mobile_login_method_complete";
    L8:
        r2.c(r3, r11, r12, r13, r14, r15, r1);
    }

    private final void notifyOnCompleteListener(Result r2) {
        d r0 = this.onCompletedListener;
        if (r0 == null) goto L7;
        r0.a(r2);
        return;
    }

    public final void addExtraData(@NotNull String r3, @NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "key");
        Intrinsics.checkNotNullParameter(r4, "value");
        Map<String, String> r0 = this.extraData;
        if (r0 != null) goto L6;
        r0 = new HashMap();
    L6:
        if (this.extraData != null) goto L9;
        this.extraData = r0;
    L9:
        if (r0.containsKey(r3) == false) goto L12;
        if (r5 == false) goto L12;
        r4 = r0.get(r3) + ',' + r4;
    L12:
        r0.put(r3, r4);
    }

    public final void authorize(@Nullable Request r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.pendingRequest != null) goto L14;
        if (AccessToken.Companion.k() == true) goto L9;
    L11:
        this.pendingRequest = r2;
        this.handlersToTry = getHandlersToTry(r2);
        tryNextHandler();
        return;
    L9:
        if (checkInternetPermission() == true) goto L11;
        return;
    L14:
        throw new FacebookException("Attempted to authorize while a request is pending.");
    }

    public final void cancelCurrentHandler() {
        LoginMethodHandler r0 = getCurrentHandler();
        if (r0 == null) goto L7;
        r0.cancel();
        return;
    }

    public final boolean checkInternetPermission() {
        if (this.checkedInternetPermission == false) goto L6;
        return true;
    L6:
        if (checkPermission("android.permission.INTERNET") == 0) goto L16;
        FragmentActivity r0 = getActivity();
        String r1 = null;
        if (r0 != null) goto L10;
        String r5 = null;
    L11:
        if (r0 == null) goto L14;
        r1 = r0.getString(R.string.com_facebook_internet_permission_error_message);
    L14:
        complete(Result.b.e(Result.Companion, this.pendingRequest, r5, r1, null, 8, null));
        return false;
    L10:
        r5 = r0.getString(R.string.com_facebook_internet_permission_error_title);
        goto L11
    L16:
        this.checkedInternetPermission = true;
        return true;
    }

    public final int checkPermission(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "permission");
        FragmentActivity r0 = getActivity();
        if (r0 != null) goto L6;
        return -1;
    L6:
        return r0.checkCallingOrSelfPermission(r2);
    }

    public final void complete(@NotNull Result r3) {
        Intrinsics.checkNotNullParameter(r3, "outcome");
        LoginMethodHandler r0 = getCurrentHandler();
        if (r0 == null) goto L5;
        logAuthorizationMethodComplete(r0.getNameForLogging(), r3, r0.getMethodLoggingExtras());
    L5:
        Map<String, String> r1 = this.loggingExtras;
        if (r1 == null) goto L8;
        r3.loggingExtras = r1;
    L8:
        Map<String, String> r2 = this.extraData;
        if (r2 == null) goto L11;
        r3.extraData = r2;
    L11:
        this.handlersToTry = null;
        this.currentHandler = -1;
        this.pendingRequest = null;
        this.loggingExtras = null;
        this.numActivitiesReturned = 0;
        this.numTotalIntentsFired = 0;
        notifyOnCompleteListener(r3);
    }

    public final void completeAndValidate(@NotNull Result r2) {
        Intrinsics.checkNotNullParameter(r2, "outcome");
        if (r2.token != null) goto L5;
    L7:
        complete(r2);
        return;
    L5:
        if (AccessToken.Companion.k() == false) goto L7;
        validateSameFbidAndFinish(r2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final FragmentActivity getActivity() {
        Fragment r0 = this.fragment;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.getActivity();
    }

    @Nullable
    public final a getBackgroundProcessingListener() {
        return this.backgroundProcessingListener;
    }

    public final boolean getCheckedInternetPermission() {
        return this.checkedInternetPermission;
    }

    @Nullable
    public final LoginMethodHandler getCurrentHandler() {
        int r0 = this.currentHandler;
        if (r0 < 0) goto L9;
        LoginMethodHandler[] r2 = this.handlersToTry;
        if (r2 != null) goto L8;
        return null;
    L8:
        return r2[r0];
    L9:
        return null;
    }

    @Nullable
    public final Map<String, String> getExtraData() {
        return this.extraData;
    }

    @Nullable
    public final Fragment getFragment() {
        return this.fragment;
    }

    @Nullable
    public final LoginMethodHandler[] getHandlersToTry() {
        return this.handlersToTry;
    }

    @Nullable
    public LoginMethodHandler[] getHandlersToTry(@NotNull Request r4) {
        Intrinsics.checkNotNullParameter(r4, "request");
        ArrayList r0 = new ArrayList();
        LoginBehavior r1 = r4.getLoginBehavior();
        if (r4.isInstagramLogin() == false) goto L11;
        if (com.facebook.w.s == true) goto L19;
        if (r1.allowsInstagramAppAuth() == false) goto L19;
        NativeAppLoginMethodHandler r2 = new InstagramAppLoginMethodHandler(this);
    L9:
        r0.add(r2);
    L19:
        if (r1.allowsCustomTabAuth() == false) goto L22;
        r0.add(new CustomTabLoginMethodHandler(this));
    L22:
        if (r1.allowsWebViewAuth() == false) goto L25;
        r0.add(new WebViewLoginMethodHandler(this));
    L25:
        if (r4.isInstagramLogin() == false) goto L27;
    L29:
        Object[] r5 = r0.toArray(new LoginMethodHandler[0]);
        if (r5 == null) goto L34;
        return (LoginMethodHandler[]) r5;
    L34:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    L27:
        if (r1.allowsDeviceAuth() == false) goto L29;
        r0.add(new DeviceAuthMethodHandler(this));
        goto L29
    L11:
        if (r1.allowsGetTokenAuth() == false) goto L14;
        r0.add(new GetTokenLoginMethodHandler(this));
    L14:
        if (com.facebook.w.s == true) goto L19;
        if (r1.allowsKatanaAuth() == false) goto L19;
        r2 = new KatanaProxyLoginMethodHandler(this);
        goto L9
    }

    public final boolean getInProgress() {
        if (this.pendingRequest != null) goto L5;
    L7:
        return false;
    L5:
        if (this.currentHandler < 0) goto L7;
        return true;
    }

    @Nullable
    public final Map<String, String> getLoggingExtras() {
        return this.loggingExtras;
    }

    @Nullable
    public final d getOnCompletedListener() {
        return this.onCompletedListener;
    }

    @Nullable
    public final Request getPendingRequest() {
        return this.pendingRequest;
    }

    public final void notifyBackgroundProcessingStart() {
        a r0 = this.backgroundProcessingListener;
        if (r0 == null) goto L7;
        r0.a();
        return;
    }

    public final void notifyBackgroundProcessingStop() {
        a r0 = this.backgroundProcessingListener;
        if (r0 == null) goto L7;
        r0.b();
        return;
    }

    public final boolean onActivityResult(int r5, int r6, @Nullable Intent r7) {
        this.numActivitiesReturned++;
        if (this.pendingRequest == null) goto L18;
        if (r7 != null) goto L6;
    L9:
        LoginMethodHandler r0 = getCurrentHandler();
        if (r0 == null) goto L18;
        if (r0.shouldKeepTrackOfMultipleIntents() == false) goto L17;
        if (r7 != null) goto L17;
        if (this.numActivitiesReturned < this.numTotalIntentsFired) goto L18;
    L17:
        return r0.onActivityResult(r5, r6, r7);
    L6:
        if (r7.getBooleanExtra(CustomTabMainActivity.k, false) == false) goto L9;
        tryNextHandler();
        return false;
    L18:
        return false;
    }

    public final void setBackgroundProcessingListener(@Nullable a r1) {
        this.backgroundProcessingListener = r1;
    }

    public final void setCheckedInternetPermission(boolean r1) {
        this.checkedInternetPermission = r1;
    }

    protected final void setCurrentHandlerIndex(int r1) {
        this.currentHandler = r1;
    }

    public final void setExtraData(@Nullable Map<String, String> r1) {
        this.extraData = r1;
    }

    public final void setFragment(@Nullable Fragment r2) {
        if (this.fragment != null) goto L7;
        this.fragment = r2;
        return;
    L7:
        throw new FacebookException("Can't set fragment once it is already set.");
    }

    public final void setHandlersToTry(@Nullable LoginMethodHandler[] r1) {
        this.handlersToTry = r1;
    }

    public final void setLoggingExtras(@Nullable Map<String, String> r1) {
        this.loggingExtras = r1;
    }

    public final void setOnCompletedListener(@Nullable d r1) {
        this.onCompletedListener = r1;
    }

    public final void setPendingRequest(@Nullable Request r1) {
        this.pendingRequest = r1;
    }

    public final void startOrContinueAuth(@Nullable Request r2) {
        if (getInProgress() == true) goto L6;
        authorize(r2);
        return;
    }

    public final boolean tryCurrentHandler() {
        LoginMethodHandler r0 = getCurrentHandler();
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.needsInternetPermission() == true) goto L8;
    L11:
        Request r2 = this.pendingRequest;
        if (r2 != null) goto L14;
        return false;
    L14:
        int r3 = r0.tryAuthorize(r2);
        this.numActivitiesReturned = 0;
        p r5 = getLogger();
        String r6 = r2.getAuthId();
        if (r3 <= 0) goto L21;
        String r1 = r0.getNameForLogging();
        if (r2.isFamilyLogin() == false) goto L19;
        String r4 = "foa_mobile_login_method_start";
    L20:
        r5.e(r6, r1, r4);
        this.numTotalIntentsFired = r3;
    L26:
        if (r3 <= 0) goto L29;
        return true;
    L29:
        return false;
    L19:
        r4 = "fb_mobile_login_method_start";
        goto L20
    L21:
        String r7 = r0.getNameForLogging();
        if (r2.isFamilyLogin() == false) goto L24;
        String r8 = "foa_mobile_login_method_not_tried";
    L25:
        r5.d(r6, r7, r8);
        addLoggingExtra("not_tried", r0.getNameForLogging(), true);
        goto L26
    L24:
        r8 = "fb_mobile_login_method_not_tried";
        goto L25
    L8:
        if (checkInternetPermission() == true) goto L11;
        addLoggingExtra("no_internet_permission", "1", false);
        return false;
    }

    public final void tryNextHandler() {
        LoginMethodHandler r0 = getCurrentHandler();
        if (r0 == null) goto L5;
        logAuthorizationMethodComplete(r0.getNameForLogging(), "skipped", null, null, r0.getMethodLoggingExtras());
    L5:
        LoginMethodHandler[] r1 = this.handlersToTry;
    L6:
        if (r1 == null) goto L13;
        int r2 = this.currentHandler;
        if (r2 >= (r1.length - 1)) goto L13;
        this.currentHandler = r2 + 1;
        if (tryCurrentHandler() == false) goto L6;
        return;
    L13:
        if (this.pendingRequest == null) goto L20;
        completeWithFailure();
        return;
    }

    public final void validateSameFbidAndFinish(@NotNull Result r8) {
        Intrinsics.checkNotNullParameter(r8, "pendingResult");
        if (r8.token == null) goto L16;
        AccessToken r0 = AccessToken.Companion.i();
        AccessToken r1 = r8.token;
        if (r0 != null) goto L17;
    L9:
        Result r9 = Result.b.e(Result.Companion, this.pendingRequest, "User logged in as different Facebook user.", null, null, 8, null);     // Catch: Exception -> L12
    L10:
        complete(r9);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        complete(Result.b.e(Result.Companion, this.pendingRequest, "Caught exception", e.getMessage(), null, 8, null));
        return;
    L17:
        if (Intrinsics.c(r0.getUserId(), r1.getUserId()) == false) goto L9;
        r9 = Result.Companion.b(this.pendingRequest, r8.token, r8.authenticationToken);     // Catch: Exception -> L12
        goto L10
    L16:
        throw new FacebookException("Can't validate without a token");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "dest");
        r2.writeParcelableArray(this.handlersToTry, r3);
        r2.writeInt(this.currentHandler);
        r2.writeParcelable(this.pendingRequest, r3);
        z0 r4 = z0.a;
        z0.J0(r2, this.loggingExtras);
        z0.J0(r2, this.extraData);
    }
}
