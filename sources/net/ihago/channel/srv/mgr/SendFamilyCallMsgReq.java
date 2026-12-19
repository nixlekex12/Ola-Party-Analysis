package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.IMMsgSection;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendFamilyCallMsgReq extends AndroidMessage<SendFamilyCallMsgReq, Builder> {
    public static final ProtoAdapter<SendFamilyCallMsgReq> ADAPTER = null;
    public static final Parcelable.Creator<SendFamilyCallMsgReq> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CSEQ = "";
    public static final String DEFAULT_NICK = "";
    public static final String DEFAULT_TO_FID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cseq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String nick;

    @WireField(adapter = "biz.IMMsgSection#ADAPTER", tag = 3)
    public final IMMsgSection section;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String to_fid;

    public static final class Builder extends Message.Builder<SendFamilyCallMsgReq, Builder> {
        public String avatar;
        public String cseq;
        public String nick;
        public IMMsgSection section;
        public String to_fid;

        public Builder() {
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
        public SendFamilyCallMsgReq build() {
            return new SendFamilyCallMsgReq(this.to_fid, this.cseq, this.section, this.nick, this.avatar, super.buildUnknownFields());
        }

        public Builder cseq(String r1) {
            this.cseq = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder section(IMMsgSection r1) {
            this.section = r1;
            return this;
        }

        public Builder to_fid(String r1) {
            this.to_fid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendFamilyCallMsgReq> r0 = ProtoAdapter.newMessageAdapter(SendFamilyCallMsgReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SendFamilyCallMsgReq(String r8, String r9, IMMsgSection r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public SendFamilyCallMsgReq(String r2, String r3, IMMsgSection r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.to_fid = r2;
        this.cseq = r3;
        this.section = r4;
        this.nick = r5;
        this.avatar = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendFamilyCallMsgReq) == true) goto L8;
        return false;
    L8:
        SendFamilyCallMsgReq r6 = (SendFamilyCallMsgReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.to_fid, r6.to_fid) == false) goto L21;
        if (Internal.equals(this.cseq, r6.cseq) == false) goto L21;
        if (Internal.equals(this.section, r6.section) == false) goto L21;
        if (Internal.equals(this.nick, r6.nick) == false) goto L21;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.to_fid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cseq;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        IMMsgSection r9 = this.section;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.avatar;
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
        r0.to_fid = this.to_fid;
        r0.cseq = this.cseq;
        r0.section = this.section;
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
