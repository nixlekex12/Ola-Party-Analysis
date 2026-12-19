package net.ihago.base.srv.splash;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetUserSplashListReq extends AndroidMessage<GetUserSplashListReq, Builder> {
    public static final ProtoAdapter<GetUserSplashListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserSplashListReq> CREATOR = null;
    public static final String DEFAULT_CAMPAIGN = "";
    public static final String DEFAULT_PRELOAD_VERSION = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String campaign;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String preload_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetUserSplashListReq, Builder> {
        public String campaign;
        public String preload_version;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserSplashListReq build() {
            return new GetUserSplashListReq(Long.valueOf(this.uid), this.preload_version, this.campaign, super.buildUnknownFields());
        }

        public Builder campaign(String r1) {
            this.campaign = r1;
            return this;
        }

        public Builder preload_version(String r1) {
            this.preload_version = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserSplashListReq> r0 = ProtoAdapter.newMessageAdapter(GetUserSplashListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public GetUserSplashListReq(Long r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetUserSplashListReq(Long r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.preload_version = r3;
        this.campaign = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserSplashListReq) == true) goto L8;
        return false;
    L8:
        GetUserSplashListReq r6 = (GetUserSplashListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.preload_version, r6.preload_version) == false) goto L17;
        if (Internal.equals(this.campaign, r6.campaign) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.preload_version;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.campaign;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.preload_version = this.preload_version;
        r0.campaign = this.campaign;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
