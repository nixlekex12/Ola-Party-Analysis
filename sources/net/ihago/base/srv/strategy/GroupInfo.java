package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GroupInfo extends AndroidMessage<GroupInfo, Builder> {
    public static final ProtoAdapter<GroupInfo> ADAPTER = null;
    public static final Parcelable.Creator<GroupInfo> CREATOR = null;
    public static final String DEFAULT_COVER = "";
    public static final Long DEFAULT_FIRST_TYPE = null;
    public static final String DEFAULT_ID = "";
    public static final Long DEFAULT_JOINS = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_ONLINES = null;
    public static final Long DEFAULT_OWNER = null;
    public static final String DEFAULT_PAVATAR = "";
    public static final String DEFAULT_PID = "";
    public static final String DEFAULT_PNAME = "";
    public static final Long DEFAULT_SECOND_TYPE = null;
    public static final Boolean DEFAULT_SETTOP = null;
    public static final Long DEFAULT_STYLE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long first_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long joins;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<UserInfo> members;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long onlines;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String pavatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String pid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String pname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long second_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean setTop;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long style;

    public static final class Builder extends Message.Builder<GroupInfo, Builder> {
        public String cover;
        public long first_type;
        public String id;
        public long joins;
        public List<UserInfo> members;
        public String name;
        public long onlines;
        public long owner;
        public String pavatar;
        public String pid;
        public String pname;
        public long second_type;
        public boolean setTop;
        public long style;

        public Builder() {
            this.members = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GroupInfo build() {
            return new GroupInfo(this.id, this.cover, this.name, Long.valueOf(this.owner), Long.valueOf(this.onlines), Long.valueOf(this.joins), this.members, Boolean.valueOf(this.setTop), Long.valueOf(this.first_type), Long.valueOf(this.second_type), Long.valueOf(this.style), this.pid, this.pname, this.pavatar, super.buildUnknownFields());
        }

        public Builder cover(String r1) {
            this.cover = r1;
            return this;
        }

        public Builder first_type(Long r3) {
            this.first_type = r3.longValue();
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder joins(Long r3) {
            this.joins = r3.longValue();
            return this;
        }

        public Builder members(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.members = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder onlines(Long r3) {
            this.onlines = r3.longValue();
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder pavatar(String r1) {
            this.pavatar = r1;
            return this;
        }

        public Builder pid(String r1) {
            this.pid = r1;
            return this;
        }

        public Builder pname(String r1) {
            this.pname = r1;
            return this;
        }

        public Builder second_type(Long r3) {
            this.second_type = r3.longValue();
            return this;
        }

        public Builder setTop(Boolean r1) {
            this.setTop = r1.booleanValue();
            return this;
        }

        public Builder style(Long r3) {
            this.style = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GroupInfo> r0 = ProtoAdapter.newMessageAdapter(GroupInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OWNER = 0L;
        DEFAULT_ONLINES = 0L;
        DEFAULT_JOINS = 0L;
        DEFAULT_SETTOP = Boolean.FALSE;
        DEFAULT_FIRST_TYPE = 0L;
        DEFAULT_SECOND_TYPE = 0L;
        DEFAULT_STYLE = 0L;
    }

    public GroupInfo(String r17, String r18, String r19, Long r20, Long r21, Long r22, List<UserInfo> r23, Boolean r24, Long r25, Long r26, Long r27, String r28, String r29, String r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public GroupInfo(String r4, String r5, String r6, Long r7, Long r8, Long r9, List<UserInfo> r10, Boolean r11, Long r12, Long r13, Long r14, String r15, String r16, String r17, ByteString r18) {
        super(ADAPTER, r18);
        this.id = r4;
        this.cover = r5;
        this.name = r6;
        this.owner = r7;
        this.onlines = r8;
        this.joins = r9;
        this.members = Internal.immutableCopyOf("members", r10);
        this.setTop = r11;
        this.first_type = r12;
        this.second_type = r13;
        this.style = r14;
        this.pid = r15;
        this.pname = r16;
        this.pavatar = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GroupInfo) == true) goto L8;
        return false;
    L8:
        GroupInfo r6 = (GroupInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L39;
        if (Internal.equals(this.cover, r6.cover) == false) goto L39;
        if (Internal.equals(this.name, r6.name) == false) goto L39;
        if (Internal.equals(this.owner, r6.owner) == false) goto L39;
        if (Internal.equals(this.onlines, r6.onlines) == false) goto L39;
        if (Internal.equals(this.joins, r6.joins) == false) goto L39;
        if (this.members.equals(r6.members) == false) goto L39;
        if (Internal.equals(this.setTop, r6.setTop) == false) goto L39;
        if (Internal.equals(this.first_type, r6.first_type) == false) goto L39;
        if (Internal.equals(this.second_type, r6.second_type) == false) goto L39;
        if (Internal.equals(this.style, r6.style) == false) goto L39;
        if (Internal.equals(this.pid, r6.pid) == false) goto L39;
        if (Internal.equals(this.pname, r6.pname) == false) goto L39;
        if (Internal.equals(this.pavatar, r6.pavatar) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cover;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.owner;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.onlines;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.joins;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.members.hashCode()) * 37;
        Boolean r21 = this.setTop;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.first_type;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.second_type;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.style;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.pid;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.pname;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.pavatar;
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
        r0.id = this.id;
        r0.cover = this.cover;
        r0.name = this.name;
        r0.owner = this.owner.longValue();
        r0.onlines = this.onlines.longValue();
        r0.joins = this.joins.longValue();
        r0.members = Internal.copyOf(this.members);
        r0.setTop = this.setTop.booleanValue();
        r0.first_type = this.first_type.longValue();
        r0.second_type = this.second_type.longValue();
        r0.style = this.style.longValue();
        r0.pid = this.pid;
        r0.pname = this.pname;
        r0.pavatar = this.pavatar;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
