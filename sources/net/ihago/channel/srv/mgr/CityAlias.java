package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CityAlias extends AndroidMessage<CityAlias, Builder> {
    public static final ProtoAdapter<CityAlias> ADAPTER = null;
    public static final Parcelable.Creator<CityAlias> CREATOR = null;
    public static final String DEFAULT_CITY_ZH = "";
    public static final String DEFAULT_COUNTRY_ZH = "";
    public static final String DEFAULT_KEY = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String city_zh;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String country_zh;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String key;

    public static final class Builder extends Message.Builder<CityAlias, Builder> {
        public String city_zh;
        public String country_zh;
        public String key;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CityAlias build() {
            return new CityAlias(this.key, this.country_zh, this.city_zh, super.buildUnknownFields());
        }

        public Builder city_zh(String r1) {
            this.city_zh = r1;
            return this;
        }

        public Builder country_zh(String r1) {
            this.country_zh = r1;
            return this;
        }

        public Builder key(String r1) {
            this.key = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CityAlias> r0 = ProtoAdapter.newMessageAdapter(CityAlias.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CityAlias(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public CityAlias(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.key = r2;
        this.country_zh = r3;
        this.city_zh = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CityAlias) == true) goto L8;
        return false;
    L8:
        CityAlias r6 = (CityAlias) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.key, r6.key) == false) goto L17;
        if (Internal.equals(this.country_zh, r6.country_zh) == false) goto L17;
        if (Internal.equals(this.city_zh, r6.city_zh) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.key;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.country_zh;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.city_zh;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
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
        r0.key = this.key;
        r0.country_zh = this.country_zh;
        r0.city_zh = this.city_zh;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
