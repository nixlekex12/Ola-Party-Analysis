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
public final class GetMemberListV2Req extends AndroidMessage<GetMemberListV2Req, Builder> {
    public static final ProtoAdapter<GetMemberListV2Req> ADAPTER = null;
    public static final Parcelable.Creator<GetMemberListV2Req> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_CID_VER = null;
    public static final String DEFAULT_PID = "";
    public static final Long DEFAULT_PID_VER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long cid_ver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String pid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long pid_ver;

    @WireField(adapter = "net.ihago.channel.srv.mgr.RetStatus#ADAPTER", tag = 4)
    public final RetStatus ret_status;

    @WireField(adapter = "biz.ChannelMember#ADAPTER", tag = 2)
    public final ChannelMember selector;

    public static final class Builder extends Message.Builder<GetMemberListV2Req, Builder> {
        public String cid;
        public long cid_ver;
        public String pid;
        public long pid_ver;
        public RetStatus ret_status;
        public ChannelMember selector;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMemberListV2Req build() {
            return new GetMemberListV2Req(this.cid, this.selector, this.ret_status, Long.valueOf(this.cid_ver), this.pid, Long.valueOf(this.pid_ver), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cid_ver(Long r3) {
            this.cid_ver = r3.longValue();
            return this;
        }

        public Builder pid(String r1) {
            this.pid = r1;
            return this;
        }

        public Builder pid_ver(Long r3) {
            this.pid_ver = r3.longValue();
            return this;
        }

        public Builder ret_status(RetStatus r1) {
            this.ret_status = r1;
            return this;
        }

        public Builder selector(ChannelMember r1) {
            this.selector = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMemberListV2Req> r0 = ProtoAdapter.newMessageAdapter(GetMemberListV2Req.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CID_VER = 0L;
        DEFAULT_PID_VER = 0L;
    }

    public GetMemberListV2Req(String r9, ChannelMember r10, RetStatus r11, Long r12, String r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetMemberListV2Req(String r2, ChannelMember r3, RetStatus r4, Long r5, String r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cid = r2;
        this.selector = r3;
        this.ret_status = r4;
        this.cid_ver = r5;
        this.pid = r6;
        this.pid_ver = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMemberListV2Req) == true) goto L8;
        return false;
    L8:
        GetMemberListV2Req r6 = (GetMemberListV2Req) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.selector, r6.selector) == false) goto L23;
        if (Internal.equals(this.ret_status, r6.ret_status) == false) goto L23;
        if (Internal.equals(this.cid_ver, r6.cid_ver) == false) goto L23;
        if (Internal.equals(this.pid, r6.pid) == false) goto L23;
        if (Internal.equals(this.pid_ver, r6.pid_ver) == false) goto L23;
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
        ChannelMember r6 = this.selector;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        RetStatus r9 = this.ret_status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.cid_ver;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.pid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.pid_ver;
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
        r0.selector = this.selector;
        r0.ret_status = this.ret_status;
        r0.cid_ver = this.cid_ver.longValue();
        r0.pid = this.pid;
        r0.pid_ver = this.pid_ver.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
