package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PullFriendsRes extends AndroidMessage<PullFriendsRes, Builder> {
    public static final ProtoAdapter<PullFriendsRes> ADAPTER = null;
    public static final Parcelable.Creator<PullFriendsRes> CREATOR = null;
    public static final Boolean DEFAULT_FIRST = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean first;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 13)
    public final List<Long> new_friends;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 10)
    public final List<Long> uids;

    @WireField(adapter = "net.ihago.room.srv.follow.FriendUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 15)
    public final List<FriendUserInfo> users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long version;

    public static final class Builder extends Message.Builder<PullFriendsRes, Builder> {
        public boolean first;
        public List<Long> new_friends;
        public Result res;
        public long timestamp;
        public List<Long> uids;
        public List<FriendUserInfo> users;
        public long version;

        public Builder() {
            this.uids = Internal.newMutableList();
            this.new_friends = Internal.newMutableList();
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullFriendsRes build() {
            return new PullFriendsRes(this.res, this.uids, Long.valueOf(this.version), Boolean.valueOf(this.first), this.new_friends, Long.valueOf(this.timestamp), this.users, super.buildUnknownFields());
        }

        public Builder first(Boolean r1) {
            this.first = r1.booleanValue();
            return this;
        }

        public Builder new_friends(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.new_friends = r1;
            return this;
        }

        public Builder res(Result r1) {
            this.res = r1;
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }

        public Builder users(List<FriendUserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PullFriendsRes> r0 = ProtoAdapter.newMessageAdapter(PullFriendsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VERSION = 0L;
        DEFAULT_FIRST = Boolean.FALSE;
        DEFAULT_TIMESTAMP = 0L;
    }

    public PullFriendsRes(Result r10, List<Long> r11, Long r12, Boolean r13, List<Long> r14, Long r15, List<FriendUserInfo> r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public PullFriendsRes(Result r2, List<Long> r3, Long r4, Boolean r5, List<Long> r6, Long r7, List<FriendUserInfo> r8, ByteString r9) {
        super(ADAPTER, r9);
        this.res = r2;
        this.uids = Internal.immutableCopyOf("uids", r3);
        this.version = r4;
        this.first = r5;
        this.new_friends = Internal.immutableCopyOf("new_friends", r6);
        this.timestamp = r7;
        this.users = Internal.immutableCopyOf("users", r8);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullFriendsRes) == true) goto L8;
        return false;
    L8:
        PullFriendsRes r6 = (PullFriendsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.res, r6.res) == false) goto L25;
        if (this.uids.equals(r6.uids) == false) goto L25;
        if (Internal.equals(this.version, r6.version) == false) goto L25;
        if (Internal.equals(this.first, r6.first) == false) goto L25;
        if (this.new_friends.equals(r6.new_friends) == false) goto L25;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L25;
        if (this.users.equals(r6.users) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.res;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.uids.hashCode()) * 37;
        Long r6 = this.version;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.first;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.new_friends.hashCode()) * 37;
        Long r12 = this.timestamp;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.users.hashCode();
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
        r0.res = this.res;
        r0.uids = Internal.copyOf(this.uids);
        r0.version = this.version.longValue();
        r0.first = this.first.booleanValue();
        r0.new_friends = Internal.copyOf(this.new_friends);
        r0.timestamp = this.timestamp.longValue();
        r0.users = Internal.copyOf(this.users);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
