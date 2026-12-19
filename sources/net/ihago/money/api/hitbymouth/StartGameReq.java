package net.ihago.money.api.hitbymouth;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StartGameReq extends AndroidMessage<StartGameReq, Builder> {
    public static final ProtoAdapter<StartGameReq> ADAPTER = null;
    public static final Parcelable.Creator<StartGameReq> CREATOR = null;
    public static final String DEFAULT_GROUP_KEY = "";
    public static final Long DEFAULT_NUMBER_MAX = null;
    public static final Long DEFAULT_NUMBER_MIN = null;
    public static final Integer DEFAULT_TYPE = null;
    public static final String DEFAULT_WORD = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String group_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long number_max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long number_min;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> seats;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String word;

    public static final class Builder extends Message.Builder<StartGameReq, Builder> {
        public String group_key;
        public long number_max;
        public long number_min;
        public List<Long> seats;
        public int type;
        public String word;

        public Builder() {
            this.seats = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StartGameReq build() {
            return new StartGameReq(Integer.valueOf(this.type), this.seats, Long.valueOf(this.number_min), Long.valueOf(this.number_max), this.group_key, this.word, super.buildUnknownFields());
        }

        public Builder group_key(String r1) {
            this.group_key = r1;
            return this;
        }

        public Builder number_max(Long r3) {
            this.number_max = r3.longValue();
            return this;
        }

        public Builder number_min(Long r3) {
            this.number_min = r3.longValue();
            return this;
        }

        public Builder seats(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.seats = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder word(String r1) {
            this.word = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<StartGameReq> r0 = ProtoAdapter.newMessageAdapter(StartGameReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_NUMBER_MIN = 0L;
        DEFAULT_NUMBER_MAX = 0L;
    }

    public StartGameReq(Integer r9, List<Long> r10, Long r11, Long r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public StartGameReq(Integer r2, List<Long> r3, Long r4, Long r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.type = r2;
        this.seats = Internal.immutableCopyOf("seats", r3);
        this.number_min = r4;
        this.number_max = r5;
        this.group_key = r6;
        this.word = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StartGameReq) == true) goto L8;
        return false;
    L8:
        StartGameReq r6 = (StartGameReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (this.seats.equals(r6.seats) == false) goto L23;
        if (Internal.equals(this.number_min, r6.number_min) == false) goto L23;
        if (Internal.equals(this.number_max, r6.number_max) == false) goto L23;
        if (Internal.equals(this.group_key, r6.group_key) == false) goto L23;
        if (Internal.equals(this.word, r6.word) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.seats.hashCode()) * 37;
        Long r6 = this.number_min;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.number_max;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.group_key;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.word;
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
        r0.type = this.type.intValue();
        r0.seats = Internal.copyOf(this.seats);
        r0.number_min = this.number_min.longValue();
        r0.number_max = this.number_max.longValue();
        r0.group_key = this.group_key;
        r0.word = this.word;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
