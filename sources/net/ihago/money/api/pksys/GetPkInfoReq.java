package net.ihago.money.api.pksys;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPkInfoReq extends AndroidMessage<GetPkInfoReq, Builder> {
    public static final ProtoAdapter<GetPkInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetPkInfoReq> CREATOR = null;
    public static final Long DEFAULT_MY_UID = null;
    public static final Long DEFAULT_OTHER_UID = null;
    public static final String DEFAULT_PK_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long my_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long other_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pk_id;

    public static final class Builder extends Message.Builder<GetPkInfoReq, Builder> {
        public long my_uid;
        public long other_uid;
        public String pk_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPkInfoReq build() {
            return new GetPkInfoReq(this.pk_id, Long.valueOf(this.my_uid), Long.valueOf(this.other_uid), super.buildUnknownFields());
        }

        public Builder my_uid(Long r3) {
            this.my_uid = r3.longValue();
            return this;
        }

        public Builder other_uid(Long r3) {
            this.other_uid = r3.longValue();
            return this;
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPkInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetPkInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MY_UID = 0L;
        DEFAULT_OTHER_UID = 0L;
    }

    public GetPkInfoReq(String r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetPkInfoReq(String r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.pk_id = r2;
        this.my_uid = r3;
        this.other_uid = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPkInfoReq) == true) goto L8;
        return false;
    L8:
        GetPkInfoReq r6 = (GetPkInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L17;
        if (Internal.equals(this.my_uid, r6.my_uid) == false) goto L17;
        if (Internal.equals(this.other_uid, r6.other_uid) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pk_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.my_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.other_uid;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.pk_id = this.pk_id;
        r0.my_uid = this.my_uid.longValue();
        r0.other_uid = this.other_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
