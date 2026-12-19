package net.ihago.base.api.thirdpartyuserprofile;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class BatchGetTPInfoReq extends AndroidMessage<BatchGetTPInfoReq, Builder> {
    public static final ProtoAdapter<BatchGetTPInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetTPInfoReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.base.api.thirdpartyuserprofile.OpenIDPair#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<OpenIDPair> ids;

    public static final class Builder extends Message.Builder<BatchGetTPInfoReq, Builder> {
        public List<OpenIDPair> ids;

        public Builder() {
            this.ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetTPInfoReq build() {
            return new BatchGetTPInfoReq(this.ids, super.buildUnknownFields());
        }

        public Builder ids(List<OpenIDPair> r1) {
            Internal.checkElementsNotNull(r1);
            this.ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetTPInfoReq> r0 = ProtoAdapter.newMessageAdapter(BatchGetTPInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetTPInfoReq(List<OpenIDPair> r2) {
        this(r2, ByteString.EMPTY);
    }

    public BatchGetTPInfoReq(List<OpenIDPair> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.ids = Internal.immutableCopyOf("ids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetTPInfoReq) == true) goto L8;
        return false;
    L8:
        BatchGetTPInfoReq r6 = (BatchGetTPInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.ids.equals(r6.ids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.ids.hashCode();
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
        r0.ids = Internal.copyOf(this.ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
