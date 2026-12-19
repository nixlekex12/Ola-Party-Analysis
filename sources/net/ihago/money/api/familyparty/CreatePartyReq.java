package net.ihago.money.api.familyparty;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CreatePartyReq extends AndroidMessage<CreatePartyReq, Builder> {
    public static final ProtoAdapter<CreatePartyReq> ADAPTER = null;
    public static final Parcelable.Creator<CreatePartyReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_DESC = "";
    public static final Long DEFAULT_END_AT = null;
    public static final Boolean DEFAULT_IS_NOTIFY_ALL_MEMBERS = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_START_AT = null;
    public static final Long DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long end_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean is_notify_all_members;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long start_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long type;

    public static final class Builder extends Message.Builder<CreatePartyReq, Builder> {
        public String cid;
        public String desc;
        public long end_at;
        public boolean is_notify_all_members;
        public String name;
        public long start_at;
        public long type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreatePartyReq build() {
            return new CreatePartyReq(Long.valueOf(this.type), this.name, this.desc, this.cid, Long.valueOf(this.start_at), Long.valueOf(this.end_at), Boolean.valueOf(this.is_notify_all_members), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder end_at(Long r3) {
            this.end_at = r3.longValue();
            return this;
        }

        public Builder is_notify_all_members(Boolean r1) {
            this.is_notify_all_members = r1.booleanValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder start_at(Long r3) {
            this.start_at = r3.longValue();
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CreatePartyReq> r0 = ProtoAdapter.newMessageAdapter(CreatePartyReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0L;
        DEFAULT_START_AT = 0L;
        DEFAULT_END_AT = 0L;
        DEFAULT_IS_NOTIFY_ALL_MEMBERS = Boolean.FALSE;
    }

    public CreatePartyReq(Long r10, String r11, String r12, String r13, Long r14, Long r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public CreatePartyReq(Long r2, String r3, String r4, String r5, Long r6, Long r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.type = r2;
        this.name = r3;
        this.desc = r4;
        this.cid = r5;
        this.start_at = r6;
        this.end_at = r7;
        this.is_notify_all_members = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreatePartyReq) == true) goto L8;
        return false;
    L8:
        CreatePartyReq r6 = (CreatePartyReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L25;
        if (Internal.equals(this.name, r6.name) == false) goto L25;
        if (Internal.equals(this.desc, r6.desc) == false) goto L25;
        if (Internal.equals(this.cid, r6.cid) == false) goto L25;
        if (Internal.equals(this.start_at, r6.start_at) == false) goto L25;
        if (Internal.equals(this.end_at, r6.end_at) == false) goto L25;
        if (Internal.equals(this.is_notify_all_members, r6.is_notify_all_members) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.type;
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
        String r9 = this.desc;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.start_at;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.end_at;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_notify_all_members;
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
        r0.type = this.type.longValue();
        r0.name = this.name;
        r0.desc = this.desc;
        r0.cid = this.cid;
        r0.start_at = this.start_at.longValue();
        r0.end_at = this.end_at.longValue();
        r0.is_notify_all_members = this.is_notify_all_members.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
