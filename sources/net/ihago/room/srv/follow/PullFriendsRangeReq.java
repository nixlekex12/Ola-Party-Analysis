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
public final class PullFriendsRangeReq extends AndroidMessage<PullFriendsRangeReq, Builder> {
    public static final ProtoAdapter<PullFriendsRangeReq> ADAPTER = null;
    public static final Parcelable.Creator<PullFriendsRangeReq> CREATOR = null;
    public static final Boolean DEFAULT_NOT_GET_NEW_FRIENDS = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean not_get_new_friends;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long version;

    public static final class Builder extends Message.Builder<PullFriendsRangeReq, Builder> {
        public boolean not_get_new_friends;
        public Page page;
        public long timestamp;
        public long uid;
        public long version;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullFriendsRangeReq build() {
            return new PullFriendsRangeReq(Long.valueOf(this.uid), this.page, Long.valueOf(this.timestamp), Boolean.valueOf(this.not_get_new_friends), Long.valueOf(this.version), super.buildUnknownFields());
        }

        public Builder not_get_new_friends(Boolean r1) {
            this.not_get_new_friends = r1.booleanValue();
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

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PullFriendsRangeReq> r0 = ProtoAdapter.newMessageAdapter(PullFriendsRangeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_TIMESTAMP = 0L;
        DEFAULT_NOT_GET_NEW_FRIENDS = Boolean.FALSE;
        DEFAULT_VERSION = 0L;
    }

    public PullFriendsRangeReq(Long r8, Page r9, Long r10, Boolean r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PullFriendsRangeReq(Long r2, Page r3, Long r4, Boolean r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.page = r3;
        this.timestamp = r4;
        this.not_get_new_friends = r5;
        this.version = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullFriendsRangeReq) == true) goto L8;
        return false;
    L8:
        PullFriendsRangeReq r6 = (PullFriendsRangeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L21;
        if (Internal.equals(this.not_get_new_friends, r6.not_get_new_friends) == false) goto L21;
        if (Internal.equals(this.version, r6.version) == false) goto L21;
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
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.timestamp;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.not_get_new_friends;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.version;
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
        r0.page = this.page;
        r0.timestamp = this.timestamp.longValue();
        r0.not_get_new_friends = this.not_get_new_friends.booleanValue();
        r0.version = this.version.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
