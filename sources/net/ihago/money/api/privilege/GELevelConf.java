package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GELevelConf extends AndroidMessage<GELevelConf, Builder> {
    public static final ProtoAdapter<GELevelConf> ADAPTER = null;
    public static final Parcelable.Creator<GELevelConf> CREATOR = null;
    public static final String DEFAULT_BANNER_BG_URL = "";
    public static final String DEFAULT_COMMON_EFFECT_BG_URL = "";
    public static final String DEFAULT_IMAGE = "";
    public static final Boolean DEFAULT_IS_LARGE = null;
    public static final Long DEFAULT_LEVEL = null;
    public static final String DEFAULT_SEND_USER_BG_URL = "";
    public static final String DEFAULT_WIPE_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String banner_bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String common_effect_bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean is_large;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String send_user_bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String wipe_url;

    public static final class Builder extends Message.Builder<GELevelConf, Builder> {
        public String banner_bg_url;
        public String common_effect_bg_url;
        public String image;
        public boolean is_large;
        public long level;
        public String send_user_bg_url;
        public String wipe_url;

        public Builder() {
        }

        public Builder banner_bg_url(String r1) {
            this.banner_bg_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GELevelConf build() {
            return new GELevelConf(Long.valueOf(this.level), this.banner_bg_url, this.wipe_url, this.send_user_bg_url, this.common_effect_bg_url, this.image, Boolean.valueOf(this.is_large), super.buildUnknownFields());
        }

        public Builder common_effect_bg_url(String r1) {
            this.common_effect_bg_url = r1;
            return this;
        }

        public Builder image(String r1) {
            this.image = r1;
            return this;
        }

        public Builder is_large(Boolean r1) {
            this.is_large = r1.booleanValue();
            return this;
        }

        public Builder level(Long r3) {
            this.level = r3.longValue();
            return this;
        }

        public Builder send_user_bg_url(String r1) {
            this.send_user_bg_url = r1;
            return this;
        }

        public Builder wipe_url(String r1) {
            this.wipe_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GELevelConf> r0 = ProtoAdapter.newMessageAdapter(GELevelConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0L;
        DEFAULT_IS_LARGE = Boolean.FALSE;
    }

    public GELevelConf(Long r10, String r11, String r12, String r13, String r14, String r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GELevelConf(Long r2, String r3, String r4, String r5, String r6, String r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.level = r2;
        this.banner_bg_url = r3;
        this.wipe_url = r4;
        this.send_user_bg_url = r5;
        this.common_effect_bg_url = r6;
        this.image = r7;
        this.is_large = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GELevelConf) == true) goto L8;
        return false;
    L8:
        GELevelConf r6 = (GELevelConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L25;
        if (Internal.equals(this.banner_bg_url, r6.banner_bg_url) == false) goto L25;
        if (Internal.equals(this.wipe_url, r6.wipe_url) == false) goto L25;
        if (Internal.equals(this.send_user_bg_url, r6.send_user_bg_url) == false) goto L25;
        if (Internal.equals(this.common_effect_bg_url, r6.common_effect_bg_url) == false) goto L25;
        if (Internal.equals(this.image, r6.image) == false) goto L25;
        if (Internal.equals(this.is_large, r6.is_large) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.banner_bg_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.wipe_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.send_user_bg_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.common_effect_bg_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.image;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_large;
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
        r0.level = this.level.longValue();
        r0.banner_bg_url = this.banner_bg_url;
        r0.wipe_url = this.wipe_url;
        r0.send_user_bg_url = this.send_user_bg_url;
        r0.common_effect_bg_url = this.common_effect_bg_url;
        r0.image = this.image;
        r0.is_large = this.is_large.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
