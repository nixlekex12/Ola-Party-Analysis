package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CreateUGCCommodityRes extends AndroidMessage<CreateUGCCommodityRes, Builder> {
    public static final ProtoAdapter<CreateUGCCommodityRes> ADAPTER = null;
    public static final Parcelable.Creator<CreateUGCCommodityRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    /* JADX INFO: renamed from: commodity, reason: collision with root package name */
    @WireField(adapter = "net.ihago.money.api.globalmetadata.Commodity#ADAPTER", tag = 10)
    public final Commodity f1029commodity;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<CreateUGCCommodityRes, Builder> {

        /* JADX INFO: renamed from: commodity, reason: collision with root package name */
        public Commodity f1030commodity;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateUGCCommodityRes build() {
            return new CreateUGCCommodityRes(this.result, this.f1030commodity, super.buildUnknownFields());
        }

        public Builder commodity(Commodity r1) {
            this.f1030commodity = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CreateUGCCommodityRes> r0 = ProtoAdapter.newMessageAdapter(CreateUGCCommodityRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CreateUGCCommodityRes(Result r2, Commodity r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CreateUGCCommodityRes(Result r2, Commodity r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.f1029commodity = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateUGCCommodityRes) == true) goto L8;
        return false;
    L8:
        CreateUGCCommodityRes r6 = (CreateUGCCommodityRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.f1029commodity, r6.f1029commodity) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Commodity r6 = this.f1029commodity;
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
        r0.result = this.result;
        r0.f1030commodity = this.f1029commodity;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
