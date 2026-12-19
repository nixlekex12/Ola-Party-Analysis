package net.ihago.base.api.subaccount;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SubMember extends AndroidMessage<SubMember, Builder> {
    public static final ProtoAdapter<SubMember> ADAPTER = null;
    public static final Parcelable.Creator<SubMember> CREATOR = null;
    public static final Integer DEFAULT_MSG_RECEIVE_MODE = null;
    public static final String DEFAULT_SUB_ACCOUNT_ID = "";
    public static final Long DEFAULT_TIME = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer msg_receive_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String sub_account_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<SubMember, Builder> {
        public int msg_receive_mode;
        public String sub_account_id;
        public long time;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SubMember build() {
            return new SubMember(this.sub_account_id, Long.valueOf(this.uid), Integer.valueOf(this.msg_receive_mode), Long.valueOf(this.time), super.buildUnknownFields());
        }

        public Builder msg_receive_mode(Integer r1) {
            this.msg_receive_mode = r1.intValue();
            return this;
        }

        public Builder sub_account_id(String r1) {
            this.sub_account_id = r1;
            return this;
        }

        public Builder time(Long r3) {
            this.time = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SubMember> r0 = ProtoAdapter.newMessageAdapter(SubMember.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_MSG_RECEIVE_MODE = 0;
        DEFAULT_TIME = 0L;
    }

    public SubMember(String r7, Long r8, Integer r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SubMember(String r2, Long r3, Integer r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.sub_account_id = r2;
        this.uid = r3;
        this.msg_receive_mode = r4;
        this.time = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SubMember) == true) goto L8;
        return false;
    L8:
        SubMember r6 = (SubMember) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.sub_account_id, r6.sub_account_id) == false) goto L19;
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.msg_receive_mode, r6.msg_receive_mode) == false) goto L19;
        if (Internal.equals(this.time, r6.time) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.sub_account_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.msg_receive_mode;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.time;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sub_account_id = this.sub_account_id;
        r0.uid = this.uid.longValue();
        r0.msg_receive_mode = this.msg_receive_mode.intValue();
        r0.time = this.time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
