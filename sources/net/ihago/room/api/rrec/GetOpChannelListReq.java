package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetOpChannelListReq extends AndroidMessage<GetOpChannelListReq, Builder> {
    public static final ProtoAdapter<GetOpChannelListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetOpChannelListReq> CREATOR = null;
    public static final Long DEFAULT_CARD_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long card_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> rids;

    public static final class Builder extends Message.Builder<GetOpChannelListReq, Builder> {
        public long card_id;
        public List<String> rids;

        public Builder() {
            this.rids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetOpChannelListReq build() {
            return new GetOpChannelListReq(this.rids, Long.valueOf(this.card_id), super.buildUnknownFields());
        }

        public Builder card_id(Long r3) {
            this.card_id = r3.longValue();
            return this;
        }

        public Builder rids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.rids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetOpChannelListReq> r0 = ProtoAdapter.newMessageAdapter(GetOpChannelListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CARD_ID = 0L;
    }

    public GetOpChannelListReq(List<String> r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetOpChannelListReq(List<String> r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.rids = Internal.immutableCopyOf("rids", r2);
        this.card_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetOpChannelListReq) == true) goto L8;
        return false;
    L8:
        GetOpChannelListReq r6 = (GetOpChannelListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.rids.equals(r6.rids) == false) goto L15;
        if (Internal.equals(this.card_id, r6.card_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.rids.hashCode()) * 37;
        Long r2 = this.card_id;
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
        r0.rids = Internal.copyOf(this.rids);
        r0.card_id = this.card_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
