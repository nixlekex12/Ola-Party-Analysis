package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EasyGift extends AndroidMessage<EasyGift, Builder> {
    public static final ProtoAdapter<EasyGift> ADAPTER = null;
    public static final Parcelable.Creator<EasyGift> CREATOR = null;
    public static final Boolean DEFAULT_ALREADY_ISSUE = null;
    public static final Long DEFAULT_GIFT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean already_issue;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long gift_id;

    public static final class Builder extends Message.Builder<EasyGift, Builder> {
        public boolean already_issue;
        public long gift_id;

        public Builder() {
        }

        public Builder already_issue(Boolean r1) {
            this.already_issue = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EasyGift build() {
            return new EasyGift(Long.valueOf(this.gift_id), Boolean.valueOf(this.already_issue), super.buildUnknownFields());
        }

        public Builder gift_id(Long r3) {
            this.gift_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<EasyGift> r0 = ProtoAdapter.newMessageAdapter(EasyGift.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIFT_ID = 0L;
        DEFAULT_ALREADY_ISSUE = Boolean.FALSE;
    }

    public EasyGift(Long r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public EasyGift(Long r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.gift_id = r2;
        this.already_issue = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EasyGift) == true) goto L8;
        return false;
    L8:
        EasyGift r6 = (EasyGift) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L15;
        if (Internal.equals(this.already_issue, r6.already_issue) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.gift_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.already_issue;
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
        r0.gift_id = this.gift_id.longValue();
        r0.already_issue = this.already_issue.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
