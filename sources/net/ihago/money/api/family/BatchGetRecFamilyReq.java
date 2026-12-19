package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchGetRecFamilyReq extends AndroidMessage<BatchGetRecFamilyReq, Builder> {
    public static final ProtoAdapter<BatchGetRecFamilyReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetRecFamilyReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> fids;

    public static final class Builder extends Message.Builder<BatchGetRecFamilyReq, Builder> {
        public List<String> fids;

        public Builder() {
            this.fids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetRecFamilyReq build() {
            return new BatchGetRecFamilyReq(this.fids, super.buildUnknownFields());
        }

        public Builder fids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.fids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetRecFamilyReq> r0 = ProtoAdapter.newMessageAdapter(BatchGetRecFamilyReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetRecFamilyReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public BatchGetRecFamilyReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.fids = Internal.immutableCopyOf("fids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetRecFamilyReq) == true) goto L8;
        return false;
    L8:
        BatchGetRecFamilyReq r6 = (BatchGetRecFamilyReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.fids.equals(r6.fids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.fids.hashCode();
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
        r0.fids = Internal.copyOf(this.fids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
