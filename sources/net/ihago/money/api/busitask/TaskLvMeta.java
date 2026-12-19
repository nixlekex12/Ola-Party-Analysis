package net.ihago.money.api.busitask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TaskLvMeta extends AndroidMessage<TaskLvMeta, Builder> {
    public static final ProtoAdapter<TaskLvMeta> ADAPTER = null;
    public static final Parcelable.Creator<TaskLvMeta> CREATOR = null;
    public static final String DEFAULT_BIG_ICON = "";
    public static final Integer DEFAULT_LV = null;
    public static final Long DEFAULT_MAX_VAL = null;
    public static final Long DEFAULT_MIN_VAL = null;
    public static final Long DEFAULT_OWNER_CRYSTAL_BASE = null;
    public static final Integer DEFAULT_OWNER_CRYSTAL_RATIO = null;
    public static final String DEFAULT_SMALL_ICON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String big_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long max_val;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long min_val;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long owner_crystal_base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer owner_crystal_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String small_icon;

    public static final class Builder extends Message.Builder<TaskLvMeta, Builder> {
        public String big_icon;
        public int lv;
        public long max_val;
        public long min_val;
        public long owner_crystal_base;
        public int owner_crystal_ratio;
        public String small_icon;

        public Builder() {
        }

        public Builder big_icon(String r1) {
            this.big_icon = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TaskLvMeta build() {
            return new TaskLvMeta(Integer.valueOf(this.lv), Long.valueOf(this.min_val), Long.valueOf(this.max_val), Integer.valueOf(this.owner_crystal_ratio), Long.valueOf(this.owner_crystal_base), this.big_icon, this.small_icon, super.buildUnknownFields());
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder max_val(Long r3) {
            this.max_val = r3.longValue();
            return this;
        }

        public Builder min_val(Long r3) {
            this.min_val = r3.longValue();
            return this;
        }

        public Builder owner_crystal_base(Long r3) {
            this.owner_crystal_base = r3.longValue();
            return this;
        }

        public Builder owner_crystal_ratio(Integer r1) {
            this.owner_crystal_ratio = r1.intValue();
            return this;
        }

        public Builder small_icon(String r1) {
            this.small_icon = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TaskLvMeta> r0 = ProtoAdapter.newMessageAdapter(TaskLvMeta.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LV = 0;
        DEFAULT_MIN_VAL = 0L;
        DEFAULT_MAX_VAL = 0L;
        DEFAULT_OWNER_CRYSTAL_RATIO = 0;
        DEFAULT_OWNER_CRYSTAL_BASE = 0L;
    }

    public TaskLvMeta(Integer r10, Long r11, Long r12, Integer r13, Long r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public TaskLvMeta(Integer r2, Long r3, Long r4, Integer r5, Long r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.lv = r2;
        this.min_val = r3;
        this.max_val = r4;
        this.owner_crystal_ratio = r5;
        this.owner_crystal_base = r6;
        this.big_icon = r7;
        this.small_icon = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TaskLvMeta) == true) goto L8;
        return false;
    L8:
        TaskLvMeta r6 = (TaskLvMeta) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.lv, r6.lv) == false) goto L25;
        if (Internal.equals(this.min_val, r6.min_val) == false) goto L25;
        if (Internal.equals(this.max_val, r6.max_val) == false) goto L25;
        if (Internal.equals(this.owner_crystal_ratio, r6.owner_crystal_ratio) == false) goto L25;
        if (Internal.equals(this.owner_crystal_base, r6.owner_crystal_base) == false) goto L25;
        if (Internal.equals(this.big_icon, r6.big_icon) == false) goto L25;
        if (Internal.equals(this.small_icon, r6.small_icon) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.lv;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.min_val;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.max_val;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.owner_crystal_ratio;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.owner_crystal_base;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.big_icon;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.small_icon;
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
        r0.lv = this.lv.intValue();
        r0.min_val = this.min_val.longValue();
        r0.max_val = this.max_val.longValue();
        r0.owner_crystal_ratio = this.owner_crystal_ratio.intValue();
        r0.owner_crystal_base = this.owner_crystal_base.longValue();
        r0.big_icon = this.big_icon;
        r0.small_icon = this.small_icon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
