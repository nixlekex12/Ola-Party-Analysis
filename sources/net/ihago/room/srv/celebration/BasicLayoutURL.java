package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BasicLayoutURL extends AndroidMessage<BasicLayoutURL, Builder> {
    public static final ProtoAdapter<BasicLayoutURL> ADAPTER = null;
    public static final Parcelable.Creator<BasicLayoutURL> CREATOR = null;
    public static final String DEFAULT_BASIC_LAYOUT_URL = "";
    public static final String DEFAULT_BASIC_LAYOUT_URL_MP4 = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String basic_layout_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String basic_layout_url_mp4;

    public static final class Builder extends Message.Builder<BasicLayoutURL, Builder> {
        public String basic_layout_url;
        public String basic_layout_url_mp4;

        public Builder() {
        }

        public Builder basic_layout_url(String r1) {
            this.basic_layout_url = r1;
            return this;
        }

        public Builder basic_layout_url_mp4(String r1) {
            this.basic_layout_url_mp4 = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BasicLayoutURL build() {
            return new BasicLayoutURL(this.basic_layout_url, this.basic_layout_url_mp4, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<BasicLayoutURL> r0 = ProtoAdapter.newMessageAdapter(BasicLayoutURL.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BasicLayoutURL(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BasicLayoutURL(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.basic_layout_url = r2;
        this.basic_layout_url_mp4 = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BasicLayoutURL) == true) goto L8;
        return false;
    L8:
        BasicLayoutURL r6 = (BasicLayoutURL) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.basic_layout_url, r6.basic_layout_url) == false) goto L15;
        if (Internal.equals(this.basic_layout_url_mp4, r6.basic_layout_url_mp4) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.basic_layout_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.basic_layout_url_mp4;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.basic_layout_url = this.basic_layout_url;
        r0.basic_layout_url_mp4 = this.basic_layout_url_mp4;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
