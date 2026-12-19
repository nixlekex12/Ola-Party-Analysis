package net.ihago.ymicro.srv.cpadvanced;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchGetCurrentFriendSignReq extends AndroidMessage<BatchGetCurrentFriendSignReq, Builder> {
    public static final ProtoAdapter<BatchGetCurrentFriendSignReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetCurrentFriendSignReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> peer_uids;

    public static final class Builder extends Message.Builder<BatchGetCurrentFriendSignReq, Builder> {
        public List<Long> peer_uids;

        public Builder() {
            this.peer_uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetCurrentFriendSignReq build() {
            return new BatchGetCurrentFriendSignReq(this.peer_uids, super.buildUnknownFields());
        }

        public Builder peer_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.peer_uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetCurrentFriendSignReq> r0 = ProtoAdapter.newMessageAdapter(BatchGetCurrentFriendSignReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetCurrentFriendSignReq(List<Long> r2) {
        this(r2, ByteString.EMPTY);
    }

    public BatchGetCurrentFriendSignReq(List<Long> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.peer_uids = Internal.immutableCopyOf("peer_uids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetCurrentFriendSignReq) == true) goto L8;
        return false;
    L8:
        BatchGetCurrentFriendSignReq r6 = (BatchGetCurrentFriendSignReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.peer_uids.equals(r6.peer_uids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.peer_uids.hashCode();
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
        r0.peer_uids = Internal.copyOf(this.peer_uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
