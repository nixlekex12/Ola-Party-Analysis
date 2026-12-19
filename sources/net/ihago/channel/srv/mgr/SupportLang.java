package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SupportLang extends AndroidMessage<SupportLang, Builder> {
    public static final ProtoAdapter<SupportLang> ADAPTER = null;
    public static final Parcelable.Creator<SupportLang> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> support_lang;

    public static final class Builder extends Message.Builder<SupportLang, Builder> {
        public List<String> support_lang;

        public Builder() {
            this.support_lang = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SupportLang build() {
            return new SupportLang(this.support_lang, super.buildUnknownFields());
        }

        public Builder support_lang(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.support_lang = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SupportLang> r0 = ProtoAdapter.newMessageAdapter(SupportLang.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SupportLang(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public SupportLang(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.support_lang = Internal.immutableCopyOf("support_lang", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SupportLang) == true) goto L8;
        return false;
    L8:
        SupportLang r6 = (SupportLang) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.support_lang.equals(r6.support_lang) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.support_lang.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.support_lang = Internal.copyOf(this.support_lang);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
