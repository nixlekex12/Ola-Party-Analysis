package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PullNoticeChannelListReq extends AndroidMessage<PullNoticeChannelListReq, Builder> {
    public static final ProtoAdapter<PullNoticeChannelListReq> ADAPTER = null;
    public static final Parcelable.Creator<PullNoticeChannelListReq> CREATOR = null;
    public static final Integer DEFAULT_LIMIT = null;
    public static final Boolean DEFAULT_NEED_FRIENDS = null;
    public static final Boolean DEFAULT_ONLYNOLOCK = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean need_friends;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean onlyNoLock;

    @WireField(adapter = "net.ihago.room.srv.follow.User#ADAPTER", tag = 1)
    public final User user;

    public static final class Builder extends Message.Builder<PullNoticeChannelListReq, Builder> {
        public int limit;
        public boolean need_friends;
        public boolean onlyNoLock;
        public User user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullNoticeChannelListReq build() {
            return new PullNoticeChannelListReq(this.user, Integer.valueOf(this.limit), Boolean.valueOf(this.onlyNoLock), Boolean.valueOf(this.need_friends), super.buildUnknownFields());
        }

        public Builder limit(Integer r1) {
            this.limit = r1.intValue();
            return this;
        }

        public Builder need_friends(Boolean r1) {
            this.need_friends = r1.booleanValue();
            return this;
        }

        public Builder onlyNoLock(Boolean r1) {
            this.onlyNoLock = r1.booleanValue();
            return this;
        }

        public Builder user(User r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PullNoticeChannelListReq> r0 = ProtoAdapter.newMessageAdapter(PullNoticeChannelListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIMIT = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ONLYNOLOCK = r1;
        DEFAULT_NEED_FRIENDS = r1;
    }

    public PullNoticeChannelListReq(User r7, Integer r8, Boolean r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PullNoticeChannelListReq(User r2, Integer r3, Boolean r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.user = r2;
        this.limit = r3;
        this.onlyNoLock = r4;
        this.need_friends = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullNoticeChannelListReq) == true) goto L8;
        return false;
    L8:
        PullNoticeChannelListReq r6 = (PullNoticeChannelListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L19;
        if (Internal.equals(this.limit, r6.limit) == false) goto L19;
        if (Internal.equals(this.onlyNoLock, r6.onlyNoLock) == false) goto L19;
        if (Internal.equals(this.need_friends, r6.need_friends) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        User r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.limit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.onlyNoLock;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.need_friends;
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
        r0.user = this.user;
        r0.limit = this.limit.intValue();
        r0.onlyNoLock = this.onlyNoLock.booleanValue();
        r0.need_friends = this.need_friends.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
