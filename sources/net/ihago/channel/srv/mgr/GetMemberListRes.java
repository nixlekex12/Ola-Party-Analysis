package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.ChannelMember;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import net.ihago.online.srv.online.OnlineStatus;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMemberListRes extends AndroidMessage<GetMemberListRes, Builder> {
    public static final ProtoAdapter<GetMemberListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMemberListRes> CREATOR = null;
    public static final Long DEFAULT_VER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.ChannelMember#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<ChannelMember> members;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.online.srv.online.OnlineStatus#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<OnlineStatus> party_status;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long ver;

    public static final class Builder extends Message.Builder<GetMemberListRes, Builder> {
        public List<ChannelMember> members;
        public Page page;
        public List<OnlineStatus> party_status;
        public Result result;
        public long ver;

        public Builder() {
            this.members = Internal.newMutableList();
            this.party_status = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMemberListRes build() {
            return new GetMemberListRes(this.result, this.page, Long.valueOf(this.ver), this.members, this.party_status, super.buildUnknownFields());
        }

        public Builder members(List<ChannelMember> r1) {
            Internal.checkElementsNotNull(r1);
            this.members = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder party_status(List<OnlineStatus> r1) {
            Internal.checkElementsNotNull(r1);
            this.party_status = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder ver(Long r3) {
            this.ver = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetMemberListRes> r0 = ProtoAdapter.newMessageAdapter(GetMemberListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VER = 0L;
    }

    public GetMemberListRes(Result r8, Page r9, Long r10, List<ChannelMember> r11, List<OnlineStatus> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetMemberListRes(Result r2, Page r3, Long r4, List<ChannelMember> r5, List<OnlineStatus> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.page = r3;
        this.ver = r4;
        this.members = Internal.immutableCopyOf("members", r5);
        this.party_status = Internal.immutableCopyOf("party_status", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMemberListRes) == true) goto L8;
        return false;
    L8:
        GetMemberListRes r6 = (GetMemberListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (Internal.equals(this.ver, r6.ver) == false) goto L21;
        if (this.members.equals(r6.members) == false) goto L21;
        if (this.party_status.equals(r6.party_status) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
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
        int r8 = (r5 + r7) * 37;
        Long r9 = this.ver;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((((r8 + r3) * 37) + this.members.hashCode()) * 37) + this.party_status.hashCode();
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
        r0.result = this.result;
        r0.page = this.page;
        r0.ver = this.ver.longValue();
        r0.members = Internal.copyOf(this.members);
        r0.party_status = Internal.copyOf(this.party_status);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
