package net.ihago.ktv.srv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PopStageConf extends AndroidMessage<PopStageConf, Builder> {
    public static final ProtoAdapter<PopStageConf> ADAPTER = null;
    public static final Parcelable.Creator<PopStageConf> CREATOR = null;
    public static final String DEFAULT_MAGIC_RESOURCES = "";
    public static final String DEFAULT_MAGIC_RESOURCES_LOW = "";
    public static final Long DEFAULT_MAX_POP_VALUE = null;
    public static final Long DEFAULT_MIN_POP_VALUE = null;
    public static final Long DEFAULT_PREPARE_UP_RATE = null;
    public static final Integer DEFAULT_STAGE_LEVEL = null;
    public static final String DEFAULT_TOP_RESOURCE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String magic_resources;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String magic_resources_low;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long max_pop_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long min_pop_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long prepare_up_rate;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer stage_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String top_resource;

    public static final class Builder extends Message.Builder<PopStageConf, Builder> {
        public String magic_resources;
        public String magic_resources_low;
        public long max_pop_value;
        public long min_pop_value;
        public long prepare_up_rate;
        public int stage_level;
        public String top_resource;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PopStageConf build() {
            return new PopStageConf(Integer.valueOf(this.stage_level), Long.valueOf(this.min_pop_value), Long.valueOf(this.max_pop_value), this.magic_resources, Long.valueOf(this.prepare_up_rate), this.top_resource, this.magic_resources_low, super.buildUnknownFields());
        }

        public Builder magic_resources(String r1) {
            this.magic_resources = r1;
            return this;
        }

        public Builder magic_resources_low(String r1) {
            this.magic_resources_low = r1;
            return this;
        }

        public Builder max_pop_value(Long r3) {
            this.max_pop_value = r3.longValue();
            return this;
        }

        public Builder min_pop_value(Long r3) {
            this.min_pop_value = r3.longValue();
            return this;
        }

        public Builder prepare_up_rate(Long r3) {
            this.prepare_up_rate = r3.longValue();
            return this;
        }

        public Builder stage_level(Integer r1) {
            this.stage_level = r1.intValue();
            return this;
        }

        public Builder top_resource(String r1) {
            this.top_resource = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PopStageConf> r0 = ProtoAdapter.newMessageAdapter(PopStageConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STAGE_LEVEL = 0;
        DEFAULT_MIN_POP_VALUE = 0L;
        DEFAULT_MAX_POP_VALUE = 0L;
        DEFAULT_PREPARE_UP_RATE = 0L;
    }

    public PopStageConf(Integer r10, Long r11, Long r12, String r13, Long r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public PopStageConf(Integer r2, Long r3, Long r4, String r5, Long r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.stage_level = r2;
        this.min_pop_value = r3;
        this.max_pop_value = r4;
        this.magic_resources = r5;
        this.prepare_up_rate = r6;
        this.top_resource = r7;
        this.magic_resources_low = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PopStageConf) == true) goto L8;
        return false;
    L8:
        PopStageConf r6 = (PopStageConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.stage_level, r6.stage_level) == false) goto L25;
        if (Internal.equals(this.min_pop_value, r6.min_pop_value) == false) goto L25;
        if (Internal.equals(this.max_pop_value, r6.max_pop_value) == false) goto L25;
        if (Internal.equals(this.magic_resources, r6.magic_resources) == false) goto L25;
        if (Internal.equals(this.prepare_up_rate, r6.prepare_up_rate) == false) goto L25;
        if (Internal.equals(this.top_resource, r6.top_resource) == false) goto L25;
        if (Internal.equals(this.magic_resources_low, r6.magic_resources_low) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.stage_level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.min_pop_value;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.max_pop_value;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.magic_resources;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.prepare_up_rate;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.top_resource;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.magic_resources_low;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.stage_level = this.stage_level.intValue();
        r0.min_pop_value = this.min_pop_value.longValue();
        r0.max_pop_value = this.max_pop_value.longValue();
        r0.magic_resources = this.magic_resources;
        r0.prepare_up_rate = this.prepare_up_rate.longValue();
        r0.top_resource = this.top_resource;
        r0.magic_resources_low = this.magic_resources_low;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
