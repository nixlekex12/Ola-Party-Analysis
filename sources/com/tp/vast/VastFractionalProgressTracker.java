package com.tp.vast;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class VastFractionalProgressTracker extends VastTracker implements Comparable<VastFractionalProgressTracker> {
    public static final Companion Companion = null;
    public static final Pattern f = null;

    @SerializedName("tracking_fraction")
    @Expose
    public final float e;

    @Metadata
    public static final class Builder {
        public final String a;
        public final float b;
        public VastTracker.MessageType c;
        public boolean d;

        public Builder(String r2, float r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.a = r2;
            this.b = r3;
            this.c = VastTracker.MessageType.TRACKING_URL;
        }

        public static /* synthetic */ Builder copy$default(Builder r0, String r1, float r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.a;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.b;
        L9:
            return r0.copy(r1, r2);
        }

        public final VastFractionalProgressTracker build() {
            return new VastFractionalProgressTracker(this.b, this.a, this.c, this.d);
        }

        public final Builder copy(String r2, float r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            return new Builder(r2, r3);
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Builder) == true) goto L8;
            return false;
        L8:
            Builder r6 = (Builder) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Float.compare(this.b, r6.b) == 0) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            int r0 = this.a.hashCode() * 31;
            return Float.floatToIntBits(this.b) + r0;
        }

        public final Builder isRepeatable(boolean r1) {
            this.d = r1;
            return this;
        }

        public final Builder messageType(VastTracker.MessageType r2) {
            Intrinsics.checkNotNullParameter(r2, "messageType");
            this.c = r2;
            return this;
        }

        public String toString() {
            StringBuilder r0 = com.tp.ads.b.a("Builder(content=");
            r0.append(this.a);
            r0.append(", trackingFraction=");
            r0.append(this.b);
            r0.append(')');
            return r0.toString();
        }
    }

    @Metadata
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean isPercentageTracker(String r4) {
            if (r4 != null) goto L5;
        L8:
            boolean r2 = true;
        L9:
            if (r2 == false) goto L11;
            return false;
        L11:
            if (VastFractionalProgressTracker.access$getPercentagePattern$cp().matcher(r4).matches() == false) goto L15;
            return true;
        L15:
            return false;
        L5:
            if (r4.length() == 0) goto L8;
            r2 = false;
            goto L9
        }

        public final Integer parsePercentageOffset(String r7, int r8) {
            if (r7 == null) goto L6;
            String r9 = h.J(r7, "%", "", false, 4, null);
            if (r9 == null) goto L6;
            return Integer.valueOf((int) Math.rint((Float.parseFloat(r9) * r8) / 100.0f));
        L6:
            return null;
        }
    }

    static {
        Companion = new Companion(null);
        f = Pattern.compile("((\\d{1,2})|(100))%");
    }

    public VastFractionalProgressTracker(float r2, String r3, VastTracker.MessageType r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r4, "messageType");
        super(r3, r4, r5);
        this.e = r2;
    }

    public static final /* synthetic */ Pattern access$getPercentagePattern$cp() {
        return f;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(VastFractionalProgressTracker r2) {
        Intrinsics.checkNotNullParameter(r2, "other");
        return Float.compare(this.e, r2.e);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(VastFractionalProgressTracker r1) {
        return compareTo2(r1);
    }

    public final float getTrackingFraction() {
        return this.e;
    }

    @Override // com.tp.vast.VastTracker
    public String toString() {
        return this.e + ": " + getContent();
    }
}
