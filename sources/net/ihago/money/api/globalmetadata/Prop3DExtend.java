package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Prop3DExtend extends AndroidMessage<Prop3DExtend, Builder> {
    public static final ProtoAdapter<Prop3DExtend> ADAPTER = null;
    public static final Parcelable.Creator<Prop3DExtend> CREATOR = null;
    public static final Long DEFAULT_DURATION_SECONDS = null;
    public static final String DEFAULT_MD5_INFO_3D = "";
    public static final String DEFAULT_URL_3D = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long duration_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String md5_info_3d;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String url_3d;

    public static final class Builder extends Message.Builder<Prop3DExtend, Builder> {
        public long duration_seconds;
        public String md5_info_3d;
        public String url_3d;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Prop3DExtend build() {
            return new Prop3DExtend(this.url_3d, Long.valueOf(this.duration_seconds), this.md5_info_3d, super.buildUnknownFields());
        }

        public Builder duration_seconds(Long r3) {
            this.duration_seconds = r3.longValue();
            return this;
        }

        public Builder md5_info_3d(String r1) {
            this.md5_info_3d = r1;
            return this;
        }

        public Builder url_3d(String r1) {
            this.url_3d = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Prop3DExtend> r0 = ProtoAdapter.newMessageAdapter(Prop3DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DURATION_SECONDS = 0L;
    }

    public Prop3DExtend(String r2, Long r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public Prop3DExtend(String r2, Long r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.url_3d = r2;
        this.duration_seconds = r3;
        this.md5_info_3d = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Prop3DExtend) == true) goto L8;
        return false;
    L8:
        Prop3DExtend r6 = (Prop3DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.url_3d, r6.url_3d) == false) goto L17;
        if (Internal.equals(this.duration_seconds, r6.duration_seconds) == false) goto L17;
        if (Internal.equals(this.md5_info_3d, r6.md5_info_3d) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.url_3d;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.duration_seconds;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.md5_info_3d;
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
        r0.url_3d = this.url_3d;
        r0.duration_seconds = this.duration_seconds.longValue();
        r0.md5_info_3d = this.md5_info_3d;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
