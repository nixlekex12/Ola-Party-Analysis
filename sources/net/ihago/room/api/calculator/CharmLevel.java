package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CharmLevel extends AndroidMessage<CharmLevel, Builder> {
    public static final ProtoAdapter<CharmLevel> ADAPTER = null;
    public static final Parcelable.Creator<CharmLevel> CREATOR = null;
    public static final Integer DEFAULT_CHARM_MAX = null;
    public static final Integer DEFAULT_CHARM_MIN = null;
    public static final String DEFAULT_COLOR = "";
    public static final Integer DEFAULT_EFFECT_ID = null;
    public static final Float DEFAULT_EGG_RATIO = null;
    public static final String DEFAULT_ICON_URL = "";
    public static final Integer DEFAULT_LEVEL_ID = null;
    public static final String DEFAULT_LEVEL_NAME = "";
    public static final Integer DEFAULT_LEVEL_VALUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer charm_max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer charm_min;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer effect_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 7)
    public final Float egg_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer level_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String level_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer level_value;

    public static final class Builder extends Message.Builder<CharmLevel, Builder> {
        public int charm_max;
        public int charm_min;
        public String color;
        public int effect_id;
        public float egg_ratio;
        public String icon_url;
        public int level_id;
        public String level_name;
        public int level_value;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CharmLevel build() {
            return new CharmLevel(Integer.valueOf(this.level_id), this.level_name, Integer.valueOf(this.charm_min), Integer.valueOf(this.charm_max), this.color, this.icon_url, Float.valueOf(this.egg_ratio), Integer.valueOf(this.effect_id), Integer.valueOf(this.level_value), super.buildUnknownFields());
        }

        public Builder charm_max(Integer r1) {
            this.charm_max = r1.intValue();
            return this;
        }

        public Builder charm_min(Integer r1) {
            this.charm_min = r1.intValue();
            return this;
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder effect_id(Integer r1) {
            this.effect_id = r1.intValue();
            return this;
        }

        public Builder egg_ratio(Float r1) {
            this.egg_ratio = r1.floatValue();
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder level_id(Integer r1) {
            this.level_id = r1.intValue();
            return this;
        }

        public Builder level_name(String r1) {
            this.level_name = r1;
            return this;
        }

        public Builder level_value(Integer r1) {
            this.level_value = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CharmLevel> r0 = ProtoAdapter.newMessageAdapter(CharmLevel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL_ID = 0;
        DEFAULT_CHARM_MIN = 0;
        DEFAULT_CHARM_MAX = 0;
        DEFAULT_EGG_RATIO = Float.valueOf(0.0f);
        DEFAULT_EFFECT_ID = 0;
        DEFAULT_LEVEL_VALUE = 0;
    }

    public CharmLevel(Integer r12, String r13, Integer r14, Integer r15, String r16, String r17, Float r18, Integer r19, Integer r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public CharmLevel(Integer r2, String r3, Integer r4, Integer r5, String r6, String r7, Float r8, Integer r9, Integer r10, ByteString r11) {
        super(ADAPTER, r11);
        this.level_id = r2;
        this.level_name = r3;
        this.charm_min = r4;
        this.charm_max = r5;
        this.color = r6;
        this.icon_url = r7;
        this.egg_ratio = r8;
        this.effect_id = r9;
        this.level_value = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CharmLevel) == true) goto L8;
        return false;
    L8:
        CharmLevel r6 = (CharmLevel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.level_id, r6.level_id) == false) goto L29;
        if (Internal.equals(this.level_name, r6.level_name) == false) goto L29;
        if (Internal.equals(this.charm_min, r6.charm_min) == false) goto L29;
        if (Internal.equals(this.charm_max, r6.charm_max) == false) goto L29;
        if (Internal.equals(this.color, r6.color) == false) goto L29;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L29;
        if (Internal.equals(this.egg_ratio, r6.egg_ratio) == false) goto L29;
        if (Internal.equals(this.effect_id, r6.effect_id) == false) goto L29;
        if (Internal.equals(this.level_value, r6.level_value) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.level_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.level_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.charm_min;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.charm_max;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.color;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.icon_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Float r21 = this.egg_ratio;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.effect_id;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.level_value;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.level_id = this.level_id.intValue();
        r0.level_name = this.level_name;
        r0.charm_min = this.charm_min.intValue();
        r0.charm_max = this.charm_max.intValue();
        r0.color = this.color;
        r0.icon_url = this.icon_url;
        r0.egg_ratio = this.egg_ratio.floatValue();
        r0.effect_id = this.effect_id.intValue();
        r0.level_value = this.level_value.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
