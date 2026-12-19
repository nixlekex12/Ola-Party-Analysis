package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCommonFollowListReq extends AndroidMessage<GetCommonFollowListReq, Builder> {
    public static final ProtoAdapter<GetCommonFollowListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetCommonFollowListReq> CREATOR = null;
    public static final Long DEFAULT_TARGET = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long target;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetCommonFollowListReq, Builder> {
        public Page page;
        public long target;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCommonFollowListReq build() {
            return new GetCommonFollowListReq(this.page, Long.valueOf(this.uid), Long.valueOf(this.target), super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder target(Long r3) {
            this.target = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetCommonFollowListReq> r0 = ProtoAdapter.newMessageAdapter(GetCommonFollowListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_TARGET = 0L;
    }

    public GetCommonFollowListReq(Page r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetCommonFollowListReq(Page r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.page = r2;
        this.uid = r3;
        this.target = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCommonFollowListReq) == true) goto L8;
        return false;
    L8:
        GetCommonFollowListReq r6 = (GetCommonFollowListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L17;
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.target, r6.target) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.target;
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
        r0.page = this.page;
        r0.uid = this.uid.longValue();
        r0.target = this.target.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
