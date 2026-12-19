package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyCallNotify extends AndroidMessage<FamilyCallNotify, Builder> {
    public static final ProtoAdapter<FamilyCallNotify> ADAPTER = null;
    public static final Parcelable.Creator<FamilyCallNotify> CREATOR = null;
    public static final CallEffectStyle DEFAULT_EFFECT_STYLE = null;
    public static final Integer DEFAULT_EFFECT_TYPE = null;
    public static final String DEFAULT_EFFECT_URL = "";
    public static final String DEFAULT_FAMILY_AVATAR = "";
    public static final Integer DEFAULT_FAMILY_LV = null;
    public static final String DEFAULT_FAMILY_NAME = "";
    public static final String DEFAULT_FID = "";
    public static final String DEFAULT_NEW_EFFECT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _effect_style_value;

    @WireField(adapter = "net.ihago.money.api.family.CallEffectStyle#ADAPTER", tag = 8)
    public final CallEffectStyle effect_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer effect_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String effect_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String family_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer family_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String family_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String new_effect_url;

    public static final class Builder extends Message.Builder<FamilyCallNotify, Builder> {
        private int _effect_style_value;
        public CallEffectStyle effect_style;
        public int effect_type;
        public String effect_url;
        public String family_avatar;
        public int family_lv;
        public String family_name;
        public String fid;
        public String new_effect_url;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._effect_style_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyCallNotify build() {
            return new FamilyCallNotify(this.fid, Integer.valueOf(this.family_lv), this.family_name, this.family_avatar, Integer.valueOf(this.effect_type), this.effect_url, this.new_effect_url, this.effect_style, this._effect_style_value, super.buildUnknownFields());
        }

        public Builder effect_style(CallEffectStyle r2) {
            this.effect_style = r2;
            if (r2 == CallEffectStyle.UNRECOGNIZED) goto L5;
            this._effect_style_value = r2.getValue();
        L5:
            return this;
        }

        public Builder effect_type(Integer r1) {
            this.effect_type = r1.intValue();
            return this;
        }

        public Builder effect_url(String r1) {
            this.effect_url = r1;
            return this;
        }

        public Builder family_avatar(String r1) {
            this.family_avatar = r1;
            return this;
        }

        public Builder family_lv(Integer r1) {
            this.family_lv = r1.intValue();
            return this;
        }

        public Builder family_name(String r1) {
            this.family_name = r1;
            return this;
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder new_effect_url(String r1) {
            this.new_effect_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyCallNotify> r0 = ProtoAdapter.newMessageAdapter(FamilyCallNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FAMILY_LV = 0;
        DEFAULT_EFFECT_TYPE = 0;
        DEFAULT_EFFECT_STYLE = CallEffectStyle.CALL_EFFECT_STYLE_SMALL;
    }

    public FamilyCallNotify(String r12, Integer r13, String r14, String r15, Integer r16, String r17, String r18, CallEffectStyle r19, int r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public FamilyCallNotify(String r2, Integer r3, String r4, String r5, Integer r6, String r7, String r8, CallEffectStyle r9, int r10, ByteString r11) {
        super(ADAPTER, r11);
        DEFAULT_EFFECT_STYLE.getValue();
        this.fid = r2;
        this.family_lv = r3;
        this.family_name = r4;
        this.family_avatar = r5;
        this.effect_type = r6;
        this.effect_url = r7;
        this.new_effect_url = r8;
        this.effect_style = r9;
        this._effect_style_value = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyCallNotify) == true) goto L8;
        return false;
    L8:
        FamilyCallNotify r6 = (FamilyCallNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.fid, r6.fid) == false) goto L29;
        if (Internal.equals(this.family_lv, r6.family_lv) == false) goto L29;
        if (Internal.equals(this.family_name, r6.family_name) == false) goto L29;
        if (Internal.equals(this.family_avatar, r6.family_avatar) == false) goto L29;
        if (Internal.equals(this.effect_type, r6.effect_type) == false) goto L29;
        if (Internal.equals(this.effect_url, r6.effect_url) == false) goto L29;
        if (Internal.equals(this.new_effect_url, r6.new_effect_url) == false) goto L29;
        if (Internal.equals(this.effect_style, r6.effect_style) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._effect_style_value), Integer.valueOf(r6._effect_style_value)) == false) goto L29;
        return true;
    }

    public final int getEffect_styleValue() {
        return this._effect_style_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.fid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.family_lv;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.family_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.family_avatar;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.effect_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.effect_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.new_effect_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        CallEffectStyle r24 = this.effect_style;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = ((r23 + r3) * 37) + this._effect_style_value;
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
        r0.fid = this.fid;
        r0.family_lv = this.family_lv.intValue();
        r0.family_name = this.family_name;
        r0.family_avatar = this.family_avatar;
        r0.effect_type = this.effect_type.intValue();
        r0.effect_url = this.effect_url;
        r0.new_effect_url = this.new_effect_url;
        r0.effect_style = this.effect_style;
        Builder.access$002(r0, this._effect_style_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
