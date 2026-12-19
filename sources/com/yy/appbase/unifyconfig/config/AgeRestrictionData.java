package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class AgeRestrictionData {
    private final int age;

    @Nullable
    private final List<String> appEntryCountry;

    /* JADX WARN: Multi-variable type inference failed */
    public AgeRestrictionData() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public AgeRestrictionData(@Nullable List<String> r1, int r2) {
        this.appEntryCountry = r1;
        this.age = r2;
    }

    public /* synthetic */ AgeRestrictionData(List r1, int r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = null;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = 0;
    L8:
        this(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AgeRestrictionData copy$default(AgeRestrictionData r0, List r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.appEntryCountry;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.age;
    L9:
        return r0.copy(r1, r2);
    }

    @Nullable
    public final List<String> component1() {
        return this.appEntryCountry;
    }

    public final int component2() {
        return this.age;
    }

    @NotNull
    public final AgeRestrictionData copy(@Nullable List<String> r2, int r3) {
        return new AgeRestrictionData(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AgeRestrictionData) == true) goto L8;
        return false;
    L8:
        AgeRestrictionData r6 = (AgeRestrictionData) r5;
        if (Intrinsics.c(this.appEntryCountry, r6.appEntryCountry) == true) goto L12;
        return false;
    L12:
        if (this.age == r6.age) goto L14;
        return false;
    L14:
        return true;
    }

    public final int getAge() {
        return this.age;
    }

    @Nullable
    public final List<String> getAppEntryCountry() {
        return this.appEntryCountry;
    }

    public int hashCode() {
        List<String> r0 = this.appEntryCountry;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return (r1 * 31) + this.age;
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "AgeRestrictionData(appEntryCountry=" + this.appEntryCountry + ", age=" + this.age + ')';
    }
}
