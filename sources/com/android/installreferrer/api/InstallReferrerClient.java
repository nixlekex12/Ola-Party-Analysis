package com.android.installreferrer.api;

import android.content.Context;
import android.os.RemoteException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract class InstallReferrerClient {

    public static final class Builder {
        private final Context mContext;

        private Builder(Context r1) {
            this.mContext = r1;
        }

        /* synthetic */ Builder(Context r1, a r2) {
            this(r1);
        }

        public InstallReferrerClient build() {
            Context r0 = this.mContext;
            if (r0 == null) goto L7;
            return new InstallReferrerClientImpl(r0);
        L7:
            throw new IllegalArgumentException("Please provide a valid Context.");
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface InstallReferrerResponse {
    }

    static /* synthetic */ class a {
    }

    public InstallReferrerClient() {
    }

    public static Builder newBuilder(Context r2) {
        return new Builder(r2, null);
    }

    public abstract void endConnection();

    public abstract ReferrerDetails getInstallReferrer() throws RemoteException;

    public abstract boolean isReady();

    public abstract void startConnection(InstallReferrerStateListener r1);
}
