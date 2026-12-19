package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeRoomCard2DLevelItem extends AndroidMessage<ThemeRoomCard2DLevelItem, Builder> {
    public static final ProtoAdapter<ThemeRoomCard2DLevelItem> ADAPTER = null;
    public static final Parcelable.Creator<ThemeRoomCard2DLevelItem> CREATOR = null;
    public static final Long DEFAULT_ADDER_TIME = null;
    public static final String DEFAULT_BIG_URL = "";
    public static final Long DEFAULT_END_VAL = null;
    public static final String DEFAULT_ENTER_PREVIEW_URL = "";
    public static final String DEFAULT_ENTER_URL = "";
    public static final String DEFAULT_LOW_BIG_URL = "";
    public static final String DEFAULT_LOW_PREVIEW_URL = "";
    public static final Long DEFAULT_LV = null;
    public static final ThemeRoomCard2DMicType DEFAULT_MIC_TYPE = null;
    public static final String DEFAULT_PREVIEW_URL = "";
    public static final String DEFAULT_RECTANGLE_BG = "";
    public static final String DEFAULT_SQUARE_BG = "";
    public static final Long DEFAULT_START_VAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _mic_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 33)
    public final Long adder_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 37)
    public final String big_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = TJ.FLAG_FORCESSE2)
    public final Long end_val;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = BuildConfig.VERSION_CODE)
    public final String enter_preview_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 39)
    public final String enter_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 38)
    public final String low_big_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 35)
    public final String low_preview_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long lv;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ThemeRoomCard2DMicType#ADAPTER", tag = 36)
    public final ThemeRoomCard2DMicType mic_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 34)
    public final String preview_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 43)
    public final String rectangle_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 41)
    public final List<String> speak_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 42)
    public final String square_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long start_val;

    public static final class Builder extends Message.Builder<ThemeRoomCard2DLevelItem, Builder> {
        private int _mic_type_value;
        public long adder_time;
        public String big_url;
        public long end_val;
        public String enter_preview_url;
        public String enter_url;
        public String low_big_url;
        public String low_preview_url;
        public long lv;
        public ThemeRoomCard2DMicType mic_type;
        public String preview_url;
        public String rectangle_bg;
        public List<String> speak_url;
        public String square_bg;
        public long start_val;

        public Builder() {
            this.speak_url = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._mic_type_value = r1;
            return r1;
        }

        public Builder adder_time(Long r3) {
            this.adder_time = r3.longValue();
            return this;
        }

        public Builder big_url(String r1) {
            this.big_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeRoomCard2DLevelItem build() {
            return new ThemeRoomCard2DLevelItem(Long.valueOf(this.lv), Long.valueOf(this.start_val), Long.valueOf(this.end_val), Long.valueOf(this.adder_time), this.preview_url, this.low_preview_url, this.mic_type, this._mic_type_value, this.big_url, this.low_big_url, this.enter_url, this.enter_preview_url, this.speak_url, this.square_bg, this.rectangle_bg, super.buildUnknownFields());
        }

        public Builder end_val(Long r3) {
            this.end_val = r3.longValue();
            return this;
        }

        public Builder enter_preview_url(String r1) {
            this.enter_preview_url = r1;
            return this;
        }

        public Builder enter_url(String r1) {
            this.enter_url = r1;
            return this;
        }

        public Builder low_big_url(String r1) {
            this.low_big_url = r1;
            return this;
        }

        public Builder low_preview_url(String r1) {
            this.low_preview_url = r1;
            return this;
        }

        public Builder lv(Long r3) {
            this.lv = r3.longValue();
            return this;
        }

        public Builder mic_type(ThemeRoomCard2DMicType r2) {
            this.mic_type = r2;
            if (r2 == ThemeRoomCard2DMicType.UNRECOGNIZED) goto L5;
            this._mic_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder preview_url(String r1) {
            this.preview_url = r1;
            return this;
        }

        public Builder rectangle_bg(String r1) {
            this.rectangle_bg = r1;
            return this;
        }

        public Builder speak_url(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.speak_url = r1;
            return this;
        }

        public Builder square_bg(String r1) {
            this.square_bg = r1;
            return this;
        }

        public Builder start_val(Long r3) {
            this.start_val = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeRoomCard2DLevelItem> r0 = ProtoAdapter.newMessageAdapter(ThemeRoomCard2DLevelItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LV = 0L;
        DEFAULT_START_VAL = 0L;
        DEFAULT_END_VAL = 0L;
        DEFAULT_ADDER_TIME = 0L;
        DEFAULT_MIC_TYPE = ThemeRoomCard2DMicType.ThemeRoomCard2DMicTypeNone;
    }

    public ThemeRoomCard2DLevelItem(Long r18, Long r19, Long r20, Long r21, String r22, String r23, ThemeRoomCard2DMicType r24, int r25, String r26, String r27, String r28, String r29, List<String> r30, String r31, String r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public ThemeRoomCard2DLevelItem(Long r4, Long r5, Long r6, Long r7, String r8, String r9, ThemeRoomCard2DMicType r10, int r11, String r12, String r13, String r14, String r15, List<String> r16, String r17, String r18, ByteString r19) {
        super(ADAPTER, r19);
        DEFAULT_MIC_TYPE.getValue();
        this.lv = r4;
        this.start_val = r5;
        this.end_val = r6;
        this.adder_time = r7;
        this.preview_url = r8;
        this.low_preview_url = r9;
        this.mic_type = r10;
        this._mic_type_value = r11;
        this.big_url = r12;
        this.low_big_url = r13;
        this.enter_url = r14;
        this.enter_preview_url = r15;
        this.speak_url = Internal.immutableCopyOf("speak_url", r16);
        this.square_bg = r17;
        this.rectangle_bg = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeRoomCard2DLevelItem) == true) goto L8;
        return false;
    L8:
        ThemeRoomCard2DLevelItem r6 = (ThemeRoomCard2DLevelItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.lv, r6.lv) == false) goto L41;
        if (Internal.equals(this.start_val, r6.start_val) == false) goto L41;
        if (Internal.equals(this.end_val, r6.end_val) == false) goto L41;
        if (Internal.equals(this.adder_time, r6.adder_time) == false) goto L41;
        if (Internal.equals(this.preview_url, r6.preview_url) == false) goto L41;
        if (Internal.equals(this.low_preview_url, r6.low_preview_url) == false) goto L41;
        if (Internal.equals(this.mic_type, r6.mic_type) == false) goto L41;
        if (Internal.equals(Integer.valueOf(this._mic_type_value), Integer.valueOf(r6._mic_type_value)) == false) goto L41;
        if (Internal.equals(this.big_url, r6.big_url) == false) goto L41;
        if (Internal.equals(this.low_big_url, r6.low_big_url) == false) goto L41;
        if (Internal.equals(this.enter_url, r6.enter_url) == false) goto L41;
        if (Internal.equals(this.enter_preview_url, r6.enter_preview_url) == false) goto L41;
        if (this.speak_url.equals(r6.speak_url) == false) goto L41;
        if (Internal.equals(this.square_bg, r6.square_bg) == false) goto L41;
        if (Internal.equals(this.rectangle_bg, r6.rectangle_bg) == false) goto L41;
        return true;
    }

    public final int getMic_typeValue() {
        return this._mic_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.lv;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.start_val;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.end_val;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.adder_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.preview_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.low_preview_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        ThemeRoomCard2DMicType r21 = this.mic_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this._mic_type_value) * 37;
        String r24 = this.big_url;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.low_big_url;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.enter_url;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.enter_preview_url;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (((r32 + r34) * 37) + this.speak_url.hashCode()) * 37;
        String r36 = this.square_bg;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.rectangle_bg;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
    L51:
        r37 = 0;
        goto L52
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
    L57:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.lv = this.lv.longValue();
        r0.start_val = this.start_val.longValue();
        r0.end_val = this.end_val.longValue();
        r0.adder_time = this.adder_time.longValue();
        r0.preview_url = this.preview_url;
        r0.low_preview_url = this.low_preview_url;
        r0.mic_type = this.mic_type;
        Builder.access$002(r0, this._mic_type_value);
        r0.big_url = this.big_url;
        r0.low_big_url = this.low_big_url;
        r0.enter_url = this.enter_url;
        r0.enter_preview_url = this.enter_preview_url;
        r0.speak_url = Internal.copyOf(this.speak_url);
        r0.square_bg = this.square_bg;
        r0.rectangle_bg = this.rectangle_bg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
