package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMyTopCInfoReq extends AndroidMessage<GetMyTopCInfoReq, Builder> {
    public static final ProtoAdapter<GetMyTopCInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetMyTopCInfoReq> CREATOR = null;
    public static final Boolean DEFAULT_NO_HIDE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean no_hide;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 1)
    public final CInfo selector;

    public static final class Builder extends Message.Builder<GetMyTopCInfoReq, Builder> {
        public boolean no_hide;
        public CInfo selector;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMyTopCInfoReq build() {
            return new GetMyTopCInfoReq(this.selector, Boolean.valueOf(this.no_hide), super.buildUnknownFields());
        }

        public Builder no_hide(Boolean r1) {
            this.no_hide = r1.booleanValue();
            return this;
        }

        public Builder selector(CInfo r1) {
            this.selector = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMyTopCInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetMyTopCInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NO_HIDE = Boolean.FALSE;
    }

    public GetMyTopCInfoReq(CInfo r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetMyTopCInfoReq(CInfo r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.selector = r2;
        this.no_hide = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMyTopCInfoReq) == true) goto L8;
        return false;
    L8:
        GetMyTopCInfoReq r6 = (GetMyTopCInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.selector, r6.selector) == false) goto L15;
        if (Internal.equals(this.no_hide, r6.no_hide) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        CInfo r2 = this.selector;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.no_hide;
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
        r0.selector = this.selector;
        r0.no_hide = this.no_hide.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
