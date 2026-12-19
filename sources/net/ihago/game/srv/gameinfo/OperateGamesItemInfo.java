package net.ihago.game.srv.gameinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class OperateGamesItemInfo extends AndroidMessage<OperateGamesItemInfo, Builder> {
    public static final ProtoAdapter<OperateGamesItemInfo> ADAPTER = null;
    public static final Parcelable.Creator<OperateGamesItemInfo> CREATOR = null;
    public static final String DEFAULT_BG_COLOR = "";
    public static final String DEFAULT_EXTRA_INFO = "";
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_GOLD_COIN = null;
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_MODE = "";
    public static final String DEFAULT_SUBMODE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String extra_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long gold_coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String submode;

    public static final class Builder extends Message.Builder<OperateGamesItemInfo, Builder> {
        public String bg_color;
        public String extra_info;
        public String gid;
        public long gold_coin;
        public String icon;
        public String jump_url;
        public String mode;
        public String submode;

        public Builder() {
        }

        public Builder bg_color(String r1) {
            this.bg_color = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public OperateGamesItemInfo build() {
            return new OperateGamesItemInfo(this.gid, this.icon, this.jump_url, this.bg_color, Long.valueOf(this.gold_coin), this.extra_info, this.mode, this.submode, super.buildUnknownFields());
        }

        public Builder extra_info(String r1) {
            this.extra_info = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder gold_coin(Long r3) {
            this.gold_coin = r3.longValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder mode(String r1) {
            this.mode = r1;
            return this;
        }

        public Builder submode(String r1) {
            this.submode = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<OperateGamesItemInfo> r0 = ProtoAdapter.newMessageAdapter(OperateGamesItemInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GOLD_COIN = 0L;
    }

    public OperateGamesItemInfo(String r11, String r12, String r13, String r14, Long r15, String r16, String r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public OperateGamesItemInfo(String r2, String r3, String r4, String r5, Long r6, String r7, String r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.gid = r2;
        this.icon = r3;
        this.jump_url = r4;
        this.bg_color = r5;
        this.gold_coin = r6;
        this.extra_info = r7;
        this.mode = r8;
        this.submode = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OperateGamesItemInfo) == true) goto L8;
        return false;
    L8:
        OperateGamesItemInfo r6 = (OperateGamesItemInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L27;
        if (Internal.equals(this.icon, r6.icon) == false) goto L27;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L27;
        if (Internal.equals(this.bg_color, r6.bg_color) == false) goto L27;
        if (Internal.equals(this.gold_coin, r6.gold_coin) == false) goto L27;
        if (Internal.equals(this.extra_info, r6.extra_info) == false) goto L27;
        if (Internal.equals(this.mode, r6.mode) == false) goto L27;
        if (Internal.equals(this.submode, r6.submode) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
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
        String r9 = this.jump_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.bg_color;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.gold_coin;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.extra_info;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.mode;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.submode;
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
        r0.gid = this.gid;
        r0.icon = this.icon;
        r0.jump_url = this.jump_url;
        r0.bg_color = this.bg_color;
        r0.gold_coin = this.gold_coin.longValue();
        r0.extra_info = this.extra_info;
        r0.mode = this.mode;
        r0.submode = this.submode;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
