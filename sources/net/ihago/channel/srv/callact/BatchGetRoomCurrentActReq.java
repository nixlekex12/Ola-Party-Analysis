package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchGetRoomCurrentActReq extends AndroidMessage<BatchGetRoomCurrentActReq, Builder> {
    public static final ProtoAdapter<BatchGetRoomCurrentActReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetRoomCurrentActReq> CREATOR = null;
    public static final Long DEFAULT_RECENT_START = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long recent_start;

    public static final class Builder extends Message.Builder<BatchGetRoomCurrentActReq, Builder> {
        public List<String> cids;
        public long recent_start;

        public Builder() {
            this.cids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetRoomCurrentActReq build() {
            return new BatchGetRoomCurrentActReq(this.cids, Long.valueOf(this.recent_start), super.buildUnknownFields());
        }

        public Builder cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cids = r1;
            return this;
        }

        public Builder recent_start(Long r3) {
            this.recent_start = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetRoomCurrentActReq> r0 = ProtoAdapter.newMessageAdapter(BatchGetRoomCurrentActReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RECENT_START = 0L;
    }

    public BatchGetRoomCurrentActReq(List<String> r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BatchGetRoomCurrentActReq(List<String> r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cids = Internal.immutableCopyOf("cids", r2);
        this.recent_start = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetRoomCurrentActReq) == true) goto L8;
        return false;
    L8:
        BatchGetRoomCurrentActReq r6 = (BatchGetRoomCurrentActReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.cids.equals(r6.cids) == false) goto L15;
        if (Internal.equals(this.recent_start, r6.recent_start) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.cids.hashCode()) * 37;
        Long r2 = this.recent_start;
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
        r0.cids = Internal.copyOf(this.cids);
        r0.recent_start = this.recent_start.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
