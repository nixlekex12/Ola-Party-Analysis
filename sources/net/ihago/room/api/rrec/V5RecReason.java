package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class V5RecReason extends AndroidMessage<V5RecReason, Builder> {
    public static final ProtoAdapter<V5RecReason> ADAPTER = null;
    public static final Parcelable.Creator<V5RecReason> CREATOR = null;
    public static final String DEFAULT_BACKGROUND_COLOR = "";
    public static final String DEFAULT_FONT_COLOR = "";
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_MSG = "";
    public static final String DEFAULT_VIDEO_BACKGROUND_COLOR = "";
    public static final String DEFAULT_VIDEO_FONT_COLOR = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String font_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String video_background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String video_font_color;

    public static final class Builder extends Message.Builder<V5RecReason, Builder> {
        public String background_color;
        public String font_color;
        public String icon;
        public long id;
        public String msg;
        public String video_background_color;
        public String video_font_color;

        public Builder() {
        }

        public Builder background_color(String r1) {
            this.background_color = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public V5RecReason build() {
            return new V5RecReason(Long.valueOf(this.id), this.icon, this.msg, this.background_color, this.font_color, this.video_background_color, this.video_font_color, super.buildUnknownFields());
        }

        public Builder font_color(String r1) {
            this.font_color = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder video_background_color(String r1) {
            this.video_background_color = r1;
            return this;
        }

        public Builder video_font_color(String r1) {
            this.video_font_color = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<V5RecReason> r0 = ProtoAdapter.newMessageAdapter(V5RecReason.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
    }

    public V5RecReason(Long r10, String r11, String r12, String r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public V5RecReason(Long r2, String r3, String r4, String r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.id = r2;
        this.icon = r3;
        this.msg = r4;
        this.background_color = r5;
        this.font_color = r6;
        this.video_background_color = r7;
        this.video_font_color = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof V5RecReason) == true) goto L8;
        return false;
    L8:
        V5RecReason r6 = (V5RecReason) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L25;
        if (Internal.equals(this.icon, r6.icon) == false) goto L25;
        if (Internal.equals(this.msg, r6.msg) == false) goto L25;
        if (Internal.equals(this.background_color, r6.background_color) == false) goto L25;
        if (Internal.equals(this.font_color, r6.font_color) == false) goto L25;
        if (Internal.equals(this.video_background_color, r6.video_background_color) == false) goto L25;
        if (Internal.equals(this.video_font_color, r6.video_font_color) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.msg;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.background_color;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.font_color;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.video_background_color;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.video_font_color;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.icon = this.icon;
        r0.msg = this.msg;
        r0.background_color = this.background_color;
        r0.font_color = this.font_color;
        r0.video_background_color = this.video_background_color;
        r0.video_font_color = this.video_font_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
