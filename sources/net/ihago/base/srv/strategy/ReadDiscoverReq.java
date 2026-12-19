package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ReadDiscoverReq extends AndroidMessage<ReadDiscoverReq, Builder> {
    public static final ProtoAdapter<ReadDiscoverReq> ADAPTER = null;
    public static final Parcelable.Creator<ReadDiscoverReq> CREATOR = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> block_uids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<ReadDiscoverReq, Builder> {
        public List<Long> block_uids;
        public long uid;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
            this.block_uids = Internal.newMutableList();
        }

        public Builder block_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.block_uids = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReadDiscoverReq build() {
            return new ReadDiscoverReq(Long.valueOf(this.uid), this.uids, this.block_uids, super.buildUnknownFields());
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ReadDiscoverReq> r0 = ProtoAdapter.newMessageAdapter(ReadDiscoverReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public ReadDiscoverReq(Long r2, List<Long> r3, List<Long> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ReadDiscoverReq(Long r2, List<Long> r3, List<Long> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.uids = Internal.immutableCopyOf("uids", r3);
        this.block_uids = Internal.immutableCopyOf("block_uids", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReadDiscoverReq) == true) goto L8;
        return false;
    L8:
        ReadDiscoverReq r6 = (ReadDiscoverReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (this.uids.equals(r6.uids) == false) goto L17;
        if (this.block_uids.equals(r6.block_uids) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.uids.hashCode()) * 37) + this.block_uids.hashCode();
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
        r0.uid = this.uid.longValue();
        r0.uids = Internal.copyOf(this.uids);
        r0.block_uids = Internal.copyOf(this.block_uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
