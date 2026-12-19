package net.ihago.money.api.inshow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WearInshowReq extends AndroidMessage<WearInshowReq, Builder> {
    public static final ProtoAdapter<WearInshowReq> ADAPTER = null;
    public static final Parcelable.Creator<WearInshowReq> CREATOR = null;
    public static final Integer DEFAULT_INSHOW_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer inshow_id;

    public static final class Builder extends Message.Builder<WearInshowReq, Builder> {
        public int inshow_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WearInshowReq build() {
            return new WearInshowReq(Integer.valueOf(this.inshow_id), super.buildUnknownFields());
        }

        public Builder inshow_id(Integer r1) {
            this.inshow_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<WearInshowReq> r0 = ProtoAdapter.newMessageAdapter(WearInshowReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INSHOW_ID = 0;
    }

    public WearInshowReq(Integer r2) {
        this(r2, ByteString.EMPTY);
    }

    public WearInshowReq(Integer r2, ByteString r3) {
        super(ADAPTER, r3);
        this.inshow_id = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WearInshowReq) == true) goto L8;
        return false;
    L8:
        WearInshowReq r6 = (WearInshowReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.inshow_id, r6.inshow_id) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.inshow_id;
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
        r0.inshow_id = this.inshow_id.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
