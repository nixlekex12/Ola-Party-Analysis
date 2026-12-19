package com.inmobi.unifiedId;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InMobiUserDataTypes {

    @Nullable
    public final String a;

    @Nullable
    public final String b;

    @Nullable
    public final String c;

    @Metadata
    public static final class Builder {

        @Nullable
        public String a;

        @Nullable
        public String b;

        @Nullable
        public String c;

        public Builder() {
        }

        @NotNull
        public final InMobiUserDataTypes build() {
            return new InMobiUserDataTypes(this.a, this.b, this.c);
        }

        @NotNull
        public final Builder md5(@Nullable String r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final Builder sha1(@Nullable String r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final Builder sha256(@Nullable String r1) {
            this.c = r1;
            return this;
        }
    }

    public InMobiUserDataTypes(@Nullable String r1, @Nullable String r2, @Nullable String r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public static /* synthetic */ InMobiUserDataTypes copy$default(InMobiUserDataTypes r0, String r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.a;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.b;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.c;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @Nullable
    public final String component1() {
        return this.a;
    }

    @Nullable
    public final String component2() {
        return this.b;
    }

    @Nullable
    public final String component3() {
        return this.c;
    }

    @NotNull
    public final InMobiUserDataTypes copy(@Nullable String r2, @Nullable String r3, @Nullable String r4) {
        return new InMobiUserDataTypes(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof InMobiUserDataTypes) == true) goto L8;
        return false;
    L8:
        InMobiUserDataTypes r6 = (InMobiUserDataTypes) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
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

    @Nullable
    public final String getMd5() {
        return this.a;
    }

    @Nullable
    public final String getSha1() {
        return this.b;
    }

    @Nullable
    public final String getSha256() {
        return this.c;
    }

    public int hashCode() {
        String r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        String r4 = this.b;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.c;
        if (r7 == null) goto L15;
        r1 = r7.hashCode();
    L15:
        return r6 + r1;
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "InMobiUserDataTypes(md5=" + this.a + ", sha1=" + this.b + ", sha256=" + this.c + ')';
    }
}
