package net.ihago.ymicro.srv.gamemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UseGamePropReq extends AndroidMessage<UseGamePropReq, Builder> {
    public static final ProtoAdapter<UseGamePropReq> ADAPTER = null;
    public static final Parcelable.Creator<UseGamePropReq> CREATOR = null;
    public static final Long DEFAULT_COMMODITY_ID = null;
    public static final Integer DEFAULT_COMMODITY_TYPE = null;
    public static final String DEFAULT_GID = "";
    public static final String DEFAULT_ROOM_ID = "";
    public static final Long DEFAULT_TO_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long commodity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer commodity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long to_uid;

    public static final class Builder extends Message.Builder<UseGamePropReq, Builder> {
        public long commodity_id;
        public int commodity_type;
        public String gid;
        public String room_id;
        public long to_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UseGamePropReq build() {
            return new UseGamePropReq(Integer.valueOf(this.commodity_type), Long.valueOf(this.commodity_id), Long.valueOf(this.to_uid), this.gid, this.room_id, super.buildUnknownFields());
        }

        public Builder commodity_id(Long r3) {
            this.commodity_id = r3.longValue();
            return this;
        }

        public Builder commodity_type(Integer r1) {
            this.commodity_type = r1.intValue();
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder to_uid(Long r3) {
            this.to_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UseGamePropReq> r0 = ProtoAdapter.newMessageAdapter(UseGamePropReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COMMODITY_TYPE = 0;
        DEFAULT_COMMODITY_ID = 0L;
        DEFAULT_TO_UID = 0L;
    }

    public UseGamePropReq(Integer r8, Long r9, Long r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public UseGamePropReq(Integer r2, Long r3, Long r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.commodity_type = r2;
        this.commodity_id = r3;
        this.to_uid = r4;
        this.gid = r5;
        this.room_id = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UseGamePropReq) == true) goto L8;
        return false;
    L8:
        UseGamePropReq r6 = (UseGamePropReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L21;
        if (Internal.equals(this.commodity_id, r6.commodity_id) == false) goto L21;
        if (Internal.equals(this.to_uid, r6.to_uid) == false) goto L21;
        if (Internal.equals(this.gid, r6.gid) == false) goto L21;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.commodity_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.commodity_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.to_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.gid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.room_id;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.commodity_type = this.commodity_type.intValue();
        r0.commodity_id = this.commodity_id.longValue();
        r0.to_uid = this.to_uid.longValue();
        r0.gid = this.gid;
        r0.room_id = this.room_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
