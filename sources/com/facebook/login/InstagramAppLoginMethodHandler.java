package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.AccessTokenSource;
import com.facebook.internal.q0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class InstagramAppLoginMethodHandler extends NativeAppLoginMethodHandler {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<InstagramAppLoginMethodHandler> CREATOR = null;

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final String nameForLogging;

    @NotNull
    private final AccessTokenSource tokenSource;

    @Metadata
    public static final class a implements Parcelable.Creator<InstagramAppLoginMethodHandler> {
        a() {
        }

        @NotNull
        public InstagramAppLoginMethodHandler a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new InstagramAppLoginMethodHandler(r2);
        }

        @NotNull
        public InstagramAppLoginMethodHandler[] b(int r1) {
            return new InstagramAppLoginMethodHandler[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ InstagramAppLoginMethodHandler createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ InstagramAppLoginMethodHandler[] newArray(int r1) {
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

    public InstagramAppLoginMethodHandler(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        super(r2);
        this.nameForLogging = "instagram_login";
        this.tokenSource = AccessTokenSource.INSTAGRAM_APPLICATION_WEB;
    }

    public InstagramAppLoginMethodHandler(@NotNull LoginClient r2) {
        Intrinsics.checkNotNullParameter(r2, "loginClient");
        super(r2);
        this.nameForLogging = "instagram_login";
        this.tokenSource = AccessTokenSource.INSTAGRAM_APPLICATION_WEB;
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

    @Override // com.facebook.login.NativeAppLoginMethodHandler
    @NotNull
    public AccessTokenSource getTokenSource() {
        return this.tokenSource;
    }

    @Override // com.facebook.login.NativeAppLoginMethodHandler, com.facebook.login.LoginMethodHandler
    public int tryAuthorize(@NotNull LoginClient.Request r17) {
        Intrinsics.checkNotNullParameter(r17, "request");
        LoginClient.c r1 = LoginClient.Companion;
        String r15 = r1.a();
        q0 r3 = q0.a;
        Context r4 = getLoginClient().getActivity();
        if (r4 != null) goto L5;
        r4 = com.facebook.w.l();
    L5:
        String r5 = r17.getApplicationId();
        Set<String> r6 = r17.getPermissions();
        boolean r7 = r17.isRerequest();
        boolean r8 = r17.hasPublishPermission();
        DefaultAudience r9 = r17.getDefaultAudience();
        if (r9 != null) goto L8;
        r9 = DefaultAudience.NONE;
    L8:
        Context r2 = r4;
        Intent r10 = q0.j(r2, r5, r6, r15, r7, r8, r9, getClientState(r17.getAuthId()), r17.getAuthType(), r17.getMessengerPageId(), r17.getResetMessengerState(), r17.isFamilyLogin(), r17.shouldSkipAccountDeduplication());
        addLoggingExtra("e2e", r15);
        return tryIntent(r10, r1.b()) ? 1 : 0;
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "dest");
        super.writeToParcel(r2, r3);
    }
}
