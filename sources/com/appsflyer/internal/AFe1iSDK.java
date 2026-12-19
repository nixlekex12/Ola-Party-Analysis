package com.appsflyer.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class AFe1iSDK extends AFa1qSDK {
    public boolean AFLogger;
    private final boolean AFVersionDeclaration;
    private final boolean getLevel;

    AFe1iSDK() {
        this(null, null, null, null, null);
    }

    public AFe1iSDK(@Nullable String r1, @Nullable String r2, @Nullable Boolean r3, @Nullable Boolean r4, @Nullable Boolean r5) {
        if (r5 == null) goto L4;
        boolean r6 = r5.booleanValue();
    L5:
        super(r1, r2, Boolean.valueOf(r6));
        boolean r7 = true;
        if (r3 == null) goto L8;
        boolean r8 = r3.booleanValue();
    L9:
        this.AFVersionDeclaration = r8;
        if (r4 == null) goto L12;
        r7 = r4.booleanValue();
    L12:
        this.getLevel = r7;
        return;
    L8:
        r8 = true;
        goto L9
    L4:
        r6 = false;
        goto L5
    }

    public final boolean AFLogger$LogLevel() {
        return this.getLevel;
    }

    public final boolean AFVersionDeclaration() {
        return this.AFLogger;
    }

    public final boolean afErrorLogForExcManagerOnly() {
        return this.AFVersionDeclaration;
    }
}
