package net.ihago.money.api.diyshirt;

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
public final class GoodsSummary extends AndroidMessage<GoodsSummary, Builder> {
    public static final ProtoAdapter<GoodsSummary> ADAPTER = null;
    public static final Parcelable.Creator<GoodsSummary> CREATOR = null;
    public static final String DEFAULT_NO = "";
    public static final Long DEFAULT_SALES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 3)
    public final UserInfo creator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String no;

    @WireField(adapter = "net.ihago.money.api.diyshirt.Price#ADAPTER", tag = 4)
    public final Price price;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 2)
    public final Reward reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long sales;

    public static final class Builder extends Message.Builder<GoodsSummary, Builder> {
        public UserInfo creator;
        public String no;
        public Price price;
        public Reward reward;
        public long sales;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GoodsSummary build() {
            return new GoodsSummary(this.no, this.reward, this.creator, this.price, Long.valueOf(this.sales), super.buildUnknownFields());
        }

        public Builder creator(UserInfo r1) {
            this.creator = r1;
            return this;
        }

        public Builder no(String r1) {
            this.no = r1;
            return this;
        }

        public Builder price(Price r1) {
            this.price = r1;
            return this;
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }

        public Builder sales(Long r3) {
            this.sales = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GoodsSummary> r0 = ProtoAdapter.newMessageAdapter(GoodsSummary.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SALES = 0L;
    }

    public GoodsSummary(String r8, Reward r9, UserInfo r10, Price r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GoodsSummary(String r2, Reward r3, UserInfo r4, Price r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.no = r2;
        this.reward = r3;
        this.creator = r4;
        this.price = r5;
        this.sales = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GoodsSummary) == true) goto L8;
        return false;
    L8:
        GoodsSummary r6 = (GoodsSummary) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.no, r6.no) == false) goto L21;
        if (Internal.equals(this.reward, r6.reward) == false) goto L21;
        if (Internal.equals(this.creator, r6.creator) == false) goto L21;
        if (Internal.equals(this.price, r6.price) == false) goto L21;
        if (Internal.equals(this.sales, r6.sales) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.no;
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
        UserInfo r9 = this.creator;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Price r12 = this.price;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.sales;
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
        r0.no = this.no;
        r0.reward = this.reward;
        r0.creator = this.creator;
        r0.price = this.price;
        r0.sales = this.sales.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
