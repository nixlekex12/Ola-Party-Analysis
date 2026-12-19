package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import commodity.MultiLang;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LiveCoverLabel2DExtend extends AndroidMessage<LiveCoverLabel2DExtend, Builder> {
    public static final ProtoAdapter<LiveCoverLabel2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<LiveCoverLabel2DExtend> CREATOR = null;
    public static final String DEFAULT_COVER = "";
    public static final String DEFAULT_COVER_BORDER = "";
    public static final String DEFAULT_DESCRIPTION_COLOR = "";
    public static final ExpireType2D DEFAULT_EXPIRE_TYPE = null;
    public static final String DEFAULT_H5_IMG = "";
    public static final LiveCoverLabel2DType DEFAULT_LABEL_TYPE = null;
    public static final Boolean DEFAULT_SHOW_LIGHT_SWEEP = null;
    public static final Long DEFAULT_WEIGHT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _expire_type_value;
    private int _label_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String cover_border;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String description_color;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ExpireType2D#ADAPTER", tag = 1)
    public final ExpireType2D expire_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String h5_img;

    @WireField(adapter = "commodity.MultiLang#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<MultiLang> icon_msg;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.LiveCoverLabel2DType#ADAPTER", tag = 2)
    public final LiveCoverLabel2DType label_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean show_light_sweep;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long weight;

    public static final class Builder extends Message.Builder<LiveCoverLabel2DExtend, Builder> {
        private int _expire_type_value;
        private int _label_type_value;
        public String cover;
        public String cover_border;
        public String description_color;
        public ExpireType2D expire_type;
        public String h5_img;
        public List<MultiLang> icon_msg;
        public LiveCoverLabel2DType label_type;
        public boolean show_light_sweep;
        public long weight;

        public Builder() {
            this.icon_msg = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._expire_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._label_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LiveCoverLabel2DExtend build() {
            return new LiveCoverLabel2DExtend(this.expire_type, this._expire_type_value, this.label_type, this._label_type_value, Long.valueOf(this.weight), this.cover, this.cover_border, Boolean.valueOf(this.show_light_sweep), this.icon_msg, this.description_color, this.h5_img, super.buildUnknownFields());
        }

        public Builder cover(String r1) {
            this.cover = r1;
            return this;
        }

        public Builder cover_border(String r1) {
            this.cover_border = r1;
            return this;
        }

        public Builder description_color(String r1) {
            this.description_color = r1;
            return this;
        }

        public Builder expire_type(ExpireType2D r2) {
            this.expire_type = r2;
            if (r2 == ExpireType2D.UNRECOGNIZED) goto L5;
            this._expire_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder h5_img(String r1) {
            this.h5_img = r1;
            return this;
        }

        public Builder icon_msg(List<MultiLang> r1) {
            Internal.checkElementsNotNull(r1);
            this.icon_msg = r1;
            return this;
        }

        public Builder label_type(LiveCoverLabel2DType r2) {
            this.label_type = r2;
            if (r2 == LiveCoverLabel2DType.UNRECOGNIZED) goto L5;
            this._label_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder show_light_sweep(Boolean r1) {
            this.show_light_sweep = r1.booleanValue();
            return this;
        }

        public Builder weight(Long r3) {
            this.weight = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<LiveCoverLabel2DExtend> r0 = ProtoAdapter.newMessageAdapter(LiveCoverLabel2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPIRE_TYPE = ExpireType2D.ExpireType2DNone;
        DEFAULT_LABEL_TYPE = LiveCoverLabel2DType.LiveCoverLabel2DTypeActivity;
        DEFAULT_WEIGHT = 0L;
        DEFAULT_SHOW_LIGHT_SWEEP = Boolean.FALSE;
    }

    public LiveCoverLabel2DExtend(ExpireType2D r14, int r15, LiveCoverLabel2DType r16, int r17, Long r18, String r19, String r20, Boolean r21, List<MultiLang> r22, String r23, String r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public LiveCoverLabel2DExtend(ExpireType2D r2, int r3, LiveCoverLabel2DType r4, int r5, Long r6, String r7, String r8, Boolean r9, List<MultiLang> r10, String r11, String r12, ByteString r13) {
        super(ADAPTER, r13);
        this._expire_type_value = DEFAULT_EXPIRE_TYPE.getValue();
        DEFAULT_LABEL_TYPE.getValue();
        this.expire_type = r2;
        this._expire_type_value = r3;
        this.label_type = r4;
        this._label_type_value = r5;
        this.weight = r6;
        this.cover = r7;
        this.cover_border = r8;
        this.show_light_sweep = r9;
        this.icon_msg = Internal.immutableCopyOf("icon_msg", r10);
        this.description_color = r11;
        this.h5_img = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LiveCoverLabel2DExtend) == true) goto L8;
        return false;
    L8:
        LiveCoverLabel2DExtend r6 = (LiveCoverLabel2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.expire_type, r6.expire_type) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._expire_type_value), Integer.valueOf(r6._expire_type_value)) == false) goto L33;
        if (Internal.equals(this.label_type, r6.label_type) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._label_type_value), Integer.valueOf(r6._label_type_value)) == false) goto L33;
        if (Internal.equals(this.weight, r6.weight) == false) goto L33;
        if (Internal.equals(this.cover, r6.cover) == false) goto L33;
        if (Internal.equals(this.cover_border, r6.cover_border) == false) goto L33;
        if (Internal.equals(this.show_light_sweep, r6.show_light_sweep) == false) goto L33;
        if (this.icon_msg.equals(r6.icon_msg) == false) goto L33;
        if (Internal.equals(this.description_color, r6.description_color) == false) goto L33;
        if (Internal.equals(this.h5_img, r6.h5_img) == false) goto L33;
        return true;
    }

    public final int getExpire_typeValue() {
        return this._expire_type_value;
    }

    public final int getLabel_typeValue() {
        return this._label_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        ExpireType2D r2 = this.expire_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._expire_type_value) * 37;
        LiveCoverLabel2DType r6 = this.label_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._label_type_value) * 37;
        Long r9 = this.weight;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cover;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.cover_border;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.show_light_sweep;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.icon_msg.hashCode()) * 37;
        String r21 = this.description_color;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.h5_img;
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
        r0.expire_type = this.expire_type;
        Builder.access$002(r0, this._expire_type_value);
        r0.label_type = this.label_type;
        Builder.access$102(r0, this._label_type_value);
        r0.weight = this.weight.longValue();
        r0.cover = this.cover;
        r0.cover_border = this.cover_border;
        r0.show_light_sweep = this.show_light_sweep.booleanValue();
        r0.icon_msg = Internal.copyOf(this.icon_msg);
        r0.description_color = this.description_color;
        r0.h5_img = this.h5_img;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
