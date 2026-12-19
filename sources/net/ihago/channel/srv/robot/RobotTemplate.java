package net.ihago.channel.srv.robot;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RobotTemplate extends AndroidMessage<RobotTemplate, Builder> {
    public static final ProtoAdapter<RobotTemplate> ADAPTER = null;
    public static final Parcelable.Creator<RobotTemplate> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_DESC = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_OWNER = "";
    public static final Integer DEFAULT_STATUS = null;
    public static final String DEFAULT_TID = "";
    public static final String DEFAULT_TTYPE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String ttype;

    public static final class Builder extends Message.Builder<RobotTemplate, Builder> {
        public String avatar;
        public String desc;
        public String name;
        public String owner;
        public int status;
        public String tid;
        public String ttype;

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
        public RobotTemplate build() {
            return new RobotTemplate(this.tid, this.ttype, this.name, this.desc, this.avatar, this.owner, Integer.valueOf(this.status), super.buildUnknownFields());
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder owner(String r1) {
            this.owner = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder tid(String r1) {
            this.tid = r1;
            return this;
        }

        public Builder ttype(String r1) {
            this.ttype = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RobotTemplate> r0 = ProtoAdapter.newMessageAdapter(RobotTemplate.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = 0;
    }

    public RobotTemplate(String r10, String r11, String r12, String r13, String r14, String r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public RobotTemplate(String r2, String r3, String r4, String r5, String r6, String r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this.tid = r2;
        this.ttype = r3;
        this.name = r4;
        this.desc = r5;
        this.avatar = r6;
        this.owner = r7;
        this.status = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RobotTemplate) == true) goto L8;
        return false;
    L8:
        RobotTemplate r6 = (RobotTemplate) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.tid, r6.tid) == false) goto L25;
        if (Internal.equals(this.ttype, r6.ttype) == false) goto L25;
        if (Internal.equals(this.name, r6.name) == false) goto L25;
        if (Internal.equals(this.desc, r6.desc) == false) goto L25;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L25;
        if (Internal.equals(this.owner, r6.owner) == false) goto L25;
        if (Internal.equals(this.status, r6.status) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.tid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.ttype;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.desc;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.avatar;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.owner;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.status;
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
        r0.tid = this.tid;
        r0.ttype = this.ttype;
        r0.name = this.name;
        r0.desc = this.desc;
        r0.avatar = this.avatar;
        r0.owner = this.owner;
        r0.status = this.status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
