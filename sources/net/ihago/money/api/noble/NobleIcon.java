package net.ihago.money.api.noble;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NobleIcon extends AndroidMessage<NobleIcon, Builder> {
    public static final ProtoAdapter<NobleIcon> ADAPTER = null;
    public static final Parcelable.Creator<NobleIcon> CREATOR = null;
    public static final String DEFAULT_BG_ICON = "";
    public static final String DEFAULT_BRAND_ICON = "";
    public static final Long DEFAULT_ICON_ID = null;
    public static final Long DEFAULT_MAX_VIP_LEVEL = null;
    public static final Long DEFAULT_MIN_VIP_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String bg_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String brand_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long icon_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long max_vip_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long min_vip_level;

    public static final class Builder extends Message.Builder<NobleIcon, Builder> {
        public String bg_icon;
        public String brand_icon;
        public long icon_id;
        public long max_vip_level;
        public long min_vip_level;

        public Builder() {
        }

        public Builder bg_icon(String r1) {
            this.bg_icon = r1;
            return this;
        }

        public Builder brand_icon(String r1) {
            this.brand_icon = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NobleIcon build() {
            return new NobleIcon(Long.valueOf(this.min_vip_level), Long.valueOf(this.max_vip_level), this.bg_icon, this.brand_icon, Long.valueOf(this.icon_id), super.buildUnknownFields());
        }

        public Builder icon_id(Long r3) {
            this.icon_id = r3.longValue();
            return this;
        }

        public Builder max_vip_level(Long r3) {
            this.max_vip_level = r3.longValue();
            return this;
        }

        public Builder min_vip_level(Long r3) {
            this.min_vip_level = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NobleIcon> r0 = ProtoAdapter.newMessageAdapter(NobleIcon.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MIN_VIP_LEVEL = 0L;
        DEFAULT_MAX_VIP_LEVEL = 0L;
        DEFAULT_ICON_ID = 0L;
    }

    public NobleIcon(Long r8, Long r9, String r10, String r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public NobleIcon(Long r2, Long r3, String r4, String r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.min_vip_level = r2;
        this.max_vip_level = r3;
        this.bg_icon = r4;
        this.brand_icon = r5;
        this.icon_id = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NobleIcon) == true) goto L8;
        return false;
    L8:
        NobleIcon r6 = (NobleIcon) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.min_vip_level, r6.min_vip_level) == false) goto L21;
        if (Internal.equals(this.max_vip_level, r6.max_vip_level) == false) goto L21;
        if (Internal.equals(this.bg_icon, r6.bg_icon) == false) goto L21;
        if (Internal.equals(this.brand_icon, r6.brand_icon) == false) goto L21;
        if (Internal.equals(this.icon_id, r6.icon_id) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.min_vip_level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.max_vip_level;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.bg_icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.brand_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.icon_id;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.min_vip_level = this.min_vip_level.longValue();
        r0.max_vip_level = this.max_vip_level.longValue();
        r0.bg_icon = this.bg_icon;
        r0.brand_icon = this.brand_icon;
        r0.icon_id = this.icon_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
