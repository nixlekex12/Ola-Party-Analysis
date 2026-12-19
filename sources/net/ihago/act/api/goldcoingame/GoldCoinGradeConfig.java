package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GoldCoinGradeConfig extends AndroidMessage<GoldCoinGradeConfig, Builder> {
    public static final ProtoAdapter<GoldCoinGradeConfig> ADAPTER = null;
    public static final Parcelable.Creator<GoldCoinGradeConfig> CREATOR = null;
    public static final Integer DEFAULT_GRADE_TYPE = null;
    public static final Integer DEFAULT_ORIGIN_STAKE = null;
    public static final Integer DEFAULT_THRESHOLD = null;
    public static final Integer DEFAULT_TICKET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer grade_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> multiples;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final Map<String, String> name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer origin_stake;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer threshold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer ticket;

    public static final class Builder extends Message.Builder<GoldCoinGradeConfig, Builder> {
        public int grade_type;
        public List<Integer> multiples;
        public Map<String, String> name;
        public int origin_stake;
        public int threshold;
        public int ticket;

        public Builder() {
            this.name = Internal.newMutableMap();
            this.multiples = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GoldCoinGradeConfig build() {
            return new GoldCoinGradeConfig(this.name, Integer.valueOf(this.origin_stake), this.multiples, Integer.valueOf(this.ticket), Integer.valueOf(this.threshold), Integer.valueOf(this.grade_type), super.buildUnknownFields());
        }

        public Builder grade_type(Integer r1) {
            this.grade_type = r1.intValue();
            return this;
        }

        public Builder multiples(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.multiples = r1;
            return this;
        }

        public Builder name(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.name = r1;
            return this;
        }

        public Builder origin_stake(Integer r1) {
            this.origin_stake = r1.intValue();
            return this;
        }

        public Builder threshold(Integer r1) {
            this.threshold = r1.intValue();
            return this;
        }

        public Builder ticket(Integer r1) {
            this.ticket = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GoldCoinGradeConfig> r0 = ProtoAdapter.newMessageAdapter(GoldCoinGradeConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ORIGIN_STAKE = 0;
        DEFAULT_TICKET = 0;
        DEFAULT_THRESHOLD = 0;
        DEFAULT_GRADE_TYPE = 0;
    }

    public GoldCoinGradeConfig(Map<String, String> r9, Integer r10, List<Integer> r11, Integer r12, Integer r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GoldCoinGradeConfig(Map<String, String> r2, Integer r3, List<Integer> r4, Integer r5, Integer r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.name = Internal.immutableCopyOf("name", r2);
        this.origin_stake = r3;
        this.multiples = Internal.immutableCopyOf("multiples", r4);
        this.ticket = r5;
        this.threshold = r6;
        this.grade_type = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GoldCoinGradeConfig) == true) goto L8;
        return false;
    L8:
        GoldCoinGradeConfig r6 = (GoldCoinGradeConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (this.name.equals(r6.name) == false) goto L23;
        if (Internal.equals(this.origin_stake, r6.origin_stake) == false) goto L23;
        if (this.multiples.equals(r6.multiples) == false) goto L23;
        if (Internal.equals(this.ticket, r6.ticket) == false) goto L23;
        if (Internal.equals(this.threshold, r6.threshold) == false) goto L23;
        if (Internal.equals(this.grade_type, r6.grade_type) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = ((unknownFields().hashCode() * 37) + this.name.hashCode()) * 37;
        Integer r2 = this.origin_stake;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.multiples.hashCode()) * 37;
        Integer r6 = this.ticket;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.threshold;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.grade_type;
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
        r0.name = Internal.copyOf(this.name);
        r0.origin_stake = this.origin_stake.intValue();
        r0.multiples = Internal.copyOf(this.multiples);
        r0.ticket = this.ticket.intValue();
        r0.threshold = this.threshold.intValue();
        r0.grade_type = this.grade_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
