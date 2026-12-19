package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AdvertiseDetail extends AndroidMessage<AdvertiseDetail, Builder> {
    public static final ProtoAdapter<AdvertiseDetail> ADAPTER = null;
    public static final Parcelable.Creator<AdvertiseDetail> CREATOR = null;
    public static final String DEFAULT_AD_ID = "";
    public static final Integer DEFAULT_ORIGIN = null;
    public static final Integer DEFAULT_SHOW_TYPE = null;
    public static final String DEFAULT_TOP_ON_SCENE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String ad_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer origin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer show_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String top_on_scene;

    public static final class Builder extends Message.Builder<AdvertiseDetail, Builder> {
        public String ad_id;
        public int origin;
        public int show_type;
        public String top_on_scene;

        public Builder() {
        }

        public Builder ad_id(String r1) {
            this.ad_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AdvertiseDetail build() {
            return new AdvertiseDetail(this.ad_id, Integer.valueOf(this.show_type), Integer.valueOf(this.origin), this.top_on_scene, super.buildUnknownFields());
        }

        public Builder origin(Integer r1) {
            this.origin = r1.intValue();
            return this;
        }

        public Builder show_type(Integer r1) {
            this.show_type = r1.intValue();
            return this;
        }

        public Builder top_on_scene(String r1) {
            this.top_on_scene = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AdvertiseDetail> r0 = ProtoAdapter.newMessageAdapter(AdvertiseDetail.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOW_TYPE = 0;
        DEFAULT_ORIGIN = 0;
    }

    public AdvertiseDetail(String r7, Integer r8, Integer r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AdvertiseDetail(String r2, Integer r3, Integer r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.ad_id = r2;
        this.show_type = r3;
        this.origin = r4;
        this.top_on_scene = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdvertiseDetail) == true) goto L8;
        return false;
    L8:
        AdvertiseDetail r6 = (AdvertiseDetail) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.ad_id, r6.ad_id) == false) goto L19;
        if (Internal.equals(this.show_type, r6.show_type) == false) goto L19;
        if (Internal.equals(this.origin, r6.origin) == false) goto L19;
        if (Internal.equals(this.top_on_scene, r6.top_on_scene) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.ad_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.show_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.origin;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.top_on_scene;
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
        r0.ad_id = this.ad_id;
        r0.show_type = this.show_type.intValue();
        r0.origin = this.origin.intValue();
        r0.top_on_scene = this.top_on_scene;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
