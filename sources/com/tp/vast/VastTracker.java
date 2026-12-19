package com.tp.vast;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class VastTracker implements Serializable {
    public static final Companion Companion = null;

    @SerializedName(RemoteMessageConst.Notification.CONTENT)
    @Expose
    public final String a;

    @SerializedName(RemoteMessageConst.MSGTYPE)
    @Expose
    public final MessageType b;

    @SerializedName("is_repeatable")
    @Expose
    public final boolean c;
    public boolean d;

    @Metadata
    public static final class Builder {
        public final String a;
        public MessageType b;
        public boolean c;

        public Builder(String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.a = r2;
            this.b = MessageType.TRACKING_URL;
        }

        public static /* synthetic */ Builder copy$default(Builder r0, String r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.a;
        L6:
            return r0.copy(r1);
        }

        public final VastTracker build() {
            return new VastTracker(this.a, this.b, this.c);
        }

        public final Builder copy(String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            return new Builder(r2);
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof Builder) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.a, ((Builder) r4).a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public final Builder isRepeatable(boolean r1) {
            this.c = r1;
            return this;
        }

        public final Builder messageType(MessageType r2) {
            Intrinsics.checkNotNullParameter(r2, "messageType");
            this.b = r2;
            return this;
        }

        public String toString() {
            StringBuilder r0 = com.tp.ads.b.a("Builder(content=");
            r0.append(this.a);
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

    @Metadata
    public static final enum MessageType extends Enum<MessageType> {
        public static final MessageType QUARTILE_EVENT = null;
        public static final MessageType TRACKING_URL = null;
        public static final /* synthetic */ MessageType[] a = null;

        static {
            MessageType r0 = new MessageType("TRACKING_URL", 0);
            TRACKING_URL = r0;
            MessageType r1 = new MessageType("QUARTILE_EVENT", 1);
            QUARTILE_EVENT = r1;
            a = new MessageType[]{r0, r1};
        }

        public MessageType(String r1, int r2) {
            super(r1, r2);
        }

        public static MessageType valueOf(String r1) {
            return (MessageType) Enum.valueOf(MessageType.class, r1);
        }

        public static MessageType[] values() {
            return (MessageType[]) a.clone();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public VastTracker(String r2, MessageType r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r3, "messageType");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof VastTracker) == true) goto L8;
        return false;
    L8:
        VastTracker r6 = (VastTracker) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L20;
        return false;
    L20:
        return true;
    }

    public final String getContent() {
        return this.a;
    }

    public final MessageType getMessageType() {
        return this.b;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        int r1 = (this.b.hashCode() + r0) * 31;
        int r2 = (androidx.privacysandbox.ads.adservices.adid.a.a(this.c) + r1) * 31;
        return androidx.privacysandbox.ads.adservices.adid.a.a(this.d) + r2;
    }

    public final boolean isRepeatable() {
        return this.c;
    }

    public final boolean isTracked() {
        return this.d;
    }

    public final void setTracked() {
        this.d = true;
    }

    public String toString() {
        StringBuilder r0 = com.tp.ads.b.a("VastTracker(content='");
        r0.append(this.a);
        r0.append("', messageType=");
        r0.append(this.b);
        r0.append(", isRepeatable=");
        r0.append(this.c);
        r0.append(", isTracked=");
        r0.append(this.d);
        r0.append(')');
        return r0.toString();
    }
}
