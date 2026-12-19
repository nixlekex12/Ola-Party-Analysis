package net.ihago.base.api.translate;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TranslateReq extends AndroidMessage<TranslateReq, Builder> {
    public static final ProtoAdapter<TranslateReq> ADAPTER = null;
    public static final Parcelable.Creator<TranslateReq> CREATOR = null;
    public static final String DEFAULT_TARGET_LANG = "";
    public static final String DEFAULT_TXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String target_lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String txt;

    public static final class Builder extends Message.Builder<TranslateReq, Builder> {
        public String target_lang;
        public String txt;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TranslateReq build() {
            return new TranslateReq(this.txt, this.target_lang, super.buildUnknownFields());
        }

        public Builder target_lang(String r1) {
            this.target_lang = r1;
            return this;
        }

        public Builder txt(String r1) {
            this.txt = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TranslateReq> r0 = ProtoAdapter.newMessageAdapter(TranslateReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public TranslateReq(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public TranslateReq(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.txt = r2;
        this.target_lang = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TranslateReq) == true) goto L8;
        return false;
    L8:
        TranslateReq r6 = (TranslateReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.txt, r6.txt) == false) goto L15;
        if (Internal.equals(this.target_lang, r6.target_lang) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.txt;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.target_lang;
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
        r0.txt = this.txt;
        r0.target_lang = this.target_lang;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
