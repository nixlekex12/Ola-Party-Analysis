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
public final class FollowCreateChannel extends AndroidMessage<FollowCreateChannel, Builder> {
    public static final ProtoAdapter<FollowCreateChannel> ADAPTER = null;
    public static final Parcelable.Creator<FollowCreateChannel> CREATOR = null;
    public static final Boolean DEFAULT_ONLINE_STATUS = null;
    public static final Long DEFAULT_TOTAL_CHANNEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.Channel#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Channel> channels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean online_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long total_channel;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 2)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<FollowCreateChannel, Builder> {
        public List<Channel> channels;
        public boolean online_status;
        public long total_channel;
        public UserInfo user;

        public Builder() {
            this.channels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FollowCreateChannel build() {
            return new FollowCreateChannel(this.channels, this.user, Boolean.valueOf(this.online_status), Long.valueOf(this.total_channel), super.buildUnknownFields());
        }

        public Builder channels(List<Channel> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
            return this;
        }

        public Builder online_status(Boolean r1) {
            this.online_status = r1.booleanValue();
            return this;
        }

        public Builder total_channel(Long r3) {
            this.total_channel = r3.longValue();
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FollowCreateChannel> r0 = ProtoAdapter.newMessageAdapter(FollowCreateChannel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLINE_STATUS = Boolean.FALSE;
        DEFAULT_TOTAL_CHANNEL = 0L;
    }

    public FollowCreateChannel(List<Channel> r7, UserInfo r8, Boolean r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FollowCreateChannel(List<Channel> r2, UserInfo r3, Boolean r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.channels = Internal.immutableCopyOf("channels", r2);
        this.user = r3;
        this.online_status = r4;
        this.total_channel = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FollowCreateChannel) == true) goto L8;
        return false;
    L8:
        FollowCreateChannel r6 = (FollowCreateChannel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.channels.equals(r6.channels) == false) goto L19;
        if (Internal.equals(this.user, r6.user) == false) goto L19;
        if (Internal.equals(this.online_status, r6.online_status) == false) goto L19;
        if (Internal.equals(this.total_channel, r6.total_channel) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = ((unknownFields().hashCode() * 37) + this.channels.hashCode()) * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.online_status;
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
        r0.channels = Internal.copyOf(this.channels);
        r0.user = this.user;
        r0.online_status = this.online_status.booleanValue();
        r0.total_channel = this.total_channel.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
