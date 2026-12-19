package com.inmobi.unifiedId;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InMobiUserDataModel {

    @Nullable
    public final InMobiUserDataTypes a;

    @Nullable
    public final InMobiUserDataTypes b;

    @Nullable
    public final HashMap<String, String> c;

    @Metadata
    public static final class Builder {

        @Nullable
        public InMobiUserDataTypes a;

        @Nullable
        public InMobiUserDataTypes b;

        @Nullable
        public HashMap<String, String> c;

        public Builder() {
        }

        @NotNull
        public final InMobiUserDataModel build() {
            return new InMobiUserDataModel(this.a, this.b, this.c);
        }

        @NotNull
        public final Builder emailId(@Nullable InMobiUserDataTypes r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final Builder extras(@Nullable HashMap<String, String> r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final Builder phoneNumber(@Nullable InMobiUserDataTypes r1) {
            this.a = r1;
            return this;
        }
    }

    public InMobiUserDataModel(@Nullable InMobiUserDataTypes r1, @Nullable InMobiUserDataTypes r2, @Nullable HashMap<String, String> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InMobiUserDataModel copy$default(InMobiUserDataModel r0, InMobiUserDataTypes r1, InMobiUserDataTypes r2, HashMap r3, int r4, Object r5) {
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
    public final InMobiUserDataTypes component1() {
        return this.a;
    }

    @Nullable
    public final InMobiUserDataTypes component2() {
        return this.b;
    }

    @Nullable
    public final HashMap<String, String> component3() {
        return this.c;
    }

    @NotNull
    public final InMobiUserDataModel copy(@Nullable InMobiUserDataTypes r2, @Nullable InMobiUserDataTypes r3, @Nullable HashMap<String, String> r4) {
        return new InMobiUserDataModel(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof InMobiUserDataModel) == true) goto L8;
        return false;
    L8:
        InMobiUserDataModel r6 = (InMobiUserDataModel) r5;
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
    public final InMobiUserDataTypes getEmailId() {
        return this.b;
    }

    @Nullable
    public final HashMap<String, String> getExtras() {
        return this.c;
    }

    @Nullable
    public final InMobiUserDataTypes getPhoneNumber() {
        return this.a;
    }

    public int hashCode() {
        InMobiUserDataTypes r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        InMobiUserDataTypes r4 = this.b;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        HashMap<String, String> r7 = this.c;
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
        return "InMobiUserDataModel(phoneNumber=" + this.a + ", emailId=" + this.b + ", extras=" + this.c + ')';
    }
}
