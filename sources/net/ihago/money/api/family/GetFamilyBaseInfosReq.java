package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyBaseInfosReq extends AndroidMessage<GetFamilyBaseInfosReq, Builder> {
    public static final ProtoAdapter<GetFamilyBaseInfosReq> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyBaseInfosReq> CREATOR = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> fids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    public static final class Builder extends Message.Builder<GetFamilyBaseInfosReq, Builder> {
        public List<String> fids;
        public long sequence;

        public Builder() {
            this.fids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyBaseInfosReq build() {
            return new GetFamilyBaseInfosReq(Long.valueOf(this.sequence), this.fids, super.buildUnknownFields());
        }

        public Builder fids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.fids = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyBaseInfosReq> r0 = ProtoAdapter.newMessageAdapter(GetFamilyBaseInfosReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
    }

    public GetFamilyBaseInfosReq(Long r2, List<String> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetFamilyBaseInfosReq(Long r2, List<String> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.sequence = r2;
        this.fids = Internal.immutableCopyOf("fids", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyBaseInfosReq) == true) goto L8;
        return false;
    L8:
        GetFamilyBaseInfosReq r6 = (GetFamilyBaseInfosReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L15;
        if (this.fids.equals(r6.fids) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.fids.hashCode();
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
        r0.sequence = this.sequence.longValue();
        r0.fids = Internal.copyOf(this.fids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
