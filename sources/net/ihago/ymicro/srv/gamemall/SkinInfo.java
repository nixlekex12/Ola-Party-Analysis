package net.ihago.ymicro.srv.gamemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SkinInfo extends AndroidMessage<SkinInfo, Builder> {
    public static final ProtoAdapter<SkinInfo> ADAPTER = null;
    public static final Parcelable.Creator<SkinInfo> CREATOR = null;
    public static final String DEFAULT_BG_URL = "";
    public static final Long DEFAULT_COMMODITY_ID = null;
    public static final Integer DEFAULT_COMMODITY_TYPE = null;
    public static final Long DEFAULT_CUR_CRYSTAL = null;
    public static final Long DEFAULT_CUR_GAME_COIN = null;
    public static final Integer DEFAULT_DURATION = null;
    public static final Long DEFAULT_EXPIRE_COUNTDOWN = null;
    public static final String DEFAULT_ICON = "";
    public static final Integer DEFAULT_LABEL = null;
    public static final Long DEFAULT_ORI_CRYSTAL = null;
    public static final Long DEFAULT_ORI_GAME_COIN = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final String DEFAULT_SVGA = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long commodity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer commodity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long cur_crystal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long cur_game_coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long expire_countdown;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long ori_crystal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long ori_game_coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String svga;

    public static final class Builder extends Message.Builder<SkinInfo, Builder> {
        public String bg_url;
        public long commodity_id;
        public int commodity_type;
        public long cur_crystal;
        public long cur_game_coin;
        public int duration;
        public long expire_countdown;
        public String icon;
        public int label;
        public long ori_crystal;
        public long ori_game_coin;
        public int status;
        public String svga;

        public Builder() {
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
        public SkinInfo build() {
            return new SkinInfo(Integer.valueOf(this.commodity_type), Long.valueOf(this.commodity_id), Long.valueOf(this.ori_game_coin), Long.valueOf(this.cur_game_coin), Long.valueOf(this.ori_crystal), Long.valueOf(this.cur_crystal), Integer.valueOf(this.status), Integer.valueOf(this.label), Long.valueOf(this.expire_countdown), Integer.valueOf(this.duration), this.icon, this.svga, this.bg_url, super.buildUnknownFields());
        }

        public Builder commodity_id(Long r3) {
            this.commodity_id = r3.longValue();
            return this;
        }

        public Builder commodity_type(Integer r1) {
            this.commodity_type = r1.intValue();
            return this;
        }

        public Builder cur_crystal(Long r3) {
            this.cur_crystal = r3.longValue();
            return this;
        }

        public Builder cur_game_coin(Long r3) {
            this.cur_game_coin = r3.longValue();
            return this;
        }

        public Builder duration(Integer r1) {
            this.duration = r1.intValue();
            return this;
        }

        public Builder expire_countdown(Long r3) {
            this.expire_countdown = r3.longValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder label(Integer r1) {
            this.label = r1.intValue();
            return this;
        }

        public Builder ori_crystal(Long r3) {
            this.ori_crystal = r3.longValue();
            return this;
        }

        public Builder ori_game_coin(Long r3) {
            this.ori_game_coin = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder svga(String r1) {
            this.svga = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SkinInfo> r0 = ProtoAdapter.newMessageAdapter(SkinInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COMMODITY_TYPE = 0;
        DEFAULT_COMMODITY_ID = 0L;
        DEFAULT_ORI_GAME_COIN = 0L;
        DEFAULT_CUR_GAME_COIN = 0L;
        DEFAULT_ORI_CRYSTAL = 0L;
        DEFAULT_CUR_CRYSTAL = 0L;
        DEFAULT_STATUS = 0;
        DEFAULT_LABEL = 0;
        DEFAULT_EXPIRE_COUNTDOWN = 0L;
        DEFAULT_DURATION = 0;
    }

    public SkinInfo(Integer r16, Long r17, Long r18, Long r19, Long r20, Long r21, Integer r22, Integer r23, Long r24, Integer r25, String r26, String r27, String r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public SkinInfo(Integer r2, Long r3, Long r4, Long r5, Long r6, Long r7, Integer r8, Integer r9, Long r10, Integer r11, String r12, String r13, String r14, ByteString r15) {
        super(ADAPTER, r15);
        this.commodity_type = r2;
        this.commodity_id = r3;
        this.ori_game_coin = r4;
        this.cur_game_coin = r5;
        this.ori_crystal = r6;
        this.cur_crystal = r7;
        this.status = r8;
        this.label = r9;
        this.expire_countdown = r10;
        this.duration = r11;
        this.icon = r12;
        this.svga = r13;
        this.bg_url = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SkinInfo) == true) goto L8;
        return false;
    L8:
        SkinInfo r6 = (SkinInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L37;
        if (Internal.equals(this.commodity_id, r6.commodity_id) == false) goto L37;
        if (Internal.equals(this.ori_game_coin, r6.ori_game_coin) == false) goto L37;
        if (Internal.equals(this.cur_game_coin, r6.cur_game_coin) == false) goto L37;
        if (Internal.equals(this.ori_crystal, r6.ori_crystal) == false) goto L37;
        if (Internal.equals(this.cur_crystal, r6.cur_crystal) == false) goto L37;
        if (Internal.equals(this.status, r6.status) == false) goto L37;
        if (Internal.equals(this.label, r6.label) == false) goto L37;
        if (Internal.equals(this.expire_countdown, r6.expire_countdown) == false) goto L37;
        if (Internal.equals(this.duration, r6.duration) == false) goto L37;
        if (Internal.equals(this.icon, r6.icon) == false) goto L37;
        if (Internal.equals(this.svga, r6.svga) == false) goto L37;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.commodity_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.commodity_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.ori_game_coin;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.cur_game_coin;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.ori_crystal;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.cur_crystal;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.status;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.label;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.expire_countdown;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.duration;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.icon;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.svga;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.bg_url;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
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
    L57:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.commodity_type = this.commodity_type.intValue();
        r0.commodity_id = this.commodity_id.longValue();
        r0.ori_game_coin = this.ori_game_coin.longValue();
        r0.cur_game_coin = this.cur_game_coin.longValue();
        r0.ori_crystal = this.ori_crystal.longValue();
        r0.cur_crystal = this.cur_crystal.longValue();
        r0.status = this.status.intValue();
        r0.label = this.label.intValue();
        r0.expire_countdown = this.expire_countdown.longValue();
        r0.duration = this.duration.intValue();
        r0.icon = this.icon;
        r0.svga = this.svga;
        r0.bg_url = this.bg_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
