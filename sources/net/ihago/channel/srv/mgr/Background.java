package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Background extends AndroidMessage<Background, Builder> {
    public static final ProtoAdapter<Background> ADAPTER = null;
    public static final Parcelable.Creator<Background> CREATOR = null;
    public static final String DEFAULT_BG_URL = "";
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final Integer DEFAULT_DYNAMIC_TYPE = null;
    public static final Long DEFAULT_EXPIRE = null;
    public static final Integer DEFAULT_ID = null;
    public static final String DEFAULT_MP4_MD5 = "";
    public static final String DEFAULT_MP4_URL = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_NEW_MP4_MD5 = "";
    public static final String DEFAULT_NEW_MP4_URL = "";
    public static final String DEFAULT_PREVIEW_URL = "";
    public static final String DEFAULT_SVGA_URL = "";
    public static final String DEFAULT_TITLE_COLOR = "";
    public static final Integer DEFAULT_TYPE = null;
    public static final String DEFAULT_WEBP_MD5 = "";
    public static final String DEFAULT_WEBP_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer dynamic_type;

    @WireField(adapter = "net.ihago.channel.srv.mgr.BackgroundExpand#ADAPTER", tag = 20)
    public final BackgroundExpand expand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long expire;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String mp4_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String mp4_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String new_mp4_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String new_mp4_url;

    @WireField(adapter = "net.ihago.channel.srv.mgr.BackgroundOverlayAttr#ADAPTER", label = WireField.Label.REPEATED, tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final List<BackgroundOverlayAttr> overlay_attrs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String preview_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String svga_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String title_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String webp_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String webp_url;

    public static final class Builder extends Message.Builder<Background, Builder> {
        public String bg_url;
        public long create_time;
        public int dynamic_type;
        public BackgroundExpand expand;
        public long expire;
        public int id;
        public String mp4_md5;
        public String mp4_url;
        public String name;
        public String new_mp4_md5;
        public String new_mp4_url;
        public List<BackgroundOverlayAttr> overlay_attrs;
        public String preview_url;
        public String svga_url;
        public String title_color;
        public int type;
        public String webp_md5;
        public String webp_url;

        public Builder() {
            this.overlay_attrs = Internal.newMutableList();
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Background build() {
            return new Background(this, super.buildUnknownFields());
        }

        public Builder create_time(Long r3) {
            this.create_time = r3.longValue();
            return this;
        }

        public Builder dynamic_type(Integer r1) {
            this.dynamic_type = r1.intValue();
            return this;
        }

        public Builder expand(BackgroundExpand r1) {
            this.expand = r1;
            return this;
        }

        public Builder expire(Long r3) {
            this.expire = r3.longValue();
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder mp4_md5(String r1) {
            this.mp4_md5 = r1;
            return this;
        }

        public Builder mp4_url(String r1) {
            this.mp4_url = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder new_mp4_md5(String r1) {
            this.new_mp4_md5 = r1;
            return this;
        }

        public Builder new_mp4_url(String r1) {
            this.new_mp4_url = r1;
            return this;
        }

        public Builder overlay_attrs(List<BackgroundOverlayAttr> r1) {
            Internal.checkElementsNotNull(r1);
            this.overlay_attrs = r1;
            return this;
        }

        public Builder preview_url(String r1) {
            this.preview_url = r1;
            return this;
        }

        public Builder svga_url(String r1) {
            this.svga_url = r1;
            return this;
        }

        public Builder title_color(String r1) {
            this.title_color = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder webp_md5(String r1) {
            this.webp_md5 = r1;
            return this;
        }

        public Builder webp_url(String r1) {
            this.webp_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Background> r0 = ProtoAdapter.newMessageAdapter(Background.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_EXPIRE = 0L;
        DEFAULT_TYPE = 0;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_DYNAMIC_TYPE = 0;
    }

    public Background(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = Integer.valueOf(r3.id);
        this.bg_url = r3.bg_url;
        this.title_color = r3.title_color;
        this.preview_url = r3.preview_url;
        this.expire = Long.valueOf(r3.expire);
        this.type = Integer.valueOf(r3.type);
        this.create_time = Long.valueOf(r3.create_time);
        this.svga_url = r3.svga_url;
        this.dynamic_type = Integer.valueOf(r3.dynamic_type);
        this.mp4_url = r3.mp4_url;
        this.mp4_md5 = r3.mp4_md5;
        this.webp_url = r3.webp_url;
        this.webp_md5 = r3.webp_md5;
        this.name = r3.name;
        this.new_mp4_url = r3.new_mp4_url;
        this.new_mp4_md5 = r3.new_mp4_md5;
        this.expand = r3.expand;
        this.overlay_attrs = Internal.immutableCopyOf("overlay_attrs", r3.overlay_attrs);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Background) == true) goto L8;
        return false;
    L8:
        Background r6 = (Background) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L47:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L47;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L47;
        if (Internal.equals(this.title_color, r6.title_color) == false) goto L47;
        if (Internal.equals(this.preview_url, r6.preview_url) == false) goto L47;
        if (Internal.equals(this.expire, r6.expire) == false) goto L47;
        if (Internal.equals(this.type, r6.type) == false) goto L47;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L47;
        if (Internal.equals(this.svga_url, r6.svga_url) == false) goto L47;
        if (Internal.equals(this.dynamic_type, r6.dynamic_type) == false) goto L47;
        if (Internal.equals(this.mp4_url, r6.mp4_url) == false) goto L47;
        if (Internal.equals(this.mp4_md5, r6.mp4_md5) == false) goto L47;
        if (Internal.equals(this.webp_url, r6.webp_url) == false) goto L47;
        if (Internal.equals(this.webp_md5, r6.webp_md5) == false) goto L47;
        if (Internal.equals(this.name, r6.name) == false) goto L47;
        if (Internal.equals(this.new_mp4_url, r6.new_mp4_url) == false) goto L47;
        if (Internal.equals(this.new_mp4_md5, r6.new_mp4_md5) == false) goto L47;
        if (Internal.equals(this.expand, r6.expand) == false) goto L47;
        if (this.overlay_attrs.equals(r6.overlay_attrs) == false) goto L47;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L73;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.bg_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.title_color;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.preview_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.expire;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.create_time;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.svga_url;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.dynamic_type;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.mp4_url;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.mp4_md5;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.webp_url;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.webp_md5;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.name;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.new_mp4_url;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.new_mp4_md5;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        BackgroundExpand r51 = this.expand;
        if (r51 == null) goto L71;
        r3 = r51.hashCode();
    L71:
        int r52 = ((r50 + r3) * 37) + this.overlay_attrs.hashCode();
        this.hashCode = r52;
        return r52;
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
    L73:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.intValue();
        r0.bg_url = this.bg_url;
        r0.title_color = this.title_color;
        r0.preview_url = this.preview_url;
        r0.expire = this.expire.longValue();
        r0.type = this.type.intValue();
        r0.create_time = this.create_time.longValue();
        r0.svga_url = this.svga_url;
        r0.dynamic_type = this.dynamic_type.intValue();
        r0.mp4_url = this.mp4_url;
        r0.mp4_md5 = this.mp4_md5;
        r0.webp_url = this.webp_url;
        r0.webp_md5 = this.webp_md5;
        r0.name = this.name;
        r0.new_mp4_url = this.new_mp4_url;
        r0.new_mp4_md5 = this.new_mp4_md5;
        r0.expand = this.expand;
        r0.overlay_attrs = Internal.copyOf(this.overlay_attrs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
