package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomBanner extends AndroidMessage<RoomBanner, Builder> {
    public static final ProtoAdapter<RoomBanner> ADAPTER = null;
    public static final Parcelable.Creator<RoomBanner> CREATOR = null;
    public static final String DEFAULT_BANNER_PIC = "";
    public static final Long DEFAULT_BEGIN_TIME = null;
    public static final Long DEFAULT_END_TIME = null;
    public static final Integer DEFAULT_ENTRY_TYPE = null;
    public static final String DEFAULT_EXTRA_MSG = "";
    public static final String DEFAULT_ICON = "";
    public static final Integer DEFAULT_ID = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_LIST_ENTRANCE_BUTTON = "";
    public static final String DEFAULT_LIST_ENTRANCE_TITLE = "";
    public static final Long DEFAULT_POS = null;
    public static final Integer DEFAULT_SOURCE = null;
    public static final Integer DEFAULT_SOURCE_BANNER_LOCATION = null;
    public static final Integer DEFAULT_STYLE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String banner_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long begin_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 18)
    public final Integer entry_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String extra_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String list_entrance_button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String list_entrance_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public final List<String> list_images;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long pos;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.BannerShowElement#ADAPTER", label = WireField.Label.REPEATED, tag = 17)
    public final List<BannerShowElement> show_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 56)
    public final Integer source_banner_location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer style_type;

    public static final class Builder extends Message.Builder<RoomBanner, Builder> {
        public String banner_pic;
        public long begin_time;
        public long end_time;
        public int entry_type;
        public String extra_msg;
        public String icon;
        public int id;
        public String jump_url;
        public String list_entrance_button;
        public String list_entrance_title;
        public List<String> list_images;
        public long pos;
        public List<BannerShowElement> show_infos;
        public int source;
        public int source_banner_location;
        public int style_type;

        public Builder() {
            this.list_images = Internal.newMutableList();
            this.show_infos = Internal.newMutableList();
        }

        public Builder banner_pic(String r1) {
            this.banner_pic = r1;
            return this;
        }

        public Builder begin_time(Long r3) {
            this.begin_time = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomBanner build() {
            return new RoomBanner(this, super.buildUnknownFields());
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder entry_type(Integer r1) {
            this.entry_type = r1.intValue();
            return this;
        }

        public Builder extra_msg(String r1) {
            this.extra_msg = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder list_entrance_button(String r1) {
            this.list_entrance_button = r1;
            return this;
        }

        public Builder list_entrance_title(String r1) {
            this.list_entrance_title = r1;
            return this;
        }

        public Builder list_images(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.list_images = r1;
            return this;
        }

        public Builder pos(Long r3) {
            this.pos = r3.longValue();
            return this;
        }

        public Builder show_infos(List<BannerShowElement> r1) {
            Internal.checkElementsNotNull(r1);
            this.show_infos = r1;
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }

        public Builder source_banner_location(Integer r1) {
            this.source_banner_location = r1.intValue();
            return this;
        }

        public Builder style_type(Integer r1) {
            this.style_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomBanner> r0 = ProtoAdapter.newMessageAdapter(RoomBanner.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BEGIN_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_ID = 0;
        DEFAULT_POS = 0L;
        DEFAULT_SOURCE = 0;
        DEFAULT_STYLE_TYPE = 0;
        DEFAULT_ENTRY_TYPE = 0;
        DEFAULT_SOURCE_BANNER_LOCATION = 0;
    }

    public RoomBanner(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.banner_pic = r3.banner_pic;
        this.jump_url = r3.jump_url;
        this.begin_time = Long.valueOf(r3.begin_time);
        this.end_time = Long.valueOf(r3.end_time);
        this.id = Integer.valueOf(r3.id);
        this.pos = Long.valueOf(r3.pos);
        this.list_images = Internal.immutableCopyOf("list_images", r3.list_images);
        this.list_entrance_title = r3.list_entrance_title;
        this.list_entrance_button = r3.list_entrance_button;
        this.icon = r3.icon;
        this.source = Integer.valueOf(r3.source);
        this.extra_msg = r3.extra_msg;
        this.style_type = Integer.valueOf(r3.style_type);
        this.show_infos = Internal.immutableCopyOf("show_infos", r3.show_infos);
        this.entry_type = Integer.valueOf(r3.entry_type);
        this.source_banner_location = Integer.valueOf(r3.source_banner_location);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomBanner) == true) goto L8;
        return false;
    L8:
        RoomBanner r6 = (RoomBanner) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.banner_pic, r6.banner_pic) == false) goto L43;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L43;
        if (Internal.equals(this.begin_time, r6.begin_time) == false) goto L43;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L43;
        if (Internal.equals(this.id, r6.id) == false) goto L43;
        if (Internal.equals(this.pos, r6.pos) == false) goto L43;
        if (this.list_images.equals(r6.list_images) == false) goto L43;
        if (Internal.equals(this.list_entrance_title, r6.list_entrance_title) == false) goto L43;
        if (Internal.equals(this.list_entrance_button, r6.list_entrance_button) == false) goto L43;
        if (Internal.equals(this.icon, r6.icon) == false) goto L43;
        if (Internal.equals(this.source, r6.source) == false) goto L43;
        if (Internal.equals(this.extra_msg, r6.extra_msg) == false) goto L43;
        if (Internal.equals(this.style_type, r6.style_type) == false) goto L43;
        if (this.show_infos.equals(r6.show_infos) == false) goto L43;
        if (Internal.equals(this.entry_type, r6.entry_type) == false) goto L43;
        if (Internal.equals(this.source_banner_location, r6.source_banner_location) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L61;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.banner_pic;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.jump_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.begin_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.end_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.pos;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.list_images.hashCode()) * 37;
        String r21 = this.list_entrance_title;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.list_entrance_button;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.icon;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.source;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.extra_msg;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.style_type;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (((r35 + r37) * 37) + this.show_infos.hashCode()) * 37;
        Integer r39 = this.entry_type;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Integer r42 = this.source_banner_location;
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
        r0.banner_pic = this.banner_pic;
        r0.jump_url = this.jump_url;
        r0.begin_time = this.begin_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.id = this.id.intValue();
        r0.pos = this.pos.longValue();
        r0.list_images = Internal.copyOf(this.list_images);
        r0.list_entrance_title = this.list_entrance_title;
        r0.list_entrance_button = this.list_entrance_button;
        r0.icon = this.icon;
        r0.source = this.source.intValue();
        r0.extra_msg = this.extra_msg;
        r0.style_type = this.style_type.intValue();
        r0.show_infos = Internal.copyOf(this.show_infos);
        r0.entry_type = this.entry_type.intValue();
        r0.source_banner_location = this.source_banner_location.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
