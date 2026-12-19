package net.ihago.base.api.subaccount;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class BatchGetSAInfoReq extends AndroidMessage<BatchGetSAInfoReq, Builder> {
    public static final ProtoAdapter<BatchGetSAInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetSAInfoReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> sub_account_ids;

    public static final class Builder extends Message.Builder<BatchGetSAInfoReq, Builder> {
        public List<String> sub_account_ids;

        public Builder() {
            this.sub_account_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetSAInfoReq build() {
            return new BatchGetSAInfoReq(this.sub_account_ids, super.buildUnknownFields());
        }

        public Builder sub_account_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.sub_account_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetSAInfoReq> r0 = ProtoAdapter.newMessageAdapter(BatchGetSAInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetSAInfoReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public BatchGetSAInfoReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.sub_account_ids = Internal.immutableCopyOf("sub_account_ids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetSAInfoReq) == true) goto L8;
        return false;
    L8:
        BatchGetSAInfoReq r6 = (BatchGetSAInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.sub_account_ids.equals(r6.sub_account_ids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.sub_account_ids.hashCode();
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
        r0.sub_account_ids = Internal.copyOf(this.sub_account_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
