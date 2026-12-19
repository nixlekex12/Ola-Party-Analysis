package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class IMMsgItem extends AndroidMessage<IMMsgItem, Builder> {
    public static final ProtoAdapter<IMMsgItem> ADAPTER = null;
    public static final Parcelable.Creator<IMMsgItem> CREATOR = null;
    public static final String DEFAULT_CSEQ = "";
    public static final Long DEFAULT_FLAGS = null;
    public static final String DEFAULT_MSGID = "";
    public static final String DEFAULT_REMARK = "";
    public static final Integer DEFAULT_ROLE = null;
    public static final Long DEFAULT_SEQID = null;
    public static final Integer DEFAULT_TITLE = null;
    public static final Long DEFAULT_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 6)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String cseq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long flags;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 4)
    public final UserInfo from_uinfo;

    @WireField(adapter = "biz.UserMark#ADAPTER", tag = 11)
    public final UserMark from_umark;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String msgid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String remark;

    @WireField(adapter = "biz.RobotIns#ADAPTER", tag = 12)
    public final RobotIns robotIns;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer role;

    @WireField(adapter = "biz.IMMsgSection#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<IMMsgSection> sections;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long seqid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 10)
    public final List<Long> to_uids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long ts;

    public static final class Builder extends Message.Builder<IMMsgItem, Builder> {
        public CInfo cinfo;
        public String cseq;
        public long flags;
        public UserInfo from_uinfo;
        public UserMark from_umark;
        public String msgid;
        public String remark;
        public RobotIns robotIns;
        public int role;
        public List<IMMsgSection> sections;
        public long seqid;
        public int title;
        public List<Long> to_uids;
        public long ts;

        public Builder() {
            this.sections = Internal.newMutableList();
            this.to_uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public IMMsgItem build() {
            return new IMMsgItem(this.msgid, Long.valueOf(this.flags), Long.valueOf(this.ts), this.from_uinfo, Integer.valueOf(this.role), this.cinfo, this.sections, Long.valueOf(this.seqid), this.cseq, this.to_uids, this.from_umark, this.robotIns, this.remark, Integer.valueOf(this.title), super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder cseq(String r1) {
            this.cseq = r1;
            return this;
        }

        public Builder flags(Long r3) {
            this.flags = r3.longValue();
            return this;
        }

        public Builder from_uinfo(UserInfo r1) {
            this.from_uinfo = r1;
            return this;
        }

        public Builder from_umark(UserMark r1) {
            this.from_umark = r1;
            return this;
        }

        public Builder msgid(String r1) {
            this.msgid = r1;
            return this;
        }

        public Builder remark(String r1) {
            this.remark = r1;
            return this;
        }

        public Builder robotIns(RobotIns r1) {
            this.robotIns = r1;
            return this;
        }

        public Builder role(Integer r1) {
            this.role = r1.intValue();
            return this;
        }

        public Builder sections(List<IMMsgSection> r1) {
            Internal.checkElementsNotNull(r1);
            this.sections = r1;
            return this;
        }

        public Builder seqid(Long r3) {
            this.seqid = r3.longValue();
            return this;
        }

        public Builder title(Integer r1) {
            this.title = r1.intValue();
            return this;
        }

        public Builder to_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.to_uids = r1;
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<IMMsgItem> r0 = ProtoAdapter.newMessageAdapter(IMMsgItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FLAGS = 0L;
        DEFAULT_TS = 0L;
        DEFAULT_ROLE = 0;
        DEFAULT_SEQID = 0L;
        DEFAULT_TITLE = 0;
    }

    public IMMsgItem(String r17, Long r18, Long r19, UserInfo r20, Integer r21, CInfo r22, List<IMMsgSection> r23, Long r24, String r25, List<Long> r26, UserMark r27, RobotIns r28, String r29, Integer r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public IMMsgItem(String r4, Long r5, Long r6, UserInfo r7, Integer r8, CInfo r9, List<IMMsgSection> r10, Long r11, String r12, List<Long> r13, UserMark r14, RobotIns r15, String r16, Integer r17, ByteString r18) {
        super(ADAPTER, r18);
        this.msgid = r4;
        this.flags = r5;
        this.ts = r6;
        this.from_uinfo = r7;
        this.role = r8;
        this.cinfo = r9;
        this.sections = Internal.immutableCopyOf("sections", r10);
        this.seqid = r11;
        this.cseq = r12;
        this.to_uids = Internal.immutableCopyOf("to_uids", r13);
        this.from_umark = r14;
        this.robotIns = r15;
        this.remark = r16;
        this.title = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IMMsgItem) == true) goto L8;
        return false;
    L8:
        IMMsgItem r6 = (IMMsgItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.msgid, r6.msgid) == false) goto L39;
        if (Internal.equals(this.flags, r6.flags) == false) goto L39;
        if (Internal.equals(this.ts, r6.ts) == false) goto L39;
        if (Internal.equals(this.from_uinfo, r6.from_uinfo) == false) goto L39;
        if (Internal.equals(this.role, r6.role) == false) goto L39;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L39;
        if (this.sections.equals(r6.sections) == false) goto L39;
        if (Internal.equals(this.seqid, r6.seqid) == false) goto L39;
        if (Internal.equals(this.cseq, r6.cseq) == false) goto L39;
        if (this.to_uids.equals(r6.to_uids) == false) goto L39;
        if (Internal.equals(this.from_umark, r6.from_umark) == false) goto L39;
        if (Internal.equals(this.robotIns, r6.robotIns) == false) goto L39;
        if (Internal.equals(this.remark, r6.remark) == false) goto L39;
        if (Internal.equals(this.title, r6.title) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.msgid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.flags;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.ts;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        UserInfo r12 = this.from_uinfo;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.role;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        CInfo r18 = this.cinfo;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.sections.hashCode()) * 37;
        Long r21 = this.seqid;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.cseq;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this.to_uids.hashCode()) * 37;
        UserMark r27 = this.from_umark;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        RobotIns r30 = this.robotIns;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.remark;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.title;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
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
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.msgid = this.msgid;
        r0.flags = this.flags.longValue();
        r0.ts = this.ts.longValue();
        r0.from_uinfo = this.from_uinfo;
        r0.role = this.role.intValue();
        r0.cinfo = this.cinfo;
        r0.sections = Internal.copyOf(this.sections);
        r0.seqid = this.seqid.longValue();
        r0.cseq = this.cseq;
        r0.to_uids = Internal.copyOf(this.to_uids);
        r0.from_umark = this.from_umark;
        r0.robotIns = this.robotIns;
        r0.remark = this.remark;
        r0.title = this.title.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
