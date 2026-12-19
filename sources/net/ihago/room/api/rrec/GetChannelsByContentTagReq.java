package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetChannelsByContentTagReq extends AndroidMessage<GetChannelsByContentTagReq, Builder> {
    public static final ProtoAdapter<GetChannelsByContentTagReq> ADAPTER = null;
    public static final Parcelable.Creator<GetChannelsByContentTagReq> CREATOR = null;
    public static final Integer DEFAULT_OFFSET = null;
    public static final Integer DEFAULT_RET_NUM = null;
    public static final Long DEFAULT_TAG_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer ret_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tag_id;

    public static final class Builder extends Message.Builder<GetChannelsByContentTagReq, Builder> {
        public int offset;
        public int ret_num;
        public long tag_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetChannelsByContentTagReq build() {
            return new GetChannelsByContentTagReq(Long.valueOf(this.tag_id), Integer.valueOf(this.offset), Integer.valueOf(this.ret_num), super.buildUnknownFields());
        }

        public Builder offset(Integer r1) {
            this.offset = r1.intValue();
            return this;
        }

        public Builder ret_num(Integer r1) {
            this.ret_num = r1.intValue();
            return this;
        }

        public Builder tag_id(Long r3) {
            this.tag_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetChannelsByContentTagReq> r0 = ProtoAdapter.newMessageAdapter(GetChannelsByContentTagReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAG_ID = 0L;
        DEFAULT_OFFSET = 0;
        DEFAULT_RET_NUM = 0;
    }

    public GetChannelsByContentTagReq(Long r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetChannelsByContentTagReq(Long r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.tag_id = r2;
        this.offset = r3;
        this.ret_num = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetChannelsByContentTagReq) == true) goto L8;
        return false;
    L8:
        GetChannelsByContentTagReq r6 = (GetChannelsByContentTagReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.tag_id, r6.tag_id) == false) goto L17;
        if (Internal.equals(this.offset, r6.offset) == false) goto L17;
        if (Internal.equals(this.ret_num, r6.ret_num) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.tag_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.offset;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.ret_num;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tag_id = this.tag_id.longValue();
        r0.offset = this.offset.intValue();
        r0.ret_num = this.ret_num.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
