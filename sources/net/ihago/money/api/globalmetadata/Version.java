package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Version extends AndroidMessage<Version, Builder> {
    public static final ProtoAdapter<Version> ADAPTER = null;
    public static final Parcelable.Creator<Version> CREATOR = null;
    public static final Long DEFAULT_ANDROID = null;
    public static final Long DEFAULT_IOS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    /* JADX INFO: renamed from: android, reason: collision with root package name */
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long f1033android;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long ios;

    public static final class Builder extends Message.Builder<Version, Builder> {

        /* JADX INFO: renamed from: android, reason: collision with root package name */
        public long f1034android;
        public long ios;

        public Builder() {
        }

        public Builder android(Long r3) {
            this.f1034android = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Version build() {
            return new Version(Long.valueOf(this.f1034android), Long.valueOf(this.ios), super.buildUnknownFields());
        }

        public Builder ios(Long r3) {
            this.ios = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Version> r0 = ProtoAdapter.newMessageAdapter(Version.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ANDROID = 0L;
        DEFAULT_IOS = 0L;
    }

    public Version(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public Version(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.f1033android = r2;
        this.ios = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Version) == true) goto L8;
        return false;
    L8:
        Version r6 = (Version) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.f1033android, r6.f1033android) == false) goto L15;
        if (Internal.equals(this.ios, r6.ios) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.f1033android;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.ios;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.f1034android = this.f1033android.longValue();
        r0.ios = this.ios.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
