package net.ihago.base.api.subaccount;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class DoNotDisturbReq extends AndroidMessage<DoNotDisturbReq, Builder> {
    public static final ProtoAdapter<DoNotDisturbReq> ADAPTER = null;
    public static final Parcelable.Creator<DoNotDisturbReq> CREATOR = null;
    public static final Boolean DEFAULT_NOTIFY = null;
    public static final String DEFAULT_SUB_ACCOUNT_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean notify;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String sub_account_id;

    public static final class Builder extends Message.Builder<DoNotDisturbReq, Builder> {
        public boolean notify;
        public String sub_account_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DoNotDisturbReq build() {
            return new DoNotDisturbReq(this.sub_account_id, Boolean.valueOf(this.notify), super.buildUnknownFields());
        }

        public Builder notify(Boolean r1) {
            this.notify = r1.booleanValue();
            return this;
        }

        public Builder sub_account_id(String r1) {
            this.sub_account_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DoNotDisturbReq> r0 = ProtoAdapter.newMessageAdapter(DoNotDisturbReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NOTIFY = Boolean.FALSE;
    }

    public DoNotDisturbReq(String r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public DoNotDisturbReq(String r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.sub_account_id = r2;
        this.notify = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DoNotDisturbReq) == true) goto L8;
        return false;
    L8:
        DoNotDisturbReq r6 = (DoNotDisturbReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.sub_account_id, r6.sub_account_id) == false) goto L15;
        if (Internal.equals(this.notify, r6.notify) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.sub_account_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.notify;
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
        r0.sub_account_id = this.sub_account_id;
        r0.notify = this.notify.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
