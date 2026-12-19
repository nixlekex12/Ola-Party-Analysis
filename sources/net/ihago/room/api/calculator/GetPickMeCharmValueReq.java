package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPickMeCharmValueReq extends AndroidMessage<GetPickMeCharmValueReq, Builder> {
    public static final ProtoAdapter<GetPickMeCharmValueReq> ADAPTER = null;
    public static final Parcelable.Creator<GetPickMeCharmValueReq> CREATOR = null;
    public static final Long DEFAULT_GIRL_UID = null;
    public static final Long DEFAULT_MAN_UID = null;
    public static final String DEFAULT_ROOM_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long girl_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long man_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String room_id;

    public static final class Builder extends Message.Builder<GetPickMeCharmValueReq, Builder> {
        public long girl_uid;
        public long man_uid;
        public String room_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPickMeCharmValueReq build() {
            return new GetPickMeCharmValueReq(this.room_id, Long.valueOf(this.man_uid), Long.valueOf(this.girl_uid), super.buildUnknownFields());
        }

        public Builder girl_uid(Long r3) {
            this.girl_uid = r3.longValue();
            return this;
        }

        public Builder man_uid(Long r3) {
            this.man_uid = r3.longValue();
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPickMeCharmValueReq> r0 = ProtoAdapter.newMessageAdapter(GetPickMeCharmValueReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MAN_UID = 0L;
        DEFAULT_GIRL_UID = 0L;
    }

    public GetPickMeCharmValueReq(String r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetPickMeCharmValueReq(String r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.room_id = r2;
        this.man_uid = r3;
        this.girl_uid = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPickMeCharmValueReq) == true) goto L8;
        return false;
    L8:
        GetPickMeCharmValueReq r6 = (GetPickMeCharmValueReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L17;
        if (Internal.equals(this.man_uid, r6.man_uid) == false) goto L17;
        if (Internal.equals(this.girl_uid, r6.girl_uid) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.room_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.man_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.girl_uid;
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
        r0.room_id = this.room_id;
        r0.man_uid = this.man_uid.longValue();
        r0.girl_uid = this.girl_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
