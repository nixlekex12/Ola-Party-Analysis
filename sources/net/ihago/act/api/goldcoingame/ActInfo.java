package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ActInfo extends AndroidMessage<ActInfo, Builder> {
    public static final ProtoAdapter<ActInfo> ADAPTER = null;
    public static final Parcelable.Creator<ActInfo> CREATOR = null;
    public static final String DEFAULT_JUMP_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String jump_url;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ActLangInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, ActLangInfo> langs;

    public static final class Builder extends Message.Builder<ActInfo, Builder> {
        public String jump_url;
        public Map<String, ActLangInfo> langs;

        public Builder() {
            this.langs = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActInfo build() {
            return new ActInfo(this.jump_url, this.langs, super.buildUnknownFields());
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder langs(Map<String, ActLangInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.langs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ActInfo> r0 = ProtoAdapter.newMessageAdapter(ActInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ActInfo(String r2, Map<String, ActLangInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ActInfo(String r2, Map<String, ActLangInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.jump_url = r2;
        this.langs = Internal.immutableCopyOf("langs", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActInfo) == true) goto L8;
        return false;
    L8:
        ActInfo r6 = (ActInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L15;
        if (this.langs.equals(r6.langs) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.jump_url;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.langs.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.jump_url = this.jump_url;
        r0.langs = Internal.copyOf(this.langs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
