package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyLvConf extends AndroidMessage<FamilyLvConf, Builder> {
    public static final ProtoAdapter<FamilyLvConf> ADAPTER = null;
    public static final Parcelable.Creator<FamilyLvConf> CREATOR = null;
    public static final String DEFAULT_BASE_COLOR = "";
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_LONG_ICON = "";
    public static final Integer DEFAULT_LV = null;
    public static final String DEFAULT_MINICARD_BG = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_SCORE = null;
    public static final String DEFAULT_UPGRADE_ICON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String base_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> big_bg_colors;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String long_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Map<Integer, Integer> member_lv_limits;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String minicard_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String upgrade_icon;

    public static final class Builder extends Message.Builder<FamilyLvConf, Builder> {
        public String base_color;
        public List<String> big_bg_colors;
        public String icon;
        public String long_icon;
        public int lv;
        public Map<Integer, Integer> member_lv_limits;
        public String minicard_bg;
        public String name;
        public long score;
        public String upgrade_icon;

        public Builder() {
            this.big_bg_colors = Internal.newMutableList();
            this.member_lv_limits = Internal.newMutableMap();
        }

        public Builder base_color(String r1) {
            this.base_color = r1;
            return this;
        }

        public Builder big_bg_colors(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.big_bg_colors = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyLvConf build() {
            return new FamilyLvConf(Integer.valueOf(this.lv), Long.valueOf(this.score), this.icon, this.big_bg_colors, this.upgrade_icon, this.minicard_bg, this.base_color, this.name, this.long_icon, this.member_lv_limits, super.buildUnknownFields());
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder long_icon(String r1) {
            this.long_icon = r1;
            return this;
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder member_lv_limits(Map<Integer, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.member_lv_limits = r1;
            return this;
        }

        public Builder minicard_bg(String r1) {
            this.minicard_bg = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder upgrade_icon(String r1) {
            this.upgrade_icon = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyLvConf> r0 = ProtoAdapter.newMessageAdapter(FamilyLvConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LV = 0;
        DEFAULT_SCORE = 0L;
    }

    public FamilyLvConf(Integer r13, Long r14, String r15, List<String> r16, String r17, String r18, String r19, String r20, String r21, Map<Integer, Integer> r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public FamilyLvConf(Integer r2, Long r3, String r4, List<String> r5, String r6, String r7, String r8, String r9, String r10, Map<Integer, Integer> r11, ByteString r12) {
        super(ADAPTER, r12);
        this.lv = r2;
        this.score = r3;
        this.icon = r4;
        this.big_bg_colors = Internal.immutableCopyOf("big_bg_colors", r5);
        this.upgrade_icon = r6;
        this.minicard_bg = r7;
        this.base_color = r8;
        this.name = r9;
        this.long_icon = r10;
        this.member_lv_limits = Internal.immutableCopyOf("member_lv_limits", r11);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyLvConf) == true) goto L8;
        return false;
    L8:
        FamilyLvConf r6 = (FamilyLvConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.lv, r6.lv) == false) goto L31;
        if (Internal.equals(this.score, r6.score) == false) goto L31;
        if (Internal.equals(this.icon, r6.icon) == false) goto L31;
        if (this.big_bg_colors.equals(r6.big_bg_colors) == false) goto L31;
        if (Internal.equals(this.upgrade_icon, r6.upgrade_icon) == false) goto L31;
        if (Internal.equals(this.minicard_bg, r6.minicard_bg) == false) goto L31;
        if (Internal.equals(this.base_color, r6.base_color) == false) goto L31;
        if (Internal.equals(this.name, r6.name) == false) goto L31;
        if (Internal.equals(this.long_icon, r6.long_icon) == false) goto L31;
        if (this.member_lv_limits.equals(r6.member_lv_limits) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.lv;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.big_bg_colors.hashCode()) * 37;
        String r12 = this.upgrade_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.minicard_bg;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.base_color;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.name;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.long_icon;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = ((r23 + r3) * 37) + this.member_lv_limits.hashCode();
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
        r0.lv = this.lv.intValue();
        r0.score = this.score.longValue();
        r0.icon = this.icon;
        r0.big_bg_colors = Internal.copyOf(this.big_bg_colors);
        r0.upgrade_icon = this.upgrade_icon;
        r0.minicard_bg = this.minicard_bg;
        r0.base_color = this.base_color;
        r0.name = this.name;
        r0.long_icon = this.long_icon;
        r0.member_lv_limits = Internal.copyOf(this.member_lv_limits);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
