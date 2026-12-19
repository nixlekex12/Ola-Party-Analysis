package net.ihago.omega.api.socialmedia;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetVideoConfigReq extends AndroidMessage<GetVideoConfigReq, Builder> {
    public static final ProtoAdapter<GetVideoConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<GetVideoConfigReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.omega.api.socialmedia.MobileDeviceSpec#ADAPTER", tag = 1)
    public final MobileDeviceSpec spec;

    public static final class Builder extends Message.Builder<GetVideoConfigReq, Builder> {
        public MobileDeviceSpec spec;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetVideoConfigReq build() {
            return new GetVideoConfigReq(this.spec, super.buildUnknownFields());
        }

        public Builder spec(MobileDeviceSpec r1) {
            this.spec = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetVideoConfigReq> r0 = ProtoAdapter.newMessageAdapter(GetVideoConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetVideoConfigReq(MobileDeviceSpec r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetVideoConfigReq(MobileDeviceSpec r2, ByteString r3) {
        super(ADAPTER, r3);
        this.spec = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetVideoConfigReq) == true) goto L8;
        return false;
    L8:
        GetVideoConfigReq r6 = (GetVideoConfigReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.spec, r6.spec) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        MobileDeviceSpec r2 = this.spec;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.spec = this.spec;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
