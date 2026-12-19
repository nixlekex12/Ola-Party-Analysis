package net.ihago.money.api.paylevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PayLevelChangeNotify extends AndroidMessage<PayLevelChangeNotify, Builder> {
    public static final ProtoAdapter<PayLevelChangeNotify> ADAPTER = null;
    public static final Parcelable.Creator<PayLevelChangeNotify> CREATOR = null;
    public static final Long DEFAULT_ICON_ID = null;
    public static final String DEFAULT_SUB_TYPE = "";
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_VIP_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long icon_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String sub_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long vip_level;

    public static final class Builder extends Message.Builder<PayLevelChangeNotify, Builder> {
        public long icon_id;
        public String sub_type;
        public long uid;
        public long vip_level;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PayLevelChangeNotify build() {
            return new PayLevelChangeNotify(Long.valueOf(this.uid), Long.valueOf(this.vip_level), Long.valueOf(this.icon_id), this.sub_type, super.buildUnknownFields());
        }

        public Builder icon_id(Long r3) {
            this.icon_id = r3.longValue();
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

        public Builder vip_level(Long r3) {
            this.vip_level = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PayLevelChangeNotify> r0 = ProtoAdapter.newMessageAdapter(PayLevelChangeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_VIP_LEVEL = 0L;
        DEFAULT_ICON_ID = 0L;
    }

    public PayLevelChangeNotify(Long r7, Long r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PayLevelChangeNotify(Long r2, Long r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.vip_level = r3;
        this.icon_id = r4;
        this.sub_type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PayLevelChangeNotify) == true) goto L8;
        return false;
    L8:
        PayLevelChangeNotify r6 = (PayLevelChangeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.vip_level, r6.vip_level) == false) goto L19;
        if (Internal.equals(this.icon_id, r6.icon_id) == false) goto L19;
        if (Internal.equals(this.sub_type, r6.sub_type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        Long r9 = this.icon_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.sub_type;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.icon_id = this.icon_id.longValue();
        r0.sub_type = this.sub_type;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
