package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BadgeConfigRsp extends AndroidMessage<BadgeConfigRsp, Builder> {
    public static final ProtoAdapter<BadgeConfigRsp> ADAPTER = null;
    public static final Parcelable.Creator<BadgeConfigRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.fans_club.BadgeConfigRsp$BadgeConf#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<BadgeConf> badge_conf;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.fans_club.StarBadgeConf#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<StarBadgeConf> star_badge_conf;

    public static final class BadgeConf extends AndroidMessage<BadgeConf, Builder> {
        public static final ProtoAdapter<BadgeConf> ADAPTER = null;
        public static final Parcelable.Creator<BadgeConf> CREATOR = null;
        public static final String DEFAULT_FONT_COLOR = "";
        public static final String DEFAULT_ICON_URL = "";
        public static final Integer DEFAULT_LV = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
        public final List<String> bg_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
        public final String font_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final String icon_url;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 1)
        public final Integer lv;

        public static final class Builder extends Message.Builder<BadgeConf, Builder> {
            public List<String> bg_color;
            public String font_color;
            public String icon_url;
            public int lv;

            public Builder() {
                this.bg_color = Internal.newMutableList();
            }

            public Builder bg_color(List<String> r1) {
                Internal.checkElementsNotNull(r1);
                this.bg_color = r1;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public BadgeConf build() {
                return new BadgeConf(Integer.valueOf(this.lv), this.icon_url, this.font_color, this.bg_color, super.buildUnknownFields());
            }

            public Builder font_color(String r1) {
                this.font_color = r1;
                return this;
            }

            public Builder icon_url(String r1) {
                this.icon_url = r1;
                return this;
            }

            public Builder lv(Integer r1) {
                this.lv = r1.intValue();
                return this;
            }
        }

        static {
            ProtoAdapter<BadgeConf> r0 = ProtoAdapter.newMessageAdapter(BadgeConf.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_LV = 0;
        }

        public BadgeConf(Integer r7, String r8, String r9, List<String> r10) {
            this(r7, r8, r9, r10, ByteString.EMPTY);
        }

        public BadgeConf(Integer r2, String r3, String r4, List<String> r5, ByteString r6) {
            super(ADAPTER, r6);
            this.lv = r2;
            this.icon_url = r3;
            this.font_color = r4;
            this.bg_color = Internal.immutableCopyOf("bg_color", r5);
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof BadgeConf) == true) goto L8;
            return false;
        L8:
            BadgeConf r6 = (BadgeConf) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L19:
            return false;
        L11:
            if (Internal.equals(this.lv, r6.lv) == false) goto L19;
            if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L19;
            if (Internal.equals(this.font_color, r6.font_color) == false) goto L19;
            if (this.bg_color.equals(r6.bg_color) == false) goto L19;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L17;
            int r1 = unknownFields().hashCode() * 37;
            Integer r2 = this.lv;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            String r6 = this.icon_url;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            String r9 = this.font_color;
            if (r9 == null) goto L15;
            r3 = r9.hashCode();
        L15:
            int r10 = ((r8 + r3) * 37) + this.bg_color.hashCode();
            this.hashCode = r10;
            return r10;
        L11:
            r7 = 0;
            goto L12
        L7:
            r4 = 0;
            goto L8
        L17:
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.lv = this.lv.intValue();
            r0.icon_url = this.icon_url;
            r0.font_color = this.font_color;
            r0.bg_color = Internal.copyOf(this.bg_color);
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    public static final class Builder extends Message.Builder<BadgeConfigRsp, Builder> {
        public List<BadgeConf> badge_conf;
        public Result result;
        public List<StarBadgeConf> star_badge_conf;

        public Builder() {
            this.badge_conf = Internal.newMutableList();
            this.star_badge_conf = Internal.newMutableList();
        }

        public Builder badge_conf(List<BadgeConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.badge_conf = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BadgeConfigRsp build() {
            return new BadgeConfigRsp(this.result, this.badge_conf, this.star_badge_conf, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder star_badge_conf(List<StarBadgeConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.star_badge_conf = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BadgeConfigRsp> r0 = ProtoAdapter.newMessageAdapter(BadgeConfigRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BadgeConfigRsp(Result r2, List<BadgeConf> r3, List<StarBadgeConf> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BadgeConfigRsp(Result r2, List<BadgeConf> r3, List<StarBadgeConf> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.badge_conf = Internal.immutableCopyOf("badge_conf", r3);
        this.star_badge_conf = Internal.immutableCopyOf("star_badge_conf", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BadgeConfigRsp) == true) goto L8;
        return false;
    L8:
        BadgeConfigRsp r6 = (BadgeConfigRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.badge_conf.equals(r6.badge_conf) == false) goto L17;
        if (this.star_badge_conf.equals(r6.star_badge_conf) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.badge_conf.hashCode()) * 37) + this.star_badge_conf.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.badge_conf = Internal.copyOf(this.badge_conf);
        r0.star_badge_conf = Internal.copyOf(this.star_badge_conf);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
