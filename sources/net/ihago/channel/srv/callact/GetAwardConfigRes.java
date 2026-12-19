package net.ihago.channel.srv.callact;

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
public final class GetAwardConfigRes extends AndroidMessage<GetAwardConfigRes, Builder> {
    public static final ProtoAdapter<GetAwardConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAwardConfigRes> CREATOR = null;
    public static final Long DEFAULT_COUNT_LIMIT = null;
    public static final Long DEFAULT_DIAMOND_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long count_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long diamond_limit;

    @WireField(adapter = "net.ihago.channel.srv.callact.AwardGift#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<AwardGift> gifts;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetAwardConfigRes, Builder> {
        public long count_limit;
        public long diamond_limit;
        public List<AwardGift> gifts;
        public Result result;

        public Builder() {
            this.gifts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAwardConfigRes build() {
            return new GetAwardConfigRes(this.result, this.gifts, Long.valueOf(this.count_limit), Long.valueOf(this.diamond_limit), super.buildUnknownFields());
        }

        public Builder count_limit(Long r3) {
            this.count_limit = r3.longValue();
            return this;
        }

        public Builder diamond_limit(Long r3) {
            this.diamond_limit = r3.longValue();
            return this;
        }

        public Builder gifts(List<AwardGift> r1) {
            Internal.checkElementsNotNull(r1);
            this.gifts = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetAwardConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetAwardConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COUNT_LIMIT = 0L;
        DEFAULT_DIAMOND_LIMIT = 0L;
    }

    public GetAwardConfigRes(Result r7, List<AwardGift> r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetAwardConfigRes(Result r2, List<AwardGift> r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.gifts = Internal.immutableCopyOf("gifts", r3);
        this.count_limit = r4;
        this.diamond_limit = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAwardConfigRes) == true) goto L8;
        return false;
    L8:
        GetAwardConfigRes r6 = (GetAwardConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.gifts.equals(r6.gifts) == false) goto L19;
        if (Internal.equals(this.count_limit, r6.count_limit) == false) goto L19;
        if (Internal.equals(this.diamond_limit, r6.diamond_limit) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.gifts.hashCode()) * 37;
        Long r6 = this.count_limit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.diamond_limit;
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
        r0.result = this.result;
        r0.gifts = Internal.copyOf(this.gifts);
        r0.count_limit = this.count_limit.longValue();
        r0.diamond_limit = this.diamond_limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
