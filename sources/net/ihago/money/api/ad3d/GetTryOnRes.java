package net.ihago.money.api.ad3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTryOnRes extends AndroidMessage<GetTryOnRes, Builder> {
    public static final ProtoAdapter<GetTryOnRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTryOnRes> CREATOR = null;
    public static final Long DEFAULT_DAY_CUR = null;
    public static final Long DEFAULT_DAY_LIMIT = null;
    public static final Long DEFAULT_TRY_ON_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.ad3d.Ad#ADAPTER", tag = 14)
    public final Ad ad;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long day_cur;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long day_limit;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 11)
    public final Reward reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long try_on_time;

    @WireField(adapter = "net.ihago.money.api.ad3d.TryOn#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<TryOn> try_ons;

    public static final class Builder extends Message.Builder<GetTryOnRes, Builder> {
        public Ad ad;
        public long day_cur;
        public long day_limit;
        public Result result;
        public Reward reward;
        public long try_on_time;
        public List<TryOn> try_ons;

        public Builder() {
            this.try_ons = Internal.newMutableList();
        }

        public Builder ad(Ad r1) {
            this.ad = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTryOnRes build() {
            return new GetTryOnRes(this.result, Long.valueOf(this.try_on_time), this.reward, Long.valueOf(this.day_cur), Long.valueOf(this.day_limit), this.ad, this.try_ons, super.buildUnknownFields());
        }

        public Builder day_cur(Long r3) {
            this.day_cur = r3.longValue();
            return this;
        }

        public Builder day_limit(Long r3) {
            this.day_limit = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }

        public Builder try_on_time(Long r3) {
            this.try_on_time = r3.longValue();
            return this;
        }

        public Builder try_ons(List<TryOn> r1) {
            Internal.checkElementsNotNull(r1);
            this.try_ons = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTryOnRes> r0 = ProtoAdapter.newMessageAdapter(GetTryOnRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TRY_ON_TIME = 0L;
        DEFAULT_DAY_CUR = 0L;
        DEFAULT_DAY_LIMIT = 0L;
    }

    public GetTryOnRes(Result r10, Long r11, Reward r12, Long r13, Long r14, Ad r15, List<TryOn> r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetTryOnRes(Result r2, Long r3, Reward r4, Long r5, Long r6, Ad r7, List<TryOn> r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.try_on_time = r3;
        this.reward = r4;
        this.day_cur = r5;
        this.day_limit = r6;
        this.ad = r7;
        this.try_ons = Internal.immutableCopyOf("try_ons", r8);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTryOnRes) == true) goto L8;
        return false;
    L8:
        GetTryOnRes r6 = (GetTryOnRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.try_on_time, r6.try_on_time) == false) goto L25;
        if (Internal.equals(this.reward, r6.reward) == false) goto L25;
        if (Internal.equals(this.day_cur, r6.day_cur) == false) goto L25;
        if (Internal.equals(this.day_limit, r6.day_limit) == false) goto L25;
        if (Internal.equals(this.ad, r6.ad) == false) goto L25;
        if (this.try_ons.equals(r6.try_ons) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.try_on_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Reward r9 = this.reward;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.day_cur;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.day_limit;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Ad r18 = this.ad;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = ((r17 + r3) * 37) + this.try_ons.hashCode();
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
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
        r0.try_on_time = this.try_on_time.longValue();
        r0.reward = this.reward;
        r0.day_cur = this.day_cur.longValue();
        r0.day_limit = this.day_limit.longValue();
        r0.ad = this.ad;
        r0.try_ons = Internal.copyOf(this.try_ons);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
