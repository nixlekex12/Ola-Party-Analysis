package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.ChannelMember;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMembersRes extends AndroidMessage<GetMembersRes, Builder> {
    public static final ProtoAdapter<GetMembersRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMembersRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.ChannelMember#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<ChannelMember> members;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMembersRes, Builder> {
        public List<ChannelMember> members;
        public Result result;

        public Builder() {
            this.members = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMembersRes build() {
            return new GetMembersRes(this.result, this.members, super.buildUnknownFields());
        }

        public Builder members(List<ChannelMember> r1) {
            Internal.checkElementsNotNull(r1);
            this.members = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMembersRes> r0 = ProtoAdapter.newMessageAdapter(GetMembersRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMembersRes(Result r2, List<ChannelMember> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetMembersRes(Result r2, List<ChannelMember> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.members = Internal.immutableCopyOf("members", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMembersRes) == true) goto L8;
        return false;
    L8:
        GetMembersRes r6 = (GetMembersRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.members.equals(r6.members) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.members.hashCode();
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
        r0.members = Internal.copyOf(this.members);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
