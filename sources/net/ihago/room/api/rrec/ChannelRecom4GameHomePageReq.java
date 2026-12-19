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
public final class ChannelRecom4GameHomePageReq extends AndroidMessage<ChannelRecom4GameHomePageReq, Builder> {
    public static final ProtoAdapter<ChannelRecom4GameHomePageReq> ADAPTER = null;
    public static final Parcelable.Creator<ChannelRecom4GameHomePageReq> CREATOR = null;
    public static final Long DEFAULT_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> filter_cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> history_cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long limit;

    public static final class Builder extends Message.Builder<ChannelRecom4GameHomePageReq, Builder> {
        public List<String> filter_cids;
        public List<String> history_cids;
        public long limit;

        public Builder() {
            this.filter_cids = Internal.newMutableList();
            this.history_cids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelRecom4GameHomePageReq build() {
            return new ChannelRecom4GameHomePageReq(this.filter_cids, this.history_cids, Long.valueOf(this.limit), super.buildUnknownFields());
        }

        public Builder filter_cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.filter_cids = r1;
            return this;
        }

        public Builder history_cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.history_cids = r1;
            return this;
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelRecom4GameHomePageReq> r0 = ProtoAdapter.newMessageAdapter(ChannelRecom4GameHomePageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIMIT = 0L;
    }

    public ChannelRecom4GameHomePageReq(List<String> r2, List<String> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ChannelRecom4GameHomePageReq(List<String> r2, List<String> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.filter_cids = Internal.immutableCopyOf("filter_cids", r2);
        this.history_cids = Internal.immutableCopyOf("history_cids", r3);
        this.limit = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelRecom4GameHomePageReq) == true) goto L8;
        return false;
    L8:
        ChannelRecom4GameHomePageReq r6 = (ChannelRecom4GameHomePageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.filter_cids.equals(r6.filter_cids) == false) goto L17;
        if (this.history_cids.equals(r6.history_cids) == false) goto L17;
        if (Internal.equals(this.limit, r6.limit) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((((unknownFields().hashCode() * 37) + this.filter_cids.hashCode()) * 37) + this.history_cids.hashCode()) * 37;
        Long r2 = this.limit;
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
        r0.filter_cids = Internal.copyOf(this.filter_cids);
        r0.history_cids = Internal.copyOf(this.history_cids);
        r0.limit = this.limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
