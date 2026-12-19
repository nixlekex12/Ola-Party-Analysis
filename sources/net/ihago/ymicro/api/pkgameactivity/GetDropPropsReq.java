package net.ihago.ymicro.api.pkgameactivity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetDropPropsReq extends AndroidMessage<GetDropPropsReq, Builder> {
    public static final ProtoAdapter<GetDropPropsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetDropPropsReq> CREATOR = null;
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final Integer DEFAULT_SCENE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer scene_type;

    public static final class Builder extends Message.Builder<GetDropPropsReq, Builder> {
        public long id;
        public String room_id;
        public int scene_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetDropPropsReq build() {
            return new GetDropPropsReq(Long.valueOf(this.id), Integer.valueOf(this.scene_type), this.room_id, super.buildUnknownFields());
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder scene_type(Integer r1) {
            this.scene_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetDropPropsReq> r0 = ProtoAdapter.newMessageAdapter(GetDropPropsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_SCENE_TYPE = 0;
    }

    public GetDropPropsReq(Long r2, Integer r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetDropPropsReq(Long r2, Integer r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.id = r2;
        this.scene_type = r3;
        this.room_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetDropPropsReq) == true) goto L8;
        return false;
    L8:
        GetDropPropsReq r6 = (GetDropPropsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L17;
        if (Internal.equals(this.scene_type, r6.scene_type) == false) goto L17;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.scene_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.room_id;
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
        r0.id = this.id.longValue();
        r0.scene_type = this.scene_type.intValue();
        r0.room_id = this.room_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
