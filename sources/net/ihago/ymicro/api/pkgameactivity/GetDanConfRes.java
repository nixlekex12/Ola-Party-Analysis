package net.ihago.ymicro.api.pkgameactivity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetDanConfRes extends AndroidMessage<GetDanConfRes, Builder> {
    public static final ProtoAdapter<GetDanConfRes> ADAPTER = null;
    public static final Parcelable.Creator<GetDanConfRes> CREATOR = null;
    public static final Long DEFAULT_COIN_FOR_PK = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long coin_for_pk;

    @WireField(adapter = "net.ihago.ymicro.api.pkgameactivity.DanInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<DanInfo> dans;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetDanConfRes, Builder> {
        public long coin_for_pk;
        public List<DanInfo> dans;
        public Result result;

        public Builder() {
            this.dans = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetDanConfRes build() {
            return new GetDanConfRes(this.result, this.dans, Long.valueOf(this.coin_for_pk), super.buildUnknownFields());
        }

        public Builder coin_for_pk(Long r3) {
            this.coin_for_pk = r3.longValue();
            return this;
        }

        public Builder dans(List<DanInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.dans = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetDanConfRes> r0 = ProtoAdapter.newMessageAdapter(GetDanConfRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COIN_FOR_PK = 0L;
    }

    public GetDanConfRes(Result r2, List<DanInfo> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetDanConfRes(Result r2, List<DanInfo> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.dans = Internal.immutableCopyOf("dans", r3);
        this.coin_for_pk = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetDanConfRes) == true) goto L8;
        return false;
    L8:
        GetDanConfRes r6 = (GetDanConfRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.dans.equals(r6.dans) == false) goto L17;
        if (Internal.equals(this.coin_for_pk, r6.coin_for_pk) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.dans.hashCode()) * 37;
        Long r6 = this.coin_for_pk;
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
        r0.result = this.result;
        r0.dans = Internal.copyOf(this.dans);
        r0.coin_for_pk = this.coin_for_pk.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
