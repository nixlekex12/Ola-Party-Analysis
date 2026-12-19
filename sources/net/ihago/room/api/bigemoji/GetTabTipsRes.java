package net.ihago.room.api.bigemoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTabTipsRes extends AndroidMessage<GetTabTipsRes, Builder> {
    public static final ProtoAdapter<GetTabTipsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTabTipsRes> CREATOR = null;
    public static final String DEFAULT_BG_COLOR = "";
    public static final String DEFAULT_BUTTON = "";
    public static final String DEFAULT_BUTTON_BG_COLOR = "";
    public static final String DEFAULT_BUTTON_WORD_COLOR = "";
    public static final Long DEFAULT_COUNTDOWN = null;
    public static final String DEFAULT_DESC = "";
    public static final String DEFAULT_EXTEND = "";
    public static final String DEFAULT_FONT_COLOR = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_PROGRESS = null;
    public static final Long DEFAULT_TARGET = null;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String button_bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String button_word_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long countdown;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String font_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long progress;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long target;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String title;

    public static final class Builder extends Message.Builder<GetTabTipsRes, Builder> {
        public String bg_color;
        public String button;
        public String button_bg_color;
        public String button_word_color;
        public long countdown;
        public String desc;
        public String extend;
        public String font_color;
        public String icon_url;
        public String jump_url;
        public long progress;
        public Result result;
        public long target;
        public String title;

        public Builder() {
        }

        public Builder bg_color(String r1) {
            this.bg_color = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTabTipsRes build() {
            return new GetTabTipsRes(this.result, this.title, this.desc, this.button, this.jump_url, this.icon_url, this.bg_color, this.font_color, this.button_bg_color, this.button_word_color, this.extend, Long.valueOf(this.progress), Long.valueOf(this.target), Long.valueOf(this.countdown), super.buildUnknownFields());
        }

        public Builder button(String r1) {
            this.button = r1;
            return this;
        }

        public Builder button_bg_color(String r1) {
            this.button_bg_color = r1;
            return this;
        }

        public Builder button_word_color(String r1) {
            this.button_word_color = r1;
            return this;
        }

        public Builder countdown(Long r3) {
            this.countdown = r3.longValue();
            return this;
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder extend(String r1) {
            this.extend = r1;
            return this;
        }

        public Builder font_color(String r1) {
            this.font_color = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder progress(Long r3) {
            this.progress = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder target(Long r3) {
            this.target = r3.longValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTabTipsRes> r0 = ProtoAdapter.newMessageAdapter(GetTabTipsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PROGRESS = 0L;
        DEFAULT_TARGET = 0L;
        DEFAULT_COUNTDOWN = 0L;
    }

    public GetTabTipsRes(Result r17, String r18, String r19, String r20, String r21, String r22, String r23, String r24, String r25, String r26, String r27, Long r28, Long r29, Long r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public GetTabTipsRes(Result r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, String r13, String r14, Long r15, Long r16, Long r17, ByteString r18) {
        super(ADAPTER, r18);
        this.result = r4;
        this.title = r5;
        this.desc = r6;
        this.button = r7;
        this.jump_url = r8;
        this.icon_url = r9;
        this.bg_color = r10;
        this.font_color = r11;
        this.button_bg_color = r12;
        this.button_word_color = r13;
        this.extend = r14;
        this.progress = r15;
        this.target = r16;
        this.countdown = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTabTipsRes) == true) goto L8;
        return false;
    L8:
        GetTabTipsRes r6 = (GetTabTipsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L39;
        if (Internal.equals(this.title, r6.title) == false) goto L39;
        if (Internal.equals(this.desc, r6.desc) == false) goto L39;
        if (Internal.equals(this.button, r6.button) == false) goto L39;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L39;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L39;
        if (Internal.equals(this.bg_color, r6.bg_color) == false) goto L39;
        if (Internal.equals(this.font_color, r6.font_color) == false) goto L39;
        if (Internal.equals(this.button_bg_color, r6.button_bg_color) == false) goto L39;
        if (Internal.equals(this.button_word_color, r6.button_word_color) == false) goto L39;
        if (Internal.equals(this.extend, r6.extend) == false) goto L39;
        if (Internal.equals(this.progress, r6.progress) == false) goto L39;
        if (Internal.equals(this.target, r6.target) == false) goto L39;
        if (Internal.equals(this.countdown, r6.countdown) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L61;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.title;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.desc;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.button;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.jump_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.icon_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.bg_color;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.font_color;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.button_bg_color;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.button_word_color;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.extend;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.progress;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.target;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.countdown;
        if (r42 == null) goto L59;
        r3 = r42.hashCode();
    L59:
        int r43 = r41 + r3;
        this.hashCode = r43;
        return r43;
    L55:
        r40 = 0;
        goto L56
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
    L61:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.title = this.title;
        r0.desc = this.desc;
        r0.button = this.button;
        r0.jump_url = this.jump_url;
        r0.icon_url = this.icon_url;
        r0.bg_color = this.bg_color;
        r0.font_color = this.font_color;
        r0.button_bg_color = this.button_bg_color;
        r0.button_word_color = this.button_word_color;
        r0.extend = this.extend;
        r0.progress = this.progress.longValue();
        r0.target = this.target.longValue();
        r0.countdown = this.countdown.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
