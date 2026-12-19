package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetNoticeReq extends AndroidMessage<GetNoticeReq, Builder> {
    public static final ProtoAdapter<GetNoticeReq> ADAPTER = null;
    public static final Parcelable.Creator<GetNoticeReq> CREATOR = null;
    public static final String DEFAULT_GAMEID = "";
    public static final Integer DEFAULT_INVITE_TYPE = null;
    public static final Integer DEFAULT_PROCESS_STATUS = null;
    public static final Integer DEFAULT_READ_FLAG = null;
    public static final String DEFAULT_SOURCE = "";
    public static final Integer DEFAULT_TAB_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String gameid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer invite_type;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer process_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer read_flag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer tab_type;

    public static final class Builder extends Message.Builder<GetNoticeReq, Builder> {
        public String gameid;
        public int invite_type;
        public Page page;
        public int process_status;
        public int read_flag;
        public String source;
        public int tab_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetNoticeReq build() {
            return new GetNoticeReq(this.page, this.source, this.gameid, Integer.valueOf(this.invite_type), Integer.valueOf(this.tab_type), Integer.valueOf(this.read_flag), Integer.valueOf(this.process_status), super.buildUnknownFields());
        }

        public Builder gameid(String r1) {
            this.gameid = r1;
            return this;
        }

        public Builder invite_type(Integer r1) {
            this.invite_type = r1.intValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder process_status(Integer r1) {
            this.process_status = r1.intValue();
            return this;
        }

        public Builder read_flag(Integer r1) {
            this.read_flag = r1.intValue();
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }

        public Builder tab_type(Integer r1) {
            this.tab_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetNoticeReq> r0 = ProtoAdapter.newMessageAdapter(GetNoticeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INVITE_TYPE = 0;
        DEFAULT_TAB_TYPE = 0;
        DEFAULT_READ_FLAG = 0;
        DEFAULT_PROCESS_STATUS = 0;
    }

    public GetNoticeReq(Page r10, String r11, String r12, Integer r13, Integer r14, Integer r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetNoticeReq(Page r2, String r3, String r4, Integer r5, Integer r6, Integer r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this.page = r2;
        this.source = r3;
        this.gameid = r4;
        this.invite_type = r5;
        this.tab_type = r6;
        this.read_flag = r7;
        this.process_status = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetNoticeReq) == true) goto L8;
        return false;
    L8:
        GetNoticeReq r6 = (GetNoticeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L25;
        if (Internal.equals(this.source, r6.source) == false) goto L25;
        if (Internal.equals(this.gameid, r6.gameid) == false) goto L25;
        if (Internal.equals(this.invite_type, r6.invite_type) == false) goto L25;
        if (Internal.equals(this.tab_type, r6.tab_type) == false) goto L25;
        if (Internal.equals(this.read_flag, r6.read_flag) == false) goto L25;
        if (Internal.equals(this.process_status, r6.process_status) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.source;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.gameid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.invite_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.tab_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.read_flag;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.process_status;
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
        r0.page = this.page;
        r0.source = this.source;
        r0.gameid = this.gameid;
        r0.invite_type = this.invite_type.intValue();
        r0.tab_type = this.tab_type.intValue();
        r0.read_flag = this.read_flag.intValue();
        r0.process_status = this.process_status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
