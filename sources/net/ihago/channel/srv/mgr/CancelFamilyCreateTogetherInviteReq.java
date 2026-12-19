package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CancelFamilyCreateTogetherInviteReq extends AndroidMessage<CancelFamilyCreateTogetherInviteReq, Builder> {
    public static final ProtoAdapter<CancelFamilyCreateTogetherInviteReq> ADAPTER = null;
    public static final Parcelable.Creator<CancelFamilyCreateTogetherInviteReq> CREATOR = null;
    public static final String DEFAULT_ID = "";
    public static final Long DEFAULT_TO_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long to_uid;

    public static final class Builder extends Message.Builder<CancelFamilyCreateTogetherInviteReq, Builder> {
        public String id;
        public long to_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CancelFamilyCreateTogetherInviteReq build() {
            return new CancelFamilyCreateTogetherInviteReq(this.id, Long.valueOf(this.to_uid), super.buildUnknownFields());
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder to_uid(Long r3) {
            this.to_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CancelFamilyCreateTogetherInviteReq> r0 = ProtoAdapter.newMessageAdapter(CancelFamilyCreateTogetherInviteReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TO_UID = 0L;
    }

    public CancelFamilyCreateTogetherInviteReq(String r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CancelFamilyCreateTogetherInviteReq(String r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = r2;
        this.to_uid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CancelFamilyCreateTogetherInviteReq) == true) goto L8;
        return false;
    L8:
        CancelFamilyCreateTogetherInviteReq r6 = (CancelFamilyCreateTogetherInviteReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L15;
        if (Internal.equals(this.to_uid, r6.to_uid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.to_uid;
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
        r0.id = this.id;
        r0.to_uid = this.to_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
