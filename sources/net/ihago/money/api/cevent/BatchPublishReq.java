package net.ihago.money.api.cevent;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchPublishReq extends AndroidMessage<BatchPublishReq, Builder> {
    public static final ProtoAdapter<BatchPublishReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchPublishReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.cevent.PublishReq#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<PublishReq> reqs;

    public static final class Builder extends Message.Builder<BatchPublishReq, Builder> {
        public List<PublishReq> reqs;

        public Builder() {
            this.reqs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchPublishReq build() {
            return new BatchPublishReq(this.reqs, super.buildUnknownFields());
        }

        public Builder reqs(List<PublishReq> r1) {
            Internal.checkElementsNotNull(r1);
            this.reqs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchPublishReq> r0 = ProtoAdapter.newMessageAdapter(BatchPublishReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchPublishReq(List<PublishReq> r2) {
        this(r2, ByteString.EMPTY);
    }

    public BatchPublishReq(List<PublishReq> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.reqs = Internal.immutableCopyOf("reqs", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchPublishReq) == true) goto L8;
        return false;
    L8:
        BatchPublishReq r6 = (BatchPublishReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.reqs.equals(r6.reqs) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.reqs.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.reqs = Internal.copyOf(this.reqs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
