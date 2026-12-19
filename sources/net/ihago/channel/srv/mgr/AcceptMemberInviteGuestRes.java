package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.ChannelMember;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AcceptMemberInviteGuestRes extends AndroidMessage<AcceptMemberInviteGuestRes, Builder> {
    public static final ProtoAdapter<AcceptMemberInviteGuestRes> ADAPTER = null;
    public static final Parcelable.Creator<AcceptMemberInviteGuestRes> CREATOR = null;
    public static final Integer DEFAULT_LEAVE_FAMILY_FROZE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer leave_family_froze;

    @WireField(adapter = "biz.ChannelMember#ADAPTER", tag = 10)
    public final ChannelMember member;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<AcceptMemberInviteGuestRes, Builder> {
        public int leave_family_froze;
        public ChannelMember member;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AcceptMemberInviteGuestRes build() {
            return new AcceptMemberInviteGuestRes(this.result, this.member, Integer.valueOf(this.leave_family_froze), super.buildUnknownFields());
        }

        public Builder leave_family_froze(Integer r1) {
            this.leave_family_froze = r1.intValue();
            return this;
        }

        public Builder member(ChannelMember r1) {
            this.member = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AcceptMemberInviteGuestRes> r0 = ProtoAdapter.newMessageAdapter(AcceptMemberInviteGuestRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEAVE_FAMILY_FROZE = 0;
    }

    public AcceptMemberInviteGuestRes(Result r2, ChannelMember r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AcceptMemberInviteGuestRes(Result r2, ChannelMember r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.member = r3;
        this.leave_family_froze = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AcceptMemberInviteGuestRes) == true) goto L8;
        return false;
    L8:
        AcceptMemberInviteGuestRes r6 = (AcceptMemberInviteGuestRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.member, r6.member) == false) goto L17;
        if (Internal.equals(this.leave_family_froze, r6.leave_family_froze) == false) goto L17;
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
        ChannelMember r6 = this.member;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.leave_family_froze;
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
        r0.result = this.result;
        r0.member = this.member;
        r0.leave_family_froze = this.leave_family_froze.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
