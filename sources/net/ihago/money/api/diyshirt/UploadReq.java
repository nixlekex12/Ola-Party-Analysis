package net.ihago.money.api.diyshirt;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.globalmetadata.CreateUGCCommodityReq;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UploadReq extends AndroidMessage<UploadReq, Builder> {
    public static final ProtoAdapter<UploadReq> ADAPTER = null;
    public static final Parcelable.Creator<UploadReq> CREATOR = null;
    public static final Boolean DEFAULT_PUBLIC_ = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    /* JADX INFO: renamed from: commodity, reason: collision with root package name */
    @WireField(adapter = "net.ihago.money.api.globalmetadata.CreateUGCCommodityReq#ADAPTER", tag = 1)
    public final CreateUGCCommodityReq f1023commodity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean public_;

    public static final class Builder extends Message.Builder<UploadReq, Builder> {

        /* JADX INFO: renamed from: commodity, reason: collision with root package name */
        public CreateUGCCommodityReq f1024commodity;
        public boolean public_;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UploadReq build() {
            return new UploadReq(this.f1024commodity, Boolean.valueOf(this.public_), super.buildUnknownFields());
        }

        public Builder commodity(CreateUGCCommodityReq r1) {
            this.f1024commodity = r1;
            return this;
        }

        public Builder public_(Boolean r1) {
            this.public_ = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UploadReq> r0 = ProtoAdapter.newMessageAdapter(UploadReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PUBLIC_ = Boolean.FALSE;
    }

    public UploadReq(CreateUGCCommodityReq r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UploadReq(CreateUGCCommodityReq r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.f1023commodity = r2;
        this.public_ = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UploadReq) == true) goto L8;
        return false;
    L8:
        UploadReq r6 = (UploadReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.f1023commodity, r6.f1023commodity) == false) goto L15;
        if (Internal.equals(this.public_, r6.public_) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        CreateUGCCommodityReq r2 = this.f1023commodity;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.public_;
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
        r0.f1024commodity = this.f1023commodity;
        r0.public_ = this.public_.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
