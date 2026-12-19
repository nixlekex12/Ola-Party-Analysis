package net.ihago.money.api.couples;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ApplyItem extends AndroidMessage<ApplyItem, Builder> {
    public static final ProtoAdapter<ApplyItem> ADAPTER = null;
    public static final Parcelable.Creator<ApplyItem> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_CP_UID = null;
    public static final String DEFAULT_DECLARATION = "";
    public static final Long DEFAULT_GIFT_ID = null;
    public static final Long DEFAULT_GIFT_NUM = null;
    public static final Integer DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long cp_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String declaration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long gift_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long gift_num;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer status;

    public static final class Builder extends Message.Builder<ApplyItem, Builder> {
        public String cid;
        public long cp_uid;
        public String declaration;
        public long gift_id;
        public long gift_num;
        public UserInfo info;
        public int status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ApplyItem build() {
            return new ApplyItem(this.info, Integer.valueOf(this.status), this.declaration, Long.valueOf(this.cp_uid), Long.valueOf(this.gift_id), Long.valueOf(this.gift_num), this.cid, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cp_uid(Long r3) {
            this.cp_uid = r3.longValue();
            return this;
        }

        public Builder declaration(String r1) {
            this.declaration = r1;
            return this;
        }

        public Builder gift_id(Long r3) {
            this.gift_id = r3.longValue();
            return this;
        }

        public Builder gift_num(Long r3) {
            this.gift_num = r3.longValue();
            return this;
        }

        public Builder info(UserInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }
    }

    public static final enum EStatus extends Enum<EStatus> implements WireEnum {
        private static final /* synthetic */ EStatus[] $VALUES = null;
        public static final ProtoAdapter<EStatus> ADAPTER = null;
        public static final EStatus Status_Cp_Limit = null;
        public static final EStatus Status_Is_Cp = null;
        public static final EStatus Status_Is_Pass = null;
        public static final EStatus Status_None = null;
        public static final EStatus Status_Not_Diamond = null;
        public static final EStatus Status_Reject = null;
        public static final EStatus Status_Wait_Confirm = null;
        public static final EStatus UNRECOGNIZED = null;
        private final int value;

        static {
            EStatus r0 = new EStatus("Status_None", 0, 0);
            Status_None = r0;
            EStatus r1 = new EStatus("Status_Wait_Confirm", 1, 1);
            Status_Wait_Confirm = r1;
            EStatus r3 = new EStatus("Status_Is_Pass", 2, 2);
            Status_Is_Pass = r3;
            EStatus r5 = new EStatus("Status_Reject", 3, 3);
            Status_Reject = r5;
            EStatus r7 = new EStatus("Status_Not_Diamond", 4, 4);
            Status_Not_Diamond = r7;
            EStatus r9 = new EStatus("Status_Cp_Limit", 5, 5);
            Status_Cp_Limit = r9;
            EStatus r11 = new EStatus("Status_Is_Cp", 6, 6);
            Status_Is_Cp = r11;
            EStatus r13 = new EStatus("UNRECOGNIZED", 7, -1);
            UNRECOGNIZED = r13;
            $VALUES = new EStatus[]{r0, r1, r3, r5, r7, r9, r11, r13};
            ADAPTER = ProtoAdapter.newEnumAdapter(EStatus.class);
        }

        private EStatus(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static EStatus fromValue(int r0) {
            switch(r0) {
                case 0: goto L18;
                case 1: goto L16;
                case 2: goto L14;
                case 3: goto L12;
                case 4: goto L10;
                case 5: goto L8;
                case 6: goto L6;
                default: goto L4;
            };
        L4:
            return UNRECOGNIZED;
        L6:
            return Status_Is_Cp;
        L8:
            return Status_Cp_Limit;
        L10:
            return Status_Not_Diamond;
        L12:
            return Status_Reject;
        L14:
            return Status_Is_Pass;
        L16:
            return Status_Wait_Confirm;
        L18:
            return Status_None;
        }

        public static EStatus valueOf(String r1) {
            return (EStatus) Enum.valueOf(EStatus.class, r1);
        }

        public static EStatus[] values() {
            return (EStatus[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<ApplyItem> r0 = ProtoAdapter.newMessageAdapter(ApplyItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = 0;
        DEFAULT_CP_UID = 0L;
        DEFAULT_GIFT_ID = 0L;
        DEFAULT_GIFT_NUM = 0L;
    }

    public ApplyItem(UserInfo r10, Integer r11, String r12, Long r13, Long r14, Long r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ApplyItem(UserInfo r2, Integer r3, String r4, Long r5, Long r6, Long r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.info = r2;
        this.status = r3;
        this.declaration = r4;
        this.cp_uid = r5;
        this.gift_id = r6;
        this.gift_num = r7;
        this.cid = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ApplyItem) == true) goto L8;
        return false;
    L8:
        ApplyItem r6 = (ApplyItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.info, r6.info) == false) goto L25;
        if (Internal.equals(this.status, r6.status) == false) goto L25;
        if (Internal.equals(this.declaration, r6.declaration) == false) goto L25;
        if (Internal.equals(this.cp_uid, r6.cp_uid) == false) goto L25;
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L25;
        if (Internal.equals(this.gift_num, r6.gift_num) == false) goto L25;
        if (Internal.equals(this.cid, r6.cid) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.status;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.declaration;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.cp_uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.gift_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.gift_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.cid;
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
        r0.info = this.info;
        r0.status = this.status.intValue();
        r0.declaration = this.declaration;
        r0.cp_uid = this.cp_uid.longValue();
        r0.gift_id = this.gift_id.longValue();
        r0.gift_num = this.gift_num.longValue();
        r0.cid = this.cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
