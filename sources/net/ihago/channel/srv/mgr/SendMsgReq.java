package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.IMMsgSection;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendMsgReq extends AndroidMessage<SendMsgReq, Builder> {
    public static final ProtoAdapter<SendMsgReq> ADAPTER = null;
    public static final Parcelable.Creator<SendMsgReq> CREATOR = null;
    public static final String DEFAULT_ACK_MSG_ID = "";
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CSEQ = "";
    public static final String DEFAULT_NICK = "";
    public static final String DEFAULT_SOURCE = "";
    public static final String DEFAULT_TO_CID = "";
    public static final Long DEFAULT_TO_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String ack_msg_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cseq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String nick;

    @WireField(adapter = "net.ihago.channel.srv.mgr.RobotIns#ADAPTER", tag = 9)
    public final RobotIns robotIns;

    @WireField(adapter = "biz.IMMsgSection#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<IMMsgSection> sections;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String to_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long to_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 7)
    public final List<Long> to_uids;

    public static final class Builder extends Message.Builder<SendMsgReq, Builder> {
        public String ack_msg_id;
        public String avatar;
        public String cseq;
        public String nick;
        public RobotIns robotIns;
        public List<IMMsgSection> sections;
        public String source;
        public String to_cid;
        public long to_uid;
        public List<Long> to_uids;

        public Builder() {
            this.sections = Internal.newMutableList();
            this.to_uids = Internal.newMutableList();
        }

        public Builder ack_msg_id(String r1) {
            this.ack_msg_id = r1;
            return this;
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendMsgReq build() {
            return new SendMsgReq(Long.valueOf(this.to_uid), this.to_cid, this.cseq, this.sections, this.nick, this.avatar, this.to_uids, this.source, this.robotIns, this.ack_msg_id, super.buildUnknownFields());
        }

        public Builder cseq(String r1) {
            this.cseq = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder robotIns(RobotIns r1) {
            this.robotIns = r1;
            return this;
        }

        public Builder sections(List<IMMsgSection> r1) {
            Internal.checkElementsNotNull(r1);
            this.sections = r1;
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }

        public Builder to_cid(String r1) {
            this.to_cid = r1;
            return this;
        }

        public Builder to_uid(Long r3) {
            this.to_uid = r3.longValue();
            return this;
        }

        public Builder to_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.to_uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendMsgReq> r0 = ProtoAdapter.newMessageAdapter(SendMsgReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TO_UID = 0L;
    }

    public SendMsgReq(Long r13, String r14, String r15, List<IMMsgSection> r16, String r17, String r18, List<Long> r19, String r20, RobotIns r21, String r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public SendMsgReq(Long r2, String r3, String r4, List<IMMsgSection> r5, String r6, String r7, List<Long> r8, String r9, RobotIns r10, String r11, ByteString r12) {
        super(ADAPTER, r12);
        this.to_uid = r2;
        this.to_cid = r3;
        this.cseq = r4;
        this.sections = Internal.immutableCopyOf("sections", r5);
        this.nick = r6;
        this.avatar = r7;
        this.to_uids = Internal.immutableCopyOf("to_uids", r8);
        this.source = r9;
        this.robotIns = r10;
        this.ack_msg_id = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendMsgReq) == true) goto L8;
        return false;
    L8:
        SendMsgReq r6 = (SendMsgReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.to_uid, r6.to_uid) == false) goto L31;
        if (Internal.equals(this.to_cid, r6.to_cid) == false) goto L31;
        if (Internal.equals(this.cseq, r6.cseq) == false) goto L31;
        if (this.sections.equals(r6.sections) == false) goto L31;
        if (Internal.equals(this.nick, r6.nick) == false) goto L31;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L31;
        if (this.to_uids.equals(r6.to_uids) == false) goto L31;
        if (Internal.equals(this.source, r6.source) == false) goto L31;
        if (Internal.equals(this.robotIns, r6.robotIns) == false) goto L31;
        if (Internal.equals(this.ack_msg_id, r6.ack_msg_id) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.to_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.to_cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.cseq;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.sections.hashCode()) * 37;
        String r12 = this.nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.avatar;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.to_uids.hashCode()) * 37;
        String r18 = this.source;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        RobotIns r21 = this.robotIns;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.ack_msg_id;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.to_uid = this.to_uid.longValue();
        r0.to_cid = this.to_cid;
        r0.cseq = this.cseq;
        r0.sections = Internal.copyOf(this.sections);
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.to_uids = Internal.copyOf(this.to_uids);
        r0.source = this.source;
        r0.robotIns = this.robotIns;
        r0.ack_msg_id = this.ack_msg_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
