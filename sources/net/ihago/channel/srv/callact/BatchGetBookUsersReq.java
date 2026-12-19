package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchGetBookUsersReq extends AndroidMessage<BatchGetBookUsersReq, Builder> {
    public static final ProtoAdapter<BatchGetBookUsersReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetBookUsersReq> CREATOR = null;
    public static final Long DEFAULT_LIMIT = null;
    public static final Boolean DEFAULT_RET_ACT_STATUS = null;
    public static final Boolean DEFAULT_RET_NO_USER_INFO = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> act_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean ret_act_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean ret_no_user_info;

    public static final class Builder extends Message.Builder<BatchGetBookUsersReq, Builder> {
        public List<String> act_ids;
        public long limit;
        public boolean ret_act_status;
        public boolean ret_no_user_info;

        public Builder() {
            this.act_ids = Internal.newMutableList();
        }

        public Builder act_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.act_ids = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetBookUsersReq build() {
            return new BatchGetBookUsersReq(this.act_ids, Long.valueOf(this.limit), Boolean.valueOf(this.ret_act_status), Boolean.valueOf(this.ret_no_user_info), super.buildUnknownFields());
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }

        public Builder ret_act_status(Boolean r1) {
            this.ret_act_status = r1.booleanValue();
            return this;
        }

        public Builder ret_no_user_info(Boolean r1) {
            this.ret_no_user_info = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetBookUsersReq> r0 = ProtoAdapter.newMessageAdapter(BatchGetBookUsersReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIMIT = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_RET_ACT_STATUS = r1;
        DEFAULT_RET_NO_USER_INFO = r1;
    }

    public BatchGetBookUsersReq(List<String> r7, Long r8, Boolean r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BatchGetBookUsersReq(List<String> r2, Long r3, Boolean r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.act_ids = Internal.immutableCopyOf("act_ids", r2);
        this.limit = r3;
        this.ret_act_status = r4;
        this.ret_no_user_info = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetBookUsersReq) == true) goto L8;
        return false;
    L8:
        BatchGetBookUsersReq r6 = (BatchGetBookUsersReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.act_ids.equals(r6.act_ids) == false) goto L19;
        if (Internal.equals(this.limit, r6.limit) == false) goto L19;
        if (Internal.equals(this.ret_act_status, r6.ret_act_status) == false) goto L19;
        if (Internal.equals(this.ret_no_user_info, r6.ret_no_user_info) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = ((unknownFields().hashCode() * 37) + this.act_ids.hashCode()) * 37;
        Long r2 = this.limit;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.ret_act_status;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.ret_no_user_info;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.act_ids = Internal.copyOf(this.act_ids);
        r0.limit = this.limit.longValue();
        r0.ret_act_status = this.ret_act_status.booleanValue();
        r0.ret_no_user_info = this.ret_no_user_info.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
