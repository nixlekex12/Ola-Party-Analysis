package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@SourceDebugExtension
public final class ChangedBindAccount {

    @SerializedName("app_snapshot_demo")
    @NotNull
    private Map<String, String> appNativeSnapshotDemo;

    @SerializedName("enable")
    private boolean enable;

    @SerializedName("google_snapshot_demo")
    @NotNull
    private Map<String, String> googleSnapshotDemo;

    @SerializedName("other_snapshot_demo")
    @NotNull
    private Map<String, String> otherSnapshotDemo;

    @SerializedName("pay_platforms")
    @NotNull
    private List<PayPlatform> payPlatforms;

    @Keep
    public static final class PayPlatform {

        @NotNull
        public static final String APP_NATIVE = "AppNative";

        @NotNull
        public static final a Companion = null;

        @NotNull
        public static final String GOOGLE_PAY = "GooglePay";

        @NotNull
        public static final String OTHERS = "Others";

        @NotNull
        public static final String UNKNOWN = "Unknown";

        @SerializedName("type")
        @NotNull
        private String type;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final PayPlatform a(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "type");
                return new PayPlatform(r2);
            }
        }

        static {
            Companion = new a(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PayPlatform() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public PayPlatform(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "type");
            this.type = r2;
        }

        public /* synthetic */ PayPlatform(String r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = UNKNOWN;
        L5:
            this(r1);
        }

        public static /* synthetic */ PayPlatform copy$default(PayPlatform r0, String r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.type;
        L6:
            return r0.copy(r1);
        }

        @NotNull
        public final String component1() {
            return this.type;
        }

        @NotNull
        public final PayPlatform copy(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "type");
            return new PayPlatform(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof PayPlatform) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.type, ((PayPlatform) r4).type) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return this.type.hashCode();
        }

        public final boolean isValid() {
            if (this.type.length() <= 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == true) goto L8;
        L10:
            return false;
        L8:
            if (Intrinsics.c(this.type, UNKNOWN) == true) goto L10;
            return true;
        L5:
            r0 = false;
            goto L6
        }

        public final void setType(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.type = r2;
        }

        @NotNull
        public String toString() {
            return "PayPlatform(type=" + this.type + ')';
        }
    }

    public ChangedBindAccount() {
        this.enable = true;
        String[] r0 = {PayPlatform.GOOGLE_PAY, PayPlatform.APP_NATIVE, PayPlatform.OTHERS};
        ArrayList r1 = new ArrayList(3);
        int r3 = 0;
    L3:
        if (r3 >= 3) goto L5;
        String r4 = r0[r3];
        r1.add(PayPlatform.Companion.a(r4));
        r3 = r3 + 1;
        goto L3
    L5:
        this.payPlatforms = r1;
        this.googleSnapshotDemo = kotlin.collections.j0.h();
        this.appNativeSnapshotDemo = kotlin.collections.j0.h();
        this.otherSnapshotDemo = kotlin.collections.j0.h();
    }

    @NotNull
    public final Map<String, String> getAppNativeSnapshotDemo() {
        return this.appNativeSnapshotDemo;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    @NotNull
    public final Map<String, String> getGoogleSnapshotDemo() {
        return this.googleSnapshotDemo;
    }

    @NotNull
    public final Map<String, String> getOtherSnapshotDemo() {
        return this.otherSnapshotDemo;
    }

    @NotNull
    public final List<PayPlatform> getPayPlatforms() {
        return this.payPlatforms;
    }

    public final void setAppNativeSnapshotDemo(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.appNativeSnapshotDemo = r2;
    }

    public final void setEnable(boolean r1) {
        this.enable = r1;
    }

    public final void setGoogleSnapshotDemo(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.googleSnapshotDemo = r2;
    }

    public final void setOtherSnapshotDemo(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.otherSnapshotDemo = r2;
    }

    public final void setPayPlatforms(@NotNull List<PayPlatform> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.payPlatforms = r2;
    }
}
