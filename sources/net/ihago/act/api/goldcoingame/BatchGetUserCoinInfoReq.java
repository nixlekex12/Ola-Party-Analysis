package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class BatchGetUserCoinInfoReq extends AndroidMessage<BatchGetUserCoinInfoReq, Builder> {
    public static final ProtoAdapter<BatchGetUserCoinInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetUserCoinInfoReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<BatchGetUserCoinInfoReq, Builder> {
        public BaseReq base;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetUserCoinInfoReq build() {
            return new BatchGetUserCoinInfoReq(this.base, this.uids, super.buildUnknownFields());
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetUserCoinInfoReq> r0 = ProtoAdapter.newMessageAdapter(BatchGetUserCoinInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetUserCoinInfoReq(BaseReq r2, List<Long> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BatchGetUserCoinInfoReq(BaseReq r2, List<Long> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.base = r2;
        this.uids = Internal.immutableCopyOf("uids", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetUserCoinInfoReq) == true) goto L8;
        return false;
    L8:
        BatchGetUserCoinInfoReq r6 = (BatchGetUserCoinInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L15;
        if (this.uids.equals(r6.uids) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.uids.hashCode();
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
        r0.base = this.base;
        r0.uids = Internal.copyOf(this.uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
