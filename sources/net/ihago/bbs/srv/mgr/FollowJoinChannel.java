package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class FollowJoinChannel extends AndroidMessage<FollowJoinChannel, Builder> {
    public static final ProtoAdapter<FollowJoinChannel> ADAPTER = null;
    public static final Parcelable.Creator<FollowJoinChannel> CREATOR = null;
    public static final Long DEFAULT_TOTAL_CHANNEL = null;
    public static final Long DEFAULT_TOTAL_JOIN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.Channel#ADAPTER", tag = 1)
    public final Channel channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long total_channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long total_join;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<FollowJoinChannel, Builder> {
        public Channel channel;
        public long total_channel;
        public long total_join;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FollowJoinChannel build() {
            return new FollowJoinChannel(this.channel, this.users, Long.valueOf(this.total_join), Long.valueOf(this.total_channel), super.buildUnknownFields());
        }

        public Builder channel(Channel r1) {
            this.channel = r1;
            return this;
        }

        public Builder total_channel(Long r3) {
            this.total_channel = r3.longValue();
            return this;
        }

        public Builder total_join(Long r3) {
            this.total_join = r3.longValue();
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FollowJoinChannel> r0 = ProtoAdapter.newMessageAdapter(FollowJoinChannel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL_JOIN = 0L;
        DEFAULT_TOTAL_CHANNEL = 0L;
    }

    public FollowJoinChannel(Channel r7, List<UserInfo> r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FollowJoinChannel(Channel r2, List<UserInfo> r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.channel = r2;
        this.users = Internal.immutableCopyOf("users", r3);
        this.total_join = r4;
        this.total_channel = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FollowJoinChannel) == true) goto L8;
        return false;
    L8:
        FollowJoinChannel r6 = (FollowJoinChannel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.channel, r6.channel) == false) goto L19;
        if (this.users.equals(r6.users) == false) goto L19;
        if (Internal.equals(this.total_join, r6.total_join) == false) goto L19;
        if (Internal.equals(this.total_channel, r6.total_channel) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Channel r2 = this.channel;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.users.hashCode()) * 37;
        Long r6 = this.total_join;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.total_channel;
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
        r0.channel = this.channel;
        r0.users = Internal.copyOf(this.users);
        r0.total_join = this.total_join.longValue();
        r0.total_channel = this.total_channel.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
