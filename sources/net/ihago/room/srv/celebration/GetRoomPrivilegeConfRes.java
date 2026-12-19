package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomPrivilegeConfRes extends AndroidMessage<GetRoomPrivilegeConfRes, Builder> {
    public static final ProtoAdapter<GetRoomPrivilegeConfRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomPrivilegeConfRes> CREATOR = null;
    public static final Long DEFAULT_DIAMOND = null;
    public static final Long DEFAULT_EXPIRE_SEC = null;
    public static final Integer DEFAULT_PACK_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long diamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long expire_sec;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer pack_type;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetRoomPrivilegeConfRes, Builder> {
        public long diamond;
        public long expire_sec;
        public int pack_type;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomPrivilegeConfRes build() {
            return new GetRoomPrivilegeConfRes(this.result, Integer.valueOf(this.pack_type), Long.valueOf(this.expire_sec), Long.valueOf(this.diamond), super.buildUnknownFields());
        }

        public Builder diamond(Long r3) {
            this.diamond = r3.longValue();
            return this;
        }

        public Builder expire_sec(Long r3) {
            this.expire_sec = r3.longValue();
            return this;
        }

        public Builder pack_type(Integer r1) {
            this.pack_type = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomPrivilegeConfRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomPrivilegeConfRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PACK_TYPE = 0;
        DEFAULT_EXPIRE_SEC = 0L;
        DEFAULT_DIAMOND = 0L;
    }

    public GetRoomPrivilegeConfRes(Result r7, Integer r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetRoomPrivilegeConfRes(Result r2, Integer r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.pack_type = r3;
        this.expire_sec = r4;
        this.diamond = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomPrivilegeConfRes) == true) goto L8;
        return false;
    L8:
        GetRoomPrivilegeConfRes r6 = (GetRoomPrivilegeConfRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.pack_type, r6.pack_type) == false) goto L19;
        if (Internal.equals(this.expire_sec, r6.expire_sec) == false) goto L19;
        if (Internal.equals(this.diamond, r6.diamond) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.pack_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.expire_sec;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.diamond;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.pack_type = this.pack_type.intValue();
        r0.expire_sec = this.expire_sec.longValue();
        r0.diamond = this.diamond.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
