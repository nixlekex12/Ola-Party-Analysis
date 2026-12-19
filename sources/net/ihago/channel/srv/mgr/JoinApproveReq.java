package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.ChannelMember;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class JoinApproveReq extends AndroidMessage<JoinApproveReq, Builder> {
    public static final ProtoAdapter<JoinApproveReq> ADAPTER = null;
    public static final Parcelable.Creator<JoinApproveReq> CREATOR = null;
    public static final Boolean DEFAULT_ACCEPT = null;
    public static final String DEFAULT_APPLY_ID = "";
    public static final String DEFAULT_REASON = "";
    public static final Boolean DEFAULT_REJECT_FOREVER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean accept;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String apply_id;

    @WireField(adapter = "biz.ChannelMember#ADAPTER", tag = 5)
    public final ChannelMember member;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean reject_forever;

    public static final class Builder extends Message.Builder<JoinApproveReq, Builder> {
        public boolean accept;
        public String apply_id;
        public ChannelMember member;
        public String reason;
        public boolean reject_forever;

        public Builder() {
        }

        public Builder accept(Boolean r1) {
            this.accept = r1.booleanValue();
            return this;
        }

        public Builder apply_id(String r1) {
            this.apply_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public JoinApproveReq build() {
            return new JoinApproveReq(this.apply_id, Boolean.valueOf(this.accept), this.member, Boolean.valueOf(this.reject_forever), this.reason, super.buildUnknownFields());
        }

        public Builder member(ChannelMember r1) {
            this.member = r1;
            return this;
        }

        public Builder reason(String r1) {
            this.reason = r1;
            return this;
        }

        public Builder reject_forever(Boolean r1) {
            this.reject_forever = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<JoinApproveReq> r0 = ProtoAdapter.newMessageAdapter(JoinApproveReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ACCEPT = r1;
        DEFAULT_REJECT_FOREVER = r1;
    }

    public JoinApproveReq(String r8, Boolean r9, ChannelMember r10, Boolean r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public JoinApproveReq(String r2, Boolean r3, ChannelMember r4, Boolean r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.apply_id = r2;
        this.accept = r3;
        this.member = r4;
        this.reject_forever = r5;
        this.reason = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof JoinApproveReq) == true) goto L8;
        return false;
    L8:
        JoinApproveReq r6 = (JoinApproveReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.apply_id, r6.apply_id) == false) goto L21;
        if (Internal.equals(this.accept, r6.accept) == false) goto L21;
        if (Internal.equals(this.member, r6.member) == false) goto L21;
        if (Internal.equals(this.reject_forever, r6.reject_forever) == false) goto L21;
        if (Internal.equals(this.reason, r6.reason) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.apply_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.accept;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ChannelMember r9 = this.member;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.reject_forever;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.reason;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.apply_id = this.apply_id;
        r0.accept = this.accept.booleanValue();
        r0.member = this.member;
        r0.reject_forever = this.reject_forever.booleanValue();
        r0.reason = this.reason;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
