package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class HatInfo extends AndroidMessage<HatInfo, Builder> {
    public static final ProtoAdapter<HatInfo> ADAPTER = null;
    public static final Parcelable.Creator<HatInfo> CREATOR = null;
    public static final Long DEFAULT_ID = null;
    public static final Long DEFAULT_SERIES_ID = null;
    public static final String DEFAULT_SVGA = "";
    public static final String DEFAULT_URL = "";
    public static final String DEFAULT_URL_H5 = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long series_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String svga;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String url_h5;

    public static final class Builder extends Message.Builder<HatInfo, Builder> {
        public long id;
        public long series_id;
        public String svga;
        public String url;
        public String url_h5;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public HatInfo build() {
            return new HatInfo(Long.valueOf(this.id), this.url, this.svga, this.url_h5, Long.valueOf(this.series_id), super.buildUnknownFields());
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder series_id(Long r3) {
            this.series_id = r3.longValue();
            return this;
        }

        public Builder svga(String r1) {
            this.svga = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder url_h5(String r1) {
            this.url_h5 = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<HatInfo> r0 = ProtoAdapter.newMessageAdapter(HatInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_SERIES_ID = 0L;
    }

    public HatInfo(Long r8, String r9, String r10, String r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public HatInfo(Long r2, String r3, String r4, String r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.id = r2;
        this.url = r3;
        this.svga = r4;
        this.url_h5 = r5;
        this.series_id = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HatInfo) == true) goto L8;
        return false;
    L8:
        HatInfo r6 = (HatInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L21;
        if (Internal.equals(this.url, r6.url) == false) goto L21;
        if (Internal.equals(this.svga, r6.svga) == false) goto L21;
        if (Internal.equals(this.url_h5, r6.url_h5) == false) goto L21;
        if (Internal.equals(this.series_id, r6.series_id) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.svga;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.url_h5;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.series_id;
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
        r0.id = this.id.longValue();
        r0.url = this.url;
        r0.svga = this.svga;
        r0.url_h5 = this.url_h5;
        r0.series_id = this.series_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
