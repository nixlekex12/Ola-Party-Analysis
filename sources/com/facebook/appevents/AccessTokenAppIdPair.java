package com.facebook.appevents;

import androidx.annotation.RestrictTo;
import com.facebook.AccessToken;
import com.facebook.internal.z0;
import java.io.ObjectStreamException;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class AccessTokenAppIdPair implements Serializable {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = 1;

    @Nullable
    private final String accessTokenString;

    @NotNull
    private final String applicationId;

    @Metadata
    public static final class SerializationProxyV1 implements Serializable {

        @NotNull
        public static final a Companion = null;
        private static final long serialVersionUID = -2488473066578201069L;

        @Nullable
        private final String accessTokenString;

        @NotNull
        private final String appId;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public SerializationProxyV1(@Nullable String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "appId");
            this.accessTokenString = r2;
            this.appId = r3;
        }

        private final Object readResolve() throws ObjectStreamException {
            return new AccessTokenAppIdPair(this.accessTokenString, this.appId);
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public AccessTokenAppIdPair(@NotNull AccessToken r2) {
        Intrinsics.checkNotNullParameter(r2, "accessToken");
        this(r2.getToken(), com.facebook.w.m());
    }

    public AccessTokenAppIdPair(@Nullable String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "applicationId");
        this.applicationId = r3;
        if (z0.e0(r2) == false) goto L5;
        r2 = null;
    L5:
        this.accessTokenString = r2;
    }

    private final Object writeReplace() throws ObjectStreamException {
        return new SerializationProxyV1(this.accessTokenString, this.applicationId);
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof AccessTokenAppIdPair) == true) goto L5;
        return false;
    L5:
        z0 r0 = z0.a;
        AccessTokenAppIdPair r5 = (AccessTokenAppIdPair) r4;
        if (z0.e(r5.accessTokenString, this.accessTokenString) == true) goto L8;
        return false;
    L8:
        if (z0.e(r5.applicationId, this.applicationId) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Nullable
    public final String getAccessTokenString() {
        return this.accessTokenString;
    }

    @NotNull
    public final String getApplicationId() {
        return this.applicationId;
    }

    public int hashCode() {
        String r0 = this.accessTokenString;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return r1 ^ this.applicationId.hashCode();
    L5:
        r1 = r0.hashCode();
        goto L7
    }
}
