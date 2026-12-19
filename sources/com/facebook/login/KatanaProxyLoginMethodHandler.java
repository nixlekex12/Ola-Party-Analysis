package com.facebook.login;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.FragmentActivity;
import com.facebook.internal.q0;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@VisibleForTesting
public final class KatanaProxyLoginMethodHandler extends NativeAppLoginMethodHandler {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<KatanaProxyLoginMethodHandler> CREATOR = null;

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final String nameForLogging;

    @Metadata
    public static final class a implements Parcelable.Creator<KatanaProxyLoginMethodHandler> {
        a() {
        }

        @NotNull
        public KatanaProxyLoginMethodHandler a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new KatanaProxyLoginMethodHandler(r2);
        }

        @NotNull
        public KatanaProxyLoginMethodHandler[] b(int r1) {
            return new KatanaProxyLoginMethodHandler[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ KatanaProxyLoginMethodHandler createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ KatanaProxyLoginMethodHandler[] newArray(int r1) {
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

    public KatanaProxyLoginMethodHandler(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        super(r2);
        this.nameForLogging = "katana_proxy_auth";
    }

    public KatanaProxyLoginMethodHandler(@NotNull LoginClient r2) {
        Intrinsics.checkNotNullParameter(r2, "loginClient");
        super(r2);
        this.nameForLogging = "katana_proxy_auth";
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

    @Override // com.facebook.login.LoginMethodHandler
    public boolean shouldKeepTrackOfMultipleIntents() {
        return true;
    }

    @Override // com.facebook.login.NativeAppLoginMethodHandler, com.facebook.login.LoginMethodHandler
    public int tryAuthorize(@NotNull LoginClient.Request r24) {
        Intrinsics.checkNotNullParameter(r24, "request");
        LoginBehavior r1 = r24.getLoginBehavior();
        if (com.facebook.w.r == true) goto L5;
    L9:
        boolean r15 = false;
    L10:
        String r2 = LoginClient.Companion.a();
        q0 r3 = q0.a;
        FragmentActivity r6 = getLoginClient().getActivity();
        String r7 = r24.getApplicationId();
        Set<String> r8 = r24.getPermissions();
        boolean r10 = r24.isRerequest();
        boolean r11 = r24.hasPublishPermission();
        DefaultAudience r4 = r24.getDefaultAudience();
        if (r4 != null) goto L13;
        r4 = DefaultAudience.NONE;
    L13:
        DefaultAudience r12 = r4;
        String r13 = getClientState(r24.getAuthId());
        String r14 = r24.getAuthType();
        String r16 = r24.getMessengerPageId();
        boolean r17 = r24.getResetMessengerState();
        boolean r18 = r24.isFamilyLogin();
        boolean r19 = r24.shouldSkipAccountDeduplication();
        String r20 = r24.getNonce();
        String r21 = r24.getCodeChallenge();
        CodeChallengeMethod r5 = r24.getCodeChallengeMethod();
        if (r5 != null) goto L16;
        String r9 = null;
    L17:
        List<Intent> r22 = q0.o(r6, r7, r8, r2, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r9);
        addLoggingExtra("e2e", r2);
        Iterator<Intent> r23 = r22.iterator();
        int r25 = 0;
    L19:
        if (r23.hasNext() == false) goto L23;
        r25 = r25 + 1;
        if (tryIntent(r23.next(), LoginClient.Companion.b()) == false) goto L19;
        return r25;
    L23:
        return 0;
    L16:
        r9 = r5.name();
        goto L17
    L5:
        if (com.facebook.internal.e.a() == null) goto L9;
        if (r1.allowsCustomTabAuth() == false) goto L9;
        r15 = true;
        goto L10
    }
}
