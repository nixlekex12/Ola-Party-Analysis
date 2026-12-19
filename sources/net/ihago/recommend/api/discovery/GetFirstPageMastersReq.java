package net.ihago.recommend.api.discovery;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFirstPageMastersReq extends AndroidMessage<GetFirstPageMastersReq, Builder> {
    public static final ProtoAdapter<GetFirstPageMastersReq> ADAPTER = null;
    public static final Parcelable.Creator<GetFirstPageMastersReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> filter_uids;

    public static final class Builder extends Message.Builder<GetFirstPageMastersReq, Builder> {
        public List<Long> filter_uids;

        public Builder() {
            this.filter_uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFirstPageMastersReq build() {
            return new GetFirstPageMastersReq(this.filter_uids, super.buildUnknownFields());
        }

        public Builder filter_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.filter_uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFirstPageMastersReq> r0 = ProtoAdapter.newMessageAdapter(GetFirstPageMastersReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFirstPageMastersReq(List<Long> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetFirstPageMastersReq(List<Long> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.filter_uids = Internal.immutableCopyOf("filter_uids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFirstPageMastersReq) == true) goto L8;
        return false;
    L8:
        GetFirstPageMastersReq r6 = (GetFirstPageMastersReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.filter_uids.equals(r6.filter_uids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.filter_uids.hashCode();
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
        r0.filter_uids = Internal.copyOf(this.filter_uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
