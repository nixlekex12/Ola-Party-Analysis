package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PullFollowListReq extends AndroidMessage<PullFollowListReq, Builder> {
    public static final ProtoAdapter<PullFollowListReq> ADAPTER = null;
    public static final Parcelable.Creator<PullFollowListReq> CREATOR = null;
    public static final Long DEFAULT_CUR_PAGE = null;
    public static final Boolean DEFAULT_GET_RELATION = null;
    public static final Boolean DEFAULT_GET_TIME = null;
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long cur_page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean get_relation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean get_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long version;

    public static final class Builder extends Message.Builder<PullFollowListReq, Builder> {
        public long cur_page;
        public boolean get_relation;
        public boolean get_time;
        public long uid;
        public long version;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullFollowListReq build() {
            return new PullFollowListReq(Long.valueOf(this.uid), Long.valueOf(this.version), Long.valueOf(this.cur_page), Boolean.valueOf(this.get_relation), Boolean.valueOf(this.get_time), super.buildUnknownFields());
        }

        public Builder cur_page(Long r3) {
            this.cur_page = r3.longValue();
            return this;
        }

        public Builder get_relation(Boolean r1) {
            this.get_relation = r1.booleanValue();
            return this;
        }

        public Builder get_time(Boolean r1) {
            this.get_time = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PullFollowListReq> r0 = ProtoAdapter.newMessageAdapter(PullFollowListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_VERSION = 0L;
        DEFAULT_CUR_PAGE = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_GET_RELATION = r1;
        DEFAULT_GET_TIME = r1;
    }

    public PullFollowListReq(Long r8, Long r9, Long r10, Boolean r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PullFollowListReq(Long r2, Long r3, Long r4, Boolean r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.version = r3;
        this.cur_page = r4;
        this.get_relation = r5;
        this.get_time = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullFollowListReq) == true) goto L8;
        return false;
    L8:
        PullFollowListReq r6 = (PullFollowListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.version, r6.version) == false) goto L21;
        if (Internal.equals(this.cur_page, r6.cur_page) == false) goto L21;
        if (Internal.equals(this.get_relation, r6.get_relation) == false) goto L21;
        if (Internal.equals(this.get_time, r6.get_time) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.version;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.cur_page;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.get_relation;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.get_time;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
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
        r0.version = this.version.longValue();
        r0.cur_page = this.cur_page.longValue();
        r0.get_relation = this.get_relation.booleanValue();
        r0.get_time = this.get_time.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
