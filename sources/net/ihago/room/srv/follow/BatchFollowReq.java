package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchFollowReq extends AndroidMessage<BatchFollowReq, Builder> {
    public static final ProtoAdapter<BatchFollowReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchFollowReq> CREATOR = null;
    public static final Integer DEFAULT_PATH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer path;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<BatchFollowReq, Builder> {
        public int path;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchFollowReq build() {
            return new BatchFollowReq(this.uids, Integer.valueOf(this.path), super.buildUnknownFields());
        }

        public Builder path(Integer r1) {
            this.path = r1.intValue();
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchFollowReq> r0 = ProtoAdapter.newMessageAdapter(BatchFollowReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PATH = 0;
    }

    public BatchFollowReq(List<Long> r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BatchFollowReq(List<Long> r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.path = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchFollowReq) == true) goto L8;
        return false;
    L8:
        BatchFollowReq r6 = (BatchFollowReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L15;
        if (Internal.equals(this.path, r6.path) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        Integer r2 = this.path;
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
        r0.uids = Internal.copyOf(this.uids);
        r0.path = this.path.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
