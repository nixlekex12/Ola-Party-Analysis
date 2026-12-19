package com.inmobi.media;

import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class la extends ea {

    @NotNull
    public final a y;

    public static final class a {

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @NotNull
        public final String c;

        @NotNull
        public final String d;

        @NotNull
        public final SignalsConfig.NovatiqConfig e;

        public a(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull SignalsConfig.NovatiqConfig r6) {
            Intrinsics.checkNotNullParameter(r2, "hyperId");
            Intrinsics.checkNotNullParameter(r3, "sspId");
            Intrinsics.checkNotNullParameter(r4, "spHost");
            Intrinsics.checkNotNullParameter(r5, "pubId");
            Intrinsics.checkNotNullParameter(r6, "novatiqConfig");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @NotNull
        public final SignalsConfig.NovatiqConfig a() {
            return this.e;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.d, r6.d) == true) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.e, r6.e) == true) goto L23;
            return false;
        L23:
            return true;
        }

        public int hashCode() {
            return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
        }

        @NotNull
        public String toString() {
            return "NovatiqData(hyperId=" + this.a + ", sspId=" + this.b + ", spHost=" + this.c + ", pubId=" + this.d + ", novatiqConfig=" + this.e + ')';
        }
    }

    public la(@NotNull a r8, @Nullable l5 r9) {
        Intrinsics.checkNotNullParameter(r8, "novatiqData");
        super("GET", r8.a().getBeaconUrl(), false, r9, null);
        this.y = r8;
        e(false);
        d(false);
        c(false);
    }

    @Override // com.inmobi.media.ea
    public void f() {
        l5 r0 = this.e;
        if (r0 == null) goto L6;
        r0.c("Novatiq", "preparing Novatiq request with data - hyperId - " + this.y.a + " - sspHost - " + this.y.c + " - pubId - " + this.y.d);
    L6:
        super.f();
        Map<String, String> r1 = this.j;
        if (r1 == null) goto L10;
        r1.put("sptoken", this.y.a);
    L10:
        Map<String, String> r2 = this.j;
        if (r2 == null) goto L14;
        r2.put("sspid", this.y.b);
    L14:
        Map<String, String> r3 = this.j;
        if (r3 == null) goto L18;
        r3.put("ssphost", this.y.c);
    L18:
        Map<String, String> r4 = this.j;
        if (r4 == null) goto L23;
        r4.put("pubid", this.y.d);
        return;
    }
}
