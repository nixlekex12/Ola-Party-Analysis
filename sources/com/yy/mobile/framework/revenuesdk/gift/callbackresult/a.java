package com.yy.mobile.framework.revenuesdk.gift.callbackresult;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final List<C2665a> c;

    /* JADX INFO: renamed from: com.yy.mobile.framework.revenuesdk.gift.callbackresult.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2665a {

        @NotNull
        private final String a;

        @NotNull
        private final String b;
        private final int c;

        public C2665a(@NotNull String r2, @NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "pluginId");
            Intrinsics.checkNotNullParameter(r3, "sceneId");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public final int a() {
            return this.c;
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        @NotNull
        public final String c() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof C2665a) == true) goto L8;
            return false;
        L8:
            C2665a r6 = (C2665a) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c;
        }

        @NotNull
        public String toString() {
            return "MappingInfo(pluginId=" + this.a + ", sceneId=" + this.b + ", channelType=" + this.c + ')';
        }
    }

    public a(int r2, @NotNull String r3, @NotNull List<C2665a> r4) {
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r4, "mappingInfos");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final List<C2665a> a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetClientChannelMappingResult(result=" + this.a + ", message=" + this.b + ", mappingInfos=" + this.c + ')';
    }
}
