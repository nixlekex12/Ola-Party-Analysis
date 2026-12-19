package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final class UGCActivityInfo extends AndroidMessage<UGCActivityInfo, Builder> {
    public static final ProtoAdapter<UGCActivityInfo> ADAPTER = null;
    public static final Parcelable.Creator<UGCActivityInfo> CREATOR = null;
    public static final String DEFAULT_BG_COLOR = "";
    public static final String DEFAULT_CREATE_TAG_BASE_MAP = "";
    public static final String DEFAULT_CREATE_TAG_BG_COLOR = "";
    public static final Long DEFAULT_END_TIME = null;
    public static final String DEFAULT_GUIDE_BASE_MAP = "";
    public static final Boolean DEFAULT_IS_SHOW_NEW_POST = null;
    public static final String DEFAULT_MUSIC_URL = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_NEW_TAG_COUNT_COLOR = "";
    public static final String DEFAULT_REFRESH_BOTTOM_COLOR = "";
    public static final String DEFAULT_REFRESH_BOTTOM_FONT_COLOR = "";
    public static final Integer DEFAULT_SQUARE_TAG_NUM = null;
    public static final Integer DEFAULT_SQUARE_TAG_POST_NUM = null;
    public static final Long DEFAULT_START_TIME = null;
    public static final Integer DEFAULT_STRIP_TAG_NUM = null;
    public static final String DEFAULT_THEME_COLOR = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 33)
    public final String bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final String create_tag_base_map;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 34)
    public final String create_tag_bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final String guide_base_map;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean is_show_new_post;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String music_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 35)
    public final String new_tag_count_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String refresh_bottom_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final String refresh_bottom_font_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 21)
    public final Integer square_tag_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Integer square_tag_post_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer strip_tag_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = TJ.FLAG_FORCESSE2)
    public final String theme_color;

    public static final class Builder extends Message.Builder<UGCActivityInfo, Builder> {
        public String bg_color;
        public String create_tag_base_map;
        public String create_tag_bg_color;
        public long end_time;
        public String guide_base_map;
        public boolean is_show_new_post;
        public String music_url;
        public String name;
        public String new_tag_count_color;
        public String refresh_bottom_color;
        public String refresh_bottom_font_color;
        public int square_tag_num;
        public int square_tag_post_num;
        public long start_time;
        public int strip_tag_num;
        public String theme_color;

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
        public UGCActivityInfo build() {
            return new UGCActivityInfo(this, super.buildUnknownFields());
        }

        public Builder create_tag_base_map(String r1) {
            this.create_tag_base_map = r1;
            return this;
        }

        public Builder create_tag_bg_color(String r1) {
            this.create_tag_bg_color = r1;
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder guide_base_map(String r1) {
            this.guide_base_map = r1;
            return this;
        }

        public Builder is_show_new_post(Boolean r1) {
            this.is_show_new_post = r1.booleanValue();
            return this;
        }

        public Builder music_url(String r1) {
            this.music_url = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder new_tag_count_color(String r1) {
            this.new_tag_count_color = r1;
            return this;
        }

        public Builder refresh_bottom_color(String r1) {
            this.refresh_bottom_color = r1;
            return this;
        }

        public Builder refresh_bottom_font_color(String r1) {
            this.refresh_bottom_font_color = r1;
            return this;
        }

        public Builder square_tag_num(Integer r1) {
            this.square_tag_num = r1.intValue();
            return this;
        }

        public Builder square_tag_post_num(Integer r1) {
            this.square_tag_post_num = r1.intValue();
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder strip_tag_num(Integer r1) {
            this.strip_tag_num = r1.intValue();
            return this;
        }

        public Builder theme_color(String r1) {
            this.theme_color = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UGCActivityInfo> r0 = ProtoAdapter.newMessageAdapter(UGCActivityInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_IS_SHOW_NEW_POST = Boolean.FALSE;
        DEFAULT_STRIP_TAG_NUM = 0;
        DEFAULT_SQUARE_TAG_NUM = 0;
        DEFAULT_SQUARE_TAG_POST_NUM = 0;
    }

    public UGCActivityInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.name = r3.name;
        this.start_time = Long.valueOf(r3.start_time);
        this.end_time = Long.valueOf(r3.end_time);
        this.is_show_new_post = Boolean.valueOf(r3.is_show_new_post);
        this.music_url = r3.music_url;
        this.strip_tag_num = Integer.valueOf(r3.strip_tag_num);
        this.square_tag_num = Integer.valueOf(r3.square_tag_num);
        this.square_tag_post_num = Integer.valueOf(r3.square_tag_post_num);
        this.create_tag_base_map = r3.create_tag_base_map;
        this.guide_base_map = r3.guide_base_map;
        this.refresh_bottom_font_color = r3.refresh_bottom_font_color;
        this.refresh_bottom_color = r3.refresh_bottom_color;
        this.theme_color = r3.theme_color;
        this.bg_color = r3.bg_color;
        this.create_tag_bg_color = r3.create_tag_bg_color;
        this.new_tag_count_color = r3.new_tag_count_color;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UGCActivityInfo) == true) goto L8;
        return false;
    L8:
        UGCActivityInfo r6 = (UGCActivityInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.name, r6.name) == false) goto L43;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L43;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L43;
        if (Internal.equals(this.is_show_new_post, r6.is_show_new_post) == false) goto L43;
        if (Internal.equals(this.music_url, r6.music_url) == false) goto L43;
        if (Internal.equals(this.strip_tag_num, r6.strip_tag_num) == false) goto L43;
        if (Internal.equals(this.square_tag_num, r6.square_tag_num) == false) goto L43;
        if (Internal.equals(this.square_tag_post_num, r6.square_tag_post_num) == false) goto L43;
        if (Internal.equals(this.create_tag_base_map, r6.create_tag_base_map) == false) goto L43;
        if (Internal.equals(this.guide_base_map, r6.guide_base_map) == false) goto L43;
        if (Internal.equals(this.refresh_bottom_font_color, r6.refresh_bottom_font_color) == false) goto L43;
        if (Internal.equals(this.refresh_bottom_color, r6.refresh_bottom_color) == false) goto L43;
        if (Internal.equals(this.theme_color, r6.theme_color) == false) goto L43;
        if (Internal.equals(this.bg_color, r6.bg_color) == false) goto L43;
        if (Internal.equals(this.create_tag_bg_color, r6.create_tag_bg_color) == false) goto L43;
        if (Internal.equals(this.new_tag_count_color, r6.new_tag_count_color) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.start_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.end_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_show_new_post;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.music_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.strip_tag_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.square_tag_num;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.square_tag_post_num;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.create_tag_base_map;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.guide_base_map;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.refresh_bottom_font_color;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.refresh_bottom_color;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.theme_color;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.bg_color;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.create_tag_bg_color;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.new_tag_count_color;
        if (r48 == null) goto L67;
        r3 = r48.hashCode();
    L67:
        int r49 = r47 + r3;
        this.hashCode = r49;
        return r49;
    L63:
        r46 = 0;
        goto L64
    L59:
        r43 = 0;
        goto L60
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
    L69:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.name = this.name;
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.is_show_new_post = this.is_show_new_post.booleanValue();
        r0.music_url = this.music_url;
        r0.strip_tag_num = this.strip_tag_num.intValue();
        r0.square_tag_num = this.square_tag_num.intValue();
        r0.square_tag_post_num = this.square_tag_post_num.intValue();
        r0.create_tag_base_map = this.create_tag_base_map;
        r0.guide_base_map = this.guide_base_map;
        r0.refresh_bottom_font_color = this.refresh_bottom_font_color;
        r0.refresh_bottom_color = this.refresh_bottom_color;
        r0.theme_color = this.theme_color;
        r0.bg_color = this.bg_color;
        r0.create_tag_bg_color = this.create_tag_bg_color;
        r0.new_tag_count_color = this.new_tag_count_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
