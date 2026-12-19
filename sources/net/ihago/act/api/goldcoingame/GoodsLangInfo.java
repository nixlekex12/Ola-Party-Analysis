package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GoodsLangInfo extends AndroidMessage<GoodsLangInfo, Builder> {
    public static final ProtoAdapter<GoodsLangInfo> ADAPTER = null;
    public static final Parcelable.Creator<GoodsLangInfo> CREATOR = null;
    public static final String DEFAULT_DESC = "";
    public static final String DEFAULT_LANG = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_PIC_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String pic_url;

    public static final class Builder extends Message.Builder<GoodsLangInfo, Builder> {
        public String desc;
        public String lang;
        public String name;
        public String pic_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GoodsLangInfo build() {
            return new GoodsLangInfo(this.lang, this.name, this.desc, this.pic_url, super.buildUnknownFields());
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GoodsLangInfo> r0 = ProtoAdapter.newMessageAdapter(GoodsLangInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GoodsLangInfo(String r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GoodsLangInfo(String r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.lang = r2;
        this.name = r3;
        this.desc = r4;
        this.pic_url = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GoodsLangInfo) == true) goto L8;
        return false;
    L8:
        GoodsLangInfo r6 = (GoodsLangInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.lang, r6.lang) == false) goto L19;
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        if (Internal.equals(this.desc, r6.desc) == false) goto L19;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.lang;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.desc;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.pic_url;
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
        r0.lang = this.lang;
        r0.name = this.name;
        r0.desc = this.desc;
        r0.pic_url = this.pic_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
