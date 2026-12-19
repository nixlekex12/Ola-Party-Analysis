package com.applovin.impl.sdk;

import androidx.annotation.Nullable;
import com.applovin.mediation.MaxErrorCodes;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinError {
    public static final AppLovinError NO_FILL = null;
    private final int a;
    private final String b;

    static {
        NO_FILL = new AppLovinError(MaxErrorCodes.NO_FILL, "No Fill");
    }

    public AppLovinError(int r1, @Nullable String r2) {
        this.a = r1;
        this.b = r2;
    }

    protected boolean canEqual(Object r1) {
        return r1 instanceof AppLovinError;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AppLovinError) == true) goto L8;
        return false;
    L8:
        AppLovinError r6 = (AppLovinError) r5;
        if (r6.canEqual(this) == true) goto L12;
        return false;
    L12:
        if (getCode() == r6.getCode()) goto L14;
        return false;
    L14:
        String r1 = getMessage();
        String r7 = r6.getMessage();
        if (r1 != null) goto L19;
        if (r7 != null) goto L20;
    L21:
        return true;
    L20:
        return false;
    L19:
        if (r1.equals(r7) == true) goto L21;
        goto L20
    }

    public int getCode() {
        return this.a;
    }

    @Nullable
    public String getMessage() {
        return this.b;
    }

    public int hashCode() {
        int r0 = getCode() + 59;
        String r1 = getMessage();
        int r2 = r0 * 59;
        if (r1 != null) goto L5;
        int r3 = 43;
    L7:
        return r2 + r3;
    L5:
        r3 = r1.hashCode();
        goto L7
    }

    public String toString() {
        return "AppLovinError(code=" + getCode() + ", message=" + getMessage() + ")";
    }
}
