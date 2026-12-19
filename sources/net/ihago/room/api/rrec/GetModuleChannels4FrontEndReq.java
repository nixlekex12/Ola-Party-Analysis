package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetModuleChannels4FrontEndReq extends AndroidMessage<GetModuleChannels4FrontEndReq, Builder> {
    public static final ProtoAdapter<GetModuleChannels4FrontEndReq> ADAPTER = null;
    public static final Parcelable.Creator<GetModuleChannels4FrontEndReq> CREATOR = null;
    public static final Integer DEFAULT_SPECIAL_MODULE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer special_module_type;

    public static final class Builder extends Message.Builder<GetModuleChannels4FrontEndReq, Builder> {
        public Page page;
        public int special_module_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetModuleChannels4FrontEndReq build() {
            return new GetModuleChannels4FrontEndReq(this.page, Integer.valueOf(this.special_module_type), super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder special_module_type(Integer r1) {
            this.special_module_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetModuleChannels4FrontEndReq> r0 = ProtoAdapter.newMessageAdapter(GetModuleChannels4FrontEndReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SPECIAL_MODULE_TYPE = 0;
    }

    public GetModuleChannels4FrontEndReq(Page r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetModuleChannels4FrontEndReq(Page r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.page = r2;
        this.special_module_type = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetModuleChannels4FrontEndReq) == true) goto L8;
        return false;
    L8:
        GetModuleChannels4FrontEndReq r6 = (GetModuleChannels4FrontEndReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L15;
        if (Internal.equals(this.special_module_type, r6.special_module_type) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.special_module_type;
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
        r0.page = this.page;
        r0.special_module_type = this.special_module_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
