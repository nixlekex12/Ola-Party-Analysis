package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CityLabel extends AndroidMessage<CityLabel, Builder> {
    public static final ProtoAdapter<CityLabel> ADAPTER = null;
    public static final Parcelable.Creator<CityLabel> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_CITY_LOCAL = "";
    public static final Integer DEFAULT_LABEL = null;
    public static final String DEFAULT_PICTURE = "";
    public static final Integer DEFAULT_POS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String city_local;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String picture;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer pos;

    public static final class Builder extends Message.Builder<CityLabel, Builder> {
        public String cid;
        public String city_local;
        public int label;
        public String picture;
        public int pos;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CityLabel build() {
            return new CityLabel(this.cid, this.city_local, Integer.valueOf(this.label), Integer.valueOf(this.pos), this.picture, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder city_local(String r1) {
            this.city_local = r1;
            return this;
        }

        public Builder label(Integer r1) {
            this.label = r1.intValue();
            return this;
        }

        public Builder picture(String r1) {
            this.picture = r1;
            return this;
        }

        public Builder pos(Integer r1) {
            this.pos = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CityLabel> r0 = ProtoAdapter.newMessageAdapter(CityLabel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LABEL = 0;
        DEFAULT_POS = 0;
    }

    public CityLabel(String r8, String r9, Integer r10, Integer r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CityLabel(String r2, String r3, Integer r4, Integer r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cid = r2;
        this.city_local = r3;
        this.label = r4;
        this.pos = r5;
        this.picture = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CityLabel) == true) goto L8;
        return false;
    L8:
        CityLabel r6 = (CityLabel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.city_local, r6.city_local) == false) goto L21;
        if (Internal.equals(this.label, r6.label) == false) goto L21;
        if (Internal.equals(this.pos, r6.pos) == false) goto L21;
        if (Internal.equals(this.picture, r6.picture) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.city_local;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.label;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.pos;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.picture;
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
        r0.cid = this.cid;
        r0.city_local = this.city_local;
        r0.label = this.label.intValue();
        r0.pos = this.pos.intValue();
        r0.picture = this.picture;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
