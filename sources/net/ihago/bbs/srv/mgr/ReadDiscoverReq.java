package net.ihago.bbs.srv.mgr;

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
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> blocked_uids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<ReadDiscoverReq, Builder> {
        public List<Long> blocked_uids;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
            this.blocked_uids = Internal.newMutableList();
        }

        public Builder blocked_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.blocked_uids = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReadDiscoverReq build() {
            return new ReadDiscoverReq(this.uids, this.blocked_uids, super.buildUnknownFields());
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
    }

    public ReadDiscoverReq(List<Long> r2, List<Long> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ReadDiscoverReq(List<Long> r2, List<Long> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.blocked_uids = Internal.immutableCopyOf("blocked_uids", r3);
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
    L15:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L15;
        if (this.blocked_uids.equals(r6.blocked_uids) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37) + this.blocked_uids.hashCode();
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
        r0.blocked_uids = Internal.copyOf(this.blocked_uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
