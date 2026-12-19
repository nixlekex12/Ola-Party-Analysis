package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LevelConf extends AndroidMessage<LevelConf, Builder> {
    public static final ProtoAdapter<LevelConf> ADAPTER = null;
    public static final Parcelable.Creator<LevelConf> CREATOR = null;
    public static final String DEFAULT_CP_BG = "";
    public static final String DEFAULT_LABEL_BG = "";
    public static final String DEFAULT_LABEL_TEXT = "";
    public static final Long DEFAULT_LEVEL = null;
    public static final Long DEFAULT_LEVEL_END = null;
    public static final Long DEFAULT_LEVEL_START = null;
    public static final String DEFAULT_PRICE_BG = "";
    public static final Long DEFAULT_WEAKEN_RATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String cp_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String label_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String label_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long level_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long level_start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String price_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long weaken_rate;

    public static final class Builder extends Message.Builder<LevelConf, Builder> {
        public String cp_bg;
        public String label_bg;
        public String label_text;
        public long level;
        public long level_end;
        public long level_start;
        public String price_bg;
        public long weaken_rate;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LevelConf build() {
            return new LevelConf(Long.valueOf(this.level), Long.valueOf(this.level_start), Long.valueOf(this.level_end), Long.valueOf(this.weaken_rate), this.label_bg, this.label_text, this.cp_bg, this.price_bg, super.buildUnknownFields());
        }

        public Builder cp_bg(String r1) {
            this.cp_bg = r1;
            return this;
        }

        public Builder label_bg(String r1) {
            this.label_bg = r1;
            return this;
        }

        public Builder label_text(String r1) {
            this.label_text = r1;
            return this;
        }

        public Builder level(Long r3) {
            this.level = r3.longValue();
            return this;
        }

        public Builder level_end(Long r3) {
            this.level_end = r3.longValue();
            return this;
        }

        public Builder level_start(Long r3) {
            this.level_start = r3.longValue();
            return this;
        }

        public Builder price_bg(String r1) {
            this.price_bg = r1;
            return this;
        }

        public Builder weaken_rate(Long r3) {
            this.weaken_rate = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<LevelConf> r0 = ProtoAdapter.newMessageAdapter(LevelConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0L;
        DEFAULT_LEVEL_START = 0L;
        DEFAULT_LEVEL_END = 0L;
        DEFAULT_WEAKEN_RATE = 0L;
    }

    public LevelConf(Long r11, Long r12, Long r13, Long r14, String r15, String r16, String r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public LevelConf(Long r2, Long r3, Long r4, Long r5, String r6, String r7, String r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.level = r2;
        this.level_start = r3;
        this.level_end = r4;
        this.weaken_rate = r5;
        this.label_bg = r6;
        this.label_text = r7;
        this.cp_bg = r8;
        this.price_bg = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LevelConf) == true) goto L8;
        return false;
    L8:
        LevelConf r6 = (LevelConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L27;
        if (Internal.equals(this.level_start, r6.level_start) == false) goto L27;
        if (Internal.equals(this.level_end, r6.level_end) == false) goto L27;
        if (Internal.equals(this.weaken_rate, r6.weaken_rate) == false) goto L27;
        if (Internal.equals(this.label_bg, r6.label_bg) == false) goto L27;
        if (Internal.equals(this.label_text, r6.label_text) == false) goto L27;
        if (Internal.equals(this.cp_bg, r6.cp_bg) == false) goto L27;
        if (Internal.equals(this.price_bg, r6.price_bg) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.level_start;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.level_end;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.weaken_rate;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.label_bg;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.label_text;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.cp_bg;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.price_bg;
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
        r0.level = this.level.longValue();
        r0.level_start = this.level_start.longValue();
        r0.level_end = this.level_end.longValue();
        r0.weaken_rate = this.weaken_rate.longValue();
        r0.label_bg = this.label_bg;
        r0.label_text = this.label_text;
        r0.cp_bg = this.cp_bg;
        r0.price_bg = this.price_bg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
