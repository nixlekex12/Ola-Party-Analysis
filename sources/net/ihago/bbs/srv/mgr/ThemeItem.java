package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ThemeItem extends AndroidMessage<ThemeItem, Builder> {
    public static final ProtoAdapter<ThemeItem> ADAPTER = null;
    public static final Parcelable.Creator<ThemeItem> CREATOR = null;
    public static final String DEFAULT_AREA = "";
    public static final Long DEFAULT_END_TIME = null;
    public static final Long DEFAULT_FANS_NUM = null;
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_IMAGE = "";
    public static final String DEFAULT_LANG = "";
    public static final Long DEFAULT_LAST_UPDATE_TIME = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_PLATFORM = "";
    public static final Long DEFAULT_POST_NUM = null;
    public static final Long DEFAULT_START_TIME = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Integer DEFAULT_TAB_TYPE = null;
    public static final Integer DEFAULT_THEME_TYPE = null;
    public static final String DEFAULT_UPDATE_USER = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String area;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long fans_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long last_update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String platform;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long post_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer tab_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 9)
    public final List<String> tag_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer theme_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String update_user;

    public static final class Builder extends Message.Builder<ThemeItem, Builder> {
        public String area;
        public long end_time;
        public long fans_num;
        public String id;
        public String image;
        public String lang;
        public long last_update_time;
        public String name;
        public String platform;
        public long post_num;
        public long start_time;
        public int status;
        public int tab_type;
        public List<String> tag_ids;
        public int theme_type;
        public String update_user;

        public Builder() {
            this.tag_ids = Internal.newMutableList();
        }

        public Builder area(String r1) {
            this.area = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeItem build() {
            return new ThemeItem(this, super.buildUnknownFields());
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder fans_num(Long r3) {
            this.fans_num = r3.longValue();
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder image(String r1) {
            this.image = r1;
            return this;
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder last_update_time(Long r3) {
            this.last_update_time = r3.longValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder platform(String r1) {
            this.platform = r1;
            return this;
        }

        public Builder post_num(Long r3) {
            this.post_num = r3.longValue();
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder tab_type(Integer r1) {
            this.tab_type = r1.intValue();
            return this;
        }

        public Builder tag_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tag_ids = r1;
            return this;
        }

        public Builder theme_type(Integer r1) {
            this.theme_type = r1.intValue();
            return this;
        }

        public Builder update_user(String r1) {
            this.update_user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeItem> r0 = ProtoAdapter.newMessageAdapter(ThemeItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_TAB_TYPE = 0;
        DEFAULT_STATUS = 0;
        DEFAULT_LAST_UPDATE_TIME = 0L;
        DEFAULT_THEME_TYPE = 0;
        DEFAULT_FANS_NUM = 0L;
        DEFAULT_POST_NUM = 0L;
    }

    public ThemeItem(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = r3.id;
        this.platform = r3.platform;
        this.area = r3.area;
        this.lang = r3.lang;
        this.start_time = Long.valueOf(r3.start_time);
        this.end_time = Long.valueOf(r3.end_time);
        this.tab_type = Integer.valueOf(r3.tab_type);
        this.name = r3.name;
        this.tag_ids = Internal.immutableCopyOf("tag_ids", r3.tag_ids);
        this.image = r3.image;
        this.status = Integer.valueOf(r3.status);
        this.last_update_time = Long.valueOf(r3.last_update_time);
        this.update_user = r3.update_user;
        this.theme_type = Integer.valueOf(r3.theme_type);
        this.fans_num = Long.valueOf(r3.fans_num);
        this.post_num = Long.valueOf(r3.post_num);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeItem) == true) goto L8;
        return false;
    L8:
        ThemeItem r6 = (ThemeItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L43;
        if (Internal.equals(this.platform, r6.platform) == false) goto L43;
        if (Internal.equals(this.area, r6.area) == false) goto L43;
        if (Internal.equals(this.lang, r6.lang) == false) goto L43;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L43;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L43;
        if (Internal.equals(this.tab_type, r6.tab_type) == false) goto L43;
        if (Internal.equals(this.name, r6.name) == false) goto L43;
        if (this.tag_ids.equals(r6.tag_ids) == false) goto L43;
        if (Internal.equals(this.image, r6.image) == false) goto L43;
        if (Internal.equals(this.status, r6.status) == false) goto L43;
        if (Internal.equals(this.last_update_time, r6.last_update_time) == false) goto L43;
        if (Internal.equals(this.update_user, r6.update_user) == false) goto L43;
        if (Internal.equals(this.theme_type, r6.theme_type) == false) goto L43;
        if (Internal.equals(this.fans_num, r6.fans_num) == false) goto L43;
        if (Internal.equals(this.post_num, r6.post_num) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.platform;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.area;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.lang;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.start_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.end_time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.tab_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.name;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this.tag_ids.hashCode()) * 37;
        String r27 = this.image;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.status;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.last_update_time;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.update_user;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.theme_type;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.fans_num;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.post_num;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = r44 + r3;
        this.hashCode = r46;
        return r46;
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
    L65:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id;
        r0.platform = this.platform;
        r0.area = this.area;
        r0.lang = this.lang;
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.tab_type = this.tab_type.intValue();
        r0.name = this.name;
        r0.tag_ids = Internal.copyOf(this.tag_ids);
        r0.image = this.image;
        r0.status = this.status.intValue();
        r0.last_update_time = this.last_update_time.longValue();
        r0.update_user = this.update_user;
        r0.theme_type = this.theme_type.intValue();
        r0.fans_num = this.fans_num.longValue();
        r0.post_num = this.post_num.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
