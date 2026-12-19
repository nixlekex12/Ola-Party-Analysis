package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PullNewFansAndFriendsReq extends AndroidMessage<PullNewFansAndFriendsReq, Builder> {
    public static final ProtoAdapter<PullNewFansAndFriendsReq> ADAPTER = null;
    public static final Parcelable.Creator<PullNewFansAndFriendsReq> CREATOR = null;
    public static final Long DEFAULT_FANS_TIMESTAMP = null;
    public static final Long DEFAULT_FRIENDS_TIMESTAMP = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long fans_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long friends_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<PullNewFansAndFriendsReq, Builder> {
        public long fans_timestamp;
        public long friends_timestamp;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullNewFansAndFriendsReq build() {
            return new PullNewFansAndFriendsReq(Long.valueOf(this.uid), Long.valueOf(this.fans_timestamp), Long.valueOf(this.friends_timestamp), super.buildUnknownFields());
        }

        public Builder fans_timestamp(Long r3) {
            this.fans_timestamp = r3.longValue();
            return this;
        }

        public Builder friends_timestamp(Long r3) {
            this.friends_timestamp = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PullNewFansAndFriendsReq> r0 = ProtoAdapter.newMessageAdapter(PullNewFansAndFriendsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_FANS_TIMESTAMP = 0L;
        DEFAULT_FRIENDS_TIMESTAMP = 0L;
    }

    public PullNewFansAndFriendsReq(Long r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PullNewFansAndFriendsReq(Long r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.fans_timestamp = r3;
        this.friends_timestamp = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullNewFansAndFriendsReq) == true) goto L8;
        return false;
    L8:
        PullNewFansAndFriendsReq r6 = (PullNewFansAndFriendsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.fans_timestamp, r6.fans_timestamp) == false) goto L17;
        if (Internal.equals(this.friends_timestamp, r6.friends_timestamp) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.fans_timestamp;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.friends_timestamp;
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
        r0.uid = this.uid.longValue();
        r0.fans_timestamp = this.fans_timestamp.longValue();
        r0.friends_timestamp = this.friends_timestamp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
