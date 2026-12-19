package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetFollowTabMoreRes extends AndroidMessage<GetFollowTabMoreRes, Builder> {
    public static final ProtoAdapter<GetFollowTabMoreRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFollowTabMoreRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.ChannelAct#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<ChannelAct> channel_act;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.FollowCard#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<FollowCard> follow_card;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.FollowCreateChannel#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<FollowCreateChannel> follow_create_channel;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.FollowJoinChannel#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<FollowJoinChannel> follow_join_channel;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetFollowTabMoreRes, Builder> {
        public List<ChannelAct> channel_act;
        public List<FollowCard> follow_card;
        public List<FollowCreateChannel> follow_create_channel;
        public List<FollowJoinChannel> follow_join_channel;
        public Result result;

        public Builder() {
            this.channel_act = Internal.newMutableList();
            this.follow_card = Internal.newMutableList();
            this.follow_create_channel = Internal.newMutableList();
            this.follow_join_channel = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFollowTabMoreRes build() {
            return new GetFollowTabMoreRes(this.result, this.channel_act, this.follow_card, this.follow_create_channel, this.follow_join_channel, super.buildUnknownFields());
        }

        public Builder channel_act(List<ChannelAct> r1) {
            Internal.checkElementsNotNull(r1);
            this.channel_act = r1;
            return this;
        }

        public Builder follow_card(List<FollowCard> r1) {
            Internal.checkElementsNotNull(r1);
            this.follow_card = r1;
            return this;
        }

        public Builder follow_create_channel(List<FollowCreateChannel> r1) {
            Internal.checkElementsNotNull(r1);
            this.follow_create_channel = r1;
            return this;
        }

        public Builder follow_join_channel(List<FollowJoinChannel> r1) {
            Internal.checkElementsNotNull(r1);
            this.follow_join_channel = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFollowTabMoreRes> r0 = ProtoAdapter.newMessageAdapter(GetFollowTabMoreRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFollowTabMoreRes(Result r8, List<ChannelAct> r9, List<FollowCard> r10, List<FollowCreateChannel> r11, List<FollowJoinChannel> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetFollowTabMoreRes(Result r2, List<ChannelAct> r3, List<FollowCard> r4, List<FollowCreateChannel> r5, List<FollowJoinChannel> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.channel_act = Internal.immutableCopyOf("channel_act", r3);
        this.follow_card = Internal.immutableCopyOf("follow_card", r4);
        this.follow_create_channel = Internal.immutableCopyOf("follow_create_channel", r5);
        this.follow_join_channel = Internal.immutableCopyOf("follow_join_channel", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFollowTabMoreRes) == true) goto L8;
        return false;
    L8:
        GetFollowTabMoreRes r6 = (GetFollowTabMoreRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.channel_act.equals(r6.channel_act) == false) goto L21;
        if (this.follow_card.equals(r6.follow_card) == false) goto L21;
        if (this.follow_create_channel.equals(r6.follow_create_channel) == false) goto L21;
        if (this.follow_join_channel.equals(r6.follow_join_channel) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((((((r1 + r3) * 37) + this.channel_act.hashCode()) * 37) + this.follow_card.hashCode()) * 37) + this.follow_create_channel.hashCode()) * 37) + this.follow_join_channel.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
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
        r0.channel_act = Internal.copyOf(this.channel_act);
        r0.follow_card = Internal.copyOf(this.follow_card);
        r0.follow_create_channel = Internal.copyOf(this.follow_create_channel);
        r0.follow_join_channel = Internal.copyOf(this.follow_join_channel);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
