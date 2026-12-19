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
public final class PullFollowRangeReq extends AndroidMessage<PullFollowRangeReq, Builder> {
    public static final ProtoAdapter<PullFollowRangeReq> ADAPTER = null;
    public static final Parcelable.Creator<PullFollowRangeReq> CREATOR = null;
    public static final Boolean DEFAULT_GET_RELATION = null;
    public static final Boolean DEFAULT_GET_TIME = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean get_relation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean get_time;

    @WireField(adapter = "common.Page#ADAPTER", tag = 3)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<PullFollowRangeReq, Builder> {
        public boolean get_relation;
        public boolean get_time;
        public Page page;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullFollowRangeReq build() {
            return new PullFollowRangeReq(Long.valueOf(this.uid), Boolean.valueOf(this.get_relation), this.page, Boolean.valueOf(this.get_time), super.buildUnknownFields());
        }

        public Builder get_relation(Boolean r1) {
            this.get_relation = r1.booleanValue();
            return this;
        }

        public Builder get_time(Boolean r1) {
            this.get_time = r1.booleanValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PullFollowRangeReq> r0 = ProtoAdapter.newMessageAdapter(PullFollowRangeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_GET_RELATION = r1;
        DEFAULT_GET_TIME = r1;
    }

    public PullFollowRangeReq(Long r7, Boolean r8, Page r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PullFollowRangeReq(Long r2, Boolean r3, Page r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.get_relation = r3;
        this.page = r4;
        this.get_time = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullFollowRangeReq) == true) goto L8;
        return false;
    L8:
        PullFollowRangeReq r6 = (PullFollowRangeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.get_relation, r6.get_relation) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (Internal.equals(this.get_time, r6.get_time) == false) goto L19;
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
        Boolean r6 = this.get_relation;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Page r9 = this.page;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.get_time;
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
        r0.get_relation = this.get_relation.booleanValue();
        r0.page = this.page;
        r0.get_time = this.get_time.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
