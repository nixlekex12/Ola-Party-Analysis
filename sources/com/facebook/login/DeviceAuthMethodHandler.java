package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import java.util.Collection;
import java.util.Date;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public class DeviceAuthMethodHandler extends LoginMethodHandler {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<DeviceAuthMethodHandler> CREATOR = null;

    @NotNull
    public static final b Companion = null;
    private static ScheduledThreadPoolExecutor backgroundExecutor;

    @NotNull
    private final String nameForLogging;

    @Metadata
    public static final class a implements Parcelable.Creator<DeviceAuthMethodHandler> {
        a() {
        }

        @NotNull
        public DeviceAuthMethodHandler a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new DeviceAuthMethodHandler(r2);
        }

        @NotNull
        public DeviceAuthMethodHandler[] b(int r1) {
            return new DeviceAuthMethodHandler[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ DeviceAuthMethodHandler createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ DeviceAuthMethodHandler[] newArray(int r1) {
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
        @NotNull
        public final synchronized ScheduledThreadPoolExecutor a() {
            monitor-enter(this);
        L12:
            th = move-exception;
            throw th;
        L4:
            if (DeviceAuthMethodHandler.access$getBackgroundExecutor$cp() != null) goto L6;
            DeviceAuthMethodHandler.access$setBackgroundExecutor$cp(new com.yy.base.taskexecutor.hook.c(1, "\u200bcom.facebook.login.DeviceAuthMethodHandler$Companion", "com.facebook.login.DeviceAuthMethodHandler$Companion#getBackgroundExecutor"));     // Catch: Throwable -> L12
        L6:
            ScheduledThreadPoolExecutor r0 = DeviceAuthMethodHandler.access$getBackgroundExecutor$cp();     // Catch: Throwable -> L12
            if (r0 == null) goto L10;
            monitor-exit(this);
            return r0;
        L10:
            Intrinsics.x("backgroundExecutor");     // Catch: Throwable -> L12
            throw null;     // Catch: Throwable -> L12
        }
    }

    static {
        Companion = new b(null);
        CREATOR = new a();
    }

    protected DeviceAuthMethodHandler(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        super(r2);
        this.nameForLogging = "device_auth";
    }

    public DeviceAuthMethodHandler(@NotNull LoginClient r2) {
        Intrinsics.checkNotNullParameter(r2, "loginClient");
        super(r2);
        this.nameForLogging = "device_auth";
    }

    public static final /* synthetic */ ScheduledThreadPoolExecutor access$getBackgroundExecutor$cp() {
        return backgroundExecutor;
    }

    public static final /* synthetic */ void access$setBackgroundExecutor$cp(ScheduledThreadPoolExecutor r0) {
        backgroundExecutor = r0;
    }

    @JvmStatic
    @NotNull
    public static final synchronized ScheduledThreadPoolExecutor getBackgroundExecutor() {
        monitor-enter(DeviceAuthMethodHandler.class);
        ScheduledThreadPoolExecutor r1 = Companion.a();     // Catch: Throwable -> L7
        monitor-exit(DeviceAuthMethodHandler.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private final void showDialog(LoginClient.Request r4) {
        FragmentActivity r0 = getLoginClient().getActivity();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isFinishing() == true) goto L10;
        DeviceAuthDialog r1 = createDeviceAuthDialog();
        r1.show(r0.getSupportFragmentManager(), "login_with_facebook");
        r1.B(r4);
        return;
    }

    @NotNull
    protected DeviceAuthDialog createDeviceAuthDialog() {
        return new DeviceAuthDialog();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    @NotNull
    public String getNameForLogging() {
        return this.nameForLogging;
    }

    public void onCancel() {
        LoginClient.Result r0 = LoginClient.Result.Companion.a(getLoginClient().getPendingRequest(), "User canceled log in.");
        getLoginClient().completeAndValidate(r0);
    }

    public void onError(@NotNull Exception r9) {
        Intrinsics.checkNotNullParameter(r9, "ex");
        LoginClient.Result r10 = LoginClient.Result.b.e(LoginClient.Result.Companion, getLoginClient().getPendingRequest(), null, r9.getMessage(), null, 8, null);
        getLoginClient().completeAndValidate(r10);
    }

    public void onSuccess(@NotNull String r16, @NotNull String r17, @NotNull String r18, @Nullable Collection<String> r19, @Nullable Collection<String> r20, @Nullable Collection<String> r21, @Nullable AccessTokenSource r22, @Nullable Date r23, @Nullable Date r24, @Nullable Date r25) {
        Intrinsics.checkNotNullParameter(r16, "accessToken");
        Intrinsics.checkNotNullParameter(r17, "applicationId");
        Intrinsics.checkNotNullParameter(r18, "userId");
        AccessToken r0 = new AccessToken(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, null, Segment.SHARE_MINIMUM, null);
        LoginClient.Result r1 = LoginClient.Result.Companion.f(getLoginClient().getPendingRequest(), r0);
        getLoginClient().completeAndValidate(r1);
    }

    @Override // com.facebook.login.LoginMethodHandler
    public int tryAuthorize(@NotNull LoginClient.Request r2) {
        Intrinsics.checkNotNullParameter(r2, "request");
        showDialog(r2);
        return 1;
    }
}
