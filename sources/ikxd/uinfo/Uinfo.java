package ikxd.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Uinfo extends AndroidMessage<Uinfo, Builder> {
    public static final ProtoAdapter<Uinfo> ADAPTER = null;
    public static final Parcelable.Creator<Uinfo> CREATOR = null;
    public static final UinfoUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "ikxd.uinfo.UinfoGetBindAccountReq#ADAPTER", tag = 1011)
    public final UinfoGetBindAccountReq get_bind_account_req;

    @WireField(adapter = "ikxd.uinfo.UinfoGetBindAccountRes#ADAPTER", tag = 1012)
    public final UinfoGetBindAccountRes get_bind_account_res;

    @WireField(adapter = "ikxd.uinfo.UinfoGetImTitleReq#ADAPTER", tag = 6)
    public final UinfoGetImTitleReq get_im_title_req;

    @WireField(adapter = "ikxd.uinfo.UinfoGetImTitleRes#ADAPTER", tag = 7)
    public final UinfoGetImTitleRes get_im_title_res;

    @WireField(adapter = "ikxd.uinfo.UinfoGetPageTitleReq#ADAPTER", tag = 8)
    public final UinfoGetPageTitleReq get_page_title_req;

    @WireField(adapter = "ikxd.uinfo.UinfoGetPageTitleRes#ADAPTER", tag = 9)
    public final UinfoGetPageTitleRes get_page_title_res;

    @WireField(adapter = "ikxd.uinfo.UinfoGetTitleNotify#ADAPTER", tag = 5)
    public final UinfoGetTitleNotify get_title_notify;

    @WireField(adapter = "ikxd.uinfo.UinfoGetUinfoByAccountReq#ADAPTER", tag = 1015)
    public final UinfoGetUinfoByAccountReq get_uinfo_by_account_req;

    @WireField(adapter = "ikxd.uinfo.UinfoGetUinfoByAccountRes#ADAPTER", tag = 1016)
    public final UinfoGetUinfoByAccountRes get_uinfo_by_account_res;

    @WireField(adapter = "ikxd.uinfo.UinfoGetUinfoByUidReq#ADAPTER", tag = 1013)
    public final UinfoGetUinfoByUidReq get_uinfo_by_uid_req;

    @WireField(adapter = "ikxd.uinfo.UinfoGetUinfoByUidRes#ADAPTER", tag = 1014)
    public final UinfoGetUinfoByUidRes get_uinfo_by_uid_res;

    @WireField(adapter = "ikxd.uinfo.UinfoGetUinfoReq#ADAPTER", tag = 1007)
    public final UinfoGetUinfoReq get_uinfo_req;

    @WireField(adapter = "ikxd.uinfo.UinfoGetUinfoRes#ADAPTER", tag = 1008)
    public final UinfoGetUinfoRes get_uinfo_res;

    @WireField(adapter = "ikxd.uinfo.UinfoGetUserLoginInfoReq#ADAPTER", tag = 1009)
    public final UinfoGetUserLoginInfoReq get_user_login_info_req;

    @WireField(adapter = "ikxd.uinfo.UinfoGetUserLoginInfoRes#ADAPTER", tag = 1010)
    public final UinfoGetUserLoginInfoRes get_user_login_info_res;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.uinfo.UinfoLoginReq#ADAPTER", tag = 1001)
    public final UinfoLoginReq login_req;

    @WireField(adapter = "ikxd.uinfo.UinfoLoginRes#ADAPTER", tag = 1002)
    public final UinfoLoginRes login_res;

    @WireField(adapter = "ikxd.uinfo.UinfoReportTitleTaskReq#ADAPTER", tag = 3)
    public final UinfoReportTitleTaskReq report_title_task_req;

    @WireField(adapter = "ikxd.uinfo.UinfoReportTitleTaskRes#ADAPTER", tag = 4)
    public final UinfoReportTitleTaskRes report_title_task_res;

    @WireField(adapter = "ikxd.uinfo.UinfoUpdateAvatarReq#ADAPTER", tag = 1005)
    public final UinfoUpdateAvatarReq update_avatar_req;

    @WireField(adapter = "ikxd.uinfo.UinfoUpdateAvatarRes#ADAPTER", tag = 1006)
    public final UinfoUpdateAvatarRes update_avatar_res;

    @WireField(adapter = "ikxd.uinfo.UinfoUpdateReq#ADAPTER", tag = 1003)
    public final UinfoUpdateReq update_req;

    @WireField(adapter = "ikxd.uinfo.UinfoUpdateRes#ADAPTER", tag = 1004)
    public final UinfoUpdateRes update_res;

    @WireField(adapter = "ikxd.uinfo.UinfoUri#ADAPTER", tag = 2)
    public final UinfoUri uri;

    public static final class Builder extends Message.Builder<Uinfo, Builder> {
        private int _uri_value;
        public UinfoGetBindAccountReq get_bind_account_req;
        public UinfoGetBindAccountRes get_bind_account_res;
        public UinfoGetImTitleReq get_im_title_req;
        public UinfoGetImTitleRes get_im_title_res;
        public UinfoGetPageTitleReq get_page_title_req;
        public UinfoGetPageTitleRes get_page_title_res;
        public UinfoGetTitleNotify get_title_notify;
        public UinfoGetUinfoByAccountReq get_uinfo_by_account_req;
        public UinfoGetUinfoByAccountRes get_uinfo_by_account_res;
        public UinfoGetUinfoByUidReq get_uinfo_by_uid_req;
        public UinfoGetUinfoByUidRes get_uinfo_by_uid_res;
        public UinfoGetUinfoReq get_uinfo_req;
        public UinfoGetUinfoRes get_uinfo_res;
        public UinfoGetUserLoginInfoReq get_user_login_info_req;
        public UinfoGetUserLoginInfoRes get_user_login_info_res;
        public Header header;
        public UinfoLoginReq login_req;
        public UinfoLoginRes login_res;
        public UinfoReportTitleTaskReq report_title_task_req;
        public UinfoReportTitleTaskRes report_title_task_res;
        public UinfoUpdateAvatarReq update_avatar_req;
        public UinfoUpdateAvatarRes update_avatar_res;
        public UinfoUpdateReq update_req;
        public UinfoUpdateRes update_res;
        public UinfoUri uri;

        public Builder() {
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._uri_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Uinfo build() {
            return new Uinfo(this, super.buildUnknownFields());
        }

        public Builder get_bind_account_req(UinfoGetBindAccountReq r1) {
            this.get_bind_account_req = r1;
            return this;
        }

        public Builder get_bind_account_res(UinfoGetBindAccountRes r1) {
            this.get_bind_account_res = r1;
            return this;
        }

        public Builder get_im_title_req(UinfoGetImTitleReq r1) {
            this.get_im_title_req = r1;
            return this;
        }

        public Builder get_im_title_res(UinfoGetImTitleRes r1) {
            this.get_im_title_res = r1;
            return this;
        }

        public Builder get_page_title_req(UinfoGetPageTitleReq r1) {
            this.get_page_title_req = r1;
            return this;
        }

        public Builder get_page_title_res(UinfoGetPageTitleRes r1) {
            this.get_page_title_res = r1;
            return this;
        }

        public Builder get_title_notify(UinfoGetTitleNotify r1) {
            this.get_title_notify = r1;
            return this;
        }

        public Builder get_uinfo_by_account_req(UinfoGetUinfoByAccountReq r1) {
            this.get_uinfo_by_account_req = r1;
            return this;
        }

        public Builder get_uinfo_by_account_res(UinfoGetUinfoByAccountRes r1) {
            this.get_uinfo_by_account_res = r1;
            return this;
        }

        public Builder get_uinfo_by_uid_req(UinfoGetUinfoByUidReq r1) {
            this.get_uinfo_by_uid_req = r1;
            return this;
        }

        public Builder get_uinfo_by_uid_res(UinfoGetUinfoByUidRes r1) {
            this.get_uinfo_by_uid_res = r1;
            return this;
        }

        public Builder get_uinfo_req(UinfoGetUinfoReq r1) {
            this.get_uinfo_req = r1;
            return this;
        }

        public Builder get_uinfo_res(UinfoGetUinfoRes r1) {
            this.get_uinfo_res = r1;
            return this;
        }

        public Builder get_user_login_info_req(UinfoGetUserLoginInfoReq r1) {
            this.get_user_login_info_req = r1;
            return this;
        }

        public Builder get_user_login_info_res(UinfoGetUserLoginInfoRes r1) {
            this.get_user_login_info_res = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder login_req(UinfoLoginReq r1) {
            this.login_req = r1;
            return this;
        }

        public Builder login_res(UinfoLoginRes r1) {
            this.login_res = r1;
            return this;
        }

        public Builder report_title_task_req(UinfoReportTitleTaskReq r1) {
            this.report_title_task_req = r1;
            return this;
        }

        public Builder report_title_task_res(UinfoReportTitleTaskRes r1) {
            this.report_title_task_res = r1;
            return this;
        }

        public Builder update_avatar_req(UinfoUpdateAvatarReq r1) {
            this.update_avatar_req = r1;
            return this;
        }

        public Builder update_avatar_res(UinfoUpdateAvatarRes r1) {
            this.update_avatar_res = r1;
            return this;
        }

        public Builder update_req(UinfoUpdateReq r1) {
            this.update_req = r1;
            return this;
        }

        public Builder update_res(UinfoUpdateRes r1) {
            this.update_res = r1;
            return this;
        }

        public Builder uri(UinfoUri r2) {
            this.uri = r2;
            if (r2 == UinfoUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<Uinfo> r0 = ProtoAdapter.newMessageAdapter(Uinfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = UinfoUri.kUriUinfoUriNone;
    }

    public Uinfo(Builder r2, ByteString r3) {
        super(ADAPTER, r3);
        this._uri_value = DEFAULT_URI.getValue();
        this.header = r2.header;
        this.uri = r2.uri;
        this._uri_value = Builder.access$000(r2);
        this.report_title_task_req = r2.report_title_task_req;
        this.report_title_task_res = r2.report_title_task_res;
        this.get_title_notify = r2.get_title_notify;
        this.get_im_title_req = r2.get_im_title_req;
        this.get_im_title_res = r2.get_im_title_res;
        this.get_page_title_req = r2.get_page_title_req;
        this.get_page_title_res = r2.get_page_title_res;
        this.login_req = r2.login_req;
        this.login_res = r2.login_res;
        this.update_req = r2.update_req;
        this.update_res = r2.update_res;
        this.update_avatar_req = r2.update_avatar_req;
        this.update_avatar_res = r2.update_avatar_res;
        this.get_uinfo_req = r2.get_uinfo_req;
        this.get_uinfo_res = r2.get_uinfo_res;
        this.get_user_login_info_req = r2.get_user_login_info_req;
        this.get_user_login_info_res = r2.get_user_login_info_res;
        this.get_bind_account_req = r2.get_bind_account_req;
        this.get_bind_account_res = r2.get_bind_account_res;
        this.get_uinfo_by_uid_req = r2.get_uinfo_by_uid_req;
        this.get_uinfo_by_uid_res = r2.get_uinfo_by_uid_res;
        this.get_uinfo_by_account_req = r2.get_uinfo_by_account_req;
        this.get_uinfo_by_account_res = r2.get_uinfo_by_account_res;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Uinfo) == true) goto L8;
        return false;
    L8:
        Uinfo r6 = (Uinfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L63:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L63;
        if (Internal.equals(this.uri, r6.uri) == false) goto L63;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L63;
        if (Internal.equals(this.report_title_task_req, r6.report_title_task_req) == false) goto L63;
        if (Internal.equals(this.report_title_task_res, r6.report_title_task_res) == false) goto L63;
        if (Internal.equals(this.get_title_notify, r6.get_title_notify) == false) goto L63;
        if (Internal.equals(this.get_im_title_req, r6.get_im_title_req) == false) goto L63;
        if (Internal.equals(this.get_im_title_res, r6.get_im_title_res) == false) goto L63;
        if (Internal.equals(this.get_page_title_req, r6.get_page_title_req) == false) goto L63;
        if (Internal.equals(this.get_page_title_res, r6.get_page_title_res) == false) goto L63;
        if (Internal.equals(this.login_req, r6.login_req) == false) goto L63;
        if (Internal.equals(this.login_res, r6.login_res) == false) goto L63;
        if (Internal.equals(this.update_req, r6.update_req) == false) goto L63;
        if (Internal.equals(this.update_res, r6.update_res) == false) goto L63;
        if (Internal.equals(this.update_avatar_req, r6.update_avatar_req) == false) goto L63;
        if (Internal.equals(this.update_avatar_res, r6.update_avatar_res) == false) goto L63;
        if (Internal.equals(this.get_uinfo_req, r6.get_uinfo_req) == false) goto L63;
        if (Internal.equals(this.get_uinfo_res, r6.get_uinfo_res) == false) goto L63;
        if (Internal.equals(this.get_user_login_info_req, r6.get_user_login_info_req) == false) goto L63;
        if (Internal.equals(this.get_user_login_info_res, r6.get_user_login_info_res) == false) goto L63;
        if (Internal.equals(this.get_bind_account_req, r6.get_bind_account_req) == false) goto L63;
        if (Internal.equals(this.get_bind_account_res, r6.get_bind_account_res) == false) goto L63;
        if (Internal.equals(this.get_uinfo_by_uid_req, r6.get_uinfo_by_uid_req) == false) goto L63;
        if (Internal.equals(this.get_uinfo_by_uid_res, r6.get_uinfo_by_uid_res) == false) goto L63;
        if (Internal.equals(this.get_uinfo_by_account_req, r6.get_uinfo_by_account_req) == false) goto L63;
        if (Internal.equals(this.get_uinfo_by_account_res, r6.get_uinfo_by_account_res) == false) goto L63;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L105;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UinfoUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        UinfoReportTitleTaskReq r9 = this.report_title_task_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        UinfoReportTitleTaskRes r12 = this.report_title_task_res;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        UinfoGetTitleNotify r15 = this.get_title_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        UinfoGetImTitleReq r18 = this.get_im_title_req;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        UinfoGetImTitleRes r21 = this.get_im_title_res;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        UinfoGetPageTitleReq r24 = this.get_page_title_req;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        UinfoGetPageTitleRes r27 = this.get_page_title_res;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        UinfoLoginReq r30 = this.login_req;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        UinfoLoginRes r33 = this.login_res;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        UinfoUpdateReq r36 = this.update_req;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        UinfoUpdateRes r39 = this.update_res;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        UinfoUpdateAvatarReq r42 = this.update_avatar_req;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        UinfoUpdateAvatarRes r45 = this.update_avatar_res;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        UinfoGetUinfoReq r48 = this.get_uinfo_req;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        UinfoGetUinfoRes r51 = this.get_uinfo_res;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        UinfoGetUserLoginInfoReq r54 = this.get_user_login_info_req;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        UinfoGetUserLoginInfoRes r57 = this.get_user_login_info_res;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        UinfoGetBindAccountReq r60 = this.get_bind_account_req;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        UinfoGetBindAccountRes r63 = this.get_bind_account_res;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        UinfoGetUinfoByUidReq r66 = this.get_uinfo_by_uid_req;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        UinfoGetUinfoByUidRes r69 = this.get_uinfo_by_uid_res;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        UinfoGetUinfoByAccountReq r72 = this.get_uinfo_by_account_req;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        UinfoGetUinfoByAccountRes r75 = this.get_uinfo_by_account_res;
        if (r75 == null) goto L103;
        r3 = r75.hashCode();
    L103:
        int r76 = r74 + r3;
        this.hashCode = r76;
        return r76;
    L99:
        r73 = 0;
        goto L100
    L95:
        r70 = 0;
        goto L96
    L91:
        r67 = 0;
        goto L92
    L87:
        r64 = 0;
        goto L88
    L83:
        r61 = 0;
        goto L84
    L79:
        r58 = 0;
        goto L80
    L75:
        r55 = 0;
        goto L76
    L71:
        r52 = 0;
        goto L72
    L67:
        r49 = 0;
        goto L68
    L63:
        r46 = 0;
        goto L64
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
    L105:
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
        r0.report_title_task_req = this.report_title_task_req;
        r0.report_title_task_res = this.report_title_task_res;
        r0.get_title_notify = this.get_title_notify;
        r0.get_im_title_req = this.get_im_title_req;
        r0.get_im_title_res = this.get_im_title_res;
        r0.get_page_title_req = this.get_page_title_req;
        r0.get_page_title_res = this.get_page_title_res;
        r0.login_req = this.login_req;
        r0.login_res = this.login_res;
        r0.update_req = this.update_req;
        r0.update_res = this.update_res;
        r0.update_avatar_req = this.update_avatar_req;
        r0.update_avatar_res = this.update_avatar_res;
        r0.get_uinfo_req = this.get_uinfo_req;
        r0.get_uinfo_res = this.get_uinfo_res;
        r0.get_user_login_info_req = this.get_user_login_info_req;
        r0.get_user_login_info_res = this.get_user_login_info_res;
        r0.get_bind_account_req = this.get_bind_account_req;
        r0.get_bind_account_res = this.get_bind_account_res;
        r0.get_uinfo_by_uid_req = this.get_uinfo_by_uid_req;
        r0.get_uinfo_by_uid_res = this.get_uinfo_by_uid_res;
        r0.get_uinfo_by_account_req = this.get_uinfo_by_account_req;
        r0.get_uinfo_by_account_res = this.get_uinfo_by_account_res;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
