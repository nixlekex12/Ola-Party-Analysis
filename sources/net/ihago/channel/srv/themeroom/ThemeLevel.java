package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeLevel extends AndroidMessage<ThemeLevel, Builder> {
    public static final ProtoAdapter<ThemeLevel> ADAPTER = null;
    public static final Parcelable.Creator<ThemeLevel> CREATOR = null;
    public static final Long DEFAULT_ADDER_TIME = null;
    public static final String DEFAULT_BIG_URL = "";
    public static final Long DEFAULT_END_VAL = null;
    public static final String DEFAULT_ENTER_PREVIEW_URL = "";
    public static final String DEFAULT_ENTER_URL = "";
    public static final String DEFAULT_LOW_BIG_URL = "";
    public static final String DEFAULT_LOW_PREVIEW_URL = "";
    public static final Integer DEFAULT_LV = null;
    public static final Integer DEFAULT_MIC_TYPE = null;
    public static final String DEFAULT_PREVIEW_URL = "";
    public static final Long DEFAULT_START_VAL = null;
    public static final Integer DEFAULT_THEME_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long adder_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String big_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long end_val;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String enter_preview_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String enter_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String low_big_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String low_preview_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer mic_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String preview_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 8)
    public final List<String> speak_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long start_val;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer theme_id;

    public static final class Builder extends Message.Builder<ThemeLevel, Builder> {
        public long adder_time;
        public String big_url;
        public long end_val;
        public String enter_preview_url;
        public String enter_url;
        public String low_big_url;
        public String low_preview_url;
        public int lv;
        public int mic_type;
        public String preview_url;
        public List<String> speak_url;
        public long start_val;
        public int theme_id;

        public Builder() {
            this.speak_url = Internal.newMutableList();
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
        public ThemeLevel build() {
            return new ThemeLevel(Integer.valueOf(this.theme_id), Integer.valueOf(this.lv), Long.valueOf(this.start_val), Long.valueOf(this.end_val), this.preview_url, Integer.valueOf(this.mic_type), this.big_url, this.speak_url, this.enter_url, Long.valueOf(this.adder_time), this.low_preview_url, this.low_big_url, this.enter_preview_url, super.buildUnknownFields());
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

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder mic_type(Integer r1) {
            this.mic_type = r1.intValue();
            return this;
        }

        public Builder preview_url(String r1) {
            this.preview_url = r1;
            return this;
        }

        public Builder speak_url(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.speak_url = r1;
            return this;
        }

        public Builder start_val(Long r3) {
            this.start_val = r3.longValue();
            return this;
        }

        public Builder theme_id(Integer r1) {
            this.theme_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeLevel> r0 = ProtoAdapter.newMessageAdapter(ThemeLevel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME_ID = 0;
        DEFAULT_LV = 0;
        DEFAULT_START_VAL = 0L;
        DEFAULT_END_VAL = 0L;
        DEFAULT_MIC_TYPE = 0;
        DEFAULT_ADDER_TIME = 0L;
    }

    public ThemeLevel(Integer r16, Integer r17, Long r18, Long r19, String r20, Integer r21, String r22, List<String> r23, String r24, Long r25, String r26, String r27, String r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public ThemeLevel(Integer r2, Integer r3, Long r4, Long r5, String r6, Integer r7, String r8, List<String> r9, String r10, Long r11, String r12, String r13, String r14, ByteString r15) {
        super(ADAPTER, r15);
        this.theme_id = r2;
        this.lv = r3;
        this.start_val = r4;
        this.end_val = r5;
        this.preview_url = r6;
        this.mic_type = r7;
        this.big_url = r8;
        this.speak_url = Internal.immutableCopyOf("speak_url", r9);
        this.enter_url = r10;
        this.adder_time = r11;
        this.low_preview_url = r12;
        this.low_big_url = r13;
        this.enter_preview_url = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeLevel) == true) goto L8;
        return false;
    L8:
        ThemeLevel r6 = (ThemeLevel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L37;
        if (Internal.equals(this.lv, r6.lv) == false) goto L37;
        if (Internal.equals(this.start_val, r6.start_val) == false) goto L37;
        if (Internal.equals(this.end_val, r6.end_val) == false) goto L37;
        if (Internal.equals(this.preview_url, r6.preview_url) == false) goto L37;
        if (Internal.equals(this.mic_type, r6.mic_type) == false) goto L37;
        if (Internal.equals(this.big_url, r6.big_url) == false) goto L37;
        if (this.speak_url.equals(r6.speak_url) == false) goto L37;
        if (Internal.equals(this.enter_url, r6.enter_url) == false) goto L37;
        if (Internal.equals(this.adder_time, r6.adder_time) == false) goto L37;
        if (Internal.equals(this.low_preview_url, r6.low_preview_url) == false) goto L37;
        if (Internal.equals(this.low_big_url, r6.low_big_url) == false) goto L37;
        if (Internal.equals(this.enter_preview_url, r6.enter_preview_url) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.theme_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.lv;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.start_val;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.end_val;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.preview_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.mic_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.big_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.speak_url.hashCode()) * 37;
        String r24 = this.enter_url;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.adder_time;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.low_preview_url;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.low_big_url;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.enter_preview_url;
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
        r0.theme_id = this.theme_id.intValue();
        r0.lv = this.lv.intValue();
        r0.start_val = this.start_val.longValue();
        r0.end_val = this.end_val.longValue();
        r0.preview_url = this.preview_url;
        r0.mic_type = this.mic_type.intValue();
        r0.big_url = this.big_url;
        r0.speak_url = Internal.copyOf(this.speak_url);
        r0.enter_url = this.enter_url;
        r0.adder_time = this.adder_time.longValue();
        r0.low_preview_url = this.low_preview_url;
        r0.low_big_url = this.low_big_url;
        r0.enter_preview_url = this.enter_preview_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
