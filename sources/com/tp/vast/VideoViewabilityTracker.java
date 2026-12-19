package com.tp.vast;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class VideoViewabilityTracker extends VastTracker {
    public static final Companion Companion = null;

    @SerializedName("playtime_ms")
    @Expose
    public final int e;

    @SerializedName("percent_viewable")
    @Expose
    public final int f;

    @Metadata
    public static final class Builder {
        public final String a;
        public final int b;
        public final int c;
        public VastTracker.MessageType d;
        public boolean e;

        public Builder(String r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = VastTracker.MessageType.TRACKING_URL;
        }

        public static /* synthetic */ Builder copy$default(Builder r0, String r1, int r2, int r3, int r4, Object r5) {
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

        public final VideoViewabilityTracker build() {
            return new VideoViewabilityTracker(this.b, this.c, this.a, this.d, this.e);
        }

        public final int component2() {
            return this.b;
        }

        public final int component3() {
            return this.c;
        }

        public final Builder copy(String r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            return new Builder(r2, r3, r4);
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
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L17;
            return false;
        L17:
            return true;
        }

        public final int getPercentViewable() {
            return this.c;
        }

        public final int getViewablePlaytimeMS() {
            return this.b;
        }

        public int hashCode() {
            int r0 = this.a.hashCode() * 31;
            int r1 = (this.b + r0) * 31;
            return this.c + r1;
        }

        public final Builder isRepeatable(boolean r1) {
            this.e = r1;
            return this;
        }

        public final Builder messageType(VastTracker.MessageType r2) {
            Intrinsics.checkNotNullParameter(r2, "messageType");
            this.d = r2;
            return this;
        }

        public String toString() {
            StringBuilder r0 = com.tp.ads.b.a("Builder(content=");
            r0.append(this.a);
            r0.append(", viewablePlaytimeMS=");
            r0.append(this.b);
            r0.append(", percentViewable=");
            r0.append(this.c);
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
    }

    static {
        Companion = new Companion(null);
    }

    public VideoViewabilityTracker(int r2, int r3, String r4, VastTracker.MessageType r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r5, "messageType");
        super(r4, r5, r6);
        this.e = r2;
        this.f = r3;
    }

    public final int getPercentViewable() {
        return this.f;
    }

    public final int getViewablePlaytimeMS() {
        return this.e;
    }
}
