package net.ihago.space.ktv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserPopSubRankPageReq extends AndroidMessage<GetUserPopSubRankPageReq, Builder> {
    public static final ProtoAdapter<GetUserPopSubRankPageReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserPopSubRankPageReq> CREATOR = null;
    public static final Integer DEFAULT_RANK_TYPE = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 11)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer rank_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetUserPopSubRankPageReq, Builder> {
        public Page page;
        public int rank_type;
        public String room_id;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserPopSubRankPageReq build() {
            return new GetUserPopSubRankPageReq(Long.valueOf(this.uid), Integer.valueOf(this.rank_type), this.room_id, this.page, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder rank_type(Integer r1) {
            this.rank_type = r1.intValue();
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserPopSubRankPageReq> r0 = ProtoAdapter.newMessageAdapter(GetUserPopSubRankPageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_RANK_TYPE = 0;
    }

    public GetUserPopSubRankPageReq(Long r7, Integer r8, String r9, Page r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetUserPopSubRankPageReq(Long r2, Integer r3, String r4, Page r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.rank_type = r3;
        this.room_id = r4;
        this.page = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserPopSubRankPageReq) == true) goto L8;
        return false;
    L8:
        GetUserPopSubRankPageReq r6 = (GetUserPopSubRankPageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.rank_type, r6.rank_type) == false) goto L19;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.rank_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.room_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Page r12 = this.page;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.rank_type = this.rank_type.intValue();
        r0.room_id = this.room_id;
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
