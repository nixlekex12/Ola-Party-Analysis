package net.ihago.money.api.pksys;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StageLv extends AndroidMessage<StageLv, Builder> {
    public static final ProtoAdapter<StageLv> ADAPTER = null;
    public static final Parcelable.Creator<StageLv> CREATOR = null;
    public static final String DEFAULT_GRAY_ICON = "";
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_LV = null;
    public static final Long DEFAULT_POWER = null;
    public static final Long DEFAULT_POWER_END = null;
    public static final Long DEFAULT_POWER_START = null;
    public static final Long DEFAULT_STAGE = null;
    public static final Long DEFAULT_STAR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String gray_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long power;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long power_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long power_start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long stage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long star;

    public static final class Builder extends Message.Builder<StageLv, Builder> {
        public String gray_icon;
        public String icon;
        public long lv;
        public long power;
        public long power_end;
        public long power_start;
        public long stage;
        public long star;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StageLv build() {
            return new StageLv(Long.valueOf(this.stage), Long.valueOf(this.lv), Long.valueOf(this.star), Long.valueOf(this.power), Long.valueOf(this.power_start), Long.valueOf(this.power_end), this.icon, this.gray_icon, super.buildUnknownFields());
        }

        public Builder gray_icon(String r1) {
            this.gray_icon = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder lv(Long r3) {
            this.lv = r3.longValue();
            return this;
        }

        public Builder power(Long r3) {
            this.power = r3.longValue();
            return this;
        }

        public Builder power_end(Long r3) {
            this.power_end = r3.longValue();
            return this;
        }

        public Builder power_start(Long r3) {
            this.power_start = r3.longValue();
            return this;
        }

        public Builder stage(Long r3) {
            this.stage = r3.longValue();
            return this;
        }

        public Builder star(Long r3) {
            this.star = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<StageLv> r0 = ProtoAdapter.newMessageAdapter(StageLv.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STAGE = 0L;
        DEFAULT_LV = 0L;
        DEFAULT_STAR = 0L;
        DEFAULT_POWER = 0L;
        DEFAULT_POWER_START = 0L;
        DEFAULT_POWER_END = 0L;
    }

    public StageLv(Long r11, Long r12, Long r13, Long r14, Long r15, Long r16, String r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public StageLv(Long r2, Long r3, Long r4, Long r5, Long r6, Long r7, String r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.stage = r2;
        this.lv = r3;
        this.star = r4;
        this.power = r5;
        this.power_start = r6;
        this.power_end = r7;
        this.icon = r8;
        this.gray_icon = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StageLv) == true) goto L8;
        return false;
    L8:
        StageLv r6 = (StageLv) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.stage, r6.stage) == false) goto L27;
        if (Internal.equals(this.lv, r6.lv) == false) goto L27;
        if (Internal.equals(this.star, r6.star) == false) goto L27;
        if (Internal.equals(this.power, r6.power) == false) goto L27;
        if (Internal.equals(this.power_start, r6.power_start) == false) goto L27;
        if (Internal.equals(this.power_end, r6.power_end) == false) goto L27;
        if (Internal.equals(this.icon, r6.icon) == false) goto L27;
        if (Internal.equals(this.gray_icon, r6.gray_icon) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.stage;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.lv;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.star;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.power;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.power_start;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.power_end;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.icon;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.gray_icon;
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
        r0.stage = this.stage.longValue();
        r0.lv = this.lv.longValue();
        r0.star = this.star.longValue();
        r0.power = this.power.longValue();
        r0.power_start = this.power_start.longValue();
        r0.power_end = this.power_end.longValue();
        r0.icon = this.icon;
        r0.gray_icon = this.gray_icon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
