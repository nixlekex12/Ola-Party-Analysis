package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PullFriendsRangeRes extends AndroidMessage<PullFriendsRangeRes, Builder> {
    public static final ProtoAdapter<PullFriendsRangeRes> ADAPTER = null;
    public static final Parcelable.Creator<PullFriendsRangeRes> CREATOR = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> new_friends;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long timestamp;

    @WireField(adapter = "net.ihago.room.srv.follow.FriendUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<FriendUserInfo> users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long version;

    public static final class Builder extends Message.Builder<PullFriendsRangeRes, Builder> {
        public List<Long> new_friends;
        public Page page;
        public Result result;
        public long timestamp;
        public List<FriendUserInfo> users;
        public long version;

        public Builder() {
            this.users = Internal.newMutableList();
            this.new_friends = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullFriendsRangeRes build() {
            return new PullFriendsRangeRes(this.result, this.page, this.users, this.new_friends, Long.valueOf(this.timestamp), Long.valueOf(this.version), super.buildUnknownFields());
        }

        public Builder new_friends(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.new_friends = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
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
        ProtoAdapter<PullFriendsRangeRes> r0 = ProtoAdapter.newMessageAdapter(PullFriendsRangeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TIMESTAMP = 0L;
        DEFAULT_VERSION = 0L;
    }

    public PullFriendsRangeRes(Result r9, Page r10, List<FriendUserInfo> r11, List<Long> r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public PullFriendsRangeRes(Result r2, Page r3, List<FriendUserInfo> r4, List<Long> r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.page = r3;
        this.users = Internal.immutableCopyOf("users", r4);
        this.new_friends = Internal.immutableCopyOf("new_friends", r5);
        this.timestamp = r6;
        this.version = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullFriendsRangeRes) == true) goto L8;
        return false;
    L8:
        PullFriendsRangeRes r6 = (PullFriendsRangeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.page, r6.page) == false) goto L23;
        if (this.users.equals(r6.users) == false) goto L23;
        if (this.new_friends.equals(r6.new_friends) == false) goto L23;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L23;
        if (Internal.equals(this.version, r6.version) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.users.hashCode()) * 37) + this.new_friends.hashCode()) * 37;
        Long r9 = this.timestamp;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.version;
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
        r0.result = this.result;
        r0.page = this.page;
        r0.users = Internal.copyOf(this.users);
        r0.new_friends = Internal.copyOf(this.new_friends);
        r0.timestamp = this.timestamp.longValue();
        r0.version = this.version.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
