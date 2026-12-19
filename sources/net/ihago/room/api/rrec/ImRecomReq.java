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
public final class ImRecomReq extends AndroidMessage<ImRecomReq, Builder> {
    public static final ProtoAdapter<ImRecomReq> ADAPTER = null;
    public static final Parcelable.Creator<ImRecomReq> CREATOR = null;
    public static final Integer DEFAULT_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> im_recom_types;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer limit;

    public static final class Builder extends Message.Builder<ImRecomReq, Builder> {
        public List<Integer> im_recom_types;
        public int limit;

        public Builder() {
            this.im_recom_types = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ImRecomReq build() {
            return new ImRecomReq(Integer.valueOf(this.limit), this.im_recom_types, super.buildUnknownFields());
        }

        public Builder im_recom_types(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.im_recom_types = r1;
            return this;
        }

        public Builder limit(Integer r1) {
            this.limit = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ImRecomReq> r0 = ProtoAdapter.newMessageAdapter(ImRecomReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIMIT = 0;
    }

    public ImRecomReq(Integer r2, List<Integer> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ImRecomReq(Integer r2, List<Integer> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.limit = r2;
        this.im_recom_types = Internal.immutableCopyOf("im_recom_types", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ImRecomReq) == true) goto L8;
        return false;
    L8:
        ImRecomReq r6 = (ImRecomReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.limit, r6.limit) == false) goto L15;
        if (this.im_recom_types.equals(r6.im_recom_types) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.limit;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.im_recom_types.hashCode();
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
        r0.limit = this.limit.intValue();
        r0.im_recom_types = Internal.copyOf(this.im_recom_types);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
