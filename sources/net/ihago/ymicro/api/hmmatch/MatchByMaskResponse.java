package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MatchByMaskResponse extends AndroidMessage<MatchByMaskResponse, Builder> {
    public static final ProtoAdapter<MatchByMaskResponse> ADAPTER = null;
    public static final Parcelable.Creator<MatchByMaskResponse> CREATOR = null;
    public static final Integer DEFAULT_NEXT_MATCH_PAY_TYPE = null;
    public static final Integer DEFAULT_REMAINING_ABOUT_TO_EXPIRE_TIMES = null;
    public static final Integer DEFAULT_REMAINING_FREE_TIMES = null;
    public static final Integer DEFAULT_REMAINING_PAYMENT_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer next_match_pay_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer remaining_about_to_expire_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer remaining_free_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer remaining_payment_times;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.UserInfo#ADAPTER", tag = 10)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<MatchByMaskResponse, Builder> {
        public int next_match_pay_type;
        public int remaining_about_to_expire_times;
        public int remaining_free_times;
        public int remaining_payment_times;
        public Result result;
        public UserInfo user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchByMaskResponse build() {
            return new MatchByMaskResponse(this.result, this.user, Integer.valueOf(this.remaining_free_times), Integer.valueOf(this.remaining_payment_times), Integer.valueOf(this.remaining_about_to_expire_times), Integer.valueOf(this.next_match_pay_type), super.buildUnknownFields());
        }

        public Builder next_match_pay_type(Integer r1) {
            this.next_match_pay_type = r1.intValue();
            return this;
        }

        public Builder remaining_about_to_expire_times(Integer r1) {
            this.remaining_about_to_expire_times = r1.intValue();
            return this;
        }

        public Builder remaining_free_times(Integer r1) {
            this.remaining_free_times = r1.intValue();
            return this;
        }

        public Builder remaining_payment_times(Integer r1) {
            this.remaining_payment_times = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MatchByMaskResponse> r0 = ProtoAdapter.newMessageAdapter(MatchByMaskResponse.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REMAINING_FREE_TIMES = 0;
        DEFAULT_REMAINING_PAYMENT_TIMES = 0;
        DEFAULT_REMAINING_ABOUT_TO_EXPIRE_TIMES = 0;
        DEFAULT_NEXT_MATCH_PAY_TYPE = 0;
    }

    public MatchByMaskResponse(Result r9, UserInfo r10, Integer r11, Integer r12, Integer r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public MatchByMaskResponse(Result r2, UserInfo r3, Integer r4, Integer r5, Integer r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.user = r3;
        this.remaining_free_times = r4;
        this.remaining_payment_times = r5;
        this.remaining_about_to_expire_times = r6;
        this.next_match_pay_type = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchByMaskResponse) == true) goto L8;
        return false;
    L8:
        MatchByMaskResponse r6 = (MatchByMaskResponse) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.user, r6.user) == false) goto L23;
        if (Internal.equals(this.remaining_free_times, r6.remaining_free_times) == false) goto L23;
        if (Internal.equals(this.remaining_payment_times, r6.remaining_payment_times) == false) goto L23;
        if (Internal.equals(this.remaining_about_to_expire_times, r6.remaining_about_to_expire_times) == false) goto L23;
        if (Internal.equals(this.next_match_pay_type, r6.next_match_pay_type) == false) goto L23;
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
        UserInfo r6 = this.user;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.remaining_free_times;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.remaining_payment_times;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.remaining_about_to_expire_times;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.next_match_pay_type;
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
        r0.result = this.result;
        r0.user = this.user;
        r0.remaining_free_times = this.remaining_free_times.intValue();
        r0.remaining_payment_times = this.remaining_payment_times.intValue();
        r0.remaining_about_to_expire_times = this.remaining_about_to_expire_times.intValue();
        r0.next_match_pay_type = this.next_match_pay_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
