package net.ihago.money.api.noble;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NobleChangeNotify extends AndroidMessage<NobleChangeNotify, Builder> {
    public static final ProtoAdapter<NobleChangeNotify> ADAPTER = null;
    public static final Parcelable.Creator<NobleChangeNotify> CREATOR = null;
    public static final String DEFAULT_BG_ICON = "";
    public static final String DEFAULT_BRAND_ICON = "";
    public static final Long DEFAULT_ICON_ID = null;
    public static final NobleType DEFAULT_NOBLE_TYPE = null;
    public static final String DEFAULT_SUB_TYPE = "";
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_VIP_ICON_ID = null;
    public static final Long DEFAULT_VIP_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _noble_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String bg_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String brand_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long icon_id;

    @WireField(adapter = "net.ihago.money.api.noble.NobleType#ADAPTER", tag = 5)
    public final NobleType noble_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String sub_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long vip_icon_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long vip_level;

    public static final class Builder extends Message.Builder<NobleChangeNotify, Builder> {
        private int _noble_type_value;
        public String bg_icon;
        public String brand_icon;
        public long icon_id;
        public NobleType noble_type;
        public String sub_type;
        public long uid;
        public long vip_icon_id;
        public long vip_level;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._noble_type_value = r1;
            return r1;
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
        public NobleChangeNotify build() {
            return new NobleChangeNotify(Long.valueOf(this.uid), Long.valueOf(this.vip_level), this.bg_icon, this.brand_icon, this.noble_type, this._noble_type_value, Long.valueOf(this.icon_id), this.sub_type, Long.valueOf(this.vip_icon_id), super.buildUnknownFields());
        }

        public Builder icon_id(Long r3) {
            this.icon_id = r3.longValue();
            return this;
        }

        public Builder noble_type(NobleType r2) {
            this.noble_type = r2;
            if (r2 == NobleType.UNRECOGNIZED) goto L5;
            this._noble_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder sub_type(String r1) {
            this.sub_type = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder vip_icon_id(Long r3) {
            this.vip_icon_id = r3.longValue();
            return this;
        }

        public Builder vip_level(Long r3) {
            this.vip_level = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NobleChangeNotify> r0 = ProtoAdapter.newMessageAdapter(NobleChangeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_VIP_LEVEL = 0L;
        DEFAULT_NOBLE_TYPE = NobleType.NobleTypeNone;
        DEFAULT_ICON_ID = 0L;
        DEFAULT_VIP_ICON_ID = 0L;
    }

    public NobleChangeNotify(Long r12, Long r13, String r14, String r15, NobleType r16, int r17, Long r18, String r19, Long r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public NobleChangeNotify(Long r2, Long r3, String r4, String r5, NobleType r6, int r7, Long r8, String r9, Long r10, ByteString r11) {
        super(ADAPTER, r11);
        DEFAULT_NOBLE_TYPE.getValue();
        this.uid = r2;
        this.vip_level = r3;
        this.bg_icon = r4;
        this.brand_icon = r5;
        this.noble_type = r6;
        this._noble_type_value = r7;
        this.icon_id = r8;
        this.sub_type = r9;
        this.vip_icon_id = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NobleChangeNotify) == true) goto L8;
        return false;
    L8:
        NobleChangeNotify r6 = (NobleChangeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L29;
        if (Internal.equals(this.vip_level, r6.vip_level) == false) goto L29;
        if (Internal.equals(this.bg_icon, r6.bg_icon) == false) goto L29;
        if (Internal.equals(this.brand_icon, r6.brand_icon) == false) goto L29;
        if (Internal.equals(this.noble_type, r6.noble_type) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._noble_type_value), Integer.valueOf(r6._noble_type_value)) == false) goto L29;
        if (Internal.equals(this.icon_id, r6.icon_id) == false) goto L29;
        if (Internal.equals(this.sub_type, r6.sub_type) == false) goto L29;
        if (Internal.equals(this.vip_icon_id, r6.vip_icon_id) == false) goto L29;
        return true;
    }

    public final int getNoble_typeValue() {
        return this._noble_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.vip_level;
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
        NobleType r15 = this.noble_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this._noble_type_value) * 37;
        Long r18 = this.icon_id;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.sub_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.vip_icon_id;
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
        r0.uid = this.uid.longValue();
        r0.vip_level = this.vip_level.longValue();
        r0.bg_icon = this.bg_icon;
        r0.brand_icon = this.brand_icon;
        r0.noble_type = this.noble_type;
        Builder.access$002(r0, this._noble_type_value);
        r0.icon_id = this.icon_id.longValue();
        r0.sub_type = this.sub_type;
        r0.vip_icon_id = this.vip_icon_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
