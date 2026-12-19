package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SpecialEffect extends AndroidMessage<SpecialEffect, Builder> {
    public static final ProtoAdapter<SpecialEffect> ADAPTER = null;
    public static final Parcelable.Creator<SpecialEffect> CREATOR = null;
    public static final String DEFAULT_CONTENT_URL = "";
    public static final Integer DEFAULT_EFFECT_ID = null;
    public static final Integer DEFAULT_EFFECT_STYLE = null;
    public static final String DEFAULT_GEMSTONE_URL = "";
    public static final String DEFAULT_LEFT_WING_URL = "";
    public static final String DEFAULT_RIGHT_WING_URL = "";
    public static final String DEFAULT_STREAMER_URL = "";
    public static final String DEFAULT_SWEEP_COLOR = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String content_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer effect_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer effect_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String gemstone_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String left_wing_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String right_wing_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String streamer_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String sweep_color;

    public static final class Builder extends Message.Builder<SpecialEffect, Builder> {
        public String content_url;
        public int effect_id;
        public int effect_style;
        public String gemstone_url;
        public String left_wing_url;
        public String right_wing_url;
        public String streamer_url;
        public String sweep_color;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SpecialEffect build() {
            return new SpecialEffect(Integer.valueOf(this.effect_id), Integer.valueOf(this.effect_style), this.left_wing_url, this.right_wing_url, this.streamer_url, this.gemstone_url, this.content_url, this.sweep_color, super.buildUnknownFields());
        }

        public Builder content_url(String r1) {
            this.content_url = r1;
            return this;
        }

        public Builder effect_id(Integer r1) {
            this.effect_id = r1.intValue();
            return this;
        }

        public Builder effect_style(Integer r1) {
            this.effect_style = r1.intValue();
            return this;
        }

        public Builder gemstone_url(String r1) {
            this.gemstone_url = r1;
            return this;
        }

        public Builder left_wing_url(String r1) {
            this.left_wing_url = r1;
            return this;
        }

        public Builder right_wing_url(String r1) {
            this.right_wing_url = r1;
            return this;
        }

        public Builder streamer_url(String r1) {
            this.streamer_url = r1;
            return this;
        }

        public Builder sweep_color(String r1) {
            this.sweep_color = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SpecialEffect> r0 = ProtoAdapter.newMessageAdapter(SpecialEffect.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EFFECT_ID = 0;
        DEFAULT_EFFECT_STYLE = 0;
    }

    public SpecialEffect(Integer r11, Integer r12, String r13, String r14, String r15, String r16, String r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public SpecialEffect(Integer r2, Integer r3, String r4, String r5, String r6, String r7, String r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.effect_id = r2;
        this.effect_style = r3;
        this.left_wing_url = r4;
        this.right_wing_url = r5;
        this.streamer_url = r6;
        this.gemstone_url = r7;
        this.content_url = r8;
        this.sweep_color = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SpecialEffect) == true) goto L8;
        return false;
    L8:
        SpecialEffect r6 = (SpecialEffect) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.effect_id, r6.effect_id) == false) goto L27;
        if (Internal.equals(this.effect_style, r6.effect_style) == false) goto L27;
        if (Internal.equals(this.left_wing_url, r6.left_wing_url) == false) goto L27;
        if (Internal.equals(this.right_wing_url, r6.right_wing_url) == false) goto L27;
        if (Internal.equals(this.streamer_url, r6.streamer_url) == false) goto L27;
        if (Internal.equals(this.gemstone_url, r6.gemstone_url) == false) goto L27;
        if (Internal.equals(this.content_url, r6.content_url) == false) goto L27;
        if (Internal.equals(this.sweep_color, r6.sweep_color) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.effect_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.effect_style;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.left_wing_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.right_wing_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.streamer_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.gemstone_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.content_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.sweep_color;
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
        r0.effect_id = this.effect_id.intValue();
        r0.effect_style = this.effect_style.intValue();
        r0.left_wing_url = this.left_wing_url;
        r0.right_wing_url = this.right_wing_url;
        r0.streamer_url = this.streamer_url;
        r0.gemstone_url = this.gemstone_url;
        r0.content_url = this.content_url;
        r0.sweep_color = this.sweep_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
