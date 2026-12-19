package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class JoinApplyReq extends AndroidMessage<JoinApplyReq, Builder> {
    public static final ProtoAdapter<JoinApplyReq> ADAPTER = null;
    public static final Parcelable.Creator<JoinApplyReq> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_IGNORE_APPROVE = null;
    public static final String DEFAULT_INVITE_ID = "";
    public static final String DEFAULT_NICK = "";
    public static final String DEFAULT_REASON = "";
    public static final String DEFAULT_SOURCE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean ignore_approve;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String invite_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String source;

    public static final class Builder extends Message.Builder<JoinApplyReq, Builder> {
        public String avatar;
        public String cid;
        public boolean ignore_approve;
        public String invite_id;
        public String nick;
        public String reason;
        public String source;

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
        public JoinApplyReq build() {
            return new JoinApplyReq(this.cid, this.nick, this.avatar, this.reason, this.source, Boolean.valueOf(this.ignore_approve), this.invite_id, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder ignore_approve(Boolean r1) {
            this.ignore_approve = r1.booleanValue();
            return this;
        }

        public Builder invite_id(String r1) {
            this.invite_id = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder reason(String r1) {
            this.reason = r1;
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<JoinApplyReq> r0 = ProtoAdapter.newMessageAdapter(JoinApplyReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IGNORE_APPROVE = Boolean.FALSE;
    }

    public JoinApplyReq(String r10, String r11, String r12, String r13, String r14, Boolean r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public JoinApplyReq(String r2, String r3, String r4, String r5, String r6, Boolean r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.cid = r2;
        this.nick = r3;
        this.avatar = r4;
        this.reason = r5;
        this.source = r6;
        this.ignore_approve = r7;
        this.invite_id = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof JoinApplyReq) == true) goto L8;
        return false;
    L8:
        JoinApplyReq r6 = (JoinApplyReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L25;
        if (Internal.equals(this.nick, r6.nick) == false) goto L25;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L25;
        if (Internal.equals(this.reason, r6.reason) == false) goto L25;
        if (Internal.equals(this.source, r6.source) == false) goto L25;
        if (Internal.equals(this.ignore_approve, r6.ignore_approve) == false) goto L25;
        if (Internal.equals(this.invite_id, r6.invite_id) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.reason;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.source;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.ignore_approve;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.invite_id;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.reason = this.reason;
        r0.source = this.source;
        r0.ignore_approve = this.ignore_approve.booleanValue();
        r0.invite_id = this.invite_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
