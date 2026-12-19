package net.ihago.money.api.giftwish;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftWishItem extends AndroidMessage<GiftWishItem, Builder> {
    public static final ProtoAdapter<GiftWishItem> ADAPTER = null;
    public static final Parcelable.Creator<GiftWishItem> CREATOR = null;
    public static final Long DEFAULT_CURRENT = null;
    public static final Boolean DEFAULT_FINISHED = null;
    public static final Long DEFAULT_FINISH_TS = null;
    public static final Long DEFAULT_ID = null;
    public static final Long DEFAULT_TARGET = null;
    public static final Long DEFAULT_THANK_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long current;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long finish_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean finished;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 2)
    public final Reward reward;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 5)
    public final UserInfo sponsor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long target;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long thank_id;

    public static final class Builder extends Message.Builder<GiftWishItem, Builder> {
        public long current;
        public long finish_ts;
        public boolean finished;
        public long id;
        public Reward reward;
        public UserInfo sponsor;
        public long target;
        public long thank_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftWishItem build() {
            return new GiftWishItem(Long.valueOf(this.id), this.reward, Long.valueOf(this.target), Long.valueOf(this.current), this.sponsor, Boolean.valueOf(this.finished), Long.valueOf(this.finish_ts), Long.valueOf(this.thank_id), super.buildUnknownFields());
        }

        public Builder current(Long r3) {
            this.current = r3.longValue();
            return this;
        }

        public Builder finish_ts(Long r3) {
            this.finish_ts = r3.longValue();
            return this;
        }

        public Builder finished(Boolean r1) {
            this.finished = r1.booleanValue();
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }

        public Builder sponsor(UserInfo r1) {
            this.sponsor = r1;
            return this;
        }

        public Builder target(Long r3) {
            this.target = r3.longValue();
            return this;
        }

        public Builder thank_id(Long r3) {
            this.thank_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiftWishItem> r0 = ProtoAdapter.newMessageAdapter(GiftWishItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_TARGET = 0L;
        DEFAULT_CURRENT = 0L;
        DEFAULT_FINISHED = Boolean.FALSE;
        DEFAULT_FINISH_TS = 0L;
        DEFAULT_THANK_ID = 0L;
    }

    public GiftWishItem(Long r11, Reward r12, Long r13, Long r14, UserInfo r15, Boolean r16, Long r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GiftWishItem(Long r2, Reward r3, Long r4, Long r5, UserInfo r6, Boolean r7, Long r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        this.id = r2;
        this.reward = r3;
        this.target = r4;
        this.current = r5;
        this.sponsor = r6;
        this.finished = r7;
        this.finish_ts = r8;
        this.thank_id = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftWishItem) == true) goto L8;
        return false;
    L8:
        GiftWishItem r6 = (GiftWishItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L27;
        if (Internal.equals(this.reward, r6.reward) == false) goto L27;
        if (Internal.equals(this.target, r6.target) == false) goto L27;
        if (Internal.equals(this.current, r6.current) == false) goto L27;
        if (Internal.equals(this.sponsor, r6.sponsor) == false) goto L27;
        if (Internal.equals(this.finished, r6.finished) == false) goto L27;
        if (Internal.equals(this.finish_ts, r6.finish_ts) == false) goto L27;
        if (Internal.equals(this.thank_id, r6.thank_id) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Reward r6 = this.reward;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.target;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.current;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        UserInfo r15 = this.sponsor;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.finished;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.finish_ts;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.thank_id;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L37:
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
        r0.reward = this.reward;
        r0.target = this.target.longValue();
        r0.current = this.current.longValue();
        r0.sponsor = this.sponsor;
        r0.finished = this.finished.booleanValue();
        r0.finish_ts = this.finish_ts.longValue();
        r0.thank_id = this.thank_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
