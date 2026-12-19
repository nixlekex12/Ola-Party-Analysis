package androidx.privacysandbox.ads.adservices.topics;

import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @NotNull
    private final String a;
    private final boolean b;

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.topics.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C0079a {

        @NotNull
        private String a;
        private boolean b;

        public C0079a() {
            this.a = "";
            this.b = true;
        }

        @NotNull
        public final a a() {
            if (this.a.length() <= 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L10;
            return new a(this.a, this.b);
        L10:
            throw new IllegalStateException("adsSdkName must be set".toString());
        L5:
            r0 = false;
            goto L6
        }

        @NotNull
        public final C0079a b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "adsSdkName");
            this.a = r2;
            return this;
        }

        @NotNull
        public final C0079a c(boolean r1) {
            this.b = r1;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public a(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "adsSdkName");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ a(String r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = "";
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = false;
    L8:
        this(r1, r2);
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @JvmName
    public final boolean b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.b != r6.b) goto L13;
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.b);
    }

    @NotNull
    public String toString() {
        return "GetTopicsRequest: adsSdkName=" + this.a + ", shouldRecordObservation=" + this.b;
    }
}
