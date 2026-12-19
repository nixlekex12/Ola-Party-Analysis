package com.google.firebase.installations;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.installations.local.PersistedInstallationEntry;
import com.google.firebase.installations.time.Clock;
import com.google.firebase.installations.time.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class Utils {
    private static final Pattern API_KEY_FORMAT = null;
    public static final long AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS = 0;
    private static Utils singleton;
    private final Clock clock;

    static {
        AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS = TimeUnit.HOURS.toSeconds(1);
        API_KEY_FORMAT = Pattern.compile("\\AA[\\w-]{38}\\z");
    }

    private Utils(Clock r1) {
        this.clock = r1;
    }

    public static Utils getInstance() {
        return getInstance(SystemClock.getInstance());
    }

    public static Utils getInstance(Clock r1) {
        if (singleton != null) goto L6;
        singleton = new Utils(r1);
    L6:
        return singleton;
    }

    static boolean isValidApiKeyFormat(@Nullable String r1) {
        return API_KEY_FORMAT.matcher(r1).matches();
    }

    static boolean isValidAppIdFormat(@Nullable String r1) {
        return r1.contains(":");
    }

    public long currentTimeInMillis() {
        return this.clock.currentTimeMillis();
    }

    public long currentTimeInSecs() {
        return TimeUnit.MILLISECONDS.toSeconds(currentTimeInMillis());
    }

    public long getRandomDelayForSyncPrevention() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean isAuthTokenExpired(@NonNull PersistedInstallationEntry r9) {
        if (TextUtils.isEmpty(r9.getAuthToken()) == false) goto L6;
        return true;
    L6:
        if ((r9.getTokenCreationEpochInSecs() + r9.getExpiresInSecs()) >= (currentTimeInSecs() + AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS)) goto L8;
        return true;
    L8:
        return false;
    }
}
