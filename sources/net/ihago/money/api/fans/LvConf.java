package net.ihago.money.api.fans;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LvConf extends AndroidMessage<LvConf, Builder> {
    public static final ProtoAdapter<LvConf> ADAPTER = null;
    public static final Parcelable.Creator<LvConf> CREATOR = null;
    public static final String DEFAULT_BG_URL = "";
    public static final String DEFAULT_ICON = "";
    public static final Integer DEFAULT_LV = null;
    public static final Integer DEFAULT_TYPE_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type_id;

    public static final class Builder extends Message.Builder<LvConf, Builder> {
        public String bg_url;
        public String icon;
        public int lv;
        public int type_id;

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
        public LvConf build() {
            return new LvConf(Integer.valueOf(this.type_id), Integer.valueOf(this.lv), this.icon, this.bg_url, super.buildUnknownFields());
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder type_id(Integer r1) {
            this.type_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<LvConf> r0 = ProtoAdapter.newMessageAdapter(LvConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE_ID = 0;
        DEFAULT_LV = 0;
    }

    public LvConf(Integer r7, Integer r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public LvConf(Integer r2, Integer r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.type_id = r2;
        this.lv = r3;
        this.icon = r4;
        this.bg_url = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LvConf) == true) goto L8;
        return false;
    L8:
        LvConf r6 = (LvConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.type_id, r6.type_id) == false) goto L19;
        if (Internal.equals(this.lv, r6.lv) == false) goto L19;
        if (Internal.equals(this.icon, r6.icon) == false) goto L19;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.lv;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.bg_url;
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
        r0.type_id = this.type_id.intValue();
        r0.lv = this.lv.intValue();
        r0.icon = this.icon;
        r0.bg_url = this.bg_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
