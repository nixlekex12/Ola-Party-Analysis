package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class ChannelMember extends AndroidMessage<ChannelMember, Builder> {
    public static final ProtoAdapter<ChannelMember> ADAPTER = null;
    public static final Parcelable.Creator<ChannelMember> CREATOR = null;
    public static final Long DEFAULT_INVITER = null;
    public static final Integer DEFAULT_MSG_RECEIVE_MODE = null;
    public static final Boolean DEFAULT_ONLINE = null;
    public static final String DEFAULT_REMARK = "";
    public static final Integer DEFAULT_ROLE = null;
    public static final Integer DEFAULT_SOURCE = null;
    public static final Long DEFAULT_TIME = null;
    public static final Integer DEFAULT_TITLE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long inviter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer msg_receive_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean online;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String remark;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<ChannelMember, Builder> {
        public long inviter;
        public int msg_receive_mode;
        public boolean online;
        public String remark;
        public int role;
        public int source;
        public long time;
        public int title;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelMember build() {
            return new ChannelMember(Long.valueOf(this.uid), Integer.valueOf(this.role), Boolean.valueOf(this.online), Integer.valueOf(this.msg_receive_mode), Long.valueOf(this.inviter), Integer.valueOf(this.source), Long.valueOf(this.time), this.remark, Integer.valueOf(this.title), super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder inviter(Long r3) {
            this.inviter = r3.longValue();
            return this;
        }

        public Builder msg_receive_mode(Integer r1) {
            this.msg_receive_mode = r1.intValue();
            return this;
        }

        public Builder online(Boolean r1) {
            this.online = r1.booleanValue();
            return this;
        }

        public Builder remark(String r1) {
            this.remark = r1;
            return this;
        }

        public Builder role(Integer r1) {
            this.role = r1.intValue();
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }

        public Builder time(Long r3) {
            this.time = r3.longValue();
            return this;
        }

        public Builder title(Integer r1) {
            this.title = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelMember> r0 = ProtoAdapter.newMessageAdapter(ChannelMember.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_ROLE = 0;
        DEFAULT_ONLINE = Boolean.FALSE;
        DEFAULT_MSG_RECEIVE_MODE = 0;
        DEFAULT_INVITER = 0L;
        DEFAULT_SOURCE = 0;
        DEFAULT_TIME = 0L;
        DEFAULT_TITLE = 0;
    }

    public ChannelMember(Long r12, Integer r13, Boolean r14, Integer r15, Long r16, Integer r17, Long r18, String r19, Integer r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public ChannelMember(Long r2, Integer r3, Boolean r4, Integer r5, Long r6, Integer r7, Long r8, String r9, Integer r10, ByteString r11) {
        super(ADAPTER, r11);
        this.uid = r2;
        this.role = r3;
        this.online = r4;
        this.msg_receive_mode = r5;
        this.inviter = r6;
        this.source = r7;
        this.time = r8;
        this.remark = r9;
        this.title = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelMember) == true) goto L8;
        return false;
    L8:
        ChannelMember r6 = (ChannelMember) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L29;
        if (Internal.equals(this.role, r6.role) == false) goto L29;
        if (Internal.equals(this.online, r6.online) == false) goto L29;
        if (Internal.equals(this.msg_receive_mode, r6.msg_receive_mode) == false) goto L29;
        if (Internal.equals(this.inviter, r6.inviter) == false) goto L29;
        if (Internal.equals(this.source, r6.source) == false) goto L29;
        if (Internal.equals(this.time, r6.time) == false) goto L29;
        if (Internal.equals(this.remark, r6.remark) == false) goto L29;
        if (Internal.equals(this.title, r6.title) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.role;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.online;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.msg_receive_mode;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.inviter;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.source;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.time;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.remark;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.title;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.role = this.role.intValue();
        r0.online = this.online.booleanValue();
        r0.msg_receive_mode = this.msg_receive_mode.intValue();
        r0.inviter = this.inviter.longValue();
        r0.source = this.source.intValue();
        r0.time = this.time.longValue();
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
