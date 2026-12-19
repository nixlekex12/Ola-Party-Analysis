package net.ihago.money.api.pay;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MoneyPayPush extends AndroidMessage<MoneyPayPush, Builder> {
    public static final ProtoAdapter<MoneyPayPush> ADAPTER = null;
    public static final Parcelable.Creator<MoneyPayPush> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.pay.DeductionNotify#ADAPTER", tag = 12)
    public final DeductionNotify deduction_notify;

    @WireField(adapter = "net.ihago.money.api.pay.FreeGiftConversionNotify#ADAPTER", tag = 13)
    public final FreeGiftConversionNotify free_gift_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.pay.IMGiftIssueNotify#ADAPTER", tag = 14)
    public final IMGiftIssueNotify im_gift_notify;

    @WireField(adapter = "net.ihago.money.api.pay.RechargeNotify#ADAPTER", tag = 11)
    public final RechargeNotify recharge_notify;

    @WireField(adapter = "net.ihago.money.api.pay.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<MoneyPayPush, Builder> {
        private int _uri_value;
        public DeductionNotify deduction_notify;
        public FreeGiftConversionNotify free_gift_notify;
        public Header header;
        public IMGiftIssueNotify im_gift_notify;
        public RechargeNotify recharge_notify;
        public Uri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MoneyPayPush build() {
            return new MoneyPayPush(this.header, this.uri, this._uri_value, this.recharge_notify, this.deduction_notify, this.free_gift_notify, this.im_gift_notify, super.buildUnknownFields());
        }

        public Builder deduction_notify(DeductionNotify r1) {
            this.deduction_notify = r1;
            return this;
        }

        public Builder free_gift_notify(FreeGiftConversionNotify r1) {
            this.free_gift_notify = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder im_gift_notify(IMGiftIssueNotify r1) {
            this.im_gift_notify = r1;
            return this;
        }

        public Builder recharge_notify(RechargeNotify r1) {
            this.recharge_notify = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<MoneyPayPush> r0 = ProtoAdapter.newMessageAdapter(MoneyPayPush.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriNotUse;
    }

    public MoneyPayPush(Header r10, Uri r11, int r12, RechargeNotify r13, DeductionNotify r14, FreeGiftConversionNotify r15, IMGiftIssueNotify r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public MoneyPayPush(Header r2, Uri r3, int r4, RechargeNotify r5, DeductionNotify r6, FreeGiftConversionNotify r7, IMGiftIssueNotify r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.recharge_notify = r5;
        this.deduction_notify = r6;
        this.free_gift_notify = r7;
        this.im_gift_notify = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MoneyPayPush) == true) goto L8;
        return false;
    L8:
        MoneyPayPush r6 = (MoneyPayPush) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L25;
        if (Internal.equals(this.uri, r6.uri) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L25;
        if (Internal.equals(this.recharge_notify, r6.recharge_notify) == false) goto L25;
        if (Internal.equals(this.deduction_notify, r6.deduction_notify) == false) goto L25;
        if (Internal.equals(this.free_gift_notify, r6.free_gift_notify) == false) goto L25;
        if (Internal.equals(this.im_gift_notify, r6.im_gift_notify) == false) goto L25;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        RechargeNotify r9 = this.recharge_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        DeductionNotify r12 = this.deduction_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        FreeGiftConversionNotify r15 = this.free_gift_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        IMGiftIssueNotify r18 = this.im_gift_notify;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.recharge_notify = this.recharge_notify;
        r0.deduction_notify = this.deduction_notify;
        r0.free_gift_notify = this.free_gift_notify;
        r0.im_gift_notify = this.im_gift_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
