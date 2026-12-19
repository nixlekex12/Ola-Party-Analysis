package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchGetUserDressingReq extends AndroidMessage<BatchGetUserDressingReq, Builder> {
    public static final ProtoAdapter<BatchGetUserDressingReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetUserDressingReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<BatchGetUserDressingReq, Builder> {
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetUserDressingReq build() {
            return new BatchGetUserDressingReq(this.uids, super.buildUnknownFields());
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetUserDressingReq> r0 = ProtoAdapter.newMessageAdapter(BatchGetUserDressingReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetUserDressingReq(List<Long> r2) {
        this(r2, ByteString.EMPTY);
    }

    public BatchGetUserDressingReq(List<Long> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.uids = Internal.immutableCopyOf("uids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetUserDressingReq) == true) goto L8;
        return false;
    L8:
        BatchGetUserDressingReq r6 = (BatchGetUserDressingReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.uids.hashCode();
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
        r0.uids = Internal.copyOf(this.uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
