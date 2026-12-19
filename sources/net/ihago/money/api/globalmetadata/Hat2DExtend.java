package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Hat2DExtend extends AndroidMessage<Hat2DExtend, Builder> {
    public static final ProtoAdapter<Hat2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<Hat2DExtend> CREATOR = null;
    public static final Hat2DStatus DEFAULT_HAT_STATUS = null;
    public static final String DEFAULT_SVGA = "";
    public static final String DEFAULT_URL_H5 = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _hat_status_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Hat2DStatus#ADAPTER", tag = 3)
    public final Hat2DStatus hat_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String svga;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url_h5;

    public static final class Builder extends Message.Builder<Hat2DExtend, Builder> {
        private int _hat_status_value;
        public Hat2DStatus hat_status;
        public String svga;
        public String url_h5;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._hat_status_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Hat2DExtend build() {
            return new Hat2DExtend(this.svga, this.url_h5, this.hat_status, this._hat_status_value, super.buildUnknownFields());
        }

        public Builder hat_status(Hat2DStatus r2) {
            this.hat_status = r2;
            if (r2 == Hat2DStatus.UNRECOGNIZED) goto L5;
            this._hat_status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder svga(String r1) {
            this.svga = r1;
            return this;
        }

        public Builder url_h5(String r1) {
            this.url_h5 = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Hat2DExtend> r0 = ProtoAdapter.newMessageAdapter(Hat2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAT_STATUS = Hat2DStatus.Hat2DStatusNone;
    }

    public Hat2DExtend(String r7, String r8, Hat2DStatus r9, int r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public Hat2DExtend(String r2, String r3, Hat2DStatus r4, int r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_HAT_STATUS.getValue();
        this.svga = r2;
        this.url_h5 = r3;
        this.hat_status = r4;
        this._hat_status_value = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Hat2DExtend) == true) goto L8;
        return false;
    L8:
        Hat2DExtend r6 = (Hat2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.svga, r6.svga) == false) goto L19;
        if (Internal.equals(this.url_h5, r6.url_h5) == false) goto L19;
        if (Internal.equals(this.hat_status, r6.hat_status) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._hat_status_value), Integer.valueOf(r6._hat_status_value)) == false) goto L19;
        return true;
    }

    public final int getHat_statusValue() {
        return this._hat_status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.svga;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.url_h5;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Hat2DStatus r9 = this.hat_status;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this._hat_status_value;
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
        r0.svga = this.svga;
        r0.url_h5 = this.url_h5;
        r0.hat_status = this.hat_status;
        Builder.access$002(r0, this._hat_status_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
