package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GoldCoinGrade extends AndroidMessage<GoldCoinGrade, Builder> {
    public static final ProtoAdapter<GoldCoinGrade> ADAPTER = null;
    public static final Parcelable.Creator<GoldCoinGrade> CREATOR = null;
    public static final String DEFAULT_DESC = "";
    public static final Integer DEFAULT_GRADETYPES = null;
    public static final Integer DEFAULT_ORIGINSTAKE = null;
    public static final Integer DEFAULT_THRESHOLD = null;
    public static final Integer DEFAULT_TICKET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer gradeTypes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 5)
    public final List<Integer> multiples;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer originStake;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer threshold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer ticket;

    public static final class Builder extends Message.Builder<GoldCoinGrade, Builder> {
        public String desc;
        public int gradeTypes;
        public List<Integer> multiples;
        public int originStake;
        public int threshold;
        public int ticket;

        public Builder() {
            this.multiples = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GoldCoinGrade build() {
            return new GoldCoinGrade(Integer.valueOf(this.gradeTypes), this.desc, Integer.valueOf(this.ticket), Integer.valueOf(this.originStake), this.multiples, Integer.valueOf(this.threshold), super.buildUnknownFields());
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder gradeTypes(Integer r1) {
            this.gradeTypes = r1.intValue();
            return this;
        }

        public Builder multiples(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.multiples = r1;
            return this;
        }

        public Builder originStake(Integer r1) {
            this.originStake = r1.intValue();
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
        ProtoAdapter<GoldCoinGrade> r0 = ProtoAdapter.newMessageAdapter(GoldCoinGrade.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GRADETYPES = 0;
        DEFAULT_TICKET = 0;
        DEFAULT_ORIGINSTAKE = 0;
        DEFAULT_THRESHOLD = 0;
    }

    public GoldCoinGrade(Integer r9, String r10, Integer r11, Integer r12, List<Integer> r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GoldCoinGrade(Integer r2, String r3, Integer r4, Integer r5, List<Integer> r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.gradeTypes = r2;
        this.desc = r3;
        this.ticket = r4;
        this.originStake = r5;
        this.multiples = Internal.immutableCopyOf("multiples", r6);
        this.threshold = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GoldCoinGrade) == true) goto L8;
        return false;
    L8:
        GoldCoinGrade r6 = (GoldCoinGrade) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.gradeTypes, r6.gradeTypes) == false) goto L23;
        if (Internal.equals(this.desc, r6.desc) == false) goto L23;
        if (Internal.equals(this.ticket, r6.ticket) == false) goto L23;
        if (Internal.equals(this.originStake, r6.originStake) == false) goto L23;
        if (this.multiples.equals(r6.multiples) == false) goto L23;
        if (Internal.equals(this.threshold, r6.threshold) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.gradeTypes;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.desc;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.ticket;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.originStake;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.multiples.hashCode()) * 37;
        Integer r15 = this.threshold;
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
        r0.gradeTypes = this.gradeTypes.intValue();
        r0.desc = this.desc;
        r0.ticket = this.ticket.intValue();
        r0.originStake = this.originStake.intValue();
        r0.multiples = Internal.copyOf(this.multiples);
        r0.threshold = this.threshold.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
