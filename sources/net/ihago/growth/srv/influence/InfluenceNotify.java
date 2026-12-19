package net.ihago.growth.srv.influence;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InfluenceNotify extends AndroidMessage<InfluenceNotify, Builder> {
    public static final ProtoAdapter<InfluenceNotify> ADAPTER = null;
    public static final Parcelable.Creator<InfluenceNotify> CREATOR = null;
    public static final NotifyUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.growth.srv.influence.UpLevelInfo#ADAPTER", tag = 3)
    public final UpLevelInfo level_up;

    @WireField(adapter = "net.ihago.growth.srv.influence.NotifyUri#ADAPTER", tag = 2)
    public final NotifyUri uri;

    public static final class Builder extends Message.Builder<InfluenceNotify, Builder> {
        private int _uri_value;
        public Header header;
        public UpLevelInfo level_up;
        public NotifyUri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InfluenceNotify build() {
            return new InfluenceNotify(this.header, this.uri, this._uri_value, this.level_up, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder level_up(UpLevelInfo r1) {
            this.level_up = r1;
            return this;
        }

        public Builder uri(NotifyUri r2) {
            this.uri = r2;
            if (r2 == NotifyUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<InfluenceNotify> r0 = ProtoAdapter.newMessageAdapter(InfluenceNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = NotifyUri.URI_NONE;
    }

    public InfluenceNotify(Header r7, NotifyUri r8, int r9, UpLevelInfo r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public InfluenceNotify(Header r2, NotifyUri r3, int r4, UpLevelInfo r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.level_up = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InfluenceNotify) == true) goto L8;
        return false;
    L8:
        InfluenceNotify r6 = (InfluenceNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L19;
        if (Internal.equals(this.uri, r6.uri) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L19;
        if (Internal.equals(this.level_up, r6.level_up) == false) goto L19;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        NotifyUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        UpLevelInfo r9 = this.level_up;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.level_up = this.level_up;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
