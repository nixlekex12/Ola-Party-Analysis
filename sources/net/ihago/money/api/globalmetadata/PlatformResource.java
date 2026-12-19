package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PlatformResource extends AndroidMessage<PlatformResource, Builder> {
    public static final ProtoAdapter<PlatformResource> ADAPTER = null;
    public static final Parcelable.Creator<PlatformResource> CREATOR = null;
    public static final Long DEFAULT_ANDROID_BUILD_ID = null;
    public static final String DEFAULT_ANDROID_CALL_ID = "";
    public static final String DEFAULT_ASSET_ID = "";
    public static final Long DEFAULT_IOS_BUILD_ID = null;
    public static final String DEFAULT_IOS_CALL_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    /* JADX INFO: renamed from: android, reason: collision with root package name */
    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", tag = 1)
    public final Resource f1031android;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long android_build_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String android_call_id;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.VersionRange#ADAPTER", tag = 3)
    public final VersionRange android_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String asset_id;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", tag = 2)
    public final Resource ios;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long ios_build_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String ios_call_id;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.VersionRange#ADAPTER", tag = 4)
    public final VersionRange ios_version;

    public static final class Builder extends Message.Builder<PlatformResource, Builder> {

        /* JADX INFO: renamed from: android, reason: collision with root package name */
        public Resource f1032android;
        public long android_build_id;
        public String android_call_id;
        public VersionRange android_version;
        public String asset_id;
        public Resource ios;
        public long ios_build_id;
        public String ios_call_id;
        public VersionRange ios_version;

        public Builder() {
        }

        public Builder android(Resource r1) {
            this.f1032android = r1;
            return this;
        }

        public Builder android_build_id(Long r3) {
            this.android_build_id = r3.longValue();
            return this;
        }

        public Builder android_call_id(String r1) {
            this.android_call_id = r1;
            return this;
        }

        public Builder android_version(VersionRange r1) {
            this.android_version = r1;
            return this;
        }

        public Builder asset_id(String r1) {
            this.asset_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PlatformResource build() {
            return new PlatformResource(this.f1032android, this.ios, this.android_version, this.ios_version, this.asset_id, this.android_call_id, this.ios_call_id, Long.valueOf(this.android_build_id), Long.valueOf(this.ios_build_id), super.buildUnknownFields());
        }

        public Builder ios(Resource r1) {
            this.ios = r1;
            return this;
        }

        public Builder ios_build_id(Long r3) {
            this.ios_build_id = r3.longValue();
            return this;
        }

        public Builder ios_call_id(String r1) {
            this.ios_call_id = r1;
            return this;
        }

        public Builder ios_version(VersionRange r1) {
            this.ios_version = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PlatformResource> r0 = ProtoAdapter.newMessageAdapter(PlatformResource.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ANDROID_BUILD_ID = 0L;
        DEFAULT_IOS_BUILD_ID = 0L;
    }

    public PlatformResource(Resource r12, Resource r13, VersionRange r14, VersionRange r15, String r16, String r17, String r18, Long r19, Long r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public PlatformResource(Resource r2, Resource r3, VersionRange r4, VersionRange r5, String r6, String r7, String r8, Long r9, Long r10, ByteString r11) {
        super(ADAPTER, r11);
        this.f1031android = r2;
        this.ios = r3;
        this.android_version = r4;
        this.ios_version = r5;
        this.asset_id = r6;
        this.android_call_id = r7;
        this.ios_call_id = r8;
        this.android_build_id = r9;
        this.ios_build_id = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PlatformResource) == true) goto L8;
        return false;
    L8:
        PlatformResource r6 = (PlatformResource) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.f1031android, r6.f1031android) == false) goto L29;
        if (Internal.equals(this.ios, r6.ios) == false) goto L29;
        if (Internal.equals(this.android_version, r6.android_version) == false) goto L29;
        if (Internal.equals(this.ios_version, r6.ios_version) == false) goto L29;
        if (Internal.equals(this.asset_id, r6.asset_id) == false) goto L29;
        if (Internal.equals(this.android_call_id, r6.android_call_id) == false) goto L29;
        if (Internal.equals(this.ios_call_id, r6.ios_call_id) == false) goto L29;
        if (Internal.equals(this.android_build_id, r6.android_build_id) == false) goto L29;
        if (Internal.equals(this.ios_build_id, r6.ios_build_id) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Resource r2 = this.f1031android;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Resource r6 = this.ios;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        VersionRange r9 = this.android_version;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        VersionRange r12 = this.ios_version;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.asset_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.android_call_id;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.ios_call_id;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.android_build_id;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.ios_build_id;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.f1032android = this.f1031android;
        r0.ios = this.ios;
        r0.android_version = this.android_version;
        r0.ios_version = this.ios_version;
        r0.asset_id = this.asset_id;
        r0.android_call_id = this.android_call_id;
        r0.ios_call_id = this.ios_call_id;
        r0.android_build_id = this.android_build_id.longValue();
        r0.ios_build_id = this.ios_build_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
