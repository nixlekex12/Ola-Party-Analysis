package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.ChannelMember;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMemberListReq extends AndroidMessage<GetMemberListReq, Builder> {
    public static final ProtoAdapter<GetMemberListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetMemberListReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Integer DEFAULT_ROLE = null;
    public static final Long DEFAULT_VER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "common.Page#ADAPTER", tag = 3)
    public final Page page;

    @WireField(adapter = "net.ihago.channel.srv.mgr.RetStatus#ADAPTER", tag = 6)
    public final RetStatus ret_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer role;

    @WireField(adapter = "biz.ChannelMember#ADAPTER", tag = 4)
    public final ChannelMember selector;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long ver;

    public static final class Builder extends Message.Builder<GetMemberListReq, Builder> {
        public String cid;
        public Page page;
        public RetStatus ret_status;
        public int role;
        public ChannelMember selector;
        public long ver;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMemberListReq build() {
            return new GetMemberListReq(this.cid, Long.valueOf(this.ver), this.page, this.selector, Integer.valueOf(this.role), this.ret_status, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder ret_status(RetStatus r1) {
            this.ret_status = r1;
            return this;
        }

        public Builder role(Integer r1) {
            this.role = r1.intValue();
            return this;
        }

        public Builder selector(ChannelMember r1) {
            this.selector = r1;
            return this;
        }

        public Builder ver(Long r3) {
            this.ver = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetMemberListReq> r0 = ProtoAdapter.newMessageAdapter(GetMemberListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VER = 0L;
        DEFAULT_ROLE = 0;
    }

    public GetMemberListReq(String r9, Long r10, Page r11, ChannelMember r12, Integer r13, RetStatus r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetMemberListReq(String r2, Long r3, Page r4, ChannelMember r5, Integer r6, RetStatus r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cid = r2;
        this.ver = r3;
        this.page = r4;
        this.selector = r5;
        this.role = r6;
        this.ret_status = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMemberListReq) == true) goto L8;
        return false;
    L8:
        GetMemberListReq r6 = (GetMemberListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.ver, r6.ver) == false) goto L23;
        if (Internal.equals(this.page, r6.page) == false) goto L23;
        if (Internal.equals(this.selector, r6.selector) == false) goto L23;
        if (Internal.equals(this.role, r6.role) == false) goto L23;
        if (Internal.equals(this.ret_status, r6.ret_status) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.ver;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Page r9 = this.page;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ChannelMember r12 = this.selector;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.role;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        RetStatus r18 = this.ret_status;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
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
        r0.ver = this.ver.longValue();
        r0.page = this.page;
        r0.selector = this.selector;
        r0.role = this.role.intValue();
        r0.ret_status = this.ret_status;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
