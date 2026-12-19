package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchBookUsers extends AndroidMessage<BatchBookUsers, Builder> {
    public static final ProtoAdapter<BatchBookUsers> ADAPTER = null;
    public static final Parcelable.Creator<BatchBookUsers> CREATOR = null;
    public static final Integer DEFAULT_ACT_STATUS = null;
    public static final Long DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer act_status;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<UserInfo> book_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long total;

    public static final class Builder extends Message.Builder<BatchBookUsers, Builder> {
        public int act_status;
        public List<UserInfo> book_users;
        public long total;

        public Builder() {
            this.book_users = Internal.newMutableList();
        }

        public Builder act_status(Integer r1) {
            this.act_status = r1.intValue();
            return this;
        }

        public Builder book_users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.book_users = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchBookUsers build() {
            return new BatchBookUsers(this.book_users, Long.valueOf(this.total), Integer.valueOf(this.act_status), super.buildUnknownFields());
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BatchBookUsers> r0 = ProtoAdapter.newMessageAdapter(BatchBookUsers.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL = 0L;
        DEFAULT_ACT_STATUS = 0;
    }

    public BatchBookUsers(List<UserInfo> r2, Long r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BatchBookUsers(List<UserInfo> r2, Long r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.book_users = Internal.immutableCopyOf("book_users", r2);
        this.total = r3;
        this.act_status = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchBookUsers) == true) goto L8;
        return false;
    L8:
        BatchBookUsers r6 = (BatchBookUsers) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.book_users.equals(r6.book_users) == false) goto L17;
        if (Internal.equals(this.total, r6.total) == false) goto L17;
        if (Internal.equals(this.act_status, r6.act_status) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.book_users.hashCode()) * 37;
        Long r2 = this.total;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.act_status;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.book_users = Internal.copyOf(this.book_users);
        r0.total = this.total.longValue();
        r0.act_status = this.act_status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
