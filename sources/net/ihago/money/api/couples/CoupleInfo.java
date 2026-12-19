package net.ihago.money.api.couples;

import android.os.Parcelable;
import biz.UserInfo;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class CoupleInfo extends AndroidMessage<CoupleInfo, Builder> {
    public static final ProtoAdapter<CoupleInfo> ADAPTER = null;
    public static final Parcelable.Creator<CoupleInfo> CREATOR = null;
    public static final String DEFAULT_CP_BG = "";
    public static final Long DEFAULT_CP_LEVEL = null;
    public static final String DEFAULT_CP_MAIN_PAGE = "";
    public static final Long DEFAULT_CP_NUM = null;
    public static final Boolean DEFAULT_IS_HIDE = null;
    public static final Boolean DEFAULT_IS_HUG = null;
    public static final String DEFAULT_LABEL_BG = "";
    public static final String DEFAULT_LABEL_TEXT = "";
    public static final Long DEFAULT_LEVEL_END = null;
    public static final Long DEFAULT_LEVEL_START = null;
    public static final Long DEFAULT_MAKEUP_DAY = null;
    public static final String DEFAULT_NEST_BG_URL = "";
    public static final String DEFAULT_PRICE_BG = "";
    public static final Long DEFAULT_PROGRESS = null;
    public static final Long DEFAULT_SIGN_IN_CP_NUM = null;
    public static final Long DEFAULT_TARGET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String cp_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long cp_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 33)
    public final String cp_main_page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long cp_num;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 2)
    public final UserInfo cp_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_hide;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_hug;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String label_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String label_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long level_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long level_start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = TJ.FLAG_FORCESSE2)
    public final Long makeup_day;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo my_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String nest_bg_url;

    @WireField(adapter = "net.ihago.money.api.couples.NestLevelConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 30)
    public final List<NestLevelConfig> nest_level_cfgs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String price_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long progress;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long sign_in_cp_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long target;

    public static final class Builder extends Message.Builder<CoupleInfo, Builder> {
        public String cp_bg;
        public long cp_level;
        public String cp_main_page;
        public long cp_num;
        public UserInfo cp_user;
        public boolean is_hide;
        public boolean is_hug;
        public String label_bg;
        public String label_text;
        public long level_end;
        public long level_start;
        public long makeup_day;
        public UserInfo my_user;
        public String nest_bg_url;
        public List<NestLevelConfig> nest_level_cfgs;
        public String price_bg;
        public long progress;
        public long sign_in_cp_num;
        public long target;

        public Builder() {
            this.nest_level_cfgs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CoupleInfo build() {
            return new CoupleInfo(this, super.buildUnknownFields());
        }

        public Builder cp_bg(String r1) {
            this.cp_bg = r1;
            return this;
        }

        public Builder cp_level(Long r3) {
            this.cp_level = r3.longValue();
            return this;
        }

        public Builder cp_main_page(String r1) {
            this.cp_main_page = r1;
            return this;
        }

        public Builder cp_num(Long r3) {
            this.cp_num = r3.longValue();
            return this;
        }

        public Builder cp_user(UserInfo r1) {
            this.cp_user = r1;
            return this;
        }

        public Builder is_hide(Boolean r1) {
            this.is_hide = r1.booleanValue();
            return this;
        }

        public Builder is_hug(Boolean r1) {
            this.is_hug = r1.booleanValue();
            return this;
        }

        public Builder label_bg(String r1) {
            this.label_bg = r1;
            return this;
        }

        public Builder label_text(String r1) {
            this.label_text = r1;
            return this;
        }

        public Builder level_end(Long r3) {
            this.level_end = r3.longValue();
            return this;
        }

        public Builder level_start(Long r3) {
            this.level_start = r3.longValue();
            return this;
        }

        public Builder makeup_day(Long r3) {
            this.makeup_day = r3.longValue();
            return this;
        }

        public Builder my_user(UserInfo r1) {
            this.my_user = r1;
            return this;
        }

        public Builder nest_bg_url(String r1) {
            this.nest_bg_url = r1;
            return this;
        }

        public Builder nest_level_cfgs(List<NestLevelConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.nest_level_cfgs = r1;
            return this;
        }

        public Builder price_bg(String r1) {
            this.price_bg = r1;
            return this;
        }

        public Builder progress(Long r3) {
            this.progress = r3.longValue();
            return this;
        }

        public Builder sign_in_cp_num(Long r3) {
            this.sign_in_cp_num = r3.longValue();
            return this;
        }

        public Builder target(Long r3) {
            this.target = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CoupleInfo> r0 = ProtoAdapter.newMessageAdapter(CoupleInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CP_NUM = 0L;
        DEFAULT_CP_LEVEL = 0L;
        DEFAULT_LEVEL_START = 0L;
        DEFAULT_LEVEL_END = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_HUG = r1;
        DEFAULT_IS_HIDE = r1;
        DEFAULT_PROGRESS = 0L;
        DEFAULT_TARGET = 0L;
        DEFAULT_SIGN_IN_CP_NUM = 0L;
        DEFAULT_MAKEUP_DAY = 0L;
    }

    public CoupleInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.my_user = r3.my_user;
        this.cp_user = r3.cp_user;
        this.cp_num = Long.valueOf(r3.cp_num);
        this.cp_level = Long.valueOf(r3.cp_level);
        this.label_bg = r3.label_bg;
        this.label_text = r3.label_text;
        this.cp_bg = r3.cp_bg;
        this.level_start = Long.valueOf(r3.level_start);
        this.level_end = Long.valueOf(r3.level_end);
        this.is_hug = Boolean.valueOf(r3.is_hug);
        this.is_hide = Boolean.valueOf(r3.is_hide);
        this.price_bg = r3.price_bg;
        this.progress = Long.valueOf(r3.progress);
        this.target = Long.valueOf(r3.target);
        this.sign_in_cp_num = Long.valueOf(r3.sign_in_cp_num);
        this.nest_level_cfgs = Internal.immutableCopyOf("nest_level_cfgs", r3.nest_level_cfgs);
        this.nest_bg_url = r3.nest_bg_url;
        this.makeup_day = Long.valueOf(r3.makeup_day);
        this.cp_main_page = r3.cp_main_page;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CoupleInfo) == true) goto L8;
        return false;
    L8:
        CoupleInfo r6 = (CoupleInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L49:
        return false;
    L11:
        if (Internal.equals(this.my_user, r6.my_user) == false) goto L49;
        if (Internal.equals(this.cp_user, r6.cp_user) == false) goto L49;
        if (Internal.equals(this.cp_num, r6.cp_num) == false) goto L49;
        if (Internal.equals(this.cp_level, r6.cp_level) == false) goto L49;
        if (Internal.equals(this.label_bg, r6.label_bg) == false) goto L49;
        if (Internal.equals(this.label_text, r6.label_text) == false) goto L49;
        if (Internal.equals(this.cp_bg, r6.cp_bg) == false) goto L49;
        if (Internal.equals(this.level_start, r6.level_start) == false) goto L49;
        if (Internal.equals(this.level_end, r6.level_end) == false) goto L49;
        if (Internal.equals(this.is_hug, r6.is_hug) == false) goto L49;
        if (Internal.equals(this.is_hide, r6.is_hide) == false) goto L49;
        if (Internal.equals(this.price_bg, r6.price_bg) == false) goto L49;
        if (Internal.equals(this.progress, r6.progress) == false) goto L49;
        if (Internal.equals(this.target, r6.target) == false) goto L49;
        if (Internal.equals(this.sign_in_cp_num, r6.sign_in_cp_num) == false) goto L49;
        if (this.nest_level_cfgs.equals(r6.nest_level_cfgs) == false) goto L49;
        if (Internal.equals(this.nest_bg_url, r6.nest_bg_url) == false) goto L49;
        if (Internal.equals(this.makeup_day, r6.makeup_day) == false) goto L49;
        if (Internal.equals(this.cp_main_page, r6.cp_main_page) == false) goto L49;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L77;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.my_user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.cp_user;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.cp_num;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.cp_level;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.label_bg;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.label_text;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.cp_bg;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.level_start;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.level_end;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Boolean r30 = this.is_hug;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.is_hide;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.price_bg;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.progress;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.target;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.sign_in_cp_num;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (((r44 + r46) * 37) + this.nest_level_cfgs.hashCode()) * 37;
        String r48 = this.nest_bg_url;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Long r51 = this.makeup_day;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        String r54 = this.cp_main_page;
        if (r54 == null) goto L75;
        r3 = r54.hashCode();
    L75:
        int r55 = r53 + r3;
        this.hashCode = r55;
        return r55;
    L71:
        r52 = 0;
        goto L72
    L67:
        r49 = 0;
        goto L68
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
    L77:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.my_user = this.my_user;
        r0.cp_user = this.cp_user;
        r0.cp_num = this.cp_num.longValue();
        r0.cp_level = this.cp_level.longValue();
        r0.label_bg = this.label_bg;
        r0.label_text = this.label_text;
        r0.cp_bg = this.cp_bg;
        r0.level_start = this.level_start.longValue();
        r0.level_end = this.level_end.longValue();
        r0.is_hug = this.is_hug.booleanValue();
        r0.is_hide = this.is_hide.booleanValue();
        r0.price_bg = this.price_bg;
        r0.progress = this.progress.longValue();
        r0.target = this.target.longValue();
        r0.sign_in_cp_num = this.sign_in_cp_num.longValue();
        r0.nest_level_cfgs = Internal.copyOf(this.nest_level_cfgs);
        r0.nest_bg_url = this.nest_bg_url;
        r0.makeup_day = this.makeup_day.longValue();
        r0.cp_main_page = this.cp_main_page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
