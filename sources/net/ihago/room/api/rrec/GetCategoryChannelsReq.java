package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCategoryChannelsReq extends AndroidMessage<GetCategoryChannelsReq, Builder> {
    public static final ProtoAdapter<GetCategoryChannelsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetCategoryChannelsReq> CREATOR = null;
    public static final Boolean DEFAULT_NEED_ISOLATED = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean need_isolated;

    @WireField(adapter = "net.ihago.room.api.rrec.GetCategoryData#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<GetCategoryData> reqs;

    public static final class Builder extends Message.Builder<GetCategoryChannelsReq, Builder> {
        public boolean need_isolated;
        public List<GetCategoryData> reqs;

        public Builder() {
            this.reqs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCategoryChannelsReq build() {
            return new GetCategoryChannelsReq(this.reqs, Boolean.valueOf(this.need_isolated), super.buildUnknownFields());
        }

        public Builder need_isolated(Boolean r1) {
            this.need_isolated = r1.booleanValue();
            return this;
        }

        public Builder reqs(List<GetCategoryData> r1) {
            Internal.checkElementsNotNull(r1);
            this.reqs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCategoryChannelsReq> r0 = ProtoAdapter.newMessageAdapter(GetCategoryChannelsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEED_ISOLATED = Boolean.FALSE;
    }

    public GetCategoryChannelsReq(List<GetCategoryData> r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetCategoryChannelsReq(List<GetCategoryData> r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.reqs = Internal.immutableCopyOf("reqs", r2);
        this.need_isolated = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCategoryChannelsReq) == true) goto L8;
        return false;
    L8:
        GetCategoryChannelsReq r6 = (GetCategoryChannelsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.reqs.equals(r6.reqs) == false) goto L15;
        if (Internal.equals(this.need_isolated, r6.need_isolated) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.reqs.hashCode()) * 37;
        Boolean r2 = this.need_isolated;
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
        r0.reqs = Internal.copyOf(this.reqs);
        r0.need_isolated = this.need_isolated.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
