package net.ihago.money.api.giftwish;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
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
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final Long DEFAULT_AMOUNT_MAX = null;
    public static final Long DEFAULT_THANK_CONTENT_MAX = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.giftwish.GiftAmountConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<GiftAmountConfig> amount_conf;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long amount_max;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<Reward> change_giftwish_list;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Reward> default_giftwish_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 30)
    public final List<String> thank_content_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long thank_content_max;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public List<GiftAmountConfig> amount_conf;
        public long amount_max;
        public List<Reward> change_giftwish_list;
        public List<Reward> default_giftwish_list;
        public Result result;
        public List<String> thank_content_list;
        public long thank_content_max;

        public Builder() {
            this.default_giftwish_list = Internal.newMutableList();
            this.change_giftwish_list = Internal.newMutableList();
            this.amount_conf = Internal.newMutableList();
            this.thank_content_list = Internal.newMutableList();
        }

        public Builder amount_conf(List<GiftAmountConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.amount_conf = r1;
            return this;
        }

        public Builder amount_max(Long r3) {
            this.amount_max = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, this.default_giftwish_list, this.change_giftwish_list, this.amount_conf, Long.valueOf(this.amount_max), this.thank_content_list, Long.valueOf(this.thank_content_max), super.buildUnknownFields());
        }

        public Builder change_giftwish_list(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.change_giftwish_list = r1;
            return this;
        }

        public Builder default_giftwish_list(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.default_giftwish_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder thank_content_list(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.thank_content_list = r1;
            return this;
        }

        public Builder thank_content_max(Long r3) {
            this.thank_content_max = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AMOUNT_MAX = 0L;
        DEFAULT_THANK_CONTENT_MAX = 0L;
    }

    public GetConfigRes(Result r10, List<Reward> r11, List<Reward> r12, List<GiftAmountConfig> r13, Long r14, List<String> r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, List<Reward> r3, List<Reward> r4, List<GiftAmountConfig> r5, Long r6, List<String> r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.default_giftwish_list = Internal.immutableCopyOf("default_giftwish_list", r3);
        this.change_giftwish_list = Internal.immutableCopyOf("change_giftwish_list", r4);
        this.amount_conf = Internal.immutableCopyOf("amount_conf", r5);
        this.amount_max = r6;
        this.thank_content_list = Internal.immutableCopyOf("thank_content_list", r7);
        this.thank_content_max = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (this.default_giftwish_list.equals(r6.default_giftwish_list) == false) goto L25;
        if (this.change_giftwish_list.equals(r6.change_giftwish_list) == false) goto L25;
        if (this.amount_conf.equals(r6.amount_conf) == false) goto L25;
        if (Internal.equals(this.amount_max, r6.amount_max) == false) goto L25;
        if (this.thank_content_list.equals(r6.thank_content_list) == false) goto L25;
        if (Internal.equals(this.thank_content_max, r6.thank_content_max) == false) goto L25;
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
        int r5 = (((((((r1 + r4) * 37) + this.default_giftwish_list.hashCode()) * 37) + this.change_giftwish_list.hashCode()) * 37) + this.amount_conf.hashCode()) * 37;
        Long r6 = this.amount_max;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.thank_content_list.hashCode()) * 37;
        Long r9 = this.thank_content_max;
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
        r0.default_giftwish_list = Internal.copyOf(this.default_giftwish_list);
        r0.change_giftwish_list = Internal.copyOf(this.change_giftwish_list);
        r0.amount_conf = Internal.copyOf(this.amount_conf);
        r0.amount_max = this.amount_max.longValue();
        r0.thank_content_list = Internal.copyOf(this.thank_content_list);
        r0.thank_content_max = this.thank_content_max.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
