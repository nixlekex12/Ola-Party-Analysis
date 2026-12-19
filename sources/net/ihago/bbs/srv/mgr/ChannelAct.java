package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ChannelAct extends AndroidMessage<ChannelAct, Builder> {
    public static final ProtoAdapter<ChannelAct> ADAPTER = null;
    public static final Parcelable.Creator<ChannelAct> CREATOR = null;
    public static final String DEFAULT_ACT_ID = "";
    public static final Long DEFAULT_BOOK_TOTAL = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_COVER = "";
    public static final Long DEFAULT_CREATE_AT = null;
    public static final Long DEFAULT_END = null;
    public static final String DEFAULT_JUMP = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_START = null;
    public static final Long DEFAULT_STATUS = null;
    public static final Long DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String act_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long book_total;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String cid;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 12)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long create_at;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 8)
    public final UserInfo creator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String jump;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long total;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<ChannelAct, Builder> {
        public String act_id;
        public long book_total;
        public String cid;
        public CInfo cinfo;
        public String cover;
        public long create_at;
        public UserInfo creator;
        public long end;
        public String jump;
        public String name;
        public long start;
        public long status;
        public long total;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        public Builder act_id(String r1) {
            this.act_id = r1;
            return this;
        }

        public Builder book_total(Long r3) {
            this.book_total = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelAct build() {
            return new ChannelAct(this.users, Long.valueOf(this.book_total), this.name, Long.valueOf(this.start), Long.valueOf(this.end), this.jump, Long.valueOf(this.status), this.creator, this.cover, this.cid, Long.valueOf(this.create_at), this.cinfo, Long.valueOf(this.total), this.act_id, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder cover(String r1) {
            this.cover = r1;
            return this;
        }

        public Builder create_at(Long r3) {
            this.create_at = r3.longValue();
            return this;
        }

        public Builder creator(UserInfo r1) {
            this.creator = r1;
            return this;
        }

        public Builder end(Long r3) {
            this.end = r3.longValue();
            return this;
        }

        public Builder jump(String r1) {
            this.jump = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder start(Long r3) {
            this.start = r3.longValue();
            return this;
        }

        public Builder status(Long r3) {
            this.status = r3.longValue();
            return this;
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelAct> r0 = ProtoAdapter.newMessageAdapter(ChannelAct.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BOOK_TOTAL = 0L;
        DEFAULT_START = 0L;
        DEFAULT_END = 0L;
        DEFAULT_STATUS = 0L;
        DEFAULT_CREATE_AT = 0L;
        DEFAULT_TOTAL = 0L;
    }

    public ChannelAct(List<UserInfo> r17, Long r18, String r19, Long r20, Long r21, String r22, Long r23, UserInfo r24, String r25, String r26, Long r27, CInfo r28, Long r29, String r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public ChannelAct(List<UserInfo> r4, Long r5, String r6, Long r7, Long r8, String r9, Long r10, UserInfo r11, String r12, String r13, Long r14, CInfo r15, Long r16, String r17, ByteString r18) {
        super(ADAPTER, r18);
        this.users = Internal.immutableCopyOf("users", r4);
        this.book_total = r5;
        this.name = r6;
        this.start = r7;
        this.end = r8;
        this.jump = r9;
        this.status = r10;
        this.creator = r11;
        this.cover = r12;
        this.cid = r13;
        this.create_at = r14;
        this.cinfo = r15;
        this.total = r16;
        this.act_id = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelAct) == true) goto L8;
        return false;
    L8:
        ChannelAct r6 = (ChannelAct) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (this.users.equals(r6.users) == false) goto L39;
        if (Internal.equals(this.book_total, r6.book_total) == false) goto L39;
        if (Internal.equals(this.name, r6.name) == false) goto L39;
        if (Internal.equals(this.start, r6.start) == false) goto L39;
        if (Internal.equals(this.end, r6.end) == false) goto L39;
        if (Internal.equals(this.jump, r6.jump) == false) goto L39;
        if (Internal.equals(this.status, r6.status) == false) goto L39;
        if (Internal.equals(this.creator, r6.creator) == false) goto L39;
        if (Internal.equals(this.cover, r6.cover) == false) goto L39;
        if (Internal.equals(this.cid, r6.cid) == false) goto L39;
        if (Internal.equals(this.create_at, r6.create_at) == false) goto L39;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L39;
        if (Internal.equals(this.total, r6.total) == false) goto L39;
        if (Internal.equals(this.act_id, r6.act_id) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = ((unknownFields().hashCode() * 37) + this.users.hashCode()) * 37;
        Long r2 = this.book_total;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.start;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.end;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.jump;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.status;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        UserInfo r21 = this.creator;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.cover;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.cid;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.create_at;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        CInfo r33 = this.cinfo;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.total;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.act_id;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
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
    L57:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.users = Internal.copyOf(this.users);
        r0.book_total = this.book_total.longValue();
        r0.name = this.name;
        r0.start = this.start.longValue();
        r0.end = this.end.longValue();
        r0.jump = this.jump;
        r0.status = this.status.longValue();
        r0.creator = this.creator;
        r0.cover = this.cover;
        r0.cid = this.cid;
        r0.create_at = this.create_at.longValue();
        r0.cinfo = this.cinfo;
        r0.total = this.total.longValue();
        r0.act_id = this.act_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
