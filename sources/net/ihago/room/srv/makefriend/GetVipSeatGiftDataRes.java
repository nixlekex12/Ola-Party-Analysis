package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetVipSeatGiftDataRes extends AndroidMessage<GetVipSeatGiftDataRes, Builder> {
    public static final ProtoAdapter<GetVipSeatGiftDataRes> ADAPTER = null;
    public static final Parcelable.Creator<GetVipSeatGiftDataRes> CREATOR = null;
    public static final Long DEFAULT_DIAMONDS = null;
    public static final Long DEFAULT_ROOM_HIGHEST_DIAMONDS = null;
    public static final Long DEFAULT_ROOM_HIGHEST_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long diamonds;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long room_highest_diamonds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long room_highest_uid;

    public static final class Builder extends Message.Builder<GetVipSeatGiftDataRes, Builder> {
        public long diamonds;
        public Result result;
        public long room_highest_diamonds;
        public long room_highest_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetVipSeatGiftDataRes build() {
            return new GetVipSeatGiftDataRes(this.result, Long.valueOf(this.diamonds), Long.valueOf(this.room_highest_uid), Long.valueOf(this.room_highest_diamonds), super.buildUnknownFields());
        }

        public Builder diamonds(Long r3) {
            this.diamonds = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_highest_diamonds(Long r3) {
            this.room_highest_diamonds = r3.longValue();
            return this;
        }

        public Builder room_highest_uid(Long r3) {
            this.room_highest_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetVipSeatGiftDataRes> r0 = ProtoAdapter.newMessageAdapter(GetVipSeatGiftDataRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DIAMONDS = 0L;
        DEFAULT_ROOM_HIGHEST_UID = 0L;
        DEFAULT_ROOM_HIGHEST_DIAMONDS = 0L;
    }

    public GetVipSeatGiftDataRes(Result r7, Long r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetVipSeatGiftDataRes(Result r2, Long r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.diamonds = r3;
        this.room_highest_uid = r4;
        this.room_highest_diamonds = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetVipSeatGiftDataRes) == true) goto L8;
        return false;
    L8:
        GetVipSeatGiftDataRes r6 = (GetVipSeatGiftDataRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.diamonds, r6.diamonds) == false) goto L19;
        if (Internal.equals(this.room_highest_uid, r6.room_highest_uid) == false) goto L19;
        if (Internal.equals(this.room_highest_diamonds, r6.room_highest_diamonds) == false) goto L19;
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
        Long r6 = this.diamonds;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.room_highest_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.room_highest_diamonds;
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
        r0.diamonds = this.diamonds.longValue();
        r0.room_highest_uid = this.room_highest_uid.longValue();
        r0.room_highest_diamonds = this.room_highest_diamonds.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
