package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserWheatInfo extends AndroidMessage<UserWheatInfo, Builder> {
    public static final ProtoAdapter<UserWheatInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserWheatInfo> CREATOR = null;
    public static final Long DEFAULT_EXPIRED_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long expired_ts;

    @WireField(adapter = "net.ihago.money.api.privilege.WheatInfo#ADAPTER", tag = 1)
    public final WheatInfo info;

    public static final class Builder extends Message.Builder<UserWheatInfo, Builder> {
        public long expired_ts;
        public WheatInfo info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserWheatInfo build() {
            return new UserWheatInfo(this.info, Long.valueOf(this.expired_ts), super.buildUnknownFields());
        }

        public Builder expired_ts(Long r3) {
            this.expired_ts = r3.longValue();
            return this;
        }

        public Builder info(WheatInfo r1) {
            this.info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UserWheatInfo> r0 = ProtoAdapter.newMessageAdapter(UserWheatInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPIRED_TS = 0L;
    }

    public UserWheatInfo(WheatInfo r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UserWheatInfo(WheatInfo r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.info = r2;
        this.expired_ts = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserWheatInfo) == true) goto L8;
        return false;
    L8:
        UserWheatInfo r6 = (UserWheatInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.info, r6.info) == false) goto L15;
        if (Internal.equals(this.expired_ts, r6.expired_ts) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        WheatInfo r2 = this.info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.expired_ts;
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
        r0.info = this.info;
        r0.expired_ts = this.expired_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
