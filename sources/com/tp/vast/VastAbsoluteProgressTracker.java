package com.tp.vast;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class VastAbsoluteProgressTracker extends VastTracker implements Comparable<VastAbsoluteProgressTracker> {
    public static final Companion Companion = null;
    public static final Pattern f = null;

    @SerializedName("tracking_ms")
    @Expose
    public final int e;

    @Metadata
    public static final class Builder {
        public final String a;
        public final int b;
        public VastTracker.MessageType c;
        public boolean d;

        public Builder(String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.a = r2;
            this.b = r3;
            this.c = VastTracker.MessageType.TRACKING_URL;
        }

        public static /* synthetic */ Builder copy$default(Builder r0, String r1, int r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.a;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.b;
        L9:
            return r0.copy(r1, r2);
        }

        public final VastAbsoluteProgressTracker build() {
            return new VastAbsoluteProgressTracker(this.b, this.a, this.c, this.d);
        }

        public final Builder copy(String r2, int r3) {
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
            if (this.b == r6.b) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            int r0 = this.a.hashCode() * 31;
            return this.b + r0;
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
            r0.append(", trackingMilliseconds=");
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

        public final boolean isAbsoluteTracker(String r4) {
            if (r4 != null) goto L5;
        L8:
            boolean r2 = true;
        L9:
            if (r2 == false) goto L11;
            return false;
        L11:
            if (VastAbsoluteProgressTracker.access$getAbsolutePattern$cp().matcher(r4).matches() == false) goto L15;
            return true;
        L15:
            return false;
        L5:
            if (r4.length() == 0) goto L8;
            r2 = false;
            goto L9
        }

        public final Integer parseAbsoluteOffset(String r9) {
            if (r9 == null) goto L16;
            List r10 = h.J0(r9, new String[]{":"}, false, 0, 6, null);
            if (r10 != null) goto L7;
            return null;
        L7:
            if (r10.size() != 3) goto L9;
            boolean r1 = true;
        L10:
            if (r1 == true) goto L13;
            r10 = null;
        L13:
            if (r10 != null) goto L15;
            return null;
        L15:
            return Integer.valueOf((((Integer.parseInt((String) r10.get(1)) * 60) * 1000) + (((Integer.parseInt((String) r10.get(0)) * 60) * 60) * 1000)) + ((int) (Float.parseFloat((String) r10.get(2)) * 1000)));
        L9:
            r1 = false;
            goto L10
        L16:
            return null;
        }
    }

    static {
        Companion = new Companion(null);
        f = Pattern.compile("\\d{2}:\\d{2}:\\d{2}(.\\d{3})?");
    }

    public VastAbsoluteProgressTracker(int r2, String r3, VastTracker.MessageType r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r4, "messageType");
        super(r3, r4, r5);
        this.e = r2;
    }

    public static final /* synthetic */ Pattern access$getAbsolutePattern$cp() {
        return f;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(VastAbsoluteProgressTracker r2) {
        Intrinsics.checkNotNullParameter(r2, "other");
        return Intrinsics.h(this.e, r2.e);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(VastAbsoluteProgressTracker r1) {
        return compareTo2(r1);
    }

    public final int getTrackingMilliseconds() {
        return this.e;
    }

    @Override // com.tp.vast.VastTracker
    public String toString() {
        return this.e + "ms: " + getContent();
    }
}
