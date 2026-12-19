package net.ihago.room.api.relationchainrrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetHomeRecGroupsReq extends AndroidMessage<GetHomeRecGroupsReq, Builder> {
    public static final ProtoAdapter<GetHomeRecGroupsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetHomeRecGroupsReq> CREATOR = null;
    public static final Long DEFAULT_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public final List<String> filter_cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long limit;

    public static final class Builder extends Message.Builder<GetHomeRecGroupsReq, Builder> {
        public List<String> filter_cids;
        public long limit;

        public Builder() {
            this.filter_cids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHomeRecGroupsReq build() {
            return new GetHomeRecGroupsReq(Long.valueOf(this.limit), this.filter_cids, super.buildUnknownFields());
        }

        public Builder filter_cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.filter_cids = r1;
            return this;
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetHomeRecGroupsReq> r0 = ProtoAdapter.newMessageAdapter(GetHomeRecGroupsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIMIT = 0L;
    }

    public GetHomeRecGroupsReq(Long r2, List<String> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetHomeRecGroupsReq(Long r2, List<String> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.limit = r2;
        this.filter_cids = Internal.immutableCopyOf("filter_cids", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHomeRecGroupsReq) == true) goto L8;
        return false;
    L8:
        GetHomeRecGroupsReq r6 = (GetHomeRecGroupsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.limit, r6.limit) == false) goto L15;
        if (this.filter_cids.equals(r6.filter_cids) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.limit;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.filter_cids.hashCode();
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
        r0.limit = this.limit.longValue();
        r0.filter_cids = Internal.copyOf(this.filter_cids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
