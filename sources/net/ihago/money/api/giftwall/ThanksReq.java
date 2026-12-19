package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThanksReq extends AndroidMessage<ThanksReq, Builder> {
    public static final ProtoAdapter<ThanksReq> ADAPTER = null;
    public static final Parcelable.Creator<ThanksReq> CREATOR = null;
    public static final Long DEFAULT_PROPS_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long props_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<ThanksReq, Builder> {
        public long props_id;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThanksReq build() {
            return new ThanksReq(this.uids, Long.valueOf(this.props_id), super.buildUnknownFields());
        }

        public Builder props_id(Long r3) {
            this.props_id = r3.longValue();
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ThanksReq> r0 = ProtoAdapter.newMessageAdapter(ThanksReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PROPS_ID = 0L;
    }

    public ThanksReq(List<Long> r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ThanksReq(List<Long> r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.props_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThanksReq) == true) goto L8;
        return false;
    L8:
        ThanksReq r6 = (ThanksReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L15;
        if (Internal.equals(this.props_id, r6.props_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        Long r2 = this.props_id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uids = Internal.copyOf(this.uids);
        r0.props_id = this.props_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
