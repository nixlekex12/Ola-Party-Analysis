package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import biz.ChannelMember;
import biz.PluginInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserJoinedRes extends AndroidMessage<GetUserJoinedRes, Builder> {
    public static final ProtoAdapter<GetUserJoinedRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserJoinedRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.GetUserJoinedRes$ChannelMemberAndCID#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<ChannelMemberAndCID> channel_members;

    @WireField(adapter = "biz.CInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<CInfo> cinfos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REPEATED, tag = 15)
    public final List<Boolean> is_common_channels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REPEATED, tag = 14)
    public final List<Boolean> is_video_anchor;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 12)
    public final List<Integer> role_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 13)
    public final List<Integer> role_limit;

    public static final class Builder extends Message.Builder<GetUserJoinedRes, Builder> {
        public List<ChannelMemberAndCID> channel_members;
        public List<CInfo> cinfos;
        public List<Boolean> is_common_channels;
        public List<Boolean> is_video_anchor;
        public Result result;
        public List<Integer> role_count;
        public List<Integer> role_limit;

        public Builder() {
            this.cinfos = Internal.newMutableList();
            this.channel_members = Internal.newMutableList();
            this.role_count = Internal.newMutableList();
            this.role_limit = Internal.newMutableList();
            this.is_video_anchor = Internal.newMutableList();
            this.is_common_channels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserJoinedRes build() {
            return new GetUserJoinedRes(this.result, this.cinfos, this.channel_members, this.role_count, this.role_limit, this.is_video_anchor, this.is_common_channels, super.buildUnknownFields());
        }

        public Builder channel_members(List<ChannelMemberAndCID> r1) {
            Internal.checkElementsNotNull(r1);
            this.channel_members = r1;
            return this;
        }

        public Builder cinfos(List<CInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.cinfos = r1;
            return this;
        }

        public Builder is_common_channels(List<Boolean> r1) {
            Internal.checkElementsNotNull(r1);
            this.is_common_channels = r1;
            return this;
        }

        public Builder is_video_anchor(List<Boolean> r1) {
            Internal.checkElementsNotNull(r1);
            this.is_video_anchor = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder role_count(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.role_count = r1;
            return this;
        }

        public Builder role_limit(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.role_limit = r1;
            return this;
        }
    }

    public static final class ChannelMemberAndCID extends AndroidMessage<ChannelMemberAndCID, Builder> {
        public static final ProtoAdapter<ChannelMemberAndCID> ADAPTER = null;
        public static final Parcelable.Creator<ChannelMemberAndCID> CREATOR = null;
        public static final String DEFAULT_CID = "";
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String cid;

        @WireField(adapter = "biz.ChannelMember#ADAPTER", tag = 2)
        public final ChannelMember member;

        @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 3)
        public final PluginInfo plugin_info;

        public static final class Builder extends Message.Builder<ChannelMemberAndCID, Builder> {
            public String cid;
            public ChannelMember member;
            public PluginInfo plugin_info;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public ChannelMemberAndCID build() {
                return new ChannelMemberAndCID(this.cid, this.member, this.plugin_info, super.buildUnknownFields());
            }

            public Builder cid(String r1) {
                this.cid = r1;
                return this;
            }

            public Builder member(ChannelMember r1) {
                this.member = r1;
                return this;
            }

            public Builder plugin_info(PluginInfo r1) {
                this.plugin_info = r1;
                return this;
            }
        }

        static {
            ProtoAdapter<ChannelMemberAndCID> r0 = ProtoAdapter.newMessageAdapter(ChannelMemberAndCID.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
        }

        public ChannelMemberAndCID(String r2, ChannelMember r3, PluginInfo r4) {
            this(r2, r3, r4, ByteString.EMPTY);
        }

        public ChannelMemberAndCID(String r2, ChannelMember r3, PluginInfo r4, ByteString r5) {
            super(ADAPTER, r5);
            this.cid = r2;
            this.member = r3;
            this.plugin_info = r4;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof ChannelMemberAndCID) == true) goto L8;
            return false;
        L8:
            ChannelMemberAndCID r6 = (ChannelMemberAndCID) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L17:
            return false;
        L11:
            if (Internal.equals(this.cid, r6.cid) == false) goto L17;
            if (Internal.equals(this.member, r6.member) == false) goto L17;
            if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L17;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L17;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.cid;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            ChannelMember r6 = this.member;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            PluginInfo r9 = this.plugin_info;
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
            r0.cid = this.cid;
            r0.member = this.member;
            r0.plugin_info = this.plugin_info;
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<GetUserJoinedRes> r0 = ProtoAdapter.newMessageAdapter(GetUserJoinedRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUserJoinedRes(Result r10, List<CInfo> r11, List<ChannelMemberAndCID> r12, List<Integer> r13, List<Integer> r14, List<Boolean> r15, List<Boolean> r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetUserJoinedRes(Result r2, List<CInfo> r3, List<ChannelMemberAndCID> r4, List<Integer> r5, List<Integer> r6, List<Boolean> r7, List<Boolean> r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.cinfos = Internal.immutableCopyOf("cinfos", r3);
        this.channel_members = Internal.immutableCopyOf("channel_members", r4);
        this.role_count = Internal.immutableCopyOf("role_count", r5);
        this.role_limit = Internal.immutableCopyOf("role_limit", r6);
        this.is_video_anchor = Internal.immutableCopyOf("is_video_anchor", r7);
        this.is_common_channels = Internal.immutableCopyOf("is_common_channels", r8);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserJoinedRes) == true) goto L8;
        return false;
    L8:
        GetUserJoinedRes r6 = (GetUserJoinedRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (this.cinfos.equals(r6.cinfos) == false) goto L25;
        if (this.channel_members.equals(r6.channel_members) == false) goto L25;
        if (this.role_count.equals(r6.role_count) == false) goto L25;
        if (this.role_limit.equals(r6.role_limit) == false) goto L25;
        if (this.is_video_anchor.equals(r6.is_video_anchor) == false) goto L25;
        if (this.is_common_channels.equals(r6.is_common_channels) == false) goto L25;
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
        int r4 = ((((((((((((r1 + r3) * 37) + this.cinfos.hashCode()) * 37) + this.channel_members.hashCode()) * 37) + this.role_count.hashCode()) * 37) + this.role_limit.hashCode()) * 37) + this.is_video_anchor.hashCode()) * 37) + this.is_common_channels.hashCode();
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
        r0.cinfos = Internal.copyOf(this.cinfos);
        r0.channel_members = Internal.copyOf(this.channel_members);
        r0.role_count = Internal.copyOf(this.role_count);
        r0.role_limit = Internal.copyOf(this.role_limit);
        r0.is_video_anchor = Internal.copyOf(this.is_video_anchor);
        r0.is_common_channels = Internal.copyOf(this.is_common_channels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
