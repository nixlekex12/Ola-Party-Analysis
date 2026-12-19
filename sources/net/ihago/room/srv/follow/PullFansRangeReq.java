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
public final class PullFansRangeReq extends AndroidMessage<PullFansRangeReq, Builder> {
    public static final ProtoAdapter<PullFansRangeReq> ADAPTER = null;
    public static final Parcelable.Creator<PullFansRangeReq> CREATOR = null;
    public static final Boolean DEFAULT_GET_NEW_FANS_FLAG = null;
    public static final Boolean DEFAULT_GET_RELATION = null;
    public static final Long DEFAULT_NEXT = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean get_new_fans_flag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean get_relation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long next;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<PullFansRangeReq, Builder> {
        public boolean get_new_fans_flag;
        public boolean get_relation;
        public long next;
        public Page page;
        public long timestamp;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullFansRangeReq build() {
            return new PullFansRangeReq(Long.valueOf(this.uid), this.page, Long.valueOf(this.next), Long.valueOf(this.timestamp), Boolean.valueOf(this.get_relation), Boolean.valueOf(this.get_new_fans_flag), super.buildUnknownFields());
        }

        public Builder get_new_fans_flag(Boolean r1) {
            this.get_new_fans_flag = r1.booleanValue();
            return this;
        }

        public Builder get_relation(Boolean r1) {
            this.get_relation = r1.booleanValue();
            return this;
        }

        public Builder next(Long r3) {
            this.next = r3.longValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PullFansRangeReq> r0 = ProtoAdapter.newMessageAdapter(PullFansRangeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_NEXT = 0L;
        DEFAULT_TIMESTAMP = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_GET_RELATION = r1;
        DEFAULT_GET_NEW_FANS_FLAG = r1;
    }

    public PullFansRangeReq(Long r9, Page r10, Long r11, Long r12, Boolean r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public PullFansRangeReq(Long r2, Page r3, Long r4, Long r5, Boolean r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uid = r2;
        this.page = r3;
        this.next = r4;
        this.timestamp = r5;
        this.get_relation = r6;
        this.get_new_fans_flag = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullFansRangeReq) == true) goto L8;
        return false;
    L8:
        PullFansRangeReq r6 = (PullFansRangeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.page, r6.page) == false) goto L23;
        if (Internal.equals(this.next, r6.next) == false) goto L23;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L23;
        if (Internal.equals(this.get_relation, r6.get_relation) == false) goto L23;
        if (Internal.equals(this.get_new_fans_flag, r6.get_new_fans_flag) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.next;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.timestamp;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.get_relation;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.get_new_fans_flag;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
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
        r0.page = this.page;
        r0.next = this.next.longValue();
        r0.timestamp = this.timestamp.longValue();
        r0.get_relation = this.get_relation.booleanValue();
        r0.get_new_fans_flag = this.get_new_fans_flag.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
