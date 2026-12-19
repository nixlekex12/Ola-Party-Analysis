package ikxd.msg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class IM extends AndroidMessage<IM, Builder> {
    public static final ProtoAdapter<IM> ADAPTER = null;
    public static final Parcelable.Creator<IM> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "ikxd.msg.AckMsgReq#ADAPTER", tag = 8)
    public final AckMsgReq ack_msg_req;

    @WireField(adapter = "ikxd.msg.AckMsgRes#ADAPTER", tag = 9)
    public final AckMsgRes ack_msg_res;

    @WireField(adapter = "ikxd.msg.BanInfoReq#ADAPTER", tag = 14)
    public final BanInfoReq ban_info_req;

    @WireField(adapter = "ikxd.msg.BanInfoRes#ADAPTER", tag = 15)
    public final BanInfoRes ban_info_res;

    @WireField(adapter = "ikxd.msg.BanPushNotifyReq#ADAPTER", tag = 12)
    public final BanPushNotifyReq ban_push_notify_req;

    @WireField(adapter = "ikxd.msg.BanPushNotifyRes#ADAPTER", tag = 13)
    public final BanPushNotifyRes ban_push_notify_res;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.msg.NotifyPullMsg#ADAPTER", tag = 5)
    public final NotifyPullMsg notify_pull_msg;

    @WireField(adapter = "ikxd.msg.PullMsgReq#ADAPTER", tag = 6)
    public final PullMsgReq pull_msg_req;

    @WireField(adapter = "ikxd.msg.PullMsgRes#ADAPTER", tag = 7)
    public final PullMsgRes pull_msg_res;

    @WireField(adapter = "ikxd.msg.RegTokenReq#ADAPTER", tag = 10)
    public final RegTokenReq reg_token_req;

    @WireField(adapter = "ikxd.msg.RegTokenRes#ADAPTER", tag = 11)
    public final RegTokenRes reg_token_res;

    @WireField(adapter = "ikxd.msg.SendMsgReq#ADAPTER", tag = 3)
    public final SendMsgReq send_msg_req;

    @WireField(adapter = "ikxd.msg.SendMsgRes#ADAPTER", tag = 4)
    public final SendMsgRes send_msg_res;

    @WireField(adapter = "ikxd.msg.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<IM, Builder> {
        private int _uri_value;
        public AckMsgReq ack_msg_req;
        public AckMsgRes ack_msg_res;
        public BanInfoReq ban_info_req;
        public BanInfoRes ban_info_res;
        public BanPushNotifyReq ban_push_notify_req;
        public BanPushNotifyRes ban_push_notify_res;
        public Header header;
        public NotifyPullMsg notify_pull_msg;
        public PullMsgReq pull_msg_req;
        public PullMsgRes pull_msg_res;
        public RegTokenReq reg_token_req;
        public RegTokenRes reg_token_res;
        public SendMsgReq send_msg_req;
        public SendMsgRes send_msg_res;
        public Uri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder ack_msg_req(AckMsgReq r1) {
            this.ack_msg_req = r1;
            return this;
        }

        public Builder ack_msg_res(AckMsgRes r1) {
            this.ack_msg_res = r1;
            return this;
        }

        public Builder ban_info_req(BanInfoReq r1) {
            this.ban_info_req = r1;
            return this;
        }

        public Builder ban_info_res(BanInfoRes r1) {
            this.ban_info_res = r1;
            return this;
        }

        public Builder ban_push_notify_req(BanPushNotifyReq r1) {
            this.ban_push_notify_req = r1;
            return this;
        }

        public Builder ban_push_notify_res(BanPushNotifyRes r1) {
            this.ban_push_notify_res = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IM build() {
            return new IM(this.header, this.uri, this._uri_value, this.send_msg_req, this.send_msg_res, this.notify_pull_msg, this.pull_msg_req, this.pull_msg_res, this.ack_msg_req, this.ack_msg_res, this.reg_token_req, this.reg_token_res, this.ban_push_notify_req, this.ban_push_notify_res, this.ban_info_req, this.ban_info_res, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder notify_pull_msg(NotifyPullMsg r1) {
            this.notify_pull_msg = r1;
            return this;
        }

        public Builder pull_msg_req(PullMsgReq r1) {
            this.pull_msg_req = r1;
            return this;
        }

        public Builder pull_msg_res(PullMsgRes r1) {
            this.pull_msg_res = r1;
            return this;
        }

        public Builder reg_token_req(RegTokenReq r1) {
            this.reg_token_req = r1;
            return this;
        }

        public Builder reg_token_res(RegTokenRes r1) {
            this.reg_token_res = r1;
            return this;
        }

        public Builder send_msg_req(SendMsgReq r1) {
            this.send_msg_req = r1;
            return this;
        }

        public Builder send_msg_res(SendMsgRes r1) {
            this.send_msg_res = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<IM> r0 = ProtoAdapter.newMessageAdapter(IM.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriInvalidProtocol;
    }

    public IM(Header r19, Uri r20, int r21, SendMsgReq r22, SendMsgRes r23, NotifyPullMsg r24, PullMsgReq r25, PullMsgRes r26, AckMsgReq r27, AckMsgRes r28, RegTokenReq r29, RegTokenRes r30, BanPushNotifyReq r31, BanPushNotifyRes r32, BanInfoReq r33, BanInfoRes r34) {
        this(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, ByteString.EMPTY);
    }

    public IM(Header r4, Uri r5, int r6, SendMsgReq r7, SendMsgRes r8, NotifyPullMsg r9, PullMsgReq r10, PullMsgRes r11, AckMsgReq r12, AckMsgRes r13, RegTokenReq r14, RegTokenRes r15, BanPushNotifyReq r16, BanPushNotifyRes r17, BanInfoReq r18, BanInfoRes r19, ByteString r20) {
        super(ADAPTER, r20);
        DEFAULT_URI.getValue();
        this.header = r4;
        this.uri = r5;
        this._uri_value = r6;
        this.send_msg_req = r7;
        this.send_msg_res = r8;
        this.notify_pull_msg = r9;
        this.pull_msg_req = r10;
        this.pull_msg_res = r11;
        this.ack_msg_req = r12;
        this.ack_msg_res = r13;
        this.reg_token_req = r14;
        this.reg_token_res = r15;
        this.ban_push_notify_req = r16;
        this.ban_push_notify_res = r17;
        this.ban_info_req = r18;
        this.ban_info_res = r19;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IM) == true) goto L8;
        return false;
    L8:
        IM r6 = (IM) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L43;
        if (Internal.equals(this.uri, r6.uri) == false) goto L43;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L43;
        if (Internal.equals(this.send_msg_req, r6.send_msg_req) == false) goto L43;
        if (Internal.equals(this.send_msg_res, r6.send_msg_res) == false) goto L43;
        if (Internal.equals(this.notify_pull_msg, r6.notify_pull_msg) == false) goto L43;
        if (Internal.equals(this.pull_msg_req, r6.pull_msg_req) == false) goto L43;
        if (Internal.equals(this.pull_msg_res, r6.pull_msg_res) == false) goto L43;
        if (Internal.equals(this.ack_msg_req, r6.ack_msg_req) == false) goto L43;
        if (Internal.equals(this.ack_msg_res, r6.ack_msg_res) == false) goto L43;
        if (Internal.equals(this.reg_token_req, r6.reg_token_req) == false) goto L43;
        if (Internal.equals(this.reg_token_res, r6.reg_token_res) == false) goto L43;
        if (Internal.equals(this.ban_push_notify_req, r6.ban_push_notify_req) == false) goto L43;
        if (Internal.equals(this.ban_push_notify_res, r6.ban_push_notify_res) == false) goto L43;
        if (Internal.equals(this.ban_info_req, r6.ban_info_req) == false) goto L43;
        if (Internal.equals(this.ban_info_res, r6.ban_info_res) == false) goto L43;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        SendMsgReq r9 = this.send_msg_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        SendMsgRes r12 = this.send_msg_res;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        NotifyPullMsg r15 = this.notify_pull_msg;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        PullMsgReq r18 = this.pull_msg_req;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        PullMsgRes r21 = this.pull_msg_res;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        AckMsgReq r24 = this.ack_msg_req;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        AckMsgRes r27 = this.ack_msg_res;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        RegTokenReq r30 = this.reg_token_req;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        RegTokenRes r33 = this.reg_token_res;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        BanPushNotifyReq r36 = this.ban_push_notify_req;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        BanPushNotifyRes r39 = this.ban_push_notify_res;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        BanInfoReq r42 = this.ban_info_req;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        BanInfoRes r45 = this.ban_info_res;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = r44 + r3;
        this.hashCode = r46;
        return r46;
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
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
    L65:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.send_msg_req = this.send_msg_req;
        r0.send_msg_res = this.send_msg_res;
        r0.notify_pull_msg = this.notify_pull_msg;
        r0.pull_msg_req = this.pull_msg_req;
        r0.pull_msg_res = this.pull_msg_res;
        r0.ack_msg_req = this.ack_msg_req;
        r0.ack_msg_res = this.ack_msg_res;
        r0.reg_token_req = this.reg_token_req;
        r0.reg_token_res = this.reg_token_res;
        r0.ban_push_notify_req = this.ban_push_notify_req;
        r0.ban_push_notify_res = this.ban_push_notify_res;
        r0.ban_info_req = this.ban_info_req;
        r0.ban_info_res = this.ban_info_res;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
