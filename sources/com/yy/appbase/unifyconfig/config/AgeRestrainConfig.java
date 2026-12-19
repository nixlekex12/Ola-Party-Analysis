package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class AgeRestrainConfig extends a {
    private int age;

    @Nullable
    private AgeRestrictionData data;

    public AgeRestrainConfig() {
    }

    public final int getAge() {
        if (this.age != 0) goto L18;
        AgeRestrictionData r0 = this.data;
        if (r0 == null) goto L7;
        List<String> r1 = r0.getAppEntryCountry();
    L8:
        int r2 = 0;
        if (r1 != null) goto L11;
    L16:
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "setAge fail", new Object[0]);
        goto L18
    L11:
        if (r1.contains(com.yy.appbase.account.b.v()) == false) goto L16;
        AgeRestrictionData r3 = this.data;
        if (r3 == null) goto L15;
        r2 = r3.getAge();
    L15:
        this.age = r2;
        goto L18
    L7:
        r1 = null;
    L18:
        return this.age;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.AGE_RESTRAIN_CONFIG;
    }

    @Nullable
    public final AgeRestrictionData getData() {
        return this.data;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "configs:" + r5, new Object[0]);
        if (r5 == null) goto L11;
        this.data = (AgeRestrictionData) com.yy.base.utils.json.a.j(r5, AgeRestrictionData.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.c(com.yy.appbase.extensions.b.a(this), "parse AgeRestrainConfig failed!", e, new Object[0]);
        return;
    }
}
