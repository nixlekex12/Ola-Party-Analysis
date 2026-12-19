package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetSpecialTabContentReq extends AndroidMessage<GetSpecialTabContentReq, Builder> {
    public static final ProtoAdapter<GetSpecialTabContentReq> ADAPTER = null;
    public static final Parcelable.Creator<GetSpecialTabContentReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> tids;

    public static final class Builder extends Message.Builder<GetSpecialTabContentReq, Builder> {
        public List<Long> tids;

        public Builder() {
            this.tids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSpecialTabContentReq build() {
            return new GetSpecialTabContentReq(this.tids, super.buildUnknownFields());
        }

        public Builder tids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.tids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSpecialTabContentReq> r0 = ProtoAdapter.newMessageAdapter(GetSpecialTabContentReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetSpecialTabContentReq(List<Long> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetSpecialTabContentReq(List<Long> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.tids = Internal.immutableCopyOf("tids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSpecialTabContentReq) == true) goto L8;
        return false;
    L8:
        GetSpecialTabContentReq r6 = (GetSpecialTabContentReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.tids.equals(r6.tids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.tids.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tids = Internal.copyOf(this.tids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
