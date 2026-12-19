package com.applovin.sdk;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinUserSegment {
    private String a;

    @Deprecated
    public AppLovinUserSegment() {
    }

    public AppLovinUserSegment(String r1) {
        this.a = r1;
    }

    @Nullable
    public String getName() {
        return this.a;
    }

    @Deprecated
    public void setName(@Nullable String r4) {
        if (r4 != null) goto L4;
    L9:
        this.a = r4;
        return;
    L4:
        if (r4.length() <= 32) goto L7;
        t.h("AppLovinUserSegment", "Setting name greater than 32 characters: " + r4);
    L7:
        if (StringUtils.isAlphaNumeric(r4) == true) goto L9;
        t.h("AppLovinUserSegment", "Setting name that is not alphanumeric: " + r4);
        goto L9
    }

    @NonNull
    public String toString() {
        return "AppLovinUserSegment{name=" + getName() + '}';
    }
}
