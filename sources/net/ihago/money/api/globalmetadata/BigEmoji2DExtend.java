package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import commodity.MultiLang;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BigEmoji2DExtend extends AndroidMessage<BigEmoji2DExtend, Builder> {
    public static final ProtoAdapter<BigEmoji2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<BigEmoji2DExtend> CREATOR = null;
    public static final Boolean DEFAULT_COLD = null;
    public static final String DEFAULT_EMOJI_EN = "";
    public static final BigEmoji2DStatus DEFAULT_EMOJI_STATUS = null;
    public static final BigEmoji2DType DEFAULT_EMOJI_TYPE = null;
    public static final String DEFAULT_EXPAND = "";
    public static final String DEFAULT_NOTE = "";
    public static final String DEFAULT_OS_TYPE = "";
    public static final BigEmoji2DType DEFAULT_SCENE = null;
    public static final Boolean DEFAULT_SETTLE = null;
    public static final Long DEFAULT_TAB_ID = null;
    public static final Long DEFAULT_WEIGHT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _emoji_status_value;
    private int _emoji_type_value;
    private int _scene_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean cold;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.BigEmoji2DMeta#ADAPTER", tag = 3)
    public final BigEmoji2DMeta default_meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String emoji_en;

    @WireField(adapter = "commodity.MultiLang#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<MultiLang> emoji_name_langs;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.BigEmoji2DStatus#ADAPTER", tag = 12)
    public final BigEmoji2DStatus emoji_status;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.BigEmoji2DType#ADAPTER", tag = 11)
    public final BigEmoji2DType emoji_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String expand;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.BigEmoji2DMeta#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final Map<String, BigEmoji2DMeta> fix_app_emoji_meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String note;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String os_type;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.BigEmoji2DRandomVal#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<BigEmoji2DRandomVal> random_vals;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.BigEmoji2DType#ADAPTER", tag = 9)
    public final BigEmoji2DType scene;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean settle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long weight;

    public static final class Builder extends Message.Builder<BigEmoji2DExtend, Builder> {
        private int _emoji_status_value;
        private int _emoji_type_value;
        private int _scene_value;
        public boolean cold;
        public BigEmoji2DMeta default_meta;
        public String emoji_en;
        public List<MultiLang> emoji_name_langs;
        public BigEmoji2DStatus emoji_status;
        public BigEmoji2DType emoji_type;
        public String expand;
        public Map<String, BigEmoji2DMeta> fix_app_emoji_meta;
        public String note;
        public String os_type;
        public List<BigEmoji2DRandomVal> random_vals;
        public BigEmoji2DType scene;
        public boolean settle;
        public long tab_id;
        public long weight;

        public Builder() {
            this.emoji_name_langs = Internal.newMutableList();
            this.random_vals = Internal.newMutableList();
            this.fix_app_emoji_meta = Internal.newMutableMap();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._scene_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._emoji_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._emoji_status_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BigEmoji2DExtend build() {
            return new BigEmoji2DExtend(this.emoji_en, this.emoji_name_langs, this.default_meta, Long.valueOf(this.weight), this.random_vals, Boolean.valueOf(this.settle), Boolean.valueOf(this.cold), this.os_type, this.scene, this._scene_value, this.fix_app_emoji_meta, this.emoji_type, this._emoji_type_value, this.emoji_status, this._emoji_status_value, Long.valueOf(this.tab_id), this.note, this.expand, super.buildUnknownFields());
        }

        public Builder cold(Boolean r1) {
            this.cold = r1.booleanValue();
            return this;
        }

        public Builder default_meta(BigEmoji2DMeta r1) {
            this.default_meta = r1;
            return this;
        }

        public Builder emoji_en(String r1) {
            this.emoji_en = r1;
            return this;
        }

        public Builder emoji_name_langs(List<MultiLang> r1) {
            Internal.checkElementsNotNull(r1);
            this.emoji_name_langs = r1;
            return this;
        }

        public Builder emoji_status(BigEmoji2DStatus r2) {
            this.emoji_status = r2;
            if (r2 == BigEmoji2DStatus.UNRECOGNIZED) goto L5;
            this._emoji_status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder emoji_type(BigEmoji2DType r2) {
            this.emoji_type = r2;
            if (r2 == BigEmoji2DType.UNRECOGNIZED) goto L5;
            this._emoji_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder expand(String r1) {
            this.expand = r1;
            return this;
        }

        public Builder fix_app_emoji_meta(Map<String, BigEmoji2DMeta> r1) {
            Internal.checkElementsNotNull(r1);
            this.fix_app_emoji_meta = r1;
            return this;
        }

        public Builder note(String r1) {
            this.note = r1;
            return this;
        }

        public Builder os_type(String r1) {
            this.os_type = r1;
            return this;
        }

        public Builder random_vals(List<BigEmoji2DRandomVal> r1) {
            Internal.checkElementsNotNull(r1);
            this.random_vals = r1;
            return this;
        }

        public Builder scene(BigEmoji2DType r2) {
            this.scene = r2;
            if (r2 == BigEmoji2DType.UNRECOGNIZED) goto L5;
            this._scene_value = r2.getValue();
        L5:
            return this;
        }

        public Builder settle(Boolean r1) {
            this.settle = r1.booleanValue();
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder weight(Long r3) {
            this.weight = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BigEmoji2DExtend> r0 = ProtoAdapter.newMessageAdapter(BigEmoji2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WEIGHT = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_SETTLE = r1;
        DEFAULT_COLD = r1;
        BigEmoji2DType r2 = BigEmoji2DType.BigEmoji2DTypeNormal;
        DEFAULT_SCENE = r2;
        DEFAULT_EMOJI_TYPE = r2;
        DEFAULT_EMOJI_STATUS = BigEmoji2DStatus.BigEmoji2DStatusNone;
        DEFAULT_TAB_ID = 0L;
    }

    public BigEmoji2DExtend(String r21, List<MultiLang> r22, BigEmoji2DMeta r23, Long r24, List<BigEmoji2DRandomVal> r25, Boolean r26, Boolean r27, String r28, BigEmoji2DType r29, int r30, Map<String, BigEmoji2DMeta> r31, BigEmoji2DType r32, int r33, BigEmoji2DStatus r34, int r35, Long r36, String r37, String r38) {
        this(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, ByteString.EMPTY);
    }

    public BigEmoji2DExtend(String r4, List<MultiLang> r5, BigEmoji2DMeta r6, Long r7, List<BigEmoji2DRandomVal> r8, Boolean r9, Boolean r10, String r11, BigEmoji2DType r12, int r13, Map<String, BigEmoji2DMeta> r14, BigEmoji2DType r15, int r16, BigEmoji2DStatus r17, int r18, Long r19, String r20, String r21, ByteString r22) {
        super(ADAPTER, r22);
        this._scene_value = DEFAULT_SCENE.getValue();
        this._emoji_type_value = DEFAULT_EMOJI_TYPE.getValue();
        this._emoji_status_value = DEFAULT_EMOJI_STATUS.getValue();
        this.emoji_en = r4;
        this.emoji_name_langs = Internal.immutableCopyOf("emoji_name_langs", r5);
        this.default_meta = r6;
        this.weight = r7;
        this.random_vals = Internal.immutableCopyOf("random_vals", r8);
        this.settle = r9;
        this.cold = r10;
        this.os_type = r11;
        this.scene = r12;
        this._scene_value = r13;
        this.fix_app_emoji_meta = Internal.immutableCopyOf("fix_app_emoji_meta", r14);
        this.emoji_type = r15;
        this._emoji_type_value = r16;
        this.emoji_status = r17;
        this._emoji_status_value = r18;
        this.tab_id = r19;
        this.note = r20;
        this.expand = r21;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BigEmoji2DExtend) == true) goto L8;
        return false;
    L8:
        BigEmoji2DExtend r6 = (BigEmoji2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L47:
        return false;
    L11:
        if (Internal.equals(this.emoji_en, r6.emoji_en) == false) goto L47;
        if (this.emoji_name_langs.equals(r6.emoji_name_langs) == false) goto L47;
        if (Internal.equals(this.default_meta, r6.default_meta) == false) goto L47;
        if (Internal.equals(this.weight, r6.weight) == false) goto L47;
        if (this.random_vals.equals(r6.random_vals) == false) goto L47;
        if (Internal.equals(this.settle, r6.settle) == false) goto L47;
        if (Internal.equals(this.cold, r6.cold) == false) goto L47;
        if (Internal.equals(this.os_type, r6.os_type) == false) goto L47;
        if (Internal.equals(this.scene, r6.scene) == false) goto L47;
        if (Internal.equals(Integer.valueOf(this._scene_value), Integer.valueOf(r6._scene_value)) == false) goto L47;
        if (this.fix_app_emoji_meta.equals(r6.fix_app_emoji_meta) == false) goto L47;
        if (Internal.equals(this.emoji_type, r6.emoji_type) == false) goto L47;
        if (Internal.equals(Integer.valueOf(this._emoji_type_value), Integer.valueOf(r6._emoji_type_value)) == false) goto L47;
        if (Internal.equals(this.emoji_status, r6.emoji_status) == false) goto L47;
        if (Internal.equals(Integer.valueOf(this._emoji_status_value), Integer.valueOf(r6._emoji_status_value)) == false) goto L47;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L47;
        if (Internal.equals(this.note, r6.note) == false) goto L47;
        if (Internal.equals(this.expand, r6.expand) == false) goto L47;
        return true;
    }

    public final int getEmoji_statusValue() {
        return this._emoji_status_value;
    }

    public final int getEmoji_typeValue() {
        return this._emoji_type_value;
    }

    public final int getSceneValue() {
        return this._scene_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.emoji_en;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.emoji_name_langs.hashCode()) * 37;
        BigEmoji2DMeta r6 = this.default_meta;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.weight;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.random_vals.hashCode()) * 37;
        Boolean r12 = this.settle;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.cold;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.os_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        BigEmoji2DType r21 = this.scene;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((((r20 + r22) * 37) + this._scene_value) * 37) + this.fix_app_emoji_meta.hashCode()) * 37;
        BigEmoji2DType r24 = this.emoji_type;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this._emoji_type_value) * 37;
        BigEmoji2DStatus r27 = this.emoji_status;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this._emoji_status_value) * 37;
        Long r30 = this.tab_id;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.note;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.expand;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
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
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.emoji_en = this.emoji_en;
        r0.emoji_name_langs = Internal.copyOf(this.emoji_name_langs);
        r0.default_meta = this.default_meta;
        r0.weight = this.weight.longValue();
        r0.random_vals = Internal.copyOf(this.random_vals);
        r0.settle = this.settle.booleanValue();
        r0.cold = this.cold.booleanValue();
        r0.os_type = this.os_type;
        r0.scene = this.scene;
        Builder.access$002(r0, this._scene_value);
        r0.fix_app_emoji_meta = Internal.copyOf(this.fix_app_emoji_meta);
        r0.emoji_type = this.emoji_type;
        Builder.access$102(r0, this._emoji_type_value);
        r0.emoji_status = this.emoji_status;
        Builder.access$202(r0, this._emoji_status_value);
        r0.tab_id = this.tab_id.longValue();
        r0.note = this.note;
        r0.expand = this.expand;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
