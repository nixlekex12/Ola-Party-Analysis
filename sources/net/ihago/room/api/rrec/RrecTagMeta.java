package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RrecTagMeta extends AndroidMessage<RrecTagMeta, Builder> {
    public static final ProtoAdapter<RrecTagMeta> ADAPTER = null;
    public static final Parcelable.Creator<RrecTagMeta> CREATOR = null;
    public static final String DEFAULT_COVER = "";
    public static final String DEFAULT_COVER_BORDER = "";
    public static final String DEFAULT_DESCRIPTION_COLOR = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final Long DEFAULT_ID = null;
    public static final Boolean DEFAULT_SHOW_LIGHT_SWEEP = null;
    public static final Integer DEFAULT_STYLE = null;
    public static final Integer DEFAULT_TAG_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 56)
    public final String cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String cover_border;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final Map<String, String> description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String description_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> icon_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean show_light_sweep;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer tag_type;

    public static final class Builder extends Message.Builder<RrecTagMeta, Builder> {
        public String cover;
        public String cover_border;
        public Map<String, String> description;
        public String description_color;
        public Map<String, String> icon_msg;
        public String icon_url;
        public long id;
        public Map<String, String> name;
        public boolean show_light_sweep;
        public int style;
        public int tag_type;

        public Builder() {
            this.name = Internal.newMutableMap();
            this.icon_msg = Internal.newMutableMap();
            this.description = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RrecTagMeta build() {
            return new RrecTagMeta(Long.valueOf(this.id), this.name, this.icon_url, this.icon_msg, this.cover, this.description, this.cover_border, Boolean.valueOf(this.show_light_sweep), Integer.valueOf(this.style), this.description_color, Integer.valueOf(this.tag_type), super.buildUnknownFields());
        }

        public Builder cover(String r1) {
            this.cover = r1;
            return this;
        }

        public Builder cover_border(String r1) {
            this.cover_border = r1;
            return this;
        }

        public Builder description(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.description = r1;
            return this;
        }

        public Builder description_color(String r1) {
            this.description_color = r1;
            return this;
        }

        public Builder icon_msg(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.icon_msg = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder name(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.name = r1;
            return this;
        }

        public Builder show_light_sweep(Boolean r1) {
            this.show_light_sweep = r1.booleanValue();
            return this;
        }

        public Builder style(Integer r1) {
            this.style = r1.intValue();
            return this;
        }

        public Builder tag_type(Integer r1) {
            this.tag_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RrecTagMeta> r0 = ProtoAdapter.newMessageAdapter(RrecTagMeta.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_SHOW_LIGHT_SWEEP = Boolean.FALSE;
        DEFAULT_STYLE = 0;
        DEFAULT_TAG_TYPE = 0;
    }

    public RrecTagMeta(Long r14, Map<String, String> r15, String r16, Map<String, String> r17, String r18, Map<String, String> r19, String r20, Boolean r21, Integer r22, String r23, Integer r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public RrecTagMeta(Long r2, Map<String, String> r3, String r4, Map<String, String> r5, String r6, Map<String, String> r7, String r8, Boolean r9, Integer r10, String r11, Integer r12, ByteString r13) {
        super(ADAPTER, r13);
        this.id = r2;
        this.name = Internal.immutableCopyOf("name", r3);
        this.icon_url = r4;
        this.icon_msg = Internal.immutableCopyOf("icon_msg", r5);
        this.cover = r6;
        this.description = Internal.immutableCopyOf("description", r7);
        this.cover_border = r8;
        this.show_light_sweep = r9;
        this.style = r10;
        this.description_color = r11;
        this.tag_type = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RrecTagMeta) == true) goto L8;
        return false;
    L8:
        RrecTagMeta r6 = (RrecTagMeta) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L33;
        if (this.name.equals(r6.name) == false) goto L33;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L33;
        if (this.icon_msg.equals(r6.icon_msg) == false) goto L33;
        if (Internal.equals(this.cover, r6.cover) == false) goto L33;
        if (this.description.equals(r6.description) == false) goto L33;
        if (Internal.equals(this.cover_border, r6.cover_border) == false) goto L33;
        if (Internal.equals(this.show_light_sweep, r6.show_light_sweep) == false) goto L33;
        if (Internal.equals(this.style, r6.style) == false) goto L33;
        if (Internal.equals(this.description_color, r6.description_color) == false) goto L33;
        if (Internal.equals(this.tag_type, r6.tag_type) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.name.hashCode()) * 37;
        String r6 = this.icon_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.icon_msg.hashCode()) * 37;
        String r9 = this.cover;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.description.hashCode()) * 37;
        String r12 = this.cover_border;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.show_light_sweep;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.style;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.description_color;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.tag_type;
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
        r0.id = this.id.longValue();
        r0.name = Internal.copyOf(this.name);
        r0.icon_url = this.icon_url;
        r0.icon_msg = Internal.copyOf(this.icon_msg);
        r0.cover = this.cover;
        r0.description = Internal.copyOf(this.description);
        r0.cover_border = this.cover_border;
        r0.show_light_sweep = this.show_light_sweep.booleanValue();
        r0.style = this.style.intValue();
        r0.description_color = this.description_color;
        r0.tag_type = this.tag_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
