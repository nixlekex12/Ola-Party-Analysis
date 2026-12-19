package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MatchTimes extends AndroidMessage<MatchTimes, Builder> {
    public static final ProtoAdapter<MatchTimes> ADAPTER = null;
    public static final Parcelable.Creator<MatchTimes> CREATOR = null;
    public static final Integer DEFAULT_ABOUT_TO_EXPIRE_TIMES = null;
    public static final Integer DEFAULT_FREE_TIMES = null;
    public static final Integer DEFAULT_MATCH_TYPE = null;
    public static final Integer DEFAULT_NEXT_MATCH_PAY_TYPE = null;
    public static final Integer DEFAULT_PACKAGE_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer about_to_expire_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer free_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer match_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer next_match_pay_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer package_times;

    public static final class Builder extends Message.Builder<MatchTimes, Builder> {
        public int about_to_expire_times;
        public int free_times;
        public int match_type;
        public int next_match_pay_type;
        public int package_times;

        public Builder() {
        }

        public Builder about_to_expire_times(Integer r1) {
            this.about_to_expire_times = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchTimes build() {
            return new MatchTimes(Integer.valueOf(this.match_type), Integer.valueOf(this.free_times), Integer.valueOf(this.package_times), Integer.valueOf(this.about_to_expire_times), Integer.valueOf(this.next_match_pay_type), super.buildUnknownFields());
        }

        public Builder free_times(Integer r1) {
            this.free_times = r1.intValue();
            return this;
        }

        public Builder match_type(Integer r1) {
            this.match_type = r1.intValue();
            return this;
        }

        public Builder next_match_pay_type(Integer r1) {
            this.next_match_pay_type = r1.intValue();
            return this;
        }

        public Builder package_times(Integer r1) {
            this.package_times = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MatchTimes> r0 = ProtoAdapter.newMessageAdapter(MatchTimes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MATCH_TYPE = 0;
        DEFAULT_FREE_TIMES = 0;
        DEFAULT_PACKAGE_TIMES = 0;
        DEFAULT_ABOUT_TO_EXPIRE_TIMES = 0;
        DEFAULT_NEXT_MATCH_PAY_TYPE = 0;
    }

    public MatchTimes(Integer r8, Integer r9, Integer r10, Integer r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public MatchTimes(Integer r2, Integer r3, Integer r4, Integer r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.match_type = r2;
        this.free_times = r3;
        this.package_times = r4;
        this.about_to_expire_times = r5;
        this.next_match_pay_type = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchTimes) == true) goto L8;
        return false;
    L8:
        MatchTimes r6 = (MatchTimes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.match_type, r6.match_type) == false) goto L21;
        if (Internal.equals(this.free_times, r6.free_times) == false) goto L21;
        if (Internal.equals(this.package_times, r6.package_times) == false) goto L21;
        if (Internal.equals(this.about_to_expire_times, r6.about_to_expire_times) == false) goto L21;
        if (Internal.equals(this.next_match_pay_type, r6.next_match_pay_type) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.match_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.free_times;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.package_times;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.about_to_expire_times;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.next_match_pay_type;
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
        r0.match_type = this.match_type.intValue();
        r0.free_times = this.free_times.intValue();
        r0.package_times = this.package_times.intValue();
        r0.about_to_expire_times = this.about_to_expire_times.intValue();
        r0.next_match_pay_type = this.next_match_pay_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
